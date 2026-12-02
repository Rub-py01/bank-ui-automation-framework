package com.rubensfaria.bankqa.context;

import com.rubensfaria.bankqa.driver.DriverFactory;
import com.rubensfaria.bankqa.utils.Customer;
import org.openqa.selenium.WebDriver;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * State shared between the step definitions of one scenario.
 * Cucumber's PicoContainer creates one instance per scenario and injects it where needed,
 * so scenarios stay isolated and no static state is required.
 */
public class TestContext {

    private WebDriver driver;
    private Customer customer;
    private String lastCreatedAccountId;
    private final Map<String, BigDecimal> balancesBefore = new HashMap<>();

    /** The browser is created lazily on first use and closed by the Hooks class. */
    public WebDriver driver() {
        if (driver == null) {
            driver = DriverFactory.create();
        }
        return driver;
    }

    public boolean hasDriver() {
        return driver != null;
    }

    public void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    public Customer customer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String lastCreatedAccountId() {
        return lastCreatedAccountId;
    }

    public void setLastCreatedAccountId(String id) {
        this.lastCreatedAccountId = id;
    }

    public Map<String, BigDecimal> balancesBefore() {
        return balancesBefore;
    }
}
