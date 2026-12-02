@registration
Feature: Customer registration
  As a new bank customer
  I want to create an online banking profile
  So that I can access my accounts

  @smoke
  Scenario: Register a new customer with valid details
    Given I am on the registration page
    When I register with valid customer details
    Then my account should be created and I should be logged in

  @negative @regression
  Scenario: Registration is rejected when the username already exists
    Given I have registered a new customer
    And I log out
    And I am on the registration page
    When I register with the username of an existing customer
    Then I should see the error "This username already exists." on the username field

  @negative @regression
  Scenario: Registration is rejected when the password confirmation does not match
    Given I am on the registration page
    When I register with a password confirmation that does not match
    Then I should see the error "Passwords did not match." on the confirmation field
