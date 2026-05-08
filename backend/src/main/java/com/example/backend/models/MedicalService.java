package com.example.backend.models;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class MedicalService {
    private Integer serviceId;
    private String serviceType;
    private String description;
    private Integer duration;
    private BigDecimal price;
}
