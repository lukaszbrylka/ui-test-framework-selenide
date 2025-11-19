package com.lukasz.ui.steps.factory;

import com.lukasz.ui.models.UserDTO;
import com.lukasz.ui.pages.HomePage;
import com.lukasz.ui.pages.LoginPage;

import com.lukasz.ui.steps.GoToLoginPageStep;
import com.lukasz.ui.steps.SubmitLoginStep;
import com.lukasz.ui.steps.VerifyErrorMessageStep;
import com.lukasz.ui.steps.VerifyUserIsLoggedInStep;

public class LoginFlowFactory {

    public static GoToLoginPageStep successfulLogin(UserDTO user, String expectedUsername) {
        HomePage homePage = new HomePage();
        LoginPage loginPage = new LoginPage();

        GoToLoginPageStep goToLogin = new GoToLoginPageStep(homePage);
        SubmitLoginStep submitLogin = new SubmitLoginStep(loginPage, user);
        VerifyUserIsLoggedInStep verifyLogin = new VerifyUserIsLoggedInStep(new HomePage(), expectedUsername);

        goToLogin.then(submitLogin).then(verifyLogin);
        return goToLogin;
    }

    public static GoToLoginPageStep unsuccessfulLogin(UserDTO user, String expectedErrorMessage) {
        HomePage homePage = new HomePage();
        LoginPage loginPage = new LoginPage();

        GoToLoginPageStep goToLogin = new GoToLoginPageStep(homePage);
        SubmitLoginStep submitLogin = new SubmitLoginStep(loginPage, user);
        VerifyErrorMessageStep verifyError = new VerifyErrorMessageStep(loginPage, expectedErrorMessage);

        goToLogin.then(submitLogin).then(verifyError);
        return goToLogin;
    }
}