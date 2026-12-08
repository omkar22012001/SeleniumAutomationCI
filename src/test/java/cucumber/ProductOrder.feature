Feature: Make a purchase order.

  Background:
    Given User is on the ecommerce website landing page

  Scenario Outline: Positive testing for order making
    Given User has logged into the website using <Username> and <Password>
    When User selects <ProductName> and checks out
    And Places the order
    Then User is navigated to the confirmation page with message "thankyou FOR THE ORDER."

    Examples:
      | Username          | Password | ProductName |
      | omkar@example.com | P@ssw0rd | ZARA COAT 3 |
