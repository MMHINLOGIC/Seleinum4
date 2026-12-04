@WEB @PRACTICE_DIRECTORY
Feature: Practice Directory - Delete Staff
  Source: Provider Portal Happy Path V9.3.2, Happy Path Checklist row PP-PRA-01.03.
  Module: 6. Practice Setup / Setup Practice Directory / Maintain the practice directory.
  Precondition: Admin provider signed in.
  Live boundary: the destructive deletion below is authored only and remains
  execution-pending. It must target a dedicated automation-owned staff fixture
  and is never run against a pre-existing person. The page implementation fails
  before confirmation when the target is missing or is not an exact-match
  automation-owned record.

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
