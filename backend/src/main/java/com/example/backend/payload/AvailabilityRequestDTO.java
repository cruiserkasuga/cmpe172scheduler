package com.example.backend.payload;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class AvailabilityRequestDTO {
    private Integer providerId;
    private LocalDate availableDate;
    private LocalTime startTime;
    private LocalTime endTime;
}
