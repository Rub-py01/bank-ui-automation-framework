package com.rubensfaria.bankqa.pages;

import com.rubensfaria.bankqa.config.TestConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private static final By USERNAME = By.cssSelector("#loginPanel input[name='username']");
    private static final By PASSWORD = By.cssSelector("#loginPanel input[name='password']");
    private static final By LOG_IN_BUTTON = By.cssSelector("#loginPanel input[value='Log In']");
    private static final By REGISTER_LINK = By.linkText("Register");
    private static final By LOGIN_PANEL_TITLE = By.cssSelector("#leftPanel h2");
    private static final By ERROR_MESSAGE = By.cssSelector("#rightPanel p.error");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        driver.get(TestConfig.baseUrl() + "/index.htm");
        visible(USERNAME);
        return this;
    }

    public RegistrationPage goToRegistration() {
        click(REGISTER_LINK);
        return new RegistrationPage(driver);
    }

    public AccountsOverviewPage loginAs(String username, String password) {
        submitCredentials(username, password);
        return new AccountsOverviewPage(driver);
    }

    /** Submits credentials without assuming success (used by negative scenarios). */
    public LoginPage submitCredentials(String username, String password) {
        type(USERNAME, username);
        type(PASSWORD, password);
        click(LOG_IN_BUTTON);
        return this;
    }

    public String errorMessage() {
        return text(ERROR_MESSAGE);
    }

    public boolean isLoginFormDisplayed() {
        return isDisplayed(USERNAME) && isDisplayed(PASSWORD);
    }

    public String loginPanelTitle() {
        return text(LOGIN_PANEL_TITLE);
    }
}
