@WEB @PRACTICE_DIRECTORY
Feature: Practice Directory - Edit existing staff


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
