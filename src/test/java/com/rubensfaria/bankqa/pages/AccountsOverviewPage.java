package com.rubensfaria.bankqa.pages;

import com.rubensfaria.bankqa.utils.Money;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.math.BigDecimal;
import java.util.List;

public class AccountsOverviewPage extends BasePage {

    private static final By ACCOUNT_TABLE = By.id("accountTable");
    private static final By ACCOUNT_LINKS = By.cssSelector("#accountTable tbody tr td:first-child a");

    public AccountsOverviewPage(WebDriver driver) {
        super(driver);
    }

    /** Waits until the table with the customer's accounts is rendered. */
    public AccountsOverviewPage waitUntilLoaded() {
        visible(ACCOUNT_TABLE);
        wait.until(d -> !d.findElements(ACCOUNT_LINKS).isEmpty());
        return this;
    }

    public List<String> accountIds() {
        waitUntilLoaded();
        return driver.findElements(ACCOUNT_LINKS).stream().map(WebElement::getText).map(String::trim).toList();
    }

    public BigDecimal balanceOf(String accountId) {
        waitUntilLoaded();
        By balanceCell = By.xpath(
                "//table[@id='accountTable']//a[normalize-space(text())='" + accountId + "']/ancestor::tr/td[2]");
        return Money.parse(text(balanceCell));
    }
}
