package com.example.backend.repositories;

import com.example.backend.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class UserRepository {

    @Autowired
    private JdbcTemplate jdbc;

    public Integer createUser(User user) {
        String sql = """
            INSERT INTO User (first_name, last_name, email, password, phone_number)
            VALUES (?, ?, ?, ?, ?)
        """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbc.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, user.getFirstName());
            ps.setString(2, user.getLastName());
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getPassword());
            ps.setString(5, user.getPhoneNumber());
            return ps;
        }, keyHolder);

        if (keyHolder.getKey() != null) {
            return keyHolder.getKey().intValue();
        }

        throw new RuntimeException("Failed to insert user, could not get ID.");
    }

    public User findByEmail(String email) {
        String sql = """
            SELECT user_id, first_name, last_name, email, password, phone_number 
            FROM User 
            WHERE email = ?
        """;

        List<User> users = jdbc.query(sql, (rs, rowNum) -> {
            User user = new User();
            user.setUserID(rs.getInt("user_id"));
            user.setFirstName(rs.getString("first_name"));
            user.setLastName(rs.getString("last_name"));
            user.setEmail(rs.getString("email"));
            user.setPassword(rs.getString("password"));
            user.setPhoneNumber(rs.getString("phone_number"));
            return user;
        }, email);

        return users.isEmpty() ? null : users.get(0);
    }

}

