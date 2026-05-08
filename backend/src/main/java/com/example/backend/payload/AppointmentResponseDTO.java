package com.example.backend.payload;

import lombok.Data;

@Data
public class AppointmentResponseDTO {
    private Integer appointmentId;
    private Integer userId;
    private Integer providerId;
    private Integer serviceId;
    private Integer availabilityId;
    private String status;
    private String syncLog;

    public String getSyncLog() { return syncLog; }
    public void setSyncLog(String syncLog) { this.syncLog = syncLog; }

}
