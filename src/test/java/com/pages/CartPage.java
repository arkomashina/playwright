package com.pages;

import com.components.Header;
import com.microsoft.playwright.Locator;
import com.models.ShipInfo;
import io.qameta.allure.Step;

public class CartPage extends BasePage{

    private Header header;

    public void initComponents() {
        header = new Header(page);
    }

    @Step("Получить все товары")
    public Locator getItems() {
        return page.locator("//div[@class='cart_list']//div[@class='inventory_item_name']");
    }

    @Step("Нажать на кнопку 'Checkout'")
    public CartPage clickOnCheckout(){
        page.locator("//button[@data-test='checkout']").click();
        return this;
    }

    @Step("Заполнить форму заказа <shipInfo>")
    public CartPage fillInfo(ShipInfo shipInfo){
        page.fill("//input[@data-test='firstName']", shipInfo.getFirstName());
        page.fill("//input[@data-test='lastName']", shipInfo.getLastName());
        page.fill("//input[@data-test='postalCode']", shipInfo.getZip());
        return this;
    }

    @Step("Нажать на копку 'continue'")
    public CartPage clickOnContinue(){
        page.locator("//input[@data-test='continue']").click();
        return this;
    }

    @Step("Нажать на кнопку 'finish'")
    public CartPage clickOnFinish(){
        page.locator("//button[@data-test='finish']").click();
        return this;
    }

    @Step("Получить header")
    public Locator getCompleteHeader() {
        return page.locator("//h2[@data-test='complete-header']");
    }

}
