@WEB @PRACTICE_DIRECTORY
Feature: Practice Directory - Add new staff
  Source: PP-PRA-01.02 (Parent PP-PRA-01, Stage "6. Practice Setup",
  Module "Setup Practice Directory", Scenario "Maintain the practice directory",
  Variant "Add new staff").
  Precondition: Admin provider signed in.
  Steps: Add staff -> enter details, languages, locations -> Save.
  Expected result: New staff in list.
  Integration points: Patient Portal (connect / Easy Booking pages) -> HP-HC-01, HP-HC-02, HP-EB-01.
  LIVE BOUNDARY: staff creation is authored for a dedicated automation-owned
  fixture and remains execution-pending; it is not executed during authoring.

  Background:
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_PRA_01_02
  Scenario: PP-PRA-01.02 - Add new staff
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I click Add Staff and enter the staff details "&PRACTICE_DIRECTORY_ADD_STAFF_DETAILS&"
    And I select the staff languages "&PRACTICE_DIRECTORY_ADD_STAFF_LANGUAGES&" and locations "&PRACTICE_DIRECTORY_ADD_STAFF_LOCATIONS&"
    And I click Save on the Practice Directory Add Staff form
    Then I should see the new staff in the Practice Directory list "&PRACTICE_DIRECTORY_ADD_STAFF_VERIFY&"
