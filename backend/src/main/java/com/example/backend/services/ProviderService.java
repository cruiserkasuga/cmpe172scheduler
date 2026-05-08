package com.example.backend.services;

import com.example.backend.models.Provider;
import com.example.backend.payload.ProviderResponseDTO;
import com.example.backend.repositories.ProviderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProviderService {
    @Autowired
    private ProviderRepository providerRepository;

    public List<ProviderResponseDTO> getAllProviders() {
        List<Provider> providers = providerRepository.findAll();
        return providers.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public ProviderResponseDTO getProviderById(Integer providerId) {
        Provider provider = providerRepository.findById(providerId);

        if (provider == null) {
            throw new RuntimeException("Provider not found");
        }

        return mapToDTO(provider);
    }

    private ProviderResponseDTO mapToDTO(Provider provider) {
        ProviderResponseDTO dto = new ProviderResponseDTO();
        dto.setProviderId(provider.getProviderId());
        dto.setFirstName(provider.getFirstName());
        dto.setLastName(provider.getLastName());
        dto.setEmail(provider.getEmail());
        dto.setRole(provider.getRole());
        return dto;
    }
}