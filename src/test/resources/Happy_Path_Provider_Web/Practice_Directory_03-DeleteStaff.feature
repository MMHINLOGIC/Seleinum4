@WEB @PRACTICE_DIRECTORY
Feature: Practice Directory - Delete Staff


  Background:
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_PRA_01_03
  Scenario: PP-PRA-01.03 - Delete Staff
    Given As a Provider I am on HomePage and navigate to Practice Directory Add/Edit Staff
    When I click the Edit action for the automation-owned staff "&PP_PRA_01_03_DELETE_STAFF&"
    And I click Delete and Confirm in the Confirm delete popup
    Then the automation-owned staff "&PP_PRA_01_03_DELETE_STAFF&" must no longer be displayed in the staff list
