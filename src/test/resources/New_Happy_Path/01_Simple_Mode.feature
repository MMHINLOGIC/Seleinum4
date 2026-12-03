Feature: Simple Mode

  @WEB @SIMPLE_MODE @New_Happy_Path
  Scenario Template: S1- User Successfully logs in to the beta v2 Portal.

    Given As a user I am on beta MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |


  @WEB @SIMPLE_MODE @SIMPLE_MODE_DASHBOARD @New_Happy_Path
  Scenario: HP-DSH-03.01 - Enable Simple Mode from the Dashboard and use the four main actions

    Given the patient is on the standard dashboard
    When the patient turns on Simple Mode from the Dashboard
    Then the Simple Mode dashboard shows the four main actions "&SM_MAIN_ACTIONS&"
    And each Simple Mode action opens the right page and returns to the Simple Mode dashboard
      | Action             | URL Path        |
      | &SM_ACTION_BOOK&   | &SM_URL_BOOK&   |
      | &SM_ACTION_RRP&    | &SM_URL_RRP&    |
      | &SM_ACTION_LAB&    | &SM_URL_LAB&    |
      | &SM_ACTION_MSG&    | &SM_URL_MSG&    |
    And the Simple Mode dashboard shows Get help & support and up to two recent activities
    And the standard menu "&SM_STANDARD_MENU&" is reachable from Simple Mode
    When the patient turns off Simple Mode from the Dashboard
    Then the standard dashboard is displayed


  @WEB @SIMPLE_MODE @SIMPLE_MODE_PROFILE @New_Happy_Path
  Scenario: HP-DSH-03.02 - Enable Simple Mode from Profile and keep it after navigation

    Given the patient is on the standard dashboard
    When the patient turns on Simple Mode from Profile
    And the patient goes to the Dashboard from the menu
    Then the Simple Mode dashboard shows the four main actions "&SM_MAIN_ACTIONS&"
    When the patient turns off Simple Mode from Profile
    And the patient goes to the Dashboard from the menu
    Then the standard dashboard is displayed


  @WEB @SIMPLE_MODE @SIMPLE_MODE_RECENT_ACTIVITY @New_Happy_Path
  Scenario Template: <Test Case ID> - Open the <Card> card from Recent activity

    Given the patient is on the standard dashboard
    When the patient turns on Simple Mode from the Dashboard
    And the patient opens the "<Activity>" card in Recent activity and lands on a page with URL containing "<URL Path>"
    And the patient goes to the Dashboard from the menu
    Then the Simple Mode dashboard shows the four main actions "&SM_MAIN_ACTIONS&"
    When the patient turns off Simple Mode from the Dashboard
    Then the standard dashboard is displayed
    Examples:
      | Test Case ID | Card        | Activity                  | URL Path                      |
      | HP-DSH-03.03 | Appointment | &SM_ACTIVITY_APPOINTMENT& | &SM_ACTIVITY_APPOINTMENT_URL& |

    @SIMPLE_MODE_PENDING_DATA
    Examples: Needs a recent prescription / secure message activity for the test patient
      | Test Case ID | Card           | Activity                   | URL Path                       |
      | HP-DSH-03.05 | Prescription   | &SM_ACTIVITY_PRESCRIPTION& | &SM_ACTIVITY_PRESCRIPTION_URL& |
      | HP-DSH-03.06 | Secure message | &SM_ACTIVITY_MESSAGE&      | &SM_ACTIVITY_MESSAGE_URL&      |


  @WEB @SIMPLE_MODE @SIMPLE_MODE_SUPPORT @New_Happy_Path
  Scenario: HP-DSH-03.07 - Get Help & Support link opens the support page

    Given the patient is on the standard dashboard
    When the patient turns on Simple Mode from the Dashboard
    And the patient opens Get help & support and the support page with URL containing "&SM_SUPPORT_URL&" opens
    Then the patient closes the support page and is back on the Simple Mode dashboard
    When the patient turns off Simple Mode from the Dashboard
    Then the standard dashboard is displayed
