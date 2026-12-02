package com.rubensfaria.bankqa.pages;

import com.rubensfaria.bankqa.config.TestConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Base class for all page objects. Wraps Selenium calls with explicit waits so that
 * page classes stay free of sleeps and low-level synchronization code.
 */
public abstract class BasePage {

    protected static final By PAGE_TITLE = By.cssSelector("#rightPanel h1.title");

    private static final By LOG_OUT_LINK = By.linkText("Log Out");
    private static final By ACCOUNTS_OVERVIEW_LINK = By.linkText("Accounts Overview");
    private static final By OPEN_ACCOUNT_LINK = By.linkText("Open New Account");
    private static final By TRANSFER_FUNDS_LINK = By.linkText("Transfer Funds");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, TestConfig.timeout());
    }

    // ---- navigation (left menu, available after login) ----

    public AccountsOverviewPage goToAccountsOverview() {
        click(ACCOUNTS_OVERVIEW_LINK);
        return new AccountsOverviewPage(driver);
    }

    public OpenAccountPage goToOpenNewAccount() {
        click(OPEN_ACCOUNT_LINK);
        return new OpenAccountPage(driver);
    }

    public TransferFundsPage goToTransferFunds() {
        click(TRANSFER_FUNDS_LINK);
        return new TransferFundsPage(driver);
    }

    public LoginPage logOut() {
        click(LOG_OUT_LINK);
        return new LoginPage(driver);
    }

    public String pageTitle() {
        return text(PAGE_TITLE);
    }

    // ---- low-level helpers ----

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String value) {
        WebElement element = visible(locator);
        element.clear();
        element.sendKeys(value);
    }

    protected String text(By locator) {
        return visible(locator).getText().trim();
    }

    protected boolean isDisplayed(By locator) {
        return !driver.findElements(locator).isEmpty() && driver.findElement(locator).isDisplayed();
    }

    protected void selectByVisibleText(By locator, String text) {
        new Select(visible(locator)).selectByVisibleText(text);
    }

    protected void selectByValue(By locator, String value) {
        new Select(visible(locator)).selectByValue(value);
    }

    /** Parabank fills some drop-downs via AJAX; wait until they really have options. */
    protected void waitForOptions(By selectLocator) {
        wait.until(d -> !new Select(d.findElement(selectLocator)).getOptions().isEmpty());
    }
}
