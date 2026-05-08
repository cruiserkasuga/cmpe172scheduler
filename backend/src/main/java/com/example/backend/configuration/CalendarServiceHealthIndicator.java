package com.example.backend.configuration;

import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class CalendarServiceHealthIndicator implements HealthIndicator {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String mockCalendarPingUrl = "http://localhost:8080/mock-api/calendar/ping";

    @Override
    public Health health() {
        try {
            restTemplate.getForEntity(mockCalendarPingUrl, String.class);
            return Health.up().withDetail("MockCalendarAPI", "Available").build();
        } catch (Exception e) {
            return Health.down()
                    .withDetail("MockCalendarAPI", "Unreachable")
                    .withException(e)
                    .build();
        }
    }
}
