@WEB @SEARCH_PATIENT_MESSAGE
# Source: config/excel/MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx,
# sheet 'Happy Path Checklist', row 331, ID PP-PAT-06.20, stage 13. Patient Records,
# module 'Search Patient - Send a Message', variant 'Send message to patient',
# preconditions 'Patient record open', integration 'Patient Portal, Provider Portal',
# priority P2, channel Web, baseline 'Verified - Team'.
# Steps (verbatim): 1. Click 'Send a Message' --> Select Location, Service Name,
# Subject, Body, Attach file --> Click Send Message
# Expected: Provider must see the message in sent items
#           Patient must receive the message in inbox
Feature: Search_Patient_Message
  Provider searches for a patient, opens the patient record, sends a message from the
  record's Send a Message action, and the sent message is verified in the provider
  Sent items and in the patient Inbox.

  Background: Provider logs in to the MMH Provider Portal
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_PAT_06_20
  Scenario: PP-PAT-06.20 Search Patient - Send a Message - Send message to patient
    Given As a user I am on Provider Portal homepage and Navigate to Search Patient
    And As I enter the Search Patient details "&PAT06_SEARCH_PATIENT&"
    When I Click the Search button and verify the search results
    And I open the Patient record from the search results
    And I click the Send a Message button on the Patient record
    And I select the Location, Service Name, Subject, Body and Attach file "&PAT06_SEND_MESSAGE_DETAILS&"
    And I click the Send Message button and verify the message sent successfully popup
    And I navigate to the Provider Inbox from the Patient record
    Then I navigate to Sent items and verify the Sent "&PAT06_SEND_MESSAGE_DETAILS&"
    And As a user Launch the "&URL&"
    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD FOR DOCTOR&"
    And I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a user I am on HomePage and navigate to Inbox
    When I verify received "&PAT06_SEND_MESSAGE_DETAILS&" in the Patient Inbox
