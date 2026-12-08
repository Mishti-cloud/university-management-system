package com.university.admissions.service;

import com.university.admissions.db.DB;

import java.sql.*;

public class AdvisorService {
    private static final String CREATE_TABLE =
            "CREATE TABLE IF NOT EXISTS advisories (" +
            " id INT AUTO_INCREMENT PRIMARY KEY," +
            " student_id INT NOT NULL," +
            " note TEXT NOT NULL," +
            " created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";

    public boolean saveAdvice(String studentNo, String note) {
        if (studentNo == null || studentNo.isBlank() || note == null || note.isBlank()) return false;
        try (Connection conn = DB.getConnection()) {
            ensureTable(conn);
            int studentId = ensureStudent(conn, studentNo.trim());
            try (PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO advisories (student_id, note) VALUES (?,?)")) {
                ps.setInt(1, studentId);
                ps.setString(2, note);
                return ps.executeUpdate() == 1;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private int ensureStudent(Connection conn, String studentNo) throws SQLException {
        try (PreparedStatement sel = conn.prepareStatement("SELECT id FROM students WHERE student_no=?")) {
            sel.setString(1, studentNo);
            try (ResultSet rs = sel.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        try (PreparedStatement ins = conn.prepareStatement(
                "INSERT INTO students (name, email, student_no) VALUES (?,?,?)",
                Statement.RETURN_GENERATED_KEYS)) {
            ins.setString(1, "Student " + studentNo);
            ins.setString(2, null);
            ins.setString(3, studentNo);
            ins.executeUpdate();
            try (ResultSet keys = ins.getGeneratedKeys()) { keys.next(); return keys.getInt(1);}        
        }
    }

    private void ensureTable(Connection conn) throws SQLException {
        try (Statement st = conn.createStatement()) {
            st.execute(CREATE_TABLE);
        }
    }
}
