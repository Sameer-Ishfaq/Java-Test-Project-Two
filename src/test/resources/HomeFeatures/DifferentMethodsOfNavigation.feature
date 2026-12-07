Feature:
  As a user,
  I want to click on each category,
  So That i can view each category

  Background:
    Given i am on the home page

  @Happy
    Scenario: Navigating to phone category
    When i click phones
    Then i should be directed to the phones page

  @Happy
  Scenario: Navigating to laptop category
    When i click laptops
    Then i should be directed to the laptops page

  @Happy
  Scenario: Navigating to monitor category
    When i click monitors
    Then i should be directed to the monitors page

  @Happy
    Scenario: Go back to home page using categories
  When i click categories
    Then i should be taken to the home page

  @Happy
  Scenario: Navigating back to home page from any page
    Given i am on the cart page
    When i click the product logo
    Then i should be taken to the home page

  @Happy
  Scenario: Navigating to any of the devices from the home page
    When i click on any of the "products"
    Then i should be taken to their respective locations