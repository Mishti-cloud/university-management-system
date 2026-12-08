package com.university.admissions.service;

import com.university.admissions.db.DB;

import java.sql.*;
import java.util.*;

public class CommitteeService {
    private static final String CREATE_COMMITTEES =
            "CREATE TABLE IF NOT EXISTS committees (" +
            " id INT AUTO_INCREMENT PRIMARY KEY," +
            " name VARCHAR(100) NOT NULL)";

    private static final String CREATE_INTERVIEWS =
            "CREATE TABLE IF NOT EXISTS interviews (" +
            " id INT AUTO_INCREMENT PRIMARY KEY," +
            " applicant_id INT NOT NULL," +
            " committee_id INT NOT NULL," +
            " scheduled_at DATETIME NOT NULL," +
            " result VARCHAR(32))";

    public boolean scheduleInterview(int applicantId, String committeeName, Timestamp when) {
        if (committeeName == null || committeeName.isBlank()) committeeName = "Default Committee";
        try (Connection conn = DB.getConnection()) {
            ensureTables(conn);
            int committeeId = ensureCommittee(conn, committeeName.trim());
            try (PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO interviews (applicant_id, committee_id, scheduled_at) VALUES (?,?,?)")) {
                ps.setInt(1, applicantId);
                ps.setInt(2, committeeId);
                ps.setTimestamp(3, when);
                return ps.executeUpdate() == 1;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Map<String, Object>> listInterviews() {
        List<Map<String, Object>> out = new ArrayList<>();
        try (Connection conn = DB.getConnection()) {
            ensureTables(conn);
            try (PreparedStatement ps = conn.prepareStatement(
                    "SELECT i.id, i.applicant_id, c.name as committee, i.scheduled_at, i.result FROM interviews i JOIN committees c ON i.committee_id=c.id ORDER BY i.id DESC")) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        Map<String, Object> row = new LinkedHashMap<>();
                        row.put("id", rs.getInt("id"));
                        row.put("applicant_id", rs.getInt("applicant_id"));
                        row.put("committee", rs.getString("committee"));
                        row.put("scheduled_at", rs.getTimestamp("scheduled_at"));
                        row.put("result", rs.getString("result"));
                        out.add(row);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return out;
    }

    private int ensureCommittee(Connection conn, String name) throws SQLException {
        try (PreparedStatement sel = conn.prepareStatement("SELECT id FROM committees WHERE name=?")) {
            sel.setString(1, name);
            try (ResultSet rs = sel.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        try (PreparedStatement ins = conn.prepareStatement(
                "INSERT INTO committees (name) VALUES (?)", Statement.RETURN_GENERATED_KEYS)) {
            ins.setString(1, name);
            ins.executeUpdate();
            try (ResultSet keys = ins.getGeneratedKeys()) { keys.next(); return keys.getInt(1);}        
        }
    }

    private void ensureTables(Connection conn) throws SQLException {
        try (Statement st = conn.createStatement()) {
            st.execute(CREATE_COMMITTEES);
            st.execute(CREATE_INTERVIEWS);
        }
    }
}
