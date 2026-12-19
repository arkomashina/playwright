package com.pages;

import com.microsoft.playwright.Locator;
import com.utils.BasePageFactory;
import io.qameta.allure.Step;

import static com.config.ConfigurationManager.config;

public final class LoginPage extends BasePage {

    @Step("Перейти на страницу логина")
    public LoginPage open() {
        page.navigate(config().baseUrl());
        return this;
    }
    @Step("Ввести <username> в поле 'Username'")
    public LoginPage typeUsername(final String username) {
        page.fill("id=user-name", username);
        return this;
    }
    @Step("Ввести <password> в поле 'Password'")
    public LoginPage typePassword(final String password) {
        page.fill("id=password", password);
        return this;
    }

    @Step("Получить сообщение ошибке")
    public Locator getErrorMessage() {
        return page.locator(".error-message-container h3");
    }

    @Step("Нажать на кнопку 'Login'")
    public ProductsPage submitLogin() {
        page.click("id=login-button");
        return BasePageFactory.createInstance(page, ProductsPage.class);
    }

    @Step("Попытаться авторизироваться по логину и паролю")
    public ProductsPage loginAs(final String username, final String password) {
        open();
        typeUsername(username);
        typePassword(password);
        return submitLogin();
    }
}
