package com.university.admissions.service;

import com.university.admissions.db.DB;

import java.sql.*;
import java.util.*;

public class StaffService {
    private static final String CREATE_TABLE =
            "CREATE TABLE IF NOT EXISTS staff (" +
            " id INT AUTO_INCREMENT PRIMARY KEY," +
            " name VARCHAR(100) NOT NULL," +
            " email VARCHAR(100))";

    public boolean addStaff(String name, String email) {
        if (name == null || name.isBlank()) return false;
        try (Connection conn = DB.getConnection()) {
            ensureTable(conn);
            try (PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO staff (name, email) VALUES (?,?)")) {
                ps.setString(1, name.trim());
                ps.setString(2, email);
                return ps.executeUpdate() == 1;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Map<String, Object>> listStaff() {
        List<Map<String, Object>> out = new ArrayList<>();
        try (Connection conn = DB.getConnection()) {
            ensureTable(conn);
            try (PreparedStatement ps = conn.prepareStatement(
                    "SELECT id, name, email FROM staff ORDER BY id DESC")) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        Map<String, Object> row = new LinkedHashMap<>();
                        row.put("id", rs.getInt("id"));
                        row.put("name", rs.getString("name"));
                        row.put("email", rs.getString("email"));
                        out.add(row);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return out;
    }

    public List<Map<String, Object>> listVisitors() {
        List<Map<String, Object>> out = new ArrayList<>();
        try (Connection conn = DB.getConnection(); Statement st = conn.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS visitors (id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(100) NOT NULL, email VARCHAR(100), phone VARCHAR(30), requested_info TEXT, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            try (PreparedStatement ps = conn.prepareStatement("SELECT id, name, email, phone FROM visitors ORDER BY id DESC")) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        Map<String, Object> row = new LinkedHashMap<>();
                        row.put("id", rs.getInt("id"));
                        row.put("name", rs.getString("name"));
                        row.put("email", rs.getString("email"));
                        row.put("phone", rs.getString("phone"));
                        out.add(row);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return out;
    }

    public List<Map<String, Object>> listApplicants() {
        List<Map<String, Object>> out = new ArrayList<>();
        try (Connection conn = DB.getConnection(); Statement st = conn.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS applicants (id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(100) NOT NULL, email VARCHAR(100) UNIQUE, phone VARCHAR(30), application_status VARCHAR(32) DEFAULT 'NEW', fee_paid TINYINT(1) DEFAULT 0, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            try (PreparedStatement ps = conn.prepareStatement("SELECT id, name, email, application_status, fee_paid FROM applicants ORDER BY id DESC")) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        Map<String, Object> row = new LinkedHashMap<>();
                        row.put("id", rs.getInt("id"));
                        row.put("name", rs.getString("name"));
                        row.put("email", rs.getString("email"));
                        row.put("application_status", rs.getString("application_status"));
                        row.put("fee_paid", rs.getBoolean("fee_paid"));
                        out.add(row);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return out;
    }

    private void ensureTable(Connection conn) throws SQLException {
        try (Statement st = conn.createStatement()) {
            st.execute(CREATE_TABLE);
        }
    }
}
