Feature: As a user,
  I want to click next and previous on the carousel,
  So That i can see the different images

Background:
  Given i am on the home page

@Happy
  Scenario: Pressing next on carousel
  When i click the next arrow on the carousel
  Then i should see the next image

  @Happy
  Scenario: Pressing previous on carousel
    When i click the previous arrow on the carousel
    Then i should see the previous image
