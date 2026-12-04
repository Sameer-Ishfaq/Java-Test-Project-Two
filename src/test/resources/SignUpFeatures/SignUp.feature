Feature: As a user,
  I want to create an account,
  So That i can save my preferences when browsing the website

  Background:
    Given i am on the sign up page

  @Happy
    Scenario Outline: Successful sign up credentials
    When i enter my "<username>" and "<password>"
    And click sign up
    Then i should see a successful account creation alert
    Examples:
    |username           |password          |
    |janedoe1234567890  |janedoe123        |
    |johnsmith!!!!!!!   |johnsmith         |
    |johndoeeeeeeeee    |johndoe           |
    |michal cainnnnnnnn |michal cain13245  |

    @Happy
      Scenario Outline: Existing user
      When i enter an existing "<username>" and "<password>"
      And click sign up
      Then i should see an alert to say account already exists
      Examples:
        |username     |password     |
        |janedoe123   |janedoe123   |
        |johnsmith!   |johnsmith    |
        |johndoe      |johndoe      |
        |michal cain  |michal cain  |

    @Happy
    Scenario: closing the sign up form
    When i click the close button in the form
    Then the form should not be visible