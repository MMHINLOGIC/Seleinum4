@WEB @PRACTICE_DIRECTORY
Feature: Practice Directory - Facilities
  Source: PP-PRA-01.07 (Parent PP-PRA-01, Stage "6. Practice Setup",
  Module "Setup Practice Directory", Scenario "Maintain the practice directory",
  Variant "Facilities").
  Precondition: Admin provider signed in.
  Steps: Facility tab -> select facilities -> Save.
  Expected result: Facilities saved.
  Integration points: Patient Portal (connect / Easy Booking pages) -> HP-HC-01, HP-HC-02, HP-EB-01.

  Background:
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_PRA_01_07
  Scenario: PP-PRA-01.07 - Facilities
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I open the Facility tab and select the facilities "&PP_PRA_01_07_FACILITIES&"
    And I click Save on the Facility form
    Then I should see the facilities "&PP_PRA_01_07_FACILITIES_VERIFY&" saved in the Practice Directory
