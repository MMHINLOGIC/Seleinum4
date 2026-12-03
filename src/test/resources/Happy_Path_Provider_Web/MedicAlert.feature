@WEB @MEDICALERT
Feature: MedicAlert - Member lookup and administration (Provider)
  Source: MMH Provider Portal Happy Path Checklist V9.3.2 FINAL, rows 442-450,
  parent PP-MDA-01, Stage "18. MedicAlert (Provider)", Module "MedicAlert
  (Provider)", Scenario "MedicAlert member lookup and administration",
  baseline "Verified - Team", integration MedicAlert, priority P3, channel
  Web, patient link "-". Exact steps/expected embedded in
  docs/migration/batches/mda01/assignment.json:
    PP-MDA-01.01 (row 442) Search by MedicAlert number: MedicAlert ->
      Search Members -> MedicAlert number -> Search; Select reason to view.
      Expected: member record opens.
    PP-MDA-01.02 (row 443) Search by NHI: Search Members -> NHI -> Search.
      Expected: member found.
    PP-MDA-01.03 (row 444) Advanced search: name, age, DOB, gender, city,
      suburb. Expected: matching members.
    PP-MDA-01.04 (row 445) View member tabs: Allergies, Conditions,
      Transactions, Doctors, Emergency, Audit Trail, Incident Report ->
      sort and paginate. Expected: each tab's data shown.
    PP-MDA-01.05 (row 446) Add incident and view map: Incident Report ->
      Add Incident; View Map. Expected: incident saved; map shown.
    PP-MDA-01.06 (row 447) MT32 e-Referrals: MT32 e-Referrals -> grid ->
      Download Referral; PMS: send new referral -> check MMH.
      Expected: referral downloads; new PMS referral appears.
    PP-MDA-01.07 (row 448) CSV exports and reports: CSV exports & Reports ->
      dates -> New Enrolment (personal, emergency contacts, doctors,
      conditions, allergies, medications), New Sale, Donations ->
      Export to CSV. Expected: grids shown; CSVs download.
    PP-MDA-01.08 (row 449) MMH Activations and Audit Reports: MMH
      Activations; Audit Reports. Expected: activated members and login
      audit shown.
    PP-MDA-01.09 (row 450) Update member email: Update Email -> Member ID,
      email, new email -> Check -> Update.
      Expected: username/email updated.
  LIVE BOUNDARY: PP-MDA-01.05 (Add Incident) and PP-MDA-01.09 (Update member
  email) are live mutations against a real MedicAlert member record. They are
  authored only; execution requires an authorized automation-owned MedicAlert
  member fixture and never targets a pre-existing real member. The proposed
  data keys are left blank (NOT_VERIFIED) so the flows cannot run against
  fabricated member data.
  EXPORT BOUNDARY: PP-MDA-01.06 and PP-MDA-01.07 assert the suite's
  download-success indicator convention ("File downloaded successfully");
  no file-content assertion is fabricated because the UI does not expose one.
  LOCATOR BOUNDARY: no live DOM session was available during authoring; all
  locators are convention-based (Angular Material patterns of the sibling
  provider pages) and remain execution-pending live-DOM certification.

  Background: Provider login
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_MDA_01_01
  Scenario: PP-MDA-01.01 - Search by MedicAlert number
    Given As a Provider I am on HomePage and navigate to MedicAlert Search Members
    When I search members by MedicAlert number "&MDA01_MEMBER_NUMBER&"
    And I select the reason "&MDA01_VIEW_REASON&" to view the member
    Then the member record "&MDA01_MEMBER_VERIFY&" opens

  @PP_MDA_01_02
  Scenario: PP-MDA-01.02 - Search by NHI
    Given As a Provider I am on HomePage and navigate to MedicAlert Search Members
    When I search members by NHI "&MDA01_MEMBER_NHI&"
    Then the member "&MDA01_MEMBER_NHI&" is found in the search results

  @PP_MDA_01_03
  Scenario: PP-MDA-01.03 - Advanced search
    Given As a Provider I am on HomePage and navigate to MedicAlert Search Members
    When I open the Advanced search in MedicAlert
    And I enter the advanced search name "&MDA01_ADV_NAME&" and age "&MDA01_ADV_AGE&" and date of birth "&MDA01_ADV_DOB&" and gender "&MDA01_ADV_GENDER&" and city "&MDA01_ADV_CITY&" and suburb "&MDA01_ADV_SUBURB&" and search
    Then matching members are displayed in the advanced search results

  @PP_MDA_01_04
  Scenario: PP-MDA-01.04 - View member tabs
    Given As a Provider I am on HomePage and navigate to MedicAlert Search Members
    When I search members by MedicAlert number "&MDA01_MEMBER_NUMBER&"
    And I select the reason "&MDA01_VIEW_REASON&" to view the member
    Then the member record "&MDA01_MEMBER_VERIFY&" opens
    When I open the member tabs "&MDA01_MEMBER_TABS&" and sort and paginate each tab
    Then each member tab displays its data

  @PP_MDA_01_05
  Scenario: PP-MDA-01.05 - Add incident and view map
    Given As a Provider I am on HomePage and navigate to MedicAlert Search Members
    When I search members by MedicAlert number "&MDA01_MEMBER_NUMBER&"
    And I select the reason "&MDA01_VIEW_REASON&" to view the member
    Then the member record "&MDA01_MEMBER_VERIFY&" opens
    When I open the Incident Report tab and click Add Incident
    And I enter the incident description "&MDA01_INCIDENT_DESCRIPTION&" and save the incident
    Then the incident is saved successfully
    And I click View Map and the map is displayed

  @PP_MDA_01_06
  Scenario: PP-MDA-01.06 - MT32 e-Referrals
    Given As a Provider I am on HomePage and navigate to MT32 e-Referrals
    Then the e-Referrals grid is displayed
    When I download the referral "&MDA01_REFERRAL_DOWNLOAD&"
    Then the referral download success is displayed
    And the new PMS referral "&MDA01_PMS_REFERRAL_VERIFY&" appears in the e-Referrals grid

  @PP_MDA_01_07
  Scenario: PP-MDA-01.07 - CSV exports and reports
    Given As a Provider I am on HomePage and navigate to MedicAlert CSV Exports and Reports
    When I set the export dates from "&MDA01_EXPORT_FROM_DATE&" and to "&MDA01_EXPORT_TO_DATE&"
    And I open each report "&MDA01_EXPORT_REPORTS&" and its grid is displayed
    Then I export each report to CSV and the download success is displayed

  @PP_MDA_01_08
  Scenario: PP-MDA-01.08 - MMH Activations and Audit Reports
    Given As a Provider I am on HomePage and navigate to MedicAlert MMH Activations
    Then the activated members are displayed
    And I open the Audit Report in MedicAlert
    Then the login audit is displayed

  @PP_MDA_01_09
  Scenario: PP-MDA-01.09 - Update member email
    Given As a Provider I am on HomePage and navigate to MedicAlert Update Email
    When I enter the Member ID "&MDA01_UPDATE_MEMBER_ID&" and email "&MDA01_UPDATE_CURRENT_EMAIL&" and new email "&MDA01_UPDATE_NEW_EMAIL&" and click Check
    Then the member email is verified for update
    And I click Update and the member email is updated successfully
