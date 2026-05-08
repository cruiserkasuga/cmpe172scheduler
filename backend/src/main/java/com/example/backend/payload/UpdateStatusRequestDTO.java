package com.example.backend.payload;

import lombok.Data;

@Data
public class UpdateStatusRequestDTO {
    private String status;
    private Integer version;
}
