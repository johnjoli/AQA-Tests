package tests;

import models.DbUtils;
import models.User;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class E2ETests {

    @Test
    public void testUserCreationE2E() throws Exception {
        try (Connection connection = DbUtils.getConnection();
             Statement statement = connection.createStatement()) {

            statement.execute("CREATE TABLE IF NOT EXISTS users (id SERIAL PRIMARY KEY, name VARCHAR(50))");
            statement.execute("ALTER TABLE users ADD COLUMN IF NOT EXISTS job VARCHAR(50)");
            // Очистка таблицы
            statement.execute("DELETE FROM users");

            // Добавляем недостающую колонку в таблицу
            statement.execute("ALTER TABLE users ADD COLUMN IF NOT EXISTS job VARCHAR(50)");

            // Создаем пользователя через API
            User newUser = new User("Alex", "Developer");

            given()
                    .baseUri("https://reqres.in/api")
                    .contentType("application/json")
                    .body(newUser)
                    .when()
                    .post("/users")
                    .then()
                    .statusCode(201);

            // Имитируем сохранение в БД
            statement.execute("INSERT INTO users (name, job) VALUES ('" + newUser.getName() + "', '" + newUser.getJob() + "')");

            // Делаем запрос в БД и ставим resultSet на первую(и единственную) запись
            ResultSet resultSet = statement.executeQuery("SELECT name FROM users");
            resultSet.next();

            // Из записи вытаскиваем в строковом виде имя пользователя
            String actualName = resultSet.getString("name");

            // Проверка
            assertEquals("Alex", actualName);
        }
    }

}
