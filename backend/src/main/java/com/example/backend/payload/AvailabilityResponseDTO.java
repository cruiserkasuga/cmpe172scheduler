package com.example.backend.payload;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class AvailabilityResponseDTO {
    private Integer availabilityId;
    private Integer providerId;
    private LocalDate availableDate;
    private LocalTime startTime;
    private LocalTime endTime;
}
