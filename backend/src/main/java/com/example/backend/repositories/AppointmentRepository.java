package com.example.backend.repositories;

import com.example.backend.models.Appointment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class AppointmentRepository {

    @Autowired
    private JdbcTemplate jdbc;

    public Integer createAppointment(Appointment appointment) {
        String sql = """
            INSERT INTO Appointment (user_id, provider_id, service_id, availability_id, status)
            VALUES (?, ?, ?, ?, ?)
        """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbc.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, appointment.getUserId());
            ps.setInt(2, appointment.getProviderId());
            ps.setInt(3, appointment.getServiceId());
            ps.setInt(4, appointment.getAvailabilityId());
            ps.setString(5, appointment.getStatus());
            return ps;
        }, keyHolder);

        if (keyHolder.getKey() != null) {
            return keyHolder.getKey().intValue();
        }

        throw new RuntimeException("Failed to insert appointment.");
    }

    public List<Appointment> findByUserId(Integer userId) {
        String sql = """
            SELECT appointment_id, user_id, provider_id, service_id, availability_id, status 
            FROM Appointment 
            WHERE user_id = ?
        """;

        return jdbc.query(sql, (rs, rowNum) -> {
            Appointment appt = new Appointment();
            appt.setAppointmentId(rs.getInt("appointment_id"));
            appt.setUserId(rs.getInt("user_id"));
            appt.setProviderId(rs.getInt("provider_id"));
            appt.setServiceId(rs.getInt("service_id"));
            appt.setAvailabilityId(rs.getInt("availability_id"));
            appt.setStatus(rs.getString("status"));
            return appt;
        }, userId);
    }

    public List<Appointment> findByProviderId(Integer providerId) {
        String sql = """
            SELECT appointment_id, user_id, provider_id, service_id, availability_id, status 
            FROM Appointment 
            WHERE provider_id = ?
        """;

        return jdbc.query(sql, (rs, rowNum) -> {
            Appointment appt = new Appointment();
            appt.setAppointmentId(rs.getInt("appointment_id"));
            appt.setUserId(rs.getInt("user_id"));
            appt.setProviderId(rs.getInt("provider_id"));
            appt.setServiceId(rs.getInt("service_id"));
            appt.setAvailabilityId(rs.getInt("availability_id"));
            appt.setStatus(rs.getString("status"));
            return appt;
        }, providerId);
    }

    public void updateStatus(Integer appointmentId, String status) {
        String sql = "UPDATE Appointment SET status = ? WHERE appointment_id = ?";
        jdbc.update(sql, status, appointmentId);
    }
}
