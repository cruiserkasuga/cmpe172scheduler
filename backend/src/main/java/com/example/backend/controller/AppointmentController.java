package com.example.backend.controller;

import com.example.backend.payload.AppointmentRequestDTO;
import com.example.backend.payload.AppointmentResponseDTO;
import com.example.backend.payload.UpdateStatusRequestDTO;
import com.example.backend.services.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @PostMapping("/create")
    public ResponseEntity<AppointmentResponseDTO> createAppointment(@RequestBody AppointmentRequestDTO requestDTO) {
        AppointmentResponseDTO response = appointmentService.createAppointment(requestDTO);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<AppointmentResponseDTO>> getUserAppointments(@PathVariable("userId") Integer userId) {
        List<AppointmentResponseDTO> response = appointmentService.getUserAppointments(userId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/provider/{providerId}")
    public ResponseEntity<List<AppointmentResponseDTO>> getProviderAppointments(@PathVariable("providerId") Integer providerId) {
        List<AppointmentResponseDTO> response = appointmentService.getProviderAppointments(providerId);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Void> updateStatus(
            @PathVariable("id") Integer id,
            @RequestBody UpdateStatusRequestDTO requestDTO) {

        appointmentService.updateAppointmentStatus(id, requestDTO.getStatus());
        return ResponseEntity.ok().build();
    }
}
