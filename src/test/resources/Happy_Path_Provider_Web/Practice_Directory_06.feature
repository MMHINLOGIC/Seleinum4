@WEB @PRACTICE_DIRECTORY
Feature: Practice Directory - Services
  Source: PP-PRA-01.06 (Parent PP-PRA-01, Stage "6. Practice Setup",
  Module "Setup Practice Directory", Scenario "Maintain the practice directory",
  Variant "Services").
  Precondition: Admin provider signed in.
  Steps: Services tab -> Add Services -> name, description, sequence -> Save.
  Expected result: Service listed.
  Integration points: Patient Portal (connect / Easy Booking pages) -> HP-HC-01, HP-HC-02, HP-EB-01.
  LIVE BOUNDARY: the new service is authored for a dedicated automation-owned
  fixture and remains execution-pending; it is not created during authoring.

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
