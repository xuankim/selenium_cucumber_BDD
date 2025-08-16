Feature: Login fails with invalid credentials

//  Background:
  Scenario: Login succeeds
    Given user navigates to the login page
    When user enters "admin@example.com" and "1"
    And clicks the login button
    Then user should see "Hello world!"
  Scenario: Login fails
    Given user navigates to the login page
    When user enters "invalid@email.com" and "wrongpass"
    And clicks the login button
    Then user should see "Login failed!"

