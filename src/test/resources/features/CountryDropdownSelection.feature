
Feature: Country Dropdown Selection

  As a user of EVS
  I want to search and select a country
  So that I can filter and choose the correct store

  Background:
    Given the user clicks on the Select Country dropdown

  @Positive
  Scenario: Display list of countries
    Then the country list should be displayed with options
      | UAE |
      | QATAR   |
      | KUWAIT  |
      | EGYPT   |
      | KSA     |
      | BAHRAIN |
      | Georgia |
      | Kenya |

  @Positive
  Scenario Outline: Select a country from the list
    When the user selects "<country>" from the list
    Then "<country>" should be displayed as the selected country in the dropdown

    Examples:
      | country |
      | UAE     |
      | QATAR   |
      | KUWAIT  |
      | EGYPT   |
      | KSA     |
      | BAHRAIN |
      | Georgia |
      #| Kenya   |


  @Positive
  Scenario Outline: Search for a country
    When the user types "<searchText>" in the search bar
    Then the country list should filter and show "<expectedResult>"

    Examples:
      | searchText | expectedResult |
      | ua         | UAE            |
      | qa      | QATAR   |
      | ku      | KUWAIT  |
      | eg      | EGYPT   |
      | ks      | KSA     |
      | bah     | BAHRAIN |
      | ken     | Kenya   |
      | geo     | Georgia |

  @Negative
  Scenario: Search with invalid input
    When the user types "XYZ" in the search bar
    Then no countries should be displayed

  #@UI
  #Scenario: Verify country dropdown UI
    #Then the search field should be visible
    #And each country option should have a radio button
    #And the previously selected country should be highlighted