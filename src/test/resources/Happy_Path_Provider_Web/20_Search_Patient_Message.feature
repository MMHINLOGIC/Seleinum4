
Feature: Search_Patient_Message

  @WEB @SEARCH_PATIENT_MESSAGE @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @SEARCH_PATIENT_MESSAGE @PP-PAT-01.01 @PP-PAT-06.20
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
    And the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "&URL&"
    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD FOR DOCTOR&"
    And I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a user I am on HomePage and navigate to Inbox
    When I verify received "&PAT06_SEND_MESSAGE_DETAILS&" in the Patient Inbox
