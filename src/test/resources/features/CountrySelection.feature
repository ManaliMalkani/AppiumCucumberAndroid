Feature: Country Store Selection Functionality

  Scenario: Successful country and store selection
    Given user selects country and store
    When user click on Continue Button
    Then user is navigated to the login page
