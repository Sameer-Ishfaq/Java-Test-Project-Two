Feature:
  As a user,
  I want to fill in and submit the form,
  So That i can send a query

  Background:
    Given i have clicked contacts

  @Happy
    Scenario Outline: Successful form submission
    When i enter my "<email>" "<name>" and "<message>"
    And click submit
    Then an alert should appear
    Examples:
    |email                |name         |message                          |
    |johndoe3@gmail.com   |John Doe     |this is a bad website            |
    |janedoe@outlook.com  |Jane Doe     |I agree with the last comment    |
    |johnsmith@hotmail.com|John Smith   |what john said                   |
    |michal@icloud.com    |Michal       |Someone said this website is bad |

    @Happy
    Scenario: Close the form
      When i click close
      Then the form should no longer be visible
