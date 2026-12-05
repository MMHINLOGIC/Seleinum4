@WEB @PRACTICE_DIRECTORY
Feature: Practice Directory - Services


  Background:
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_PRA_01_06
  Scenario: PP-PRA-01.06 - Services
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I open the Services tab and click Add Service
    And I enter the service details "&PP_PRA_01_06_SERVICE_DETAILS&"
    And I click Save on the Add Service form
    Then I should see the service "&PP_PRA_01_06_SERVICE_VERIFY&" listed in the Practice Directory services
