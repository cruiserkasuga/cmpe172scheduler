package com.example.backend.models;

//user_id INT AUTO_INCREMENT PRIMARY KEY,
//first_name VARCHAR(50) NOT NULL,
//last_name VARCHAR(50) NOT NULL,
//email VARCHAR(100) NOT NULL UNIQUE,
//password VARCHAR(255) NOT NULL,
//is_admin BOOLEAN NOT NULL DEFAULT FALSE
//phone_number VARCHAR(20)

import lombok.Data;

@Data
public class User {
    private Integer userID;
    private String firstName;
    private String lastName;
    private String password;
    private String email;
    private String phoneNumber;
}
