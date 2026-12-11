Feature: Global Search

  @WEB @GLOBAL_SEARCH @New_Happy_Path
  Scenario Template: S1- User Successfully logs in to the beta v2 Portal See the Global Search

    Given As a user I am on beta MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |


  @WEB @GLOBAL_SEARCH @New_Happy_Path @HP-DSH-04.01 @HP-DSH-04.02
  Scenario Template: <Test Case ID> - Search for a page from the header by <Variant>

    Given the logged-in patient has the header Global Search available
    When the patient searches "<Search Text>" in the header Global Search
    Then the Global Search results show "<Result>"
    When the patient selects "<Result>" from the Global Search results
    Then the patient is navigated to the "<Result>" page with URL containing "<URL Path>"
    Examples:
      | Test Case ID | Variant           | Search Text                  | Result                         | URL Path                    |
      | HP-DSH-04.01 | menu name         | &GLOBAL_SEARCH_MENU_TEXT&    | &GLOBAL_SEARCH_MENU_RESULT&    | &GLOBAL_SEARCH_MENU_URL&    |
      | HP-DSH-04.02 | profile-menu name | &GLOBAL_SEARCH_PROFILE_TEXT& | &GLOBAL_SEARCH_PROFILE_RESULT& | &GLOBAL_SEARCH_PROFILE_URL& |


  @WEB @GLOBAL_SEARCH  @New_Happy_Path @HP-DSH-04.03
  Scenario Template: <Test Case ID> - Clear the header search

    Given the logged-in patient has the header Global Search available
    When the patient searches "<Search Text>" in the header Global Search
    And the patient clears the Global Search using the X icon
    Then the Global Search text is cleared
    Examples:
      | Test Case ID | Search Text                |
      | HP-DSH-04.03 | &GLOBAL_SEARCH_CLEAR_TEXT& |
