package com.example.backend.models;

import lombok.Data;

@Data
public class Provider {
    private Integer providerId;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String role;
}
