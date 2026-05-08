package com.example.backend.payload;

import lombok.Data;

@Data
public class ProviderResponseDTO {
    private Integer providerId;
    private String firstName;
    private String lastName;
    private String email;
    private String role;
}
