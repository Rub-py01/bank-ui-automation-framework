@accounts
Feature: Open and view bank accounts
  As a logged-in customer
  I want to open additional accounts
  So that I can organize my money

  Background:
    Given I have registered a new customer

  @smoke
  Scenario Outline: Open a new account
    When I open a new <type> account
    Then the account should be opened successfully
    And the new account should be listed in my accounts overview

    Examples:
      | type     |
      | savings  |
      | checking |
