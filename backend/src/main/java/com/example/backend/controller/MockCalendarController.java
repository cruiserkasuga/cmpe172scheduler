package com.example.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/mock-api/calendar")
public class MockCalendarController {

    // Coarse-grained endpoint: Accepts all necessary data at once
    @PostMapping("/sync")
    public ResponseEntity<String> syncAppointment(@RequestBody Map<String, Object> syncPayload) {
        // Simulate network delay or processing
        System.out.println("Mock Calendar Service received sync request: " + syncPayload);

        // Return simulated success
        return ResponseEntity.ok("Event successfully synced to provider calendar.");
    }

    @GetMapping("/ping")
    public ResponseEntity<String> ping() {
        //return ResponseEntity.badRequest().build();
        return ResponseEntity.ok("pong");
    }
}
