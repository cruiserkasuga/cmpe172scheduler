package com.example.backend.payload;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ServiceResponseDTO {
    private Integer serviceId;
    private String serviceType;
    private String description;
    private Integer duration;
    private BigDecimal price;
}
