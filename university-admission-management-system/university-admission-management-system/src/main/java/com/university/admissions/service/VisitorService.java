package com.university.admissions.service;

import com.university.admissions.db.DB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

public class VisitorService {
    private static final String CREATE_TABLE =
            "CREATE TABLE IF NOT EXISTS visitors (" +
            " id INT AUTO_INCREMENT PRIMARY KEY," +
            " name VARCHAR(100) NOT NULL," +
            " email VARCHAR(100)," +
            " phone VARCHAR(30)," +
            " requested_info TEXT," +
            " created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";

    public boolean createVisitor(String name, String email, String phone, String requestedInfo) {
        if (name == null || name.isBlank()) return false;
        try (Connection conn = DB.getConnection()) {
            ensureTable(conn);
            try (PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO visitors (name, email, phone, requested_info) VALUES (?,?,?,?)")) {
                ps.setString(1, name.trim());
                ps.setString(2, email);
                ps.setString(3, phone);
                ps.setString(4, requestedInfo);
                return ps.executeUpdate() == 1;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Map<String, Object>> listVisitors() {
        List<Map<String, Object>> out = new ArrayList<>();
        try (Connection conn = DB.getConnection()) {
            ensureTable(conn);
            try (PreparedStatement ps = conn.prepareStatement(
                    "SELECT id, name, email, phone, requested_info FROM visitors ORDER BY id DESC")) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        Map<String, Object> row = new LinkedHashMap<>();
                        row.put("id", rs.getInt("id"));
                        row.put("name", rs.getString("name"));
                        row.put("email", rs.getString("email"));
                        row.put("phone", rs.getString("phone"));
                        row.put("requested_info", rs.getString("requested_info"));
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
