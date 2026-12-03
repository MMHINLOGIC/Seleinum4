@WEB @CARE_KIOSK
Feature: Care Kiosk setup
  Source: PP-SSR-06.01 / PP-SSR-06.02 (Parent PP-SSR-06, Stage
  "16. Patient Self-Service Setup", Module "Care Kiosk",
  Scenario "Care Kiosk setup", sheet "Happy Path Checklist" of
  config/excel/MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx,
  rows 402-403, priority P3, baseline "Verified - Team",
  integration "Patient Portal").
  Precondition: admin provider.
  Steps 06.01: Setup Modules -> Care Kiosk -> open; verify proper Kiosk
  Facility ID & Health Centre should mapped; Enable Kiosk toggle -> Save.
  Expected 06.01: Care Kiosk setup opens; Patient portal -> Care Kiosk
  Menu should display -> QR code should generated.
  Steps 06.02: Setup Modules -> Care Kiosk -> open; verify proper Kiosk
  Facility ID & Health Centre should mapped; Disable Kiosk toggle -> Save.
  Expected 06.02: Care Kiosk setup opens; Patient portal -> Care Kiosk
  Menu should not display.
  LIVE BOUNDARY: Enable and Disable are live Care Kiosk settings
  mutations of the logged-in provider's facility; they are saved to the
  application and are visible to patient-portal users. No cleanup is
  performed by these scenarios (the pair is self-cancelling when run in
  order: 06.01 enables, 06.02 disables).
  LOCATOR BOUNDARY: the Setup Modules -> Care Kiosk navigation, the
  facility-ID / health-centre mapping display, the Kiosk toggle and the
  patient-portal Care Kiosk menu / QR-code locators are convention-based
  (mirroring the verified Angular Material patterns of
  OnlinePaymentSettingsPage, SMSSettingsPage, RecallSettingPage,
  ConfigureServicesPage and the patient-view section of
  PracticeDirectoryPage); no live session was available for DOM
  certification, so they remain execution-pending.

  Background: Admin provider signed in to the Provider Portal
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_SSR_06_01
  Scenario: PP-SSR-06.01 - Enable Care Kiosk
    Given As a Provider I am on HomePage and navigate to the Care Kiosk setup page
    And I verify the Care Kiosk Facility ID is mapped with the health centre "&HEALTH_CENTRE&"
    When I enable the Care Kiosk toggle and click the Save button
    And As a user Launch the "&URL&"
    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD FOR DOCTOR&"
    And I click login button
    Then I should see user successfully logs in to the MMH portal
    Then I should see the Care Kiosk menu displayed with the QR code generated in the Patient portal

  @PP_SSR_06_02
  Scenario: PP-SSR-06.02 - Disable Care Kiosk
    Given As a Provider I am on HomePage and navigate to the Care Kiosk setup page
    And I verify the Care Kiosk Facility ID is mapped with the health centre "&HEALTH_CENTRE&"
    When I disable the Care Kiosk toggle and click the Save button
    And As a user Launch the "&URL&"
    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD FOR DOCTOR&"
    And I click login button
    Then I should see user successfully logs in to the MMH portal
    Then I should see the Care Kiosk menu not displayed in the Patient portal
