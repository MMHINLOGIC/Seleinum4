@WEB @PRACTICE_DIRECTORY
Feature: Practice Directory - Edit location info
  Source: PP-PRA-01.04 (Parent PP-PRA-01, Stage "6. Practice Setup",
  Module "Setup Practice Directory", Scenario "Maintain the practice directory",
  Variant "Edit location info").
  Precondition: Admin provider signed in.
  Steps: Edit Location Info -> update photo, address, contacts -> Save ->
  view output.
  Expected result: Updated location shown.
  Integration points: Patient Portal (connect / Easy Booking pages) -> HP-HC-01, HP-HC-02, HP-EB-01.

  Background:
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_PRA_01_04
  Scenario: PP-PRA-01.04 - Edit location info
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I open the Location Info tab and edit the location details "&PP_PRA_01_04_LOCATION_INFO_DETAILS&" and photo "&PP_PRA_01_04_LOCATION_PHOTO&"
    And I click Save on the Location Info form
    Then I should see the updated location details "&PP_PRA_01_04_LOCATION_INFO_VERIFY&" in the Practice Directory
