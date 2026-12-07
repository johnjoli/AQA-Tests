package pages;

import com.codeborne.selenide.Selectors;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.partialText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class InventoryPage {

    // Локаторы элементов
    private final SelenideElement sortDropdown = $(".product_sort_container");
    private final SelenideElement cartBadge = $(".shopping_cart_badge");

    @Step("Сортировка товаров по значению: {sortType}")
    public InventoryPage sortProductsBy(String sortType) {
        sortDropdown.selectOptionByValue(sortType);
        return this;
    }

    @Step("Добавление товара '{itemName}' в корзину")
    public InventoryPage addItemToCart(String itemName) {
        $$(".inventory_item")
                .findBy(partialText(itemName))
                .find(".btn_inventory")
                .click();
        return this;
    }

    @Step("Получение количества товаров в корзине")
    public String getCartBadgeText() {
        return cartBadge.getText();
    }
}
