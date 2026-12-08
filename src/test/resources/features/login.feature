@login
Feature: Customer login and logout
  As a registered customer
  I want to sign in and out securely
  So that only I can see my accounts

  @smoke
  Scenario: Log in with valid credentials
    Given I have registered a new customer
    And I log out
    When I log in with my username and password
    Then I should see my accounts overview

  @negative @regression
  Scenario Outline: Log in is rejected with invalid credentials
    Given I am on the login page
    When I log in with username "<username>" and password "<password>"
    Then I should see the login error "The username and password could not be verified."

    Examples:
      | username                | password   |
      | unknown_user_{random}   | WrongPass1 |
      | not_a_customer_{random} | 123456     |

  @regression
  Scenario: Log out returns to the login page
    Given I have registered a new customer
    When I log out
    Then I should be back on the login page
