package tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pages.LoginPage;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;


@Epic("UI Тестирование")
@Feature("Авторизация пользователей")
public class LoginTest extends BaseTest {


    @Test
    @Story("Успешный вход в систему")
    public void successfulLoginTest() {
        open("/");
        new LoginPage()
                .login("standard_user", "secret_sauce");

        $(".title").shouldHave(text("Products")).shouldBe(visible);
    }

    @Test
    @Story("Вход через заблокированного пользователя")
    public void blockedUserLoginTest() {
        open("/");
        new LoginPage().login("locked_out_user", "secret_sauce");

        $("[data-test='error']").shouldHave(text("locked out"));
    }

    @ParameterizedTest(name = "Проверка логина:  {0}")
    @CsvSource({
            "standard_user, secret_sauce, Products",
            "problem_user, secret_sauce, Products",
    })
    public void testMultipleUsers(String username, String password, String expectedText) {
        open("/");
        new LoginPage().login(username, password);

        $(".title").shouldHave(text(expectedText));
    }

    @ParameterizedTest(name = "Ошибка авторизации для: {0}")
    @CsvSource({
            "locked_out_user, secret_sauce, locked out",
            "standard_user, wrong_password, Username and password do not match"
    })
    public void testFailedLoginUsers(String username, String password, String expectedText) {
        open("/");
        new LoginPage().login(username, password);

        $("[data-test='error']").shouldHave(partialText(expectedText));
    }


}
