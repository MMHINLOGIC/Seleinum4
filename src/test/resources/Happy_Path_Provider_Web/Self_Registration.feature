@WEB @SELF_REGISTRATION
Feature: Self Registration
  Source: PP-SSR-01.01 / PP-SSR-01.02 / PP-SSR-01.03 / PP-SSR-01.04 /
  PP-SSR-01.05 (Parent PP-SSR-01, Stage "16. Patient Self-Service Setup",
  Module "Self Registration", Scenario "Configure patient self-registration",
  variants "Copy Registration Link", "Copy Appointment Link",
  "Download QR Code & Unique Invite Code", "Enable self registration",
  "Disable self registration"; sheet "Happy Path Checklist" of
  config/excel/MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx,
  rows 371-375). Baseline "Verified - Team", priority P2.
  Integration points: Patient Portal sign-up, Easy Booking (HP-REG-01, HP-EB-03).
  Preconditions: Admin provider signed in (Background).

  COPY-LINK APPROACH (honest limitation): the clipboard itself cannot be
  asserted through the DOM. Each Copy step clicks the Copy control and then
  captures the link value the page exposes in the DOM (anchor href, falling
  back to input value / element text) and opens it in a new browser window.
  The destination assertion proves the link: the Registration Link must open
  the Express Registration page (PP-SSR-01.01) and the Appointment Link must
  open the location's Easy Booking page (PP-SSR-01.02). Opening these links
  is read-only navigation; no data is submitted.

  QR APPROACH (honest limitation): a QR image cannot be scanned by Selenium.
  PP-SSR-01.03 asserts the download-success indicator, the download-count
  increase and the Unique Invite Code display. The scan destination
  (Express Registration) is the same registration-link destination already
  asserted by PP-SSR-01.01 and is not re-asserted through a scan.

  MUTATION NOTE: PP-SSR-01.04 and PP-SSR-01.05 are live settings mutations
  (enable and disable self registration for the automation-owned health
  centre and location of "&PP_SSR_01_SETTINGS&"). PP-SSR-01.05 leaves self
  registration disabled; a re-enable is required before any later live
  patient sign-up run.

  LOCATOR BOUNDARY: the Setup Modules -> Self Registration navigation, the
  health centre and location selects, the copy controls and link containers,
  the QR download button, the download-count display, the invite-code
  display and the Yes and No self-registration radios are convention-based
  (mirroring the verified Angular Material patterns of the existing provider
  pages); no live session was available for DOM certification, so they remain
  execution-pending.

  Background:
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_SSR_01_01
  Scenario: PP-SSR-01.01 - Copy Registration Link
    Given As a Provider I am on HomePage and navigate to the Self Registration page
    When I select the health centre and location "&PP_SSR_01_SETTINGS&" in Self Registration
    And I copy the Registration Link and open it in the browser
    Then the Express Registration page must be displayed

  @PP_SSR_01_02
  Scenario: PP-SSR-01.02 - Copy Appointment Link
    Given As a Provider I am on HomePage and navigate to the Self Registration page
    When I select the health centre and location "&PP_SSR_01_SETTINGS&" in Self Registration
    And I copy the Appointment Link and open it in the browser
    Then the Easy Booking page of the location must be displayed

  @PP_SSR_01_03
  Scenario: PP-SSR-01.03 - Download QR Code & Unique Invite Code
    Given As a Provider I am on HomePage and navigate to the Self Registration page
    When I select the health centre and location "&PP_SSR_01_SETTINGS&" in Self Registration
    And I click the Download QR Code button
    Then the QR Code download must succeed and the download count must increase
    And the Unique Invite Code must be displayed

  @PP_SSR_01_04
  Scenario: PP-SSR-01.04 - Enable self registration
    Given As a Provider I am on HomePage and navigate to the Self Registration page
    When I select the health centre and location "&PP_SSR_01_SETTINGS&" in Self Registration
    And I click Edit and enable Self Registration Yes and click Save
    Then the Self Registration setting must be saved as Yes
    And As a user I am on Patient Portal login Page
    When I open the patient Sign Up and search for the location "&PP_SSR_01_SIGNUP_LOCATION&"
    Then the location must be offered at the patient sign-up

  @PP_SSR_01_05
  Scenario: PP-SSR-01.05 - Disable self registration
    Given As a Provider I am on HomePage and navigate to the Self Registration page
    When I select the health centre and location "&PP_SSR_01_SETTINGS&" in Self Registration
    And I click Edit and disable Self Registration with No and click Save
    Then the Self Registration setting must be saved as No
    And As a user I am on Patient Portal login Page
    When I open the patient Sign Up and search for the location "&PP_SSR_01_SIGNUP_LOCATION&"
    Then the location must not be offered at the patient sign-up
