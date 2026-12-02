package com.rubensfaria.bankqa.pages;

import com.rubensfaria.bankqa.utils.Customer;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage extends BasePage {

    private static final By FIRST_NAME = By.id("customer.firstName");
    private static final By LAST_NAME = By.id("customer.lastName");
    private static final By STREET = By.id("customer.address.street");
    private static final By CITY = By.id("customer.address.city");
    private static final By STATE = By.id("customer.address.state");
    private static final By ZIP_CODE = By.id("customer.address.zipCode");
    private static final By PHONE = By.id("customer.phoneNumber");
    private static final By SSN = By.id("customer.ssn");
    private static final By USERNAME = By.id("customer.username");
    private static final By PASSWORD = By.id("customer.password");
    private static final By CONFIRM_PASSWORD = By.id("repeatedPassword");
    private static final By REGISTER_BUTTON = By.cssSelector("input[value='Register']");

    private static final By USERNAME_ERROR = By.id("customer.username.errors");
    private static final By CONFIRM_PASSWORD_ERROR = By.id("repeatedPassword.errors");
    private static final By SUCCESS_MESSAGE = By.cssSelector("#rightPanel p");

    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    public RegistrationPage fillForm(Customer customer, String confirmPassword) {
        type(FIRST_NAME, customer.firstName());
        type(LAST_NAME, customer.lastName());
        type(STREET, customer.street());
        type(CITY, customer.city());
        type(STATE, customer.state());
        type(ZIP_CODE, customer.zipCode());
        type(PHONE, customer.phone());
        type(SSN, customer.ssn());
        type(USERNAME, customer.username());
        type(PASSWORD, customer.password());
        type(CONFIRM_PASSWORD, confirmPassword);
        return this;
    }

    public RegistrationPage register(Customer customer) {
        fillForm(customer, customer.password());
        click(REGISTER_BUTTON);
        return this;
    }

    public RegistrationPage registerWithConfirmation(Customer customer, String confirmPassword) {
        fillForm(customer, confirmPassword);
        click(REGISTER_BUTTON);
        return this;
    }

    public String successMessage() {
        return text(SUCCESS_MESSAGE);
    }

    public String usernameError() {
        return text(USERNAME_ERROR);
    }

    public String confirmPasswordError() {
        return text(CONFIRM_PASSWORD_ERROR);
    }
}
