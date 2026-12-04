Feature: As a user,
  I want to be able to log in using existing account credentials,
  So That i am signed into the website

  Background:
    Given i am on the login page

  @Happy
  Scenario Outline: Successful Login
    When i enter a "<username>" and "<password>" that already exists
    And click login
    Then i should see welcome " <username>" in the navbar
    Examples:
      |username          |password     |
      |janedoe123456789  |janedoe123        |
      |johnsmith!!!!!!   |johnsmith         |
      |johndoeeeeeeee    |johndoe           |
      |michal cainnnnnnn |michal cain13245  |

  @Sad
  Scenario: Wrong password
    When i enter the valid username 'johnsmith!'
    And i enter an invalid password '456'
    And click login
    Then i should see an alert saying wrong password

  @Sad
  Scenario Outline: Non-existent user
    When i enter an invalid "<username>" and invalid "<password>"
    And click login
    Then i should see an alert saying the user doesnt exist
    Examples:
      |username     |password    |
      |darth_vader  |deathstar   |
      |doomslayer   |doom        |
      |death        |executioner |

  @Happy
  Scenario: closing the login form
    When i click close
    Then the form should no longer be visible
