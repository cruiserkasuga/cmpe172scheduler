package com.example.backend.repositories;

import com.example.backend.models.Provider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class ProviderRepository {

    @Autowired
    private JdbcTemplate jdbc;

    public Integer createProvider(Provider provider) {
        String sql = """
                    INSERT INTO Provider (first_name, last_name, email, password, role)
                    VALUES (?, ?, ?, ?, ?)
                """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbc.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, provider.getFirstName());
            ps.setString(2, provider.getLastName());
            ps.setString(3, provider.getEmail());
            ps.setString(4, provider.getPassword());
            ps.setString(5, provider.getRole());
            return ps;
        }, keyHolder);

        if (keyHolder.getKey() != null) {
            return keyHolder.getKey().intValue();
        }

        throw new RuntimeException("Failed.");
    }

    public List<Provider> findAll() {
        String sql = """
                    SELECT provider_id, first_name, last_name, email, password, role 
                    FROM Provider
                """;

        return jdbc.query(sql, (rs, rowNum) -> {
            Provider provider = new Provider();
            provider.setProviderId(rs.getInt("provider_id"));
            provider.setFirstName(rs.getString("first_name"));
            provider.setLastName(rs.getString("last_name"));
            provider.setEmail(rs.getString("email"));
            provider.setPassword(rs.getString("password"));
            provider.setRole(rs.getString("role"));
            return provider;
        });
    }

    public Provider findById(Integer providerId) {
        String sql = """
            SELECT provider_id, first_name, last_name, email, password, role 
            FROM Provider 
            WHERE provider_id = ?
        """;

        List<Provider> providers = jdbc.query(sql, (rs, rowNum) -> {
            Provider provider = new Provider();
            provider.setProviderId(rs.getInt("provider_id"));
            provider.setFirstName(rs.getString("first_name"));
            provider.setLastName(rs.getString("last_name"));
            provider.setEmail(rs.getString("email"));
            provider.setPassword(rs.getString("password"));
            provider.setRole(rs.getString("role"));
            return provider;
        }, providerId);

        return providers.isEmpty() ? null : providers.get(0);
    }
}

