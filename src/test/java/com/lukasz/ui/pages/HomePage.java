package com.lukasz.ui.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class HomePage {

    private final SelenideElement homeNavBarButton = $x("li/a[@href='#/']");
    private final SelenideElement signUpNavBarButton = $("//li/a[@href='#/register']");
    private final SelenideElement loginNavBarButton = $x("//li/a[@href='#/login']");
    private final SelenideElement homePageBanner = $x("//div[@class='home-page']/div[@class='banner']");
    private final SelenideElement userAvatar = $x("//li/div[./img[@class='user-pic']]");

    public HomePage clickHomeNavBar() {
        homeNavBarButton.click();
        return this;
    }

    public LoginPage goToLoginPage() {
        loginNavBarButton.click();
        return new LoginPage();
    }

    public boolean isUserLoggedIn() {
        userAvatar.shouldBe(visible);
        return userAvatar.isDisplayed();
    }

    public boolean isUserLoggedOut() {
        homePageBanner.shouldBe(visible);
        return homePageBanner.isDisplayed();
    }

    public String getUserNameFromNavBar() {
        return userAvatar.getText().trim();
    }
}