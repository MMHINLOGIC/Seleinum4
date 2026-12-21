
Feature: Practice Directory



  @WEB @PRACTICE_DIRECTORY @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  # ---------------------------------------------------------------- Staff

  @WEB @PROVIDER_HAPPY_PATH @PRACTICE_DIRECTORY @PP-PRA-01.02
  Scenario: PP-PRA-01.02 - Add new staff
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I click Add Staff and enter the staff details "&PRACTICE_DIRECTORY_ADD_STAFF_DETAILS&"
    And I select the staff languages "&PRACTICE_DIRECTORY_ADD_STAFF_LANGUAGES&" and locations "&PRACTICE_DIRECTORY_ADD_STAFF_LOCATIONS&"
    And I click Save on the Practice Directory Add Staff form
    Then I should see the new staff in the Practice Directory list "&PRACTICE_DIRECTORY_ADD_STAFF_VERIFY&"

  @WEB @PROVIDER_HAPPY_PATH @PRACTICE_DIRECTORY @PP-PRA-01.01
  Scenario: PP-PRA-01.01 - Edit existing staff
    Given As a Provider I am on HomePage and navigate to Practice Directory Add/Edit Staff
    When I click the Edit action for the automation-owned staff "&PP_PRA_01_01_EDIT_STAFF&"
    And I update the automation-owned staff details "&PP_PRA_01_01_EDIT_STAFF_DETAILS&" and photo "&PP_PRA_01_01_STAFF_PHOTO&"
    And I click Update on the Practice Directory Edit Staff form
    Then I should see the updated staff details "&PP_PRA_01_01_EDIT_STAFF_VERIFY&" in the Practice Directory list

  @WEB @PROVIDER_HAPPY_PATH @PRACTICE_DIRECTORY @PP-PRA-01.03
  Scenario: PP-PRA-01.03 - Delete Staff
    Given As a Provider I am on HomePage and navigate to Practice Directory Add/Edit Staff
    When I click the Edit action for the automation-owned staff "&PP_PRA_01_03_DELETE_STAFF&"
    And I click Delete and Confirm in the Confirm delete popup
    Then the automation-owned staff "&PP_PRA_01_03_DELETE_STAFF&" must no longer be displayed in the staff list

  # ---------------------------------------------------------------- Practice details

  @WEB @PROVIDER_HAPPY_PATH @PRACTICE_DIRECTORY @PP-PRA-01.04
  Scenario: PP-PRA-01.04 - Edit location info
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I open the Location Info tab and edit the location details "&PP_PRA_01_04_LOCATION_INFO_DETAILS&" and photo "&PP_PRA_01_04_LOCATION_PHOTO&"
    And I click Save on the Location Info form
    Then I should see the updated location details "&PP_PRA_01_04_LOCATION_INFO_VERIFY&" in the Practice Directory

  @WEB @PROVIDER_HAPPY_PATH @PRACTICE_DIRECTORY @PP-PRA-01.05
  Scenario: PP-PRA-01.05 - Opening hours
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I open the Opening Hours tab and set the hours "&PP_PRA_01_05_OPENING_HOURS&"
    And I click Save on the Opening Hours form
    Then I should see the saved opening hours "&PP_PRA_01_05_OPENING_HOURS_VERIFY&"

  @WEB @PROVIDER_HAPPY_PATH @PRACTICE_DIRECTORY @PP-PRA-01.06
  Scenario: PP-PRA-01.06 - Services
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I open the Services tab and click Add Service
    And I enter the service details "&PP_PRA_01_06_SERVICE_DETAILS&"
    And I click Save on the Add Service form
    Then I should see the service "&PP_PRA_01_06_SERVICE_VERIFY&" listed in the Practice Directory services

  @WEB @PROVIDER_HAPPY_PATH @PRACTICE_DIRECTORY @PP-PRA-01.07
  Scenario: PP-PRA-01.07 - Facilities
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I open the Facility tab and select the facilities "&PP_PRA_01_07_FACILITIES&"
    And I click Save on the Facility form
    Then I should see the facilities "&PP_PRA_01_07_FACILITIES_VERIFY&" saved in the Practice Directory

  @WEB @PROVIDER_HAPPY_PATH @PRACTICE_DIRECTORY @PP-PRA-01.08
  Scenario: PP-PRA-01.08 - Fees - online fee structure
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I open the Fees tab and add the in-clinic fee structure "&PP_PRA_01_08_FEES_DETAILS&"
    And I add the online fee structure "&PP_PRA_01_08_ONLINE_FEES_DETAILS&"
    And I click Save on the Fees form
    Then I should see the saved fee structure "&PP_PRA_01_08_FEES_VERIFY&" in the Practice Directory

  @WEB @PROVIDER_HAPPY_PATH @PRACTICE_DIRECTORY @PP-PRA-01.09
  Scenario: PP-PRA-01.09 - Documents
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I open the Documents tab and click Add Document
    And I enter the document description "&PP_PRA_01_09_DOCUMENT_DESCRIPTION&" and upload the file "&PP_PRA_01_09_DOCUMENT_FILE&"
    And I click Save on the Add Document form
    Then I should see the document "&PP_PRA_01_09_DOCUMENT_VERIFY&" listed in the Practice Directory documents

  # ---------------------------------------------------------------- Patient view

  @WEB @PROVIDER_HAPPY_PATH @PRACTICE_DIRECTORY @PP-PRA-01.10
  Scenario: PP-PRA-01.10 - Patient view of directory
    And the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "&URL&"
    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD FOR DOCTOR&"
    And I click login button
    Then I should see user successfully logs in to the MMH portal
    When I open Connect to a Health Centre and search for the practice "&HEALTH_CENTRE&"
    And I open the practice overview in the patient view
    Then I should see the updated practice directory details "&PP_PRA_01_10_DIRECTORY_VERIFY&" in the patient view
    And I verify the practice fees "&PP_PRA_01_10_FEES_VERIFY&" on Book Appointment
