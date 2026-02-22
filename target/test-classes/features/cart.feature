Feature: Cart Functionality

  Scenario: Add product to cart
    Given user enters valid username and password
    When user clicks login button
    And user adds product to cart
    Then product should be visible in cart
