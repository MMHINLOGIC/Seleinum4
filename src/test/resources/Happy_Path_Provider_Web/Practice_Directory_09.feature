@WEB @PRACTICE_DIRECTORY
Feature: Practice Directory - Documents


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
