@transfers
Feature: Transfer funds between own accounts
  As a logged-in customer
  I want to move money between my accounts
  So that balances reflect my intent

  Background:
    Given I have registered a new customer
    And I have at least two accounts

  @smoke
  Scenario: Transfer funds between two accounts
    When I transfer "50" from my first account to my second account
    Then the transfer should be confirmed for "50"
    And the balances should reflect the transfer of "50"

  @regression
  Scenario Outline: Balances stay consistent for different amounts
    When I transfer "<amount>" from my first account to my second account
    Then the transfer should be confirmed for "<amount>"
    And the balances should reflect the transfer of "<amount>"

    Examples:
      | amount |
      | 1      |
      | 25     |
      | 100    |
