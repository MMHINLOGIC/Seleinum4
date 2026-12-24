
Feature: MedicAlert - Member lookup and administration (Provider)


  @WEB @MEDICALERT @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &REPORT_ADMIN_EMAIL& | &REPORT_ADMIN_PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @MEDICALERT @PP-MDA-01.01
  Scenario: PP-MDA-01.01 - Search by MedicAlert number
    Given As a Provider I am on HomePage and navigate to MedicAlert Search Members
    When I search members by MedicAlert number "&MDA01_MEMBER_NUMBER&"
    And I select the reason "&MDA01_VIEW_REASON&" to view the member
    Then the member record "&MDA01_MEMBER_VERIFY&" opens

  @WEB @PROVIDER_HAPPY_PATH @MEDICALERT @PP-MDA-01.02
  Scenario: PP-MDA-01.02 - Search by NHI
    Given As a Provider I am on HomePage and navigate to MedicAlert Search Members
    When I search members by NHI "&MDA01_MEMBER_NHI&"
    Then the member "&MDA01_MEMBER_NHI&" is found in the search results

  # N/A (24-Dec-2026, user decision): PP-MDA-01.03 Advanced search - UAT 9.3.7 Search Members has no Advanced search
  # (only the Member identifier field with MedicAlert Number / NHI Number).
  # @WEB @PROVIDER_HAPPY_PATH @MEDICALERT @PP-MDA-01.03
  # Scenario: PP-MDA-01.03 - Advanced search
  #   Given As a Provider I am on HomePage and navigate to MedicAlert Search Members
  #   When I open the Advanced search in MedicAlert
  #   And I enter the advanced search name "&MDA01_ADV_NAME&" and age "&MDA01_ADV_AGE&" and date of birth "&MDA01_ADV_DOB&" and gender "&MDA01_ADV_GENDER&" and city "&MDA01_ADV_CITY&" and suburb "&MDA01_ADV_SUBURB&" and search
  #   Then matching members are displayed in the advanced search results

  @WEB @PROVIDER_HAPPY_PATH @MEDICALERT @PP-MDA-01.04
  Scenario: PP-MDA-01.04 - View member tabs
    Given As a Provider I am on HomePage and navigate to MedicAlert Search Members
    When I search members by MedicAlert number "&MDA01_MEMBER_NUMBER&"
    And I select the reason "&MDA01_VIEW_REASON&" to view the member
    Then the member record "&MDA01_MEMBER_VERIFY&" opens
    When I open the member tabs "&MDA01_MEMBER_TABS&" and sort and paginate each tab
    Then each member tab displays its data

  @WEB @PROVIDER_HAPPY_PATH @MEDICALERT @PP-MDA-01.05
  Scenario: PP-MDA-01.05 - Add incident and view map
    Given As a Provider I am on HomePage and navigate to MedicAlert Search Members
    When I search members by MedicAlert number "&MDA01_MEMBER_NUMBER&"
    And I select the reason "&MDA01_VIEW_REASON&" to view the member
    Then the member record "&MDA01_MEMBER_VERIFY&" opens
    When I open the Incident Report tab and click Add Incident
    And I enter the incident description "&MDA01_INCIDENT_DESCRIPTION&" and save the incident
    Then the incident is saved successfully
    # MANUAL (25-Dec-2026, user decision): UAT member page has no View Map button (only the address pin icon) - check the map manually.
    # And I click View Map and the map is displayed

  @WEB @PROVIDER_HAPPY_PATH @MEDICALERT @PP-MDA-01.06
  Scenario: PP-MDA-01.06 - MT32 e-Referrals
    Given As a Provider I am on HomePage and navigate to MT32 e-Referrals
    Then the e-Referrals grid is displayed
    When I download the referral "&MDA01_REFERRAL_DOWNLOAD&"
    Then the referral download success is displayed
    # MANUAL (24-Dec-2026, user decision): a new referral must be sent from a PMS (outside the portal) first.
    # And the new PMS referral "&MDA01_PMS_REFERRAL_VERIFY&" appears in the e-Referrals grid

  @WEB @PROVIDER_HAPPY_PATH @MEDICALERT @PP-MDA-01.07
  Scenario: PP-MDA-01.07 - CSV exports and reports
    Given As a Provider I am on HomePage and navigate to MedicAlert CSV Exports and Reports
    When I set the export dates from "&MDA01_EXPORT_FROM_DATE&" and to "&MDA01_EXPORT_TO_DATE&"
    And I open each report "&MDA01_EXPORT_REPORTS&" and its grid is displayed
    Then I export each report to CSV and the download success is displayed

  @WEB @PROVIDER_HAPPY_PATH @MEDICALERT @PP-MDA-01.08
  Scenario: PP-MDA-01.08 - MMH Activations and Audit Reports
    Given As a Provider I am on HomePage and navigate to MedicAlert MMH Activations
    Then the activated members are displayed
    And I open the Audit Report in MedicAlert
    Then the login audit is displayed

  # NEED LOGINS (25-Dec-2026, user decision): PP-MDA-01.09 - the Report Admin login Medic Alert menu has no Update Email.
  # @WEB @PROVIDER_HAPPY_PATH @MEDICALERT @PP-MDA-01.09
  # Scenario: PP-MDA-01.09 - Update member email
  #   Given As a Provider I am on HomePage and navigate to MedicAlert Update Email
  #   When I enter the Member ID "&MDA01_UPDATE_MEMBER_ID&" and email "&MDA01_UPDATE_CURRENT_EMAIL&" and new email "&MDA01_UPDATE_NEW_EMAIL&" and click Check
  #   Then the member email is verified for update
  #   And I click Update and the member email is updated successfully
