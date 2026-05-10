@regression @product
Feature: Amazon Product Detail Page
  As a shopper
  I want to view product details and add items to cart
  So that I can make informed purchase decisions

  Background:
    Given I am on the Amazon homepage

  Scenario: View product details after searching
    When I search for "bluetooth speaker"
    And I click on the first search result
    Then the product title should be visible
    And the product price should be displayed
    And the Add to Cart button should be enabled

  Scenario: Add a product to cart from search results
    When I search for "usb c cable"
    And I click on the first search result
    And I add the product to cart
    Then the cart should contain 1 item
