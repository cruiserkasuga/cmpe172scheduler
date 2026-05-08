package com.example.backend.services;

import com.example.backend.models.MedicalService;
import com.example.backend.payload.ServiceResponseDTO;
import com.example.backend.repositories.ServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MedicalServiceService {
    @Autowired
    private ServiceRepository serviceRepository;

    public List<ServiceResponseDTO> getAllServices() {
        List<MedicalService> services = serviceRepository.findAll();
        return services.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public ServiceResponseDTO getServiceById(Integer serviceId) {
        MedicalService service = serviceRepository.findById(serviceId);

        if (service == null) {
            throw new RuntimeException("Service not found");
        }

        return mapToDTO(service);
    }

    private ServiceResponseDTO mapToDTO(MedicalService service) {
        ServiceResponseDTO dto = new ServiceResponseDTO();
        dto.setServiceId(service.getServiceId());
        dto.setServiceType(service.getServiceType());
        dto.setDescription(service.getDescription());
        dto.setDuration(service.getDuration());
        dto.setPrice(service.getPrice());
        return dto;
    }
}