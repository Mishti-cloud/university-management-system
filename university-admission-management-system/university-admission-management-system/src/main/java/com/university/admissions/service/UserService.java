package com.university.admissions.service;

import com.university.admissions.db.DB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class UserService {
    private static final String INSERT_SQL =
            "INSERT INTO users (username, password, role) VALUES (?, ?, ?)";

    public boolean createUser(String username, String password, String role) {
        if (username == null || username.isBlank() || password == null || password.isBlank() || role == null || role.isBlank()) {
            return false;
        }
        try (Connection conn = DB.getConnection()) {
            ensureUsersTable(conn);
            try (PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {
                ps.setString(1, username.trim());
                ps.setString(2, password); // NOTE: plain-text per current AuthService; consider hashing in future
                ps.setString(3, role);
                int rows = ps.executeUpdate();
                return rows == 1;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private void ensureUsersTable(Connection conn) throws SQLException {
        try (Statement st = conn.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS users (\n" +
                    "  id INT AUTO_INCREMENT PRIMARY KEY,\n" +
                    "  username VARCHAR(64) NOT NULL UNIQUE,\n" +
                    "  password VARCHAR(255) NOT NULL,\n" +
                    "  role VARCHAR(32) NOT NULL,\n" +
                    "  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP\n" +
                    ")");
        }
    }
}
