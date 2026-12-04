@WEB @DIAGNOSTIC
Feature: Live DOM diagnostics for locator certification
  Temporary diagnostic scenario: dumps the authenticated provider portal
  page sources to target/diag-*.html so convention-based locators can be
  certified against the real UAT DOM. Not a checklist testcase.

  Background:
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @DIAG_01
  Scenario: Dump provider home menu and Practice Directory page
    When I dump the current page source to "diag-home.html"
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I dump the current page source to "diag-practice-directory.html"

  @DIAG_02
  Scenario: Dump the Add Edit Staff area
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I click the Add Edit Staff link in the Practice Directory
    When I dump the current page source to "diag-add-edit-staff.html"

  @DIAG_04
  Scenario: Dump the Add Staff form and the T&Cs page raw
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I click the Add Edit Staff link in the Practice Directory
    When I dump the current page source to "diag-add-staff-form.html"
    When I open the Online Practice T&Cs menu without verifying the header
    When I dump the current page source to "diag-practice-terms.html"

  @DIAG_05
  Scenario: Dump the Payment Report page
    Given As a Provider I am on HomePage and navigate to the Payment Report page
    When I dump the current page source to "diag-payment-report.html"

  @DIAG_06
  Scenario: Dump the Practice Location picker popup
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I click the Add Edit Staff link in the Practice Directory
    When I click the Practice Location field in the Add Staff form
    When I dump the current page source to "diag-location-picker.html"

  @DIAG_07
  Scenario: Dump the Online Practice T&Cs page
    When I open the Online Practice T&Cs menu without verifying the header
    When I dump the current page source to "diag-practice-terms2.html"

  @DIAG_08
  Scenario: Dump the Online Practice T&Cs page via the anchor
    Given As a Provider I am on HomePage and navigate to Online Practice T&Cs
    When I dump the current page source to "diag-practice-terms3.html"

  @DIAG_09
  Scenario: Dump the T&Cs edit mode
    Given As a Provider I am on HomePage and navigate to Online Practice T&Cs
    When I select the health centre "&PRACTICE_TERMS_HEALTH_CENTRE&" and click Edit in the practice terms setup
    When I dump the current page source to "diag-terms-edit-mode.html"

  @DIAG_10
  Scenario: Dump the state right after the T&Cs Edit click
    Given As a Provider I am on HomePage and navigate to Online Practice T&Cs
    When I select the health centre "&PRACTICE_TERMS_HEALTH_CENTRE&" and click Edit without waiting for the editor
    When I dump the current page source to "diag-terms-after-edit-click.html"

  @DIAG_11
  Scenario: Dump the Add Staff form right after details entry
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I click Add Staff and enter the staff details "&PRACTICE_DIRECTORY_ADD_STAFF_DETAILS&"
    When I dump the current page source to "diag-add-staff-after-details.html"

  @DIAG_12
  Scenario: Dump the Self Registration page raw
    When I open the Self Registration menu without verifying the header
    When I dump the current page source to "diag-self-registration.html"

  @DIAG_13
  Scenario: Dump the Self Registration practice details
    When I open the Self Registration menu without verifying the header
    When I click the practice "&PRACTICE_TERMS_HEALTH_CENTRE&" on the Self Registration page
    When I dump the current page source to "diag-self-registration-practice.html"

  @DIAG_14
  Scenario: Dump the Self Registration location details
    When I open the Self Registration menu without verifying the header
    When I select the health centre and location "&PP_SSR_01_SETTINGS&" in Self Registration
    When I dump the current page source to "diag-self-registration-location.html"

  @DIAG_15
  Scenario: Dump the Manage Providers page
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    And As a Provider I am on HomePage and navigate to My Manage Providers page
    When I dump the current page source to "diag-manage-providers.html"

  @DIAG_16
  Scenario: Capture the patient login stall point
    Given As a user Launch the "&URL&"
    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD FOR DOCTOR&"
    When I attempt the patient login and dump the page to "diag-patient-login-stall.html"

  @DIAG_18
  Scenario: Dump the logged-in Support destination
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    When I open the provider portal footer link "&HLP03_SUPPORT_LINK_LABEL&"
    When I dump the current page source to "diag-support-destination.html"

  @DIAG_19
  Scenario: Dump the logged-in FAQ destination
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    When I open the provider portal footer link "&HLP03_FAQ_LINK_LABEL&"
    When I dump the current page source to "diag-faq-destination.html"

  @DIAG_20
  Scenario: Dump the Add Staff form state right before Save
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I click Add Staff and enter the staff details "&PRACTICE_DIRECTORY_ADD_STAFF_DETAILS&"
    And I select the staff languages "&PRACTICE_DIRECTORY_ADD_STAFF_LANGUAGES&" and locations "&PRACTICE_DIRECTORY_ADD_STAFF_LOCATIONS&"
    When I dump the current page source to "diag-add-staff-before-save.html"

  @DIAG_21
  Scenario: Dump the direct setup-online route state
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    When I dump the current page source to "diag-before-direct-route.html"
    When I navigate directly to the T and Cs route
    When I dump the current page source to "diag-direct-route-state.html"

  @DIAG_22
  Scenario: Alex provider login and Configure Services dump
    Given As a user Launch the "&URL&"
    And I enter "&ALEX_PROVIDER_EMAIL&" and "&ALEX_PROVIDER_PASSWORD&"
    When I attempt the patient login with otp "&ALEX_PROVIDER_OTP&" and dump the page to "diag-alex-login-otp.html"
    When I attempt to open the Configure Services page and dump it to "diag-configure-services.html"

  @DIAG_23
  Scenario: Alex provider login and staged Configure Services walk
    Given As a user Launch the "&URL&"
    And I enter "&ALEX_PROVIDER_EMAIL&" and "&ALEX_PROVIDER_PASSWORD&"
    When I attempt the patient login with otp "&ALEX_PROVIDER_OTP&" and dump the page to "diag23-login.html"
    When I walk the Configure Services path and dump each stage

  @DIAG_25
  Scenario: Alex provider login and health centre exploration on Appointment Settings
    Given As a user Launch the "&URL&"
    And I enter "&ALEX_PROVIDER_EMAIL&" and "&ALEX_PROVIDER_PASSWORD&"
    When I attempt the patient login with otp "&ALEX_PROVIDER_OTP&" and dump the page to "diag25-login.html"
    When I walk the Configure Services path and dump each stage
    When I explore the health centre selector and dump each option state

  @DIAG_26
  Scenario: Alex provider login, Rainbow health centre, Configure Services page dump
    Given As a user Launch the "&URL&"
    And I enter "&ALEX_PROVIDER_EMAIL&" and "&ALEX_PROVIDER_PASSWORD&"
    When I attempt the patient login with otp "&ALEX_PROVIDER_OTP&" and dump the page to "diag26-login.html"
    When I walk the Configure Services path and dump each stage
    When I select the "Rainbow Medical Centre" health centre and dump the Configure Services routes

  @DIAG_17
  Scenario: Try the patient login with the alternate OTP key
    Given As a user Launch the "&URL&"
    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD FOR DOCTOR&"
    When I attempt the patient login with otp "&OTP&" and dump the page to "diag-patient-login-alt-otp.html"
