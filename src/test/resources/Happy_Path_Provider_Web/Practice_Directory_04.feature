@WEB @PRACTICE_DIRECTORY
Feature: Practice Directory - Edit location info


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
