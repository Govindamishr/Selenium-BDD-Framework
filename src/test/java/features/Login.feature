Feature: Login Functionality

  Scenario: Valid Login
    Given user is on the login page
    When user enters username "standard_user" and password "secret_sauce"
    And clicks on login button
    Then user should see homepage
