package com.rubensfaria.bankqa.steps;

import com.rubensfaria.bankqa.context.TestContext;
import com.rubensfaria.bankqa.pages.AccountsOverviewPage;
import com.rubensfaria.bankqa.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginSteps {

    private final TestContext context;
    private LoginPage loginPage;
    private AccountsOverviewPage overviewPage;

    public LoginSteps(TestContext context) {
        this.context = context;
    }

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        loginPage = new LoginPage(context.driver()).open();
    }

    @When("I log in with my username and password")
    public void iLogInWithMyCredentials() {
        overviewPage = loginPage.loginAs(context.customer().username(), context.customer().password());
    }

    @When("I log in with username {string} and password {string}")
    public void iLogInWithUsernameAndPassword(String username, String password) {
        // Public demo site: fixed usernames can be taken by other people, so {random} makes each one unique.
        String unique = username.replace("{random}", java.util.UUID.randomUUID().toString().substring(0, 8));
        loginPage.submitCredentials(unique, password);
    }

    @When("I log out")
    public void iLogOut() {
        loginPage = new AccountsOverviewPage(context.driver()).logOut();
    }

    @Then("I should see my accounts overview")
    public void iShouldSeeMyAccountsOverview() {
        assertThat(overviewPage.pageTitle()).isEqualTo("Accounts Overview");
        assertThat(overviewPage.accountIds()).isNotEmpty();
    }

    @Then("I should see the login error {string}")
    public void iShouldSeeTheLoginError(String expected) {
        assertThat(loginPage.errorMessage()).isEqualTo(expected);
    }

    @Then("I should be back on the login page")
    public void iShouldBeBackOnTheLoginPage() {
        assertThat(loginPage.isLoginFormDisplayed()).isTrue();
        assertThat(loginPage.loginPanelTitle()).isEqualTo("Customer Login");
    }
}
