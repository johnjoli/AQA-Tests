package tests;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class WireMockTest {

    private WireMockServer wireMockServer;

    @BeforeEach
    public void setup() {
        // запускаем сервер на случайном порту
        wireMockServer = new WireMockServer();
        wireMockServer.start();

        System.out.println("WireMock запущен на порту: " + wireMockServer.port());

        // настройка заглушки
        wireMockServer.stubFor(get(urlEqualTo("/api/users"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"id\": 1, \"name\": \"Alex\"}")
                        .withStatus(200)));
    }

    @AfterEach
    public void tearDown() {
        // останавливаем сервер полсе каждого теста
        wireMockServer.stop();
    }

    // Проверка успешного запроса на API
    @Test
    public void testMockedUserApi() {
        // отправляем запрос на фейковый сервер и проверяем
        given()
                .baseUri("http://localhost:" + wireMockServer.port())
                .when()
                .get("/api/users")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("name", org.hamcrest.Matchers.equalTo("Alex"));
    }

    @Test
    public void testMockedError500() {
        // настраиваем заглушку на ошибку 500
        wireMockServer.stubFor(get(urlPathEqualTo("/api/users"))
                .withQueryParam("user", WireMock.equalTo("blocked"))
                .willReturn(aResponse()
                        .withStatus(500)));

        given()
                .baseUri("http://localhost:" + wireMockServer.port())
                .queryParam("user", "blocked")
                .when()
                .get("/api/users")
                .then()
                .statusCode(500);
    }
}
