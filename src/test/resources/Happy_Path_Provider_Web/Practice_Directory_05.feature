@WEB @PRACTICE_DIRECTORY
Feature: Practice Directory - Opening hours


  Background:
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_PRA_01_05
  Scenario: PP-PRA-01.05 - Opening hours
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I open the Opening Hours tab and set the hours "&PP_PRA_01_05_OPENING_HOURS&"
    And I click Save on the Opening Hours form
    Then I should see the saved opening hours "&PP_PRA_01_05_OPENING_HOURS_VERIFY&"
