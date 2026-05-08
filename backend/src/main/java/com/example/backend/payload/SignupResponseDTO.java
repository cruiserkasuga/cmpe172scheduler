package com.example.backend.payload;

import lombok.Data;

@Data
public class SignupResponseDTO {
    private Integer userID;
    private String email;
    private String message;
}

