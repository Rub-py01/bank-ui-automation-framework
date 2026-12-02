package com.rubensfaria.bankqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TransferFundsPage extends BasePage {

    private static final By AMOUNT = By.id("amount");
    private static final By FROM_ACCOUNT = By.id("fromAccountId");
    private static final By TO_ACCOUNT = By.id("toAccountId");
    private static final By TRANSFER_BUTTON = By.cssSelector("input[value='Transfer']");
    private static final By RESULT_PANEL = By.id("showResult");
    private static final By RESULT_TITLE = By.cssSelector("#showResult h1.title");

    /** Matches the confirmation sentence, e.g. "$50.00 has been transferred from account #1 to account #2." */
    private static final Pattern CONFIRMATION = Pattern.compile("\\$?\\s*([\\d,]+(?:\\.\\d+)?)\\s+has been transferred");

    public TransferFundsPage(WebDriver driver) {
        super(driver);
    }

    public TransferFundsPage transfer(String fromAccountId, String toAccountId, String amount) {
        waitForOptions(FROM_ACCOUNT);
        waitForOptions(TO_ACCOUNT);
        type(AMOUNT, amount);
        selectByValue(FROM_ACCOUNT, fromAccountId);
        selectByValue(TO_ACCOUNT, toAccountId);
        click(TRANSFER_BUTTON);
        visible(RESULT_PANEL);
        return this;
    }

    public String resultTitle() {
        return text(RESULT_TITLE);
    }

    /**
     * Reads the transferred amount from the confirmation sentence instead of relying on a
     * specific element id. If the sentence never appears, the failure message shows the real panel text.
     */
    public String transferredAmountText() {
        try {
            wait.until(d -> CONFIRMATION.matcher(d.findElement(RESULT_PANEL).getText()).find());
        } catch (org.openqa.selenium.TimeoutException e) {
            throw new AssertionError("Transfer confirmation sentence not found. Panel text was: ["
                    + text(RESULT_PANEL) + "]", e);
        }
        Matcher m = CONFIRMATION.matcher(text(RESULT_PANEL));
        m.find();
        return m.group(1);
    }
}