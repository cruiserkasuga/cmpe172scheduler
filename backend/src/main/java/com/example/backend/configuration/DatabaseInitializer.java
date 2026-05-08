package com.example.backend.configuration;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

import java.time.LocalDate;
import java.time.LocalTime;

@Configuration
public class DatabaseInitializer {
    @Bean
    CommandLineRunner initDatabase(JdbcTemplate jdbc) {
        return args -> {
            // Users
            jdbc.update("INSERT INTO User (first_name, last_name, email, password, phone_number) VALUES (?, ?, ?, ?, ?)",
                    "John", "Doe", "john.doe@example.com", "password123", "555-0100");
            jdbc.update("INSERT INTO User (first_name, last_name, email, password, phone_number) VALUES (?, ?, ?, ?, ?)",
                    "Alice", "Wong", "alice.wong@example.com", "password123", "555-0101");

            // Providers
            jdbc.update("INSERT INTO Provider (first_name, last_name, email, password, role) VALUES (?, ?, ?, ?, ?)",
                    "Jane", "Smith", "dr.smith@example.com", "securepass", "Primary Care Physician");
            jdbc.update("INSERT INTO Provider (first_name, last_name, email, password, role) VALUES (?, ?, ?, ?, ?)",
                    "Alan", "Grant", "dr.grant@example.com", "securepass", "Cardiologist");
            jdbc.update("INSERT INTO Provider (first_name, last_name, email, password, role) VALUES (?, ?, ?, ?, ?)",
                    "Sarah", "Connor", "s.connor@example.com", "securepass", "Physical Therapist");

            // Services
            jdbc.update("INSERT INTO Service (service_type, description, duration, price) VALUES (?, ?, ?, ?)",
                    "General Consultation", "Standard 30-minute checkup", 30, 150.00);
            jdbc.update("INSERT INTO Service (service_type, description, duration, price) VALUES (?, ?, ?, ?)",
                    "Annual Physical Exam", "Comprehensive 60-minute evaluation", 60, 250.00);
            jdbc.update("INSERT INTO Service (service_type, description, duration, price) VALUES (?, ?, ?, ?)",
                    "Specialist Follow-up", "Targeted 45-minute specialist review", 45, 200.00);
            jdbc.update("INSERT INTO Service (service_type, description, duration, price) VALUES (?, ?, ?, ?)",
                    "Physical Therapy Session", "60-minute rehabilitation session", 60, 120.00);
            jdbc.update("INSERT INTO Service (service_type, description, duration, price) VALUES (?, ?, ?, ?)",
                    "Blood Work / Lab", "15-minute diagnostic blood draw", 15, 50.00);

            // Availabilities - Provider 1 (Jane Smith)
            LocalDate tomorrow = LocalDate.now().plusDays(1);
            LocalDate nextWeek = LocalDate.now().plusDays(7);

            jdbc.update("INSERT INTO Availability (provider_id, available_date, start_time, end_time) VALUES (?, ?, ?, ?)",
                    1, tomorrow, LocalTime.of(9, 0), LocalTime.of(9, 30));
            jdbc.update("INSERT INTO Availability (provider_id, available_date, start_time, end_time) VALUES (?, ?, ?, ?)",
                    1, tomorrow, LocalTime.of(9, 30), LocalTime.of(10, 0));
            jdbc.update("INSERT INTO Availability (provider_id, available_date, start_time, end_time) VALUES (?, ?, ?, ?)",
                    1, tomorrow, LocalTime.of(10, 0), LocalTime.of(10, 30));
            jdbc.update("INSERT INTO Availability (provider_id, available_date, start_time, end_time) VALUES (?, ?, ?, ?)",
                    1, nextWeek, LocalTime.of(14, 0), LocalTime.of(14, 30));

            // Availabilities - Provider 2 (Alan Grant)
            jdbc.update("INSERT INTO Availability (provider_id, available_date, start_time, end_time) VALUES (?, ?, ?, ?)",
                    2, tomorrow, LocalTime.of(13, 0), LocalTime.of(13, 45));
            jdbc.update("INSERT INTO Availability (provider_id, available_date, start_time, end_time) VALUES (?, ?, ?, ?)",
                    2, tomorrow, LocalTime.of(14, 0), LocalTime.of(14, 45));
            jdbc.update("INSERT INTO Availability (provider_id, available_date, start_time, end_time) VALUES (?, ?, ?, ?)",
                    2, nextWeek, LocalTime.of(9, 0), LocalTime.of(9, 45));

            // Availabilities - Provider 3 (Sarah Connor)
            jdbc.update("INSERT INTO Availability (provider_id, available_date, start_time, end_time) VALUES (?, ?, ?, ?)",
                    3, tomorrow, LocalTime.of(8, 0), LocalTime.of(9, 0));
            jdbc.update("INSERT INTO Availability (provider_id, available_date, start_time, end_time) VALUES (?, ?, ?, ?)",
                    3, tomorrow, LocalTime.of(10, 0), LocalTime.of(11, 0));
        };
    }
}