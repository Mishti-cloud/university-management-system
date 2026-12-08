package com.university.admissions.service;

import com.university.admissions.db.DB;

import java.sql.*;
import java.util.*;

public class ApplicantService {
    private static final String CREATE_APPLICANTS =
            "CREATE TABLE IF NOT EXISTS applicants (" +
            " id INT AUTO_INCREMENT PRIMARY KEY," +
            " name VARCHAR(100) NOT NULL," +
            " email VARCHAR(100) UNIQUE," +
            " phone VARCHAR(30)," +
            " application_status VARCHAR(32) DEFAULT 'NEW'," +
            " fee_paid TINYINT(1) DEFAULT 0," +
            " created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";

    private static final String CREATE_APPLICATIONS =
            "CREATE TABLE IF NOT EXISTS applications (" +
            " id INT AUTO_INCREMENT PRIMARY KEY," +
            " applicant_id INT NOT NULL," +
            " program VARCHAR(100) NOT NULL," +
            " status VARCHAR(32) DEFAULT 'SUBMITTED'," +
            " submitted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";

    public boolean submitApplicant(String name, String email, String phone, String program, boolean feePaid) {
        if (name == null || name.isBlank() || program == null || program.isBlank()) return false;
        try (Connection conn = DB.getConnection()) {
            ensureTables(conn);
            conn.setAutoCommit(false);
            try {
                int applicantId;
                try (PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO applicants (name, email, phone, application_status, fee_paid) VALUES (?,?,?,?,?)",
                        Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, name.trim());
                    ps.setString(2, email);
                    ps.setString(3, phone);
                    ps.setString(4, "NEW");
                    ps.setBoolean(5, feePaid);
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        keys.next();
                        applicantId = keys.getInt(1);
                    }
                }
                try (PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO applications (applicant_id, program, status) VALUES (?,?,?)")) {
                    ps.setInt(1, applicantId);
                    ps.setString(2, program);
                    ps.setString(3, "SUBMITTED");
                    ps.executeUpdate();
                }
                conn.commit();
                return true;
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Map<String, Object>> listApplicants() {
        List<Map<String, Object>> out = new ArrayList<>();
        try (Connection conn = DB.getConnection()) {
            ensureTables(conn);
            try (PreparedStatement ps = conn.prepareStatement(
                    "SELECT id, name, email, phone, application_status, fee_paid FROM applicants ORDER BY id DESC")) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        Map<String, Object> row = new LinkedHashMap<>();
                        row.put("id", rs.getInt("id"));
                        row.put("name", rs.getString("name"));
                        row.put("email", rs.getString("email"));
                        row.put("phone", rs.getString("phone"));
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

    private void ensureTables(Connection conn) throws SQLException {
        try (Statement st = conn.createStatement()) {
            st.execute(CREATE_APPLICANTS);
            st.execute(CREATE_APPLICATIONS);
        }
    }
}
