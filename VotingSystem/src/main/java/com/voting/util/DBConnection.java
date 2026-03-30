package com.voting.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/voting";
    private static final String USER = "postgres";
    private static final String PASSWORD = "12345";
    
    private static boolean useTestDb = false;

    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("PostgreSQL Driver not found", e);
        }
    }

    public static void setUseTestDb(boolean useTest) {
        useTestDb = useTest;
    }

    public static Connection getConnection() throws SQLException {
        if (useTestDb) {
            // Подключаем H2 in-memory (не требует установки)
            return DriverManager.getConnection("jdbc:h2:mem:test;DB_CLOSE_DELAY=-1", "sa", "");
        } else {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        }
    }

    public static void close(Connection conn) {
        if (conn != null) {
            try { conn.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }
}