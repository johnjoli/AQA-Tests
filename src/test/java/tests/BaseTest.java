package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

public class BaseTest {

    // Базовые настройки браузера, выполняются перед каждым тестом в наследниках BaseTest
    @BeforeAll
    public static void setup() {
        Configuration.browser = "chrome";
        Configuration.baseUrl = "https://www.saucedemo.com";
        Configuration.pageLoadStrategy = "eager";
        Configuration.timeout = 15000;
        Configuration.headless = true;
    }

    @AfterEach
    public void tearDown() {
        Selenide.closeWebDriver(); // Закрываем браузер после каждого теста
    }
}
