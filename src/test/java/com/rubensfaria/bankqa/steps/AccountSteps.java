package com.rubensfaria.bankqa.steps;

import com.rubensfaria.bankqa.context.TestContext;
import com.rubensfaria.bankqa.pages.AccountsOverviewPage;
import com.rubensfaria.bankqa.pages.OpenAccountPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class AccountSteps {

    private final TestContext context;
    private OpenAccountPage openAccountPage;

    public AccountSteps(TestContext context) {
        this.context = context;
    }

    @When("I open a new {word} account")
    public void iOpenANewAccount(String type) {
        openAccountPage = new AccountsOverviewPage(context.driver()).goToOpenNewAccount().openAccount(type);
        context.setLastCreatedAccountId(openAccountPage.newAccountId());
    }

    @Then("the account should be opened successfully")
    public void theAccountShouldBeOpenedSuccessfully() {
        assertThat(openAccountPage.resultTitle()).isEqualTo("Account Opened!");
        assertThat(context.lastCreatedAccountId()).matches("\\d+");
    }

    @Then("the new account should be listed in my accounts overview")
    public void theNewAccountShouldBeListedInMyAccountsOverview() {
        AccountsOverviewPage overview = openAccountPage.goToAccountsOverview();
        assertThat(overview.accountIds()).contains(context.lastCreatedAccountId());
    }
}
