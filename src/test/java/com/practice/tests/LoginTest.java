package com.practice.tests;

import com.practice.base.BaseTest;
import com.practice.pages.LoginPage;
import com.practice.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private static final String LOGIN = "Login";
    private static final String SMOKE = "Smoke";

    private static final String SUCCESS_MESSAGE = "You logged into a secure area!";
    private static final String INVALID_PASSWORD_MESSAGE = "Your password is invalid!";
    private static final String INVALID_USERNAME_MESSAGE = "Your username is invalid!";
    private static final String WRONG_PASSWORD = "WrongPassword123";
    private static final String WRONG_USERNAME = "unknownuser";

    @Test(priority = 1, groups = {LOGIN, SMOKE}, description = "Valid credentials open the secure area")
    public void verifyValidLogin() {
        logger.info("Test Started : verifyValidLogin");
        LoginPage login = new LoginPage(getDriver()).openLoginPage();
        login.loginAs(ConfigReader.get("login.username"), ConfigReader.get("login.password"));

        Assert.assertTrue(login.getFlashMessage().contains(SUCCESS_MESSAGE),
                "Success message not shown after valid login");
        Assert.assertTrue(login.isLogoutButtonDisplayed(), "Logout button not displayed after login");
        logger.info("Test Passed : verifyValidLogin");
    }

    @Test(priority = 2, groups = {LOGIN}, description = "Wrong password shows the password error")
    public void verifyInvalidPasswordShowsError() {
        logger.info("Test Started : verifyInvalidPasswordShowsError");
        LoginPage login = new LoginPage(getDriver()).openLoginPage();
        login.loginAs(ConfigReader.get("login.username"), WRONG_PASSWORD);

        Assert.assertTrue(login.getFlashMessage().contains(INVALID_PASSWORD_MESSAGE),
                "Invalid password error not shown");
        logger.info("Test Passed : verifyInvalidPasswordShowsError");
    }

    @Test(priority = 3, groups = {LOGIN}, description = "Unknown username shows the username error")
    public void verifyInvalidUsernameShowsError() {
        logger.info("Test Started : verifyInvalidUsernameShowsError");
        LoginPage login = new LoginPage(getDriver()).openLoginPage();
        login.loginAs(WRONG_USERNAME, ConfigReader.get("login.password"));

        Assert.assertTrue(login.getFlashMessage().contains(INVALID_USERNAME_MESSAGE),
                "Invalid username error not shown");
        logger.info("Test Passed : verifyInvalidUsernameShowsError");
    }
}
