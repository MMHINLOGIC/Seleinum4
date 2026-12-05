@WEB @PRACTICE_DIRECTORY
Feature: Practice Directory - Patient view of directory

  Background:
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_PRA_01_10
  Scenario: PP-PRA-01.10 - Patient view of directory
    And As a user Launch the "&URL&"
    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD FOR DOCTOR&"
    And I click login button
    Then I should see user successfully logs in to the MMH portal
    When I open Connect to a Health Centre and search for the practice "&HEALTH_CENTRE&"
    And I open the practice overview in the patient view
    Then I should see the updated practice directory details "&PP_PRA_01_10_DIRECTORY_VERIFY&" in the patient view
    And I verify the practice fees "&PP_PRA_01_10_FEES_VERIFY&" on Book Appointment
