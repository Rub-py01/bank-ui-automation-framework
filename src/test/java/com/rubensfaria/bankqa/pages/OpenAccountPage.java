package com.rubensfaria.bankqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OpenAccountPage extends BasePage {

    private static final By ACCOUNT_TYPE = By.id("type");
    private static final By FROM_ACCOUNT = By.id("fromAccountId");
    private static final By OPEN_BUTTON = By.cssSelector("input[value='Open New Account']");
    private static final By RESULT_PANEL = By.id("openAccountResult");
    private static final By NEW_ACCOUNT_ID = By.id("newAccountId");

    public OpenAccountPage(WebDriver driver) {
        super(driver);
    }

    /** @param type CHECKING or SAVINGS */
    public OpenAccountPage openAccount(String type) {
        waitForOptions(FROM_ACCOUNT);
        selectByVisibleText(ACCOUNT_TYPE, type.toUpperCase());
        click(OPEN_BUTTON);
        visible(RESULT_PANEL);
        return this;
    }

    public String resultTitle() {
        return text(By.cssSelector("#openAccountResult h1.title"));
    }

    public String newAccountId() {
        return text(NEW_ACCOUNT_ID);
    }
}
