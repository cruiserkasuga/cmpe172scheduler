package com.example.backend.controller;

import com.example.backend.payload.AvailabilityRequestDTO;
import com.example.backend.payload.AvailabilityResponseDTO;
import com.example.backend.services.AvailabilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/availability")
public class AvailabilityController {

    @Autowired
    private AvailabilityService availabilityService;

    @PostMapping("/create")
    public ResponseEntity<AvailabilityResponseDTO> createAvailability(@RequestBody AvailabilityRequestDTO requestDTO) {
        AvailabilityResponseDTO response = availabilityService.createAvailability(requestDTO);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/provider/{providerId}")
    public ResponseEntity<List<AvailabilityResponseDTO>> getAvailabilityByProvider(@PathVariable("providerId") Integer providerId) {
        List<AvailabilityResponseDTO> response = availabilityService.getAvailabilityByProvider(providerId);
        return ResponseEntity.ok(response);
    }
}
