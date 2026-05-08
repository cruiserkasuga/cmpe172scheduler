package com.example.backend.controller;

import com.example.backend.payload.ServiceResponseDTO;
import com.example.backend.services.MedicalServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/services")
public class ServiceController {
    @Autowired
    private MedicalServiceService medicalServiceService;

    @GetMapping
    public ResponseEntity<List<ServiceResponseDTO>> getAllServices() {
        List<ServiceResponseDTO> response = medicalServiceService.getAllServices();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceResponseDTO> getServiceById(@PathVariable("id") Integer id) {
        ServiceResponseDTO response = medicalServiceService.getServiceById(id);
        return ResponseEntity.ok(response);
    }
}

