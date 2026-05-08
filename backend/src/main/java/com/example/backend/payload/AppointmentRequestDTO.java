package com.example.backend.payload;

import lombok.Data;

@Data
public class AppointmentRequestDTO {
    private Integer userId;
    private Integer providerId;
    private Integer serviceId;
    private Integer availabilityId;
}
