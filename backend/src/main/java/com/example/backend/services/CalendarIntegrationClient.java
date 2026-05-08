package com.example.backend.services;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class CalendarIntegrationClient {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String mockCalendarUrl = "http://localhost:8080/mock-api/calendar/sync";

    public String syncToCalendar(Integer appointmentId, Integer providerId, String date, String time) {
        Map<String, Object> payload = new java.util.HashMap<>();
        payload.put("appointmentId", appointmentId);
        payload.put("providerId", providerId);
        payload.put("eventDate", date);
        payload.put("startTime", time);
        payload.put("systemSource", "CoreScheduler");

        try {
            restTemplate.postForEntity(mockCalendarUrl, payload, String.class);
            return "Mock Calendar Service received sync request: " + payload.toString();
        } catch (Exception e) {
            return "External Sync Failed: " + e.getMessage();
        }
    }
}
