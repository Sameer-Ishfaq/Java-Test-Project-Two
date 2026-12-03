Feature:
  As a user,
  I want to fill in and submit the form,
  So That i can send a query


  @Happy
    Scenario Outline: Successful form submission
  Given i have clicked contacts
    When i enter my "<email>" "<name>" and "<message>"
    And click submit
    Then an alert should appear
    Examples:
    |email                |name         |message                      |
    |johndoe3@gmail.com   |John Doe     |this is a bad website        |
    |janedoe@outlook.com  |Jane Doe     |I agree with the last comment|
    |johnsmith@hotmail.com|John Smith   |what john said               |

    @Happy
    Scenario: Close the form
      Given i have clicked contacts
      When i click the close button
      Then the form should disappear
