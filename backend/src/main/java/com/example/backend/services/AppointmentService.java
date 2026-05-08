package com.example.backend.services;

import com.example.backend.models.Appointment;
import com.example.backend.models.Availability;
import com.example.backend.payload.AppointmentRequestDTO;
import com.example.backend.payload.AppointmentResponseDTO;
import com.example.backend.repositories.AppointmentRepository;
import com.example.backend.repositories.AvailabilityRepository;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private AvailabilityRepository availabilityRepository;

    @Autowired
    private CalendarIntegrationClient calendarClient;

    @Autowired
    private MeterRegistry meterRegistry;

    // Control calls this first
    public AppointmentResponseDTO createAppointment(AppointmentRequestDTO request) {
        int maxRetries = 3;
        for (int i = 0; i < maxRetries; i++) {
            try {
                return attemptBooking(request);
            } catch (OptimisticLockException e) {
                if (i == maxRetries - 1) {
                    meterRegistry.counter("bookings.failed", "reason", "concurrency_exhausted").increment();
                    throw new RuntimeException("more than one resource trying to book. unable to secure booking. slot may be taken.");
                }
            } catch (Exception e) {
                meterRegistry.counter("bookings.failed", "reason", "system_error").increment();
                throw new RuntimeException("Booking failed due to system error.", e);
            }
        }
        meterRegistry.counter("bookings.failed", "reason", "unknown").increment();
        throw new RuntimeException("Booking fail");
    }

    @Transactional
    public AppointmentResponseDTO attemptBooking(AppointmentRequestDTO request) {
        //Fetch availability state
        Availability availability = availabilityRepository.findById(request.getAvailabilityId());
        if (availability == null || availability.getIsBooked()) {
            throw new RuntimeException("Slot is unavailable or does not exist.");
        }

        // Optimistic lock version checker
        int updatedRows = availabilityRepository.secureSlot(availability.getAvailabilityId(), availability.getVersion());

        // if updated row 0s, mismatch
        if (updatedRows == 0) {
            throw new OptimisticLockException("Concurrent modification detected. Versions not matching.");
        }

        // All is well and can create appointment
        Appointment appointment = new Appointment();
        appointment.setUserId(request.getUserId());
        appointment.setProviderId(request.getProviderId());
        appointment.setServiceId(request.getServiceId());
        appointment.setAvailabilityId(request.getAvailabilityId());
        appointment.setStatus("SCHEDULED");

        Integer generatedId = appointmentRepository.createAppointment(appointment);

        String syncLogMessage = calendarClient.syncToCalendar(
                generatedId,
                request.getProviderId(),
                availability.getAvailableDate().toString(),
                availability.getStartTime().toString()
        );

        AppointmentResponseDTO responseDTO = mapToDTO(appointment, generatedId);
        responseDTO.setSyncLog(syncLogMessage);
        return responseDTO;
    }

    public List<AppointmentResponseDTO> getUserAppointments(Integer userId) {
        List<Appointment> appointments = appointmentRepository.findByUserId(userId);
        return appointments.stream()
                .map(appt -> mapToDTO(appt, appt.getAppointmentId()))
                .collect(Collectors.toList());
    }

    public List<AppointmentResponseDTO> getProviderAppointments(Integer providerId) {
        List<Appointment> appointments = appointmentRepository.findByProviderId(providerId);
        return appointments.stream()
                .map(appt -> mapToDTO(appt, appt.getAppointmentId()))
                .collect(Collectors.toList());
    }

    public void updateAppointmentStatus(Integer appointmentId, String status) {
        appointmentRepository.updateStatus(appointmentId, status);
    }

    private AppointmentResponseDTO mapToDTO(Appointment appointment, Integer id) {
        AppointmentResponseDTO dto = new AppointmentResponseDTO();
        dto.setAppointmentId(id);
        dto.setUserId(appointment.getUserId());
        dto.setProviderId(appointment.getProviderId());
        dto.setServiceId(appointment.getServiceId());
        dto.setAvailabilityId(appointment.getAvailabilityId());
        dto.setStatus(appointment.getStatus());
        return dto;
    }
}

class OptimisticLockException extends RuntimeException {
    public OptimisticLockException(String message) {
        super(message);
    }
}
