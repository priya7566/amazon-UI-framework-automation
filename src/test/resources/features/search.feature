@smoke @search
Feature: Amazon Product Search
  As a shopper
  I want to search for products on Amazon
  So that I can find items I want to purchase

  Background:
    Given I am on the Amazon homepage

  Scenario: Search for a product returns relevant results
    When I search for "wireless headphones"
    Then the search results page should display results
    And the results should contain at least 5 products

  Scenario Outline: Search for different product categories
    When I search for "<product>"
    Then the search results page should display results

    Examples:
      | product          |
      | laptop           |
      | running shoes    |
      | kitchen mixer    |
