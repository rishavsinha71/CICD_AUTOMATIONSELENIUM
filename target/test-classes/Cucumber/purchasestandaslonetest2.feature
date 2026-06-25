@tag
Feature: Purchasing of item

  Background:
    Given I landed on Ecommerce Page

  @tag2
  Scenario Outline: Positive test for submit order

    Given Logged in with Username <name> and password <password>
    When I add product <productName> to cart
    And Checkout <productName> and submit the order
    Then Confirmation is displayed

    Examples:
      | name                    | password    | productName |
      | sinharishav71@gmail.com | PRODOTtt@1234 | ZARA COAT 3 |