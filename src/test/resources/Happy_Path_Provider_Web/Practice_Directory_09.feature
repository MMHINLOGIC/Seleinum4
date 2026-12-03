@WEB @PRACTICE_DIRECTORY
Feature: Practice Directory - Documents
  Source: PP-PRA-01.09 (Parent PP-PRA-01, Stage "6. Practice Setup",
  Module "Setup Practice Directory", Scenario "Maintain the practice directory",
  Variant "Documents").
  Precondition: Admin provider signed in.
  Steps: Documents tab -> Add Document -> description, upload -> Save.
  Expected result: Document listed.
  Integration points: Patient Portal (connect / Easy Booking pages) -> HP-HC-01, HP-HC-02, HP-EB-01.
  LIVE BOUNDARY: the uploaded document is authored for a dedicated
  automation-owned fixture and remains execution-pending; it is not uploaded
  during authoring.

  Background:
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_PRA_01_09
  Scenario: PP-PRA-01.09 - Documents
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I open the Documents tab and click Add Document
    And I enter the document description "&PP_PRA_01_09_DOCUMENT_DESCRIPTION&" and upload the file "&PP_PRA_01_09_DOCUMENT_FILE&"
    And I click Save on the Add Document form
    Then I should see the document "&PP_PRA_01_09_DOCUMENT_VERIFY&" listed in the Practice Directory documents
