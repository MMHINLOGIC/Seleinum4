Feature: Patient Simple Mode dashboard

  @WEB @AITest @SIMPLE_MODE @SIMPLE_MODE_DASHBOARD
  Scenario: Patient uses the Simple Mode dashboard actions and restores standard mode
    Given the patient enables Simple Mode from Profile
    And the Simple Mode dashboard and its four main actions are displayed
    When the patient opens and returns from the Simple Mode action "Book an appointment"
    And the patient opens and returns from the Simple Mode action "Request a prescription"
    And the patient opens and returns from the Simple Mode action "View lab results"
    And the patient opens and returns from the Simple Mode action "Message your doctor"
    Then the Simple Mode dashboard shows Get help & support and recent activity
    When the patient opens Get help & support in Simple Mode
    Then the support page opens and the patient can return to the Simple Mode dashboard
    When the patient opens Other features in Simple Mode
    Then the standard menu is reachable from Simple Mode
    When the patient disables Simple Mode from Profile
    Then the standard dashboard is displayed

  @WEB @AITest @SIMPLE_MODE @SIMPLE_MODE_PROFILE
  Scenario: Patient changes Simple Mode from Profile and keeps the setting after navigation

    Given the patient enables Simple Mode from Profile
    And the Simple Mode dashboard and its four main actions are displayed
    When the patient navigates to the dashboard and verifies Simple Mode remains enabled
    And the patient disables Simple Mode from Profile
    Then the standard dashboard is displayed
