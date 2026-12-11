Feature: As a user,
  I want to be able to add items to cart,
  So That i can checkout and buy them


  @Happy
  Scenario: Adding item to cart
    Given i have clicked on an item
    When i click the add to cart button
    Then i should see a successfully added alert

  @Happy
  Scenario: Removing item from cart
    Given i have added an item to my cart
    And i navigate to the cart page
    When i click delete
    Then the item should no longer be in my cart

