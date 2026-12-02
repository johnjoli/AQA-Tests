package tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import api.AuthApiClient;
import api.UserApiClient;
import org.junit.jupiter.api.Test;


import static org.hamcrest.Matchers.equalTo;


@Epic("API тестирование с токеном")
@Feature("Управление пользователями")
public class AuthApiTest {

    @Test
    public void testAuthWithToken() {
        String token = new AuthApiClient().loginAndGetToken("eve.holt@reqres.in", "cityslicka");
        System.out.println("МОЙ ТОКЕН: " + token);

        new UserApiClient()
                .getUser(2, token)
                .body("error", equalTo("missing_api_key")) // <- Проверяем текст ошибки
                .body("message", equalTo("The x-api-key header is required for this endpoint."));
    }
}
