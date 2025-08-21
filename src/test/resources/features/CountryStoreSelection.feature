
Feature: Country Store Selection Functionality

  Scenario: Successful Country Store selection
    Given user selects country
    And user selects store
    When user click on Continue Button
    Then user is navigated to the login page
