package com.example.backend.services;

import com.example.backend.models.User;
import com.example.backend.payload.LoginRequestDTO;
import com.example.backend.payload.LoginResponseDTO;
import com.example.backend.payload.SignupRequestDTO;
import com.example.backend.payload.SignupResponseDTO;
import com.example.backend.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public SignupResponseDTO createUser(SignupRequestDTO requestDTO) {
        User user = new User();
        user.setFirstName(requestDTO.getFirstName());
        user.setLastName(requestDTO.getLastName());
        user.setEmail(requestDTO.getEmail());
        user.setPassword(requestDTO.getPassword());
        user.setPhoneNumber(requestDTO.getPhoneNumber());

        Integer generatedId = userRepository.createUser(user);

        SignupResponseDTO responseDTO = new SignupResponseDTO();
        responseDTO.setUserID(generatedId);
        responseDTO.setEmail(user.getEmail());
        responseDTO.setMessage("User created successfully");

        return responseDTO;
    }

    public LoginResponseDTO loginUser(LoginRequestDTO requestDTO) {
        User user = userRepository.findByEmail(requestDTO.getEmail());

        if (user == null || !user.getPassword().equals(requestDTO.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        LoginResponseDTO responseDTO = new LoginResponseDTO();
        responseDTO.setUserID(user.getUserID());
        responseDTO.setFirstName(user.getFirstName());
        responseDTO.setEmail(user.getEmail());
        responseDTO.setMessage("Login successful");

        return responseDTO;
    }
}
