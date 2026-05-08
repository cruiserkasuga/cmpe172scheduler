package com.example.backend.payload;

import lombok.Data;

@Data
public class LoginResponseDTO {
    private Integer userID;
    private String firstName;
    private String email;
    private String message;
}
