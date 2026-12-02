package tests;

import models.DbUtils;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import static org.junit.jupiter.api.Assertions.*;

public class DatabaseTest {

    // Проверка создания сущности в БД
    @Test
    public void testUserCreationDataBase() throws Exception {
        try (Connection connection = DbUtils.getConnection();
             Statement statement = connection.createStatement()) {
            // Создаем таблицу в БД, если ее нет
            statement.execute("CREATE TABLE IF NOT EXISTS users (id SERIAL PRIMARY KEY, name VARCHAR(50))");
            // Очищаем, чтобы данные не дублировались
            statement.execute("DELETE FROM users");
            // Добавляем сущность в users
            statement.execute("INSERT INTO users (name) VALUES ('Ivan')");
            // Делаем SELECT
            ResultSet resultSet = statement.executeQuery("SELECT name FROM users WHERE name = 'Ivan'");
            // Курсор на первую строку и получем значение
            resultSet.next();
            String actualName = resultSet.getString("name");
            // проверка данных
            assertEquals("Ivan", actualName, "Имя пользователя в БД не совпадает");
        }
    }

    // Проверка изменения поля сущности в БД(меняем имя)
    @Test
    public void testUpdateUserInDatabase() throws Exception {
        try (Connection connection = DbUtils.getConnection();
        Statement statement = connection.createStatement()) {
            // Очищаем БД перед работой
            statement.execute("DELETE FROM users");
            // Добавляем сущность в users
            statement.executeUpdate("INSERT INTO users (name) VALUES ('Ivan')");
            // Обновляем имя в БД
            statement.executeUpdate("UPDATE users SET name = 'Petr' WHERE name = 'Ivan'");
            // Достаем обновленного user
            ResultSet resultSet = statement.executeQuery("SELECT name FROM users WHERE name = 'Petr'");
            // Курсор на первую строку и получем значение
            resultSet.next();
            String actualName = resultSet.getString("name");
            // проверка
            assertEquals("Petr", actualName, "Имя пользователя в БД не совпадает с ожидаемым");
        }
    }

    // Проверка удаления данных из Бд
    @Test
    public void testDeleteUserFromDatabase() throws Exception {
        try (Connection connection = DbUtils.getConnection();
             Statement statement = connection.createStatement()) {
            // Очищаем БД перед работой
            statement.execute("DELETE FROM users");
            // Добавляем сущность в users
            statement.executeUpdate("INSERT INTO users (name) VALUES ('Ivan')");
            // Удаляем сущность из базы
            statement.execute("DELETE from users WHERE name = 'Ivan'");
            // Пробуем достать данные из БД
            ResultSet resultSet = statement.executeQuery("SELECT name FROM users WHERE name = 'Ivan'");
            // проверка
            assertFalse(resultSet.next(), "Пользователь Ivan не был удален из БД!");
        }
    }

    // Проверка ограничений на добавление дубликатов PRIMARY KEY
    @Test
    public void testInsertDuplicatesPrimaryKey() throws Exception {
        try (Connection connection = DbUtils.getConnection();
             Statement statement = connection.createStatement()) {
            // Очищаем БД перед работой
            statement.execute("DELETE FROM users");
            // Добавляем сущность с id = 1
            statement.execute("INSERT INTO users (id, name) VALUES (1, 'Ivan')");
            // Пробуем добавить сущность с таким же id и проверяем на выброст исключения
            assertThrows(SQLException.class,
                    () -> statement.execute("INSERT INTO users (id, name) VALUES (1, 'Anna')"));
        }
    }

}
