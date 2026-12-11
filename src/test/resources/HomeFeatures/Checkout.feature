Feature: As a user,
  I want to add items to the cart,
  So that i can checkout

  Background:
    Given i have added at least one item to the cart

  @Happy
  Scenario Outline: Checking out item
    Given i have items in my cart
    When i click place order
    And fill in the "<name>", "<country>", "<city>", "<credit card>", "<month>", and "<year>"
    And click purchase
    Then i should see a successful purchase pop up
    Examples:
    |name     |country      |city     |credit card      |month      |year     |
    |sam      |UK           |Dublin   |123456789        |January    |2026     |
    |1        |1            |1        |a                |Dec        |1995     |


  @Happy
  Scenario: closing purchase pop up
    Given i have place an order
    When i click the ok button
    Then The pop up should disappear

  @Happy
  Scenario: Closing checkout form
    Given i am on the checkout form
    When i press close
    Then the form should not be visible

  @Happy
    Scenario Outline: Checking out having only filled in name and credit card details
    When i enter "<name>" and "<credit card>"
    Then click purchase
    Examples:
    |name     |credit card      |
    |sam      |123456789        |
    |1        |a                |

  @Sad
  Scenario Outline: Checking out without filling in credit card details
    When i enter "<name>", "<country>", "<city>", "<month>", and "<year>"
    And click purchase
    Then i should see an unsuccessful alert message
    Examples:
      |name     |country      |city     |month      |year     |
      |sam      |UK           |Dublin   |January    |2026     |
      |1        |1            |1        |Dec        |1995     |

