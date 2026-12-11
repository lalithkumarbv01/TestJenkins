package com.practice.pages;

import com.practice.base.BasePage;
import com.practice.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Login page of https://the-internet.herokuapp.com/login (public practice site).
 */
public class LoginPage extends BasePage {

    // ===== LOCATORS =====
    @FindBy(id = "username")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(css = "button[type='submit']")
    private WebElement loginButton;

    @FindBy(id = "flash")
    private WebElement flashMessage;

    @FindBy(xpath = "//a[contains(@href,'/logout')]")
    private WebElement logoutButton;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // ===== ACTIONS =====
    public LoginPage openLoginPage() {
        open(ConfigReader.get("login.url"));
        return this;
    }

    public void loginAs(String username, String password) {
        type(usernameField, username);
        type(passwordField, password);
        click(loginButton);
    }

    public String getFlashMessage() {
        return getText(flashMessage);
    }

    public boolean isLogoutButtonDisplayed() {
        return logoutButton.isDisplayed();
    }
}
