Feature: Login Functionality

  Background:
    Given user selects country
    And user selects store
    When user click on Continue Button
    Then user is navigated to the login page

  @Negative
  Scenario Outline: Login button should be disabled when mandatory fields are missing
    When the user enters "<usercode>" in the usercode field
    And the user enters "<password>" in the password field
    Then the login button should be disabled

    Examples:
      | usercode | password     |
      |          |              |
      | 12345    |              |
      |          | Password@123 |

  @Positive
  Scenario: Successful login with valid credentials
    Given the user enters a valid usercode "9003301"
    And the user enters a valid password "19821"
    When the user taps on Login button
    Then the user should be navigated to the home screen

  #@Negative
  #Scenario: Unsuccessful login with invalid credentials
    #When the user enters an invalid usercode "00000"
    #And the user enters an invalid password "wrongpass"
    #And clicks on the login button
    #Then an error message "Invalid credentials" should be displayed
    #And the user should remain on the login screen

  #@UI
  #Scenario: Verify password field has mask enabled
    #When the user enters "Password@123" in the password field
    #Then the entered password should be hidden with dots or asterisks

  #@UI
  #Scenario: Verify app logo and version are displayed
    #Then the EVS logo should be visible
    #xzdd.ėd  @Negative
    #  Scenario: Unsuccessful login with invalid credentials
    #    When the user enters an invalid usercode "00000"
    #    And the user enters an invalid password "wrongpass"
    #    And clicks on the login button
    #    Then an error message "Invalid credentials" should be displayed
    #    And the user should remain on the login screen
    #
    #  @UI
    #  Scenario: Verify password field has mask enabled
    #    When the user enters "Password@123" in the password field
    #    Then the entered password should be hidden with dots or asterisks
    #
    #  @UI
    #  Scenario: Verify app logo and version are displayed
    #    Then the EVS logo should be visible
    #    And the app version should be displayed at the bottom of the screenesddddswxazdz`szawsdzadďWAnd the app version should be displayed at the bottom of the screen
