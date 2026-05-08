package com.example.backend.repositories;

import com.example.backend.models.MedicalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ServiceRepository {
    @Autowired
    private JdbcTemplate jdbc;

    public List<MedicalService> findAll() {
        String sql = """
                    SELECT service_id, service_type, description, duration, price 
                    FROM Service
                """;

        return jdbc.query(sql, (rs, rowNum) -> {
            MedicalService service = new MedicalService();
            service.setServiceId(rs.getInt("service_id"));
            service.setServiceType(rs.getString("service_type"));
            service.setDescription(rs.getString("description"));
            service.setDuration(rs.getInt("duration"));
            service.setPrice(rs.getBigDecimal("price"));
            return service;
        });
    }

    public MedicalService findById(Integer serviceId) {
        String sql = """
            SELECT service_id, service_type, description, duration, price 
            FROM Service 
            WHERE service_id = ?
        """;

        List<MedicalService> services = jdbc.query(sql, (rs, rowNum) -> {
            MedicalService service = new MedicalService();
            service.setServiceId(rs.getInt("service_id"));
            service.setServiceType(rs.getString("service_type"));
            service.setDescription(rs.getString("description"));
            service.setDuration(rs.getInt("duration"));
            service.setPrice(rs.getBigDecimal("price"));
            return service;
        }, serviceId);

        return services.isEmpty() ? null : services.get(0);
    }
}

