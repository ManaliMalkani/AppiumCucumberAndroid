Feature: Login Functionality

  Background:
    Given user selects country and store
    When user click on Continue Button
    Then user is navigated to the login page

  @Positive
  Scenario: Successful login with valid credentials
    Given the user enters a valid usercode "9003301"
    #And the user enters a valid password "Password123"
    #When the user taps on Login
    #Then the user should be navigated to the home screen
