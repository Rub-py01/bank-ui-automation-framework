package com.rubensfaria.bankqa.steps;

import com.rubensfaria.bankqa.context.TestContext;
import com.rubensfaria.bankqa.pages.AccountsOverviewPage;
import com.rubensfaria.bankqa.pages.TransferFundsPage;
import com.rubensfaria.bankqa.utils.Money;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class TransferSteps {

    private final TestContext context;
    private TransferFundsPage transferPage;
    private String sourceAccountId;
    private String targetAccountId;

    public TransferSteps(TestContext context) {
        this.context = context;
    }

    @Given("I have at least two accounts")
    public void iHaveAtLeastTwoAccounts() {
        AccountsOverviewPage overview = new AccountsOverviewPage(context.driver()).goToAccountsOverview();
        List<String> ids = overview.accountIds();
        if (ids.size() < 2) {
            overview.goToOpenNewAccount().openAccount("SAVINGS");
            overview = new AccountsOverviewPage(context.driver()).goToAccountsOverview();
            ids = overview.accountIds();
        }
        assertThat(ids).hasSizeGreaterThanOrEqualTo(2);
        sourceAccountId = ids.get(0);
        targetAccountId = ids.get(1);
        context.balancesBefore().put(sourceAccountId, overview.balanceOf(sourceAccountId));
        context.balancesBefore().put(targetAccountId, overview.balanceOf(targetAccountId));
    }

    @When("I transfer {string} from my first account to my second account")
    public void iTransferFromFirstToSecondAccount(String amount) {
        transferPage = new AccountsOverviewPage(context.driver())
                .goToTransferFunds()
                .transfer(sourceAccountId, targetAccountId, amount);
    }

    @Then("the transfer should be confirmed for {string}")
    public void theTransferShouldBeConfirmedFor(String amount) {
        assertThat(transferPage.resultTitle()).isEqualTo("Transfer Complete!");
        assertThat(Money.parse(transferPage.transferredAmountText())).isEqualByComparingTo(new BigDecimal(amount));
    }

    @Then("the balances should reflect the transfer of {string}")
    public void theBalancesShouldReflectTheTransferOf(String amount) {
        BigDecimal value = new BigDecimal(amount);
        AccountsOverviewPage overview = transferPage.goToAccountsOverview();
        assertThat(overview.balanceOf(sourceAccountId))
                .isEqualByComparingTo(context.balancesBefore().get(sourceAccountId).subtract(value));
        assertThat(overview.balanceOf(targetAccountId))
                .isEqualByComparingTo(context.balancesBefore().get(targetAccountId).add(value));
    }
}
