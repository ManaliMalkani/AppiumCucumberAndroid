Feature: Login Functionality

  Background:
    Given user selects country
    And user selects store
    When user click on Continue Button
    Then user is navigated to the login page

  @Negative
  Scenario: Login with empty fields
    When the user leaves the usercode and password fields blank
    Then login button should be disable

  @Positive
  Scenario: Successful login with valid credentials
    Given the user enters a valid usercode "9003301"
    And the user enters a valid password "19821"
    When the user taps on Login button
    Then the user should be navigated to the home screen
