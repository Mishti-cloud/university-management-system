package com.university.admissions.db;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class DB {
    private static final String PROPS_FILE = "config.properties";
    private static String url;
    private static String user;
    private static String password;

    static {
        try (InputStream in = DB.class.getClassLoader().getResourceAsStream(PROPS_FILE)) {
            if (in == null) {
                throw new IllegalStateException("Missing " + PROPS_FILE + " on classpath");
            }
            Properties props = new Properties();
            props.load(in);
            url = props.getProperty("db.url");
            user = props.getProperty("db.user");
            password = props.getProperty("db.password");
        } catch (IOException e) {
            throw new RuntimeException("Failed to load DB config", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            // MySQL error code 1049: Unknown database
            if (e.getErrorCode() == 1049 || (e.getMessage() != null && e.getMessage().toLowerCase().contains("unknown database"))) {
                ensureDatabaseExists();
                return DriverManager.getConnection(url, user, password);
            }
            throw e;
        }
    }

    private static void ensureDatabaseExists() throws SQLException {
        // Extract DB name and base URL (without DB segment)
        int schemeIdx = url.indexOf("//");
        int slash = url.indexOf('/', schemeIdx >= 0 ? schemeIdx + 2 : 0);
        if (slash < 0) return; // unexpected; give up
        int q = url.indexOf('?', slash);
        String dbName = (q > slash) ? url.substring(slash + 1, q) : url.substring(slash + 1);
        String baseUrl = url.substring(0, slash + 1) + (q != -1 ? url.substring(q) : "");

        try (Connection serverConn = DriverManager.getConnection(baseUrl, user, password);
             Statement st = serverConn.createStatement()) {
            if (dbName != null && !dbName.isBlank()) {
                st.execute("CREATE DATABASE IF NOT EXISTS `" + dbName + "`");
            }
        }
    }

    // Quick connectivity check
    public static boolean testConnection() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}
