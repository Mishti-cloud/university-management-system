package com.university.admissions.service;

import com.university.admissions.db.DB;

import java.sql.*;
import java.util.*;

public class StudentService {
    private static final String CREATE_STUDENTS =
            "CREATE TABLE IF NOT EXISTS students (" +
            " id INT AUTO_INCREMENT PRIMARY KEY," +
            " name VARCHAR(100) NOT NULL," +
            " email VARCHAR(100) UNIQUE," +
            " student_no VARCHAR(50) UNIQUE," +
            " registered_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";

    private static final String CREATE_CLASSES =
            "CREATE TABLE IF NOT EXISTS classes (" +
            " id INT AUTO_INCREMENT PRIMARY KEY," +
            " code VARCHAR(20) NOT NULL UNIQUE," +
            " title VARCHAR(200) NOT NULL," +
            " credits INT DEFAULT 3)";

    private static final String CREATE_REGISTRATIONS =
            "CREATE TABLE IF NOT EXISTS registrations (" +
            " id INT AUTO_INCREMENT PRIMARY KEY," +
            " student_id INT NOT NULL," +
            " class_id INT NOT NULL," +
            " registered_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";

    public List<Map<String, Object>> listClasses() {
        List<Map<String, Object>> out = new ArrayList<>();
        try (Connection conn = DB.getConnection()) {
            ensureTables(conn);
            seedClassesIfEmpty(conn);
            try (PreparedStatement ps = conn.prepareStatement(
                    "SELECT code, title, credits FROM classes ORDER BY code")) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        Map<String, Object> row = new LinkedHashMap<>();
                        row.put("code", rs.getString("code"));
                        row.put("title", rs.getString("title"));
                        row.put("credits", rs.getInt("credits"));
                        out.add(row);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return out;
    }

    public boolean registerForClass(String studentNo, String classCode) {
        if (studentNo == null || studentNo.isBlank() || classCode == null || classCode.isBlank()) return false;
        try (Connection conn = DB.getConnection()) {
            ensureTables(conn);
            int studentId = ensureStudent(conn, studentNo);
            Integer classId = findClassId(conn, classCode);
            if (classId == null) return false;
            try (PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO registrations (student_id, class_id) VALUES (?, ?)")) {
                ps.setInt(1, studentId);
                ps.setInt(2, classId);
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

    private Integer findClassId(Connection conn, String code) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("SELECT id FROM classes WHERE code=?")) {
            ps.setString(1, code);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return null;
    }

    private void ensureTables(Connection conn) throws SQLException {
        try (Statement st = conn.createStatement()) {
            st.execute(CREATE_STUDENTS);
            st.execute(CREATE_CLASSES);
            st.execute(CREATE_REGISTRATIONS);
        }
    }

    private void seedClassesIfEmpty(Connection conn) throws SQLException {
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM classes")) {
            rs.next();
            if (rs.getInt(1) == 0) {
                try (PreparedStatement ps = conn.prepareStatement("INSERT INTO classes (code, title, credits) VALUES (?,?,?)")) {
                    String[][] data = {
                            {"CS101", "Intro to Computer Science", "3"},
                            {"MATH201", "Calculus I", "4"},
                            {"ENG110", "Academic Writing", "3"}
                    };
                    for (String[] row : data) {
                        ps.setString(1, row[0]);
                        ps.setString(2, row[1]);
                        ps.setInt(3, Integer.parseInt(row[2]));
                        ps.addBatch();
                    }
                    ps.executeBatch();
                }
            }
        }
    }
}
