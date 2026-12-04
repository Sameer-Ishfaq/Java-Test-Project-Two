Feature: As a user,
  I want to click the about us link,
  So That i can watch the video

  Background:
    Given i am on the about us Page

    #Failed test. Selenium will not interact with the video
    @Happy
    Scenario: Clicking on video to watch
      When i click anywhere on the video
      Then the video should start playing

    @Happy
    Scenario: Closing the page
      When i press the close button
      Then the page should no longer be visible