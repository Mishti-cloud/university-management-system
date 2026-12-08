package com.university.admissions.service;

import com.university.admissions.db.DB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthService {
    private static final String AUTH_SQL = "SELECT id FROM users WHERE username=? AND password=? AND role=? LIMIT 1";

    public boolean authenticate(String username, String password, String role) {
        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(AUTH_SQL)) {
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, role);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
