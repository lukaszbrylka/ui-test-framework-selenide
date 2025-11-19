package com.lukasz.ui.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class LoginPage {

    private final SelenideElement emailInput = $x("//input[@type='email']");
    private final SelenideElement passwordInput = $x("//input[@type='password']");
    private final SelenideElement loginButton = $x("//button[@class='btn btn-lg btn-primary pull-xs-right']");
    private final SelenideElement loginHeadline = $x("//h1[@class='text-xs-center']");
    private final SelenideElement errorMessageContainer = $x("//ul[@class='error-messages']/li");

    public LoginPage enterEmail(String email) {
        emailInput.clear();
        emailInput.setValue(email);
        return this;
    }

    public LoginPage enterPassword(String password) {
        passwordInput.clear();
        passwordInput.setValue(password);
        return this;
    }

    public void clickLogin() {
        loginButton.click();
    }

    public boolean isLoginPageVisible() {
        loginHeadline.shouldBe(visible);
        return loginHeadline.isDisplayed();
    }

    public String getErrorMessageText() {
        errorMessageContainer.shouldBe(visible);
        return errorMessageContainer.getText();
    }
}