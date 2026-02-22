Feature: Login Functionality

  Scenario: Successful Login
    Given user enters valid username and password
    When user clicks login button
    Then user should be redirected to homepage

  Scenario: Invalid Login
    Given user enters invalid username and password
    When user clicks login button
    Then error message should be displayed
