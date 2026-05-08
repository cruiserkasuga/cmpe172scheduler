package com.example.backend.models;

import lombok.Data;

@Data
public class Appointment {
    private Integer appointmentId;
    private Integer userId;
    private Integer providerId;
    private Integer serviceId;
    private Integer availabilityId;
    private String status;
}
