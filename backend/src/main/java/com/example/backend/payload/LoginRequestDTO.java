package com.example.backend.payload;

import lombok.Data;

@Data
public class LoginRequestDTO {
    private String email;
    private String password;
}
