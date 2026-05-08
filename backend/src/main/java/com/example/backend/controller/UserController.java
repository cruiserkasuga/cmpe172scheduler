package com.example.backend.controller;

import com.example.backend.payload.LoginRequestDTO;
import com.example.backend.payload.LoginResponseDTO;
import com.example.backend.payload.SignupRequestDTO;
import com.example.backend.payload.SignupResponseDTO;
import com.example.backend.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/create")
    public ResponseEntity<SignupResponseDTO> create(@RequestBody SignupRequestDTO requestDTO) {
        SignupResponseDTO response = userService.createUser(requestDTO);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO requestDTO) {
        LoginResponseDTO response = userService.loginUser(requestDTO);
        return ResponseEntity.ok(response);
    }
}
