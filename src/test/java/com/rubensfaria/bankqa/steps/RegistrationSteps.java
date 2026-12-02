package com.rubensfaria.bankqa.steps;

import com.rubensfaria.bankqa.context.TestContext;
import com.rubensfaria.bankqa.pages.LoginPage;
import com.rubensfaria.bankqa.pages.RegistrationPage;
import com.rubensfaria.bankqa.utils.Customer;
import com.rubensfaria.bankqa.utils.TestDataFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class RegistrationSteps {

    private final TestContext context;
    private RegistrationPage registrationPage;

    public RegistrationSteps(TestContext context) {
        this.context = context;
    }

    @Given("I am on the registration page")
    public void iAmOnTheRegistrationPage() {
        registrationPage = new LoginPage(context.driver()).open().goToRegistration();
    }

    @Given("I have registered a new customer")
    public void iHaveRegisteredANewCustomer() {
        Customer customer = TestDataFactory.newCustomer();
        context.setCustomer(customer);
        registrationPage = new LoginPage(context.driver()).open().goToRegistration().register(customer);
        assertThat(registrationPage.pageTitle()).startsWith("Welcome");
    }

    @When("I register with valid customer details")
    public void iRegisterWithValidCustomerDetails() {
        Customer customer = TestDataFactory.newCustomer();
        context.setCustomer(customer);
        registrationPage.register(customer);
    }

    @When("I register with the username of an existing customer")
    public void iRegisterWithTheUsernameOfAnExistingCustomer() {
        Customer existing = context.customer();
        registrationPage.register(TestDataFactory.newCustomerWithUsername(existing.username()));
    }

    @When("I register with a password confirmation that does not match")
    public void iRegisterWithAPasswordConfirmationThatDoesNotMatch() {
        Customer customer = TestDataFactory.newCustomer();
        registrationPage.registerWithConfirmation(customer, customer.password() + "x");
    }

    @Then("my account should be created and I should be logged in")
    public void myAccountShouldBeCreatedAndIShouldBeLoggedIn() {
        assertThat(registrationPage.pageTitle()).isEqualTo("Welcome " + context.customer().username());
        assertThat(registrationPage.successMessage()).contains("Your account was created successfully");
    }

    @Then("I should see the error {string} on the username field")
    public void iShouldSeeTheUsernameError(String expected) {
        assertThat(registrationPage.usernameError()).isEqualTo(expected);
    }

    @Then("I should see the error {string} on the confirmation field")
    public void iShouldSeeTheConfirmationError(String expected) {
        assertThat(registrationPage.confirmPasswordError()).isEqualTo(expected);
    }
}
