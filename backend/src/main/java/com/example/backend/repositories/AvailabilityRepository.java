package com.example.backend.repositories;

import com.example.backend.models.Availability;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public class AvailabilityRepository {

    @Autowired
    private JdbcTemplate jdbc;

    public Integer createAvailability(Availability availability) {
        String sql = """
            INSERT INTO Availability (provider_id, available_date, start_time, end_time)
            VALUES (?, ?, ?, ?)
        """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbc.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, availability.getProviderId());
            ps.setObject(2, availability.getAvailableDate());
            ps.setObject(3, availability.getStartTime());
            ps.setObject(4, availability.getEndTime());
            return ps;
        }, keyHolder);

        if (keyHolder.getKey() != null) {
            return keyHolder.getKey().intValue();
        }

        throw new RuntimeException("Failed to insert availability.");
    }

    public List<Availability> findByProviderId(Integer providerId) {
        String sql = """
            SELECT availability_id, provider_id, available_date, start_time, end_time 
            FROM Availability 
            WHERE provider_id = ?
        """;

        return jdbc.query(sql, (rs, rowNum) -> {
            Availability availability = new Availability();
            availability.setAvailabilityId(rs.getInt("availability_id"));
            availability.setProviderId(rs.getInt("provider_id"));
            availability.setAvailableDate(rs.getObject("available_date", LocalDate.class));
            availability.setStartTime(rs.getObject("start_time", LocalTime.class));
            availability.setEndTime(rs.getObject("end_time", LocalTime.class));
            return availability;
        }, providerId);
    }

    //---------------------------
    public Availability findById(Integer availabilityId) {
        String sql = "SELECT availability_id, provider_id, available_date, start_time, end_time, is_booked, version FROM Availability WHERE availability_id = ?";
        List<Availability> availabilities = jdbc.query(sql, (rs, rowNum) -> {
            Availability avail = new Availability();
            avail.setAvailabilityId(rs.getInt("availability_id"));
            avail.setProviderId(rs.getInt("provider_id"));
            avail.setAvailableDate(rs.getObject("available_date", java.time.LocalDate.class));
            avail.setStartTime(rs.getObject("start_time", java.time.LocalTime.class));
            avail.setEndTime(rs.getObject("end_time", java.time.LocalTime.class));
            avail.setIsBooked(rs.getBoolean("is_booked"));
            avail.setVersion(rs.getInt("version"));
            return avail;
        }, availabilityId);
        return availabilities.isEmpty() ? null : availabilities.get(0);
    }

    public int secureSlot(Integer availabilityId, Integer expectedVersion) {
        String sql = "UPDATE Availability SET is_booked = true, version = version + 1 WHERE availability_id = ? AND version = ? AND is_booked = false";
        return jdbc.update(sql, availabilityId, expectedVersion);
    }
}
