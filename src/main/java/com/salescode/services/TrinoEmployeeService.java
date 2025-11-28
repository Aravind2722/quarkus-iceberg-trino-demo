package com.salescode.services;

import com.salescode.models.Employee;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class TrinoEmployeeService {

    @ConfigProperty(name = "trino.jdbc.url")
    String jdbcUrl;

    @ConfigProperty(name = "trino.jdbc.user")
    String jdbcUser;

    public List<Employee> listEmployees() {
        List<Employee> employees = new ArrayList<>();

        try {
            // Ensure Trino driver is registered
            Class.forName("io.trino.jdbc.TrinoDriver");

            try (Connection conn = DriverManager.getConnection(jdbcUrl, jdbcUser, null);
                 PreparedStatement stmt = conn.prepareStatement(
                         "SELECT id, name, department, op " +
                                 "FROM employee " +
                                 "ORDER BY id"
                 );
                 ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    String department = rs.getString("department");
                    String op = rs.getString("op");

                    employees.add(new Employee(id, name, department, op));
                }
            }

        } catch (Exception e) {
            // For now, fail fast – you'll see stacktrace in logs
            throw new RuntimeException("Failed to query Trino / Iceberg.employee", e);
        }

        return employees;
    }
}
