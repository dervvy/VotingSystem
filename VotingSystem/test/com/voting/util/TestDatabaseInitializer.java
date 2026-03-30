package com.voting.util;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class TestDatabaseInitializer {

    public static void init() {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            // Таблица голосований
            stmt.execute("CREATE TABLE IF NOT EXISTS vote (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "title VARCHAR(255) NOT NULL, " +
                    "date_start DATE NOT NULL, " +
                    "date_finish DATE NOT NULL, " +
                    "status VARCHAR(50) NOT NULL)");

            // Таблица вопросов
            stmt.execute("CREATE TABLE IF NOT EXISTS question (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "vote_id INT NOT NULL, " +
                    "content TEXT NOT NULL, " +
                    "date_vote DATE NOT NULL)");

            // Таблица голосующих пользователей
            stmt.execute("CREATE TABLE IF NOT EXISTS voting_user (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "last_name VARCHAR(100) NOT NULL, " +
                    "first_name VARCHAR(100) NOT NULL, " +
                    "email VARCHAR(255) UNIQUE NOT NULL, " +
                    "phone VARCHAR(20), " +
                    "status VARCHAR(50) NOT NULL)");

            // Таблица результатов голосования
            stmt.execute("CREATE TABLE IF NOT EXISTS choice (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "question_id INT NOT NULL, " +
                    "user_id INT NOT NULL, " +
                    "choice_user TEXT NOT NULL, " +
                    "UNIQUE(question_id, user_id))");

            // Таблица системных пользователей
            stmt.execute("CREATE TABLE IF NOT EXISTS app_user (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "username VARCHAR(50) UNIQUE NOT NULL, " +
                    "password VARCHAR(255) NOT NULL, " +
                    "role VARCHAR(50) NOT NULL)");

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to initialize test database", e);
        }
    }
}