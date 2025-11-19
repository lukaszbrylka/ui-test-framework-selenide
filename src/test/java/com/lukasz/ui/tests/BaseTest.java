package com.lukasz.ui.tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.TestInfo;

import static com.codeborne.selenide.Selenide.*;

public abstract class BaseTest {
    protected static final String BASE_URL = "https://conduit-realworld-example-app.fly.dev/#/";
    protected static final String BROWSER = "chrome";
    protected static final int MEDIUM_WAIT = 8000;

    @BeforeEach
    void globalSetup() {
        Configuration.browser = BROWSER;
        Configuration.pageLoadStrategy = "normal";
        Configuration.timeout = MEDIUM_WAIT;
        Configuration.screenshots = true;
        Configuration.reportsFolder = "test-screenshots";

        open(BASE_URL);
    }

    @AfterEach
    void tearDown(TestInfo testInfo) {
        screenshot(testInfo.getDisplayName());
        closeWebDriver();
    }
}