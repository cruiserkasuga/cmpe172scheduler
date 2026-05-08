package com.example.backend.models;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class Availability {
    private Integer availabilityId;
    private Integer providerId;
    private LocalDate availableDate;
    private LocalTime startTime;
    private LocalTime endTime;

    //---------------------
    private Boolean isBooked;
    private Integer version;
}
