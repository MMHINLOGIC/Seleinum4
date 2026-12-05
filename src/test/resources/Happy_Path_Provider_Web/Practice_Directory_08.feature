@WEB @PRACTICE_DIRECTORY
Feature: Practice Directory - Fees


  Background:
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_PRA_01_08
  Scenario: PP-PRA-01.08 - Fees - online fee structure
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I open the Fees tab and add the in-clinic fee structure "&PP_PRA_01_08_FEES_DETAILS&"
    And I add the online fee structure "&PP_PRA_01_08_ONLINE_FEES_DETAILS&"
    And I click Save on the Fees form
    Then I should see the saved fee structure "&PP_PRA_01_08_FEES_VERIFY&" in the Practice Directory
