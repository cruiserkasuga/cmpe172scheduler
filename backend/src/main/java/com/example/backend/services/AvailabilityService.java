package com.example.backend.services;

import com.example.backend.models.Availability;
import com.example.backend.payload.AvailabilityRequestDTO;
import com.example.backend.payload.AvailabilityResponseDTO;
import com.example.backend.repositories.AvailabilityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AvailabilityService {

    @Autowired
    private AvailabilityRepository availabilityRepository;

    public AvailabilityResponseDTO createAvailability(AvailabilityRequestDTO request) {
        Availability availability = new Availability();
        availability.setProviderId(request.getProviderId());
        availability.setAvailableDate(request.getAvailableDate());
        availability.setStartTime(request.getStartTime());
        availability.setEndTime(request.getEndTime());

        Integer generatedId = availabilityRepository.createAvailability(availability);

        AvailabilityResponseDTO responseDTO = new AvailabilityResponseDTO();
        responseDTO.setAvailabilityId(generatedId);
        responseDTO.setProviderId(availability.getProviderId());
        responseDTO.setAvailableDate(availability.getAvailableDate());
        responseDTO.setStartTime(availability.getStartTime());
        responseDTO.setEndTime(availability.getEndTime());

        return responseDTO;
    }

    public List<AvailabilityResponseDTO> getAvailabilityByProvider(Integer providerId) {
        List<Availability> availabilities = availabilityRepository.findByProviderId(providerId);
        return availabilities.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    private AvailabilityResponseDTO mapToDTO(Availability availability) {
        AvailabilityResponseDTO dto = new AvailabilityResponseDTO();
        dto.setAvailabilityId(availability.getAvailabilityId());
        dto.setProviderId(availability.getProviderId());
        dto.setAvailableDate(availability.getAvailableDate());
        dto.setStartTime(availability.getStartTime());
        dto.setEndTime(availability.getEndTime());
        return dto;
    }
}
