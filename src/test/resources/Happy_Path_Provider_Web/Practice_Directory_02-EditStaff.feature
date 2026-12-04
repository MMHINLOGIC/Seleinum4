@WEB @PRACTICE_DIRECTORY
Feature: Practice Directory - Edit existing staff
  Source: PP-PRA-01.01 (Parent PP-PRA-01, Stage "6. Practice Setup",
  Module "Setup Practice Directory", Scenario "Maintain the practice directory",
  Variant "Edit existing staff").
  Precondition: Admin provider signed in.
  Steps: Setup Practice -> Practice Directory -> Add/Edit Staff ->
  select staff -> Edit -> update details and photo -> Update -> view output.
  Expected result: Updated staff details shown.
  Integration points: Patient Portal (connect / Easy Booking pages) -> HP-HC-01, HP-HC-02, HP-EB-01.
  LIVE BOUNDARY: the edit below only ever targets a dedicated automation-owned
  staff fixture (the record created by PP-PRA-01.02). The page implementation
  refuses to act when the target is missing, ambiguous, or is not an
  exact-match automation-owned record. Execution remains pending during
  authoring; it is not run against a pre-existing person.

  Background:
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_PRA_01_01
  Scenario: PP-PRA-01.01 - Edit existing staff
    Given As a Provider I am on HomePage and navigate to Practice Directory Add/Edit Staff
    When I click the Edit action for the automation-owned staff "&PP_PRA_01_01_EDIT_STAFF&"
    And I update the automation-owned staff details "&PP_PRA_01_01_EDIT_STAFF_DETAILS&" and photo "&PP_PRA_01_01_STAFF_PHOTO&"
    And I click Update on the Practice Directory Edit Staff form
    Then I should see the updated staff details "&PP_PRA_01_01_EDIT_STAFF_VERIFY&" in the Practice Directory list
