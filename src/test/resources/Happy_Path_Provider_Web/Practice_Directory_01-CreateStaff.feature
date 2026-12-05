@WEB @PRACTICE_DIRECTORY
Feature: Practice Directory - Add new staff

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
