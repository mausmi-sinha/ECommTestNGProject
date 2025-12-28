Feature: Add to Cart and Checkout

  Scenario: Successful order placement
    Given User opens the application
    When User clicks on Add to Cart
    And User clicks on Checkout
    And User enters billing details
    Then User clicks on Place Order
