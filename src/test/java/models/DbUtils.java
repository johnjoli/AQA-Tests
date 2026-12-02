package models;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Настройка подключения к БД PostgreSQL
public class DbUtils {

    private static final String URL = "jdbc:postgresql://localhost:5432/test_db";
    private static final String USER = "test_user";
    private static final String PASSWORD = "password";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
