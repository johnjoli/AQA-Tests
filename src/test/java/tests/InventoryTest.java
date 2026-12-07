package tests;

import com.codeborne.selenide.ElementsCollection;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Cookie;
import pages.InventoryPage;
import pages.LoginPage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class InventoryTest extends BaseTest {

    @BeforeEach
    public void fastLogin() {
        // 1. Открываем сайт, чтобы установить домен для куки
        open("/");

        // 2. Устанавливаем куку
        getWebDriver().manage().addCookie(new Cookie("session-username", "standard_user"));

        // 3. Переходим сразу на страницу товаров
        open("/inventory.html");
    }

    // Проверка отсортированного порядка по убыванию
    @Test
    public void testSortByPriceHighToLow() {


        // 2. Сортируем по цене (hilo = high to low)
        new InventoryPage().sortProductsBy("hilo");

        // 3. Получаем все элементы с ценами
        ElementsCollection priceElements = $$(".inventory_item_price");

        // 4. Вытаскиваем текст, убираем знак '$', парсим в Double и собираем в список
        List<Double> actualPrices = priceElements.texts().stream()
                .map(prices -> prices.replace("$", ""))
                .map(Double::parseDouble)
                .toList();

        // 5. Создаем копию списка и сортируем её по убыванию
        List<Double> expectedSortedPrices = new ArrayList<>(actualPrices);
        expectedSortedPrices.sort(Collections.reverseOrder());

        // 6. Сравниваем фактический порядок с эталонным
        assertEquals(expectedSortedPrices, actualPrices, "Товары не отсортированы по убыванию цены!");
    }

    @Test
    public void testAddItemsToCart() {


        // 2. Добавляем 2 товара в корзину
        new InventoryPage()
                .addItemToCart("Sauce Labs Backpack")
                .addItemToCart("Sauce Labs Bolt T-Shirt");

        // 3. Проверяем, что rна иконке корзины цифра 2
        String cartCount = new InventoryPage().getCartBadgeText();
        assertEquals("2", cartCount, "Количество товаров в корзине не совпадает!");
    }
}
