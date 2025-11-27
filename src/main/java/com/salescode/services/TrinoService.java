package com.salescode.services;

import com.salescode.models.User;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class TrinoService {

    @ConfigProperty(name = "trino.jdbc.url")
    String jdbcUrl;

    @ConfigProperty(name = "trino.jdbc.user")
    String jdbcUser;

    public List<User> getUsers() {
        List<User> users = new ArrayList<>();

        try {
            // Load Trino JDBC driver (usually optional, but explicit is safe)
            Class.forName("io.trino.jdbc.TrinoDriver");

            try (Connection conn = DriverManager.getConnection(jdbcUrl, jdbcUser, null);
                 PreparedStatement stmt = conn.prepareStatement(
                         "SELECT id, name, created_at FROM users ORDER BY id"
                 );
                 ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    long id = rs.getLong("id");
                    String name = rs.getString("name");
                    Timestamp ts = rs.getTimestamp("created_at");
                    Instant createdAt = ts != null ? ts.toInstant() : null;

                    users.add(new User(id, name, createdAt));
                }
            }
        } catch (Exception e) {
            // For now, wrap in RuntimeException so Quarkus returns 500 on error
            throw new RuntimeException("Failed to query Trino", e);
        }

        return users;
    }
}
