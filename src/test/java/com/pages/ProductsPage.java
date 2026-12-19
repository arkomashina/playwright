package com.pages;

import com.components.Header;
import com.components.SideNavMenu;
import com.microsoft.playwright.Locator;
import com.utils.BasePageFactory;
import io.qameta.allure.Step;

public class ProductsPage extends BasePage {

    private Header header;
    private SideNavMenu sideNavMenu;

    @Override
    public void initComponents() {
        header = new Header(page);
        sideNavMenu = new SideNavMenu(page);
    }

    @Step("Получить название заголовка страницы 'Products'")
    public Locator getTitle() {
        return page.locator(".title");
    }

    @Step("Поулучить название всех продуктов")
    public Locator getProductNames() {
        return page.locator("//div[@data-test='inventory-item-name']");
    }

    @Step("Поставить фильтр <sortName>")
    public ProductsPage setSortFilter(String sortName){
        page.locator("//select[@data-test='product-sort-container']").selectOption(sortName);
        return this;
    }

    @Step("Добавить товар в корзину с именем <itemName>")
    public ProductsPage addItemToCart(String itemName){
        page.locator(String.format("//div[text()='%s']//following::button[1]", itemName)).click();
        return this;
    }

    @Step("Нажать на кнопку корзины")
    public CartPage clickOnCart() {
        header.clickOnCart();
        return BasePageFactory.createInstance(page, CartPage.class);
    }

    @Step("Нажать на кнопку выйти в меню навигации")
    public LoginPage clickOnLogout() {
        header.clickOnHamburgerIcon();
        sideNavMenu.clickOnLogout();

        return BasePageFactory.createInstance(page, LoginPage.class);
    }


}
