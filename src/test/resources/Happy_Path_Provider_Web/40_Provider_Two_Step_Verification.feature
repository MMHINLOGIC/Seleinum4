Feature: Provider login with two-step verification, trusted devices and verification method settings
  Checklist stage '2. Login & Two-Step Verification' (PP-LOG-01.01, 01.02, 02.02, 03.01-.05).
  Logins (Happy_Path_Provider_Web test data):
    Scenario 1-2 : &EMAIL& / &PASSWORD&, fixed code &PROVIDER_OTP&
    Email OTP    : &PROVIDER_EMAIL_OTP_EMAIL& / &PROVIDER_EMAIL_OTP_PASSWORD&, code read from that mailbox with &PROVIDER_EMAIL_SECERT_KEY&
    Authenticator: &PROVIDER_AUTHENTICATOR_EMAIL& / &PROVIDER_AUTHENTICATOR_PASSWORD&, code generated from &PROVIDER_AUTHENTICATOR_SECRECT_KEY&
  Every scenario starts with "the provider is on the MMH login page with a cleared browser session" (cookies, local and session storage cleared, so
  the trusted-device mark of the previous scenario is gone). Re-login inside a scenario keeps the cookies.

  @WEB @PROVIDER_TWO_STEP_VERIFICATION @PROVIDER_HAPPY_PATH @PP-LOG-01.02
  Scenario: 1 - Provider login using the hard-coded OTP (entered only if asked) - Ask for a code every time - Dashboard shown
    Given the provider is on the MMH login page with a cleared browser session
    And the provider verification code is the fixed code "&PROVIDER_OTP&"
    When the provider enters "&EMAIL&" and "&PASSWORD&" on the provider login page
    And the provider signs in with two-step verification and chooses "ASK FOR A CODE EVERY TIME"
    When the provider signs out of the provider portal
    Then signing in again as the provider with "&EMAIL&" and "&PASSWORD&" enters the verification code if asked and goes to the Dashboard

  @WEB @PROVIDER_TWO_STEP_VERIFICATION @PROVIDER_HAPPY_PATH @PP-LOG-01.01
  Scenario: 2 - Provider login without OTP - goes directly to the Dashboard
    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "&EMAIL&" and "&PASSWORD&" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device

  @WEB @PROVIDER_TWO_STEP_VERIFICATION @PROVIDER_HAPPY_PATH @PP-LOG-03.02
  Scenario: 3 - Provider login using Email OTP - Ask for a code every time - OTP asked again
    Given the provider is on the MMH login page with a cleared browser session
    And the provider Email verification code is read from the mailbox "&PROVIDER_EMAIL_OTP_EMAIL&" with the key "&PROVIDER_EMAIL_SECERT_KEY&"
    When the provider enters "&PROVIDER_EMAIL_OTP_EMAIL&" and "&PROVIDER_EMAIL_OTP_PASSWORD&" on the provider login page
    And the provider signs in with the "Email" verification code and chooses "ASK FOR A CODE EVERY TIME"
    And the provider signs out of the provider portal
    Then signing in again as the provider with "&PROVIDER_EMAIL_OTP_EMAIL&" and "&PROVIDER_EMAIL_OTP_PASSWORD&" asks for the "Email" verification code

  @WEB @PROVIDER_TWO_STEP_VERIFICATION @PROVIDER_HAPPY_PATH @PP-LOG-02.02 @PP-LOG-03.05
  Scenario: 4 - Provider login using Authenticator OTP - Ask for a code every time - OTP asked again
    Given the provider is on the MMH login page with a cleared browser session
    And the provider Authenticator App code is generated from the secret key "&PROVIDER_AUTHENTICATOR_SECRECT_KEY&"
    When the provider enters "&PROVIDER_AUTHENTICATOR_EMAIL&" and "&PROVIDER_AUTHENTICATOR_PASSWORD&" on the provider login page
    And the provider signs in with the "Authenticator App" verification code and chooses "ASK FOR A CODE EVERY TIME"
    And the provider signs out of the provider portal
    Then signing in again as the provider with "&PROVIDER_AUTHENTICATOR_EMAIL&" and "&PROVIDER_AUTHENTICATOR_PASSWORD&" asks for the "Authenticator App" verification code

  @WEB @PROVIDER_TWO_STEP_VERIFICATION @PROVIDER_HAPPY_PATH @PP-LOG-03.01
  Scenario: 5 - Provider login using Email OTP - Trust this device - OTP not asked on the trusted browser
    Given the provider is on the MMH login page with a cleared browser session
    And the provider Email verification code is read from the mailbox "&PROVIDER_EMAIL_OTP_EMAIL&" with the key "&PROVIDER_EMAIL_SECERT_KEY&"
    When the provider enters "&PROVIDER_EMAIL_OTP_EMAIL&" and "&PROVIDER_EMAIL_OTP_PASSWORD&" on the provider login page
    And the provider signs in with the "Email" verification code and chooses "TRUST THIS DEVICE"
    And the provider signs out of the provider portal
    Then signing in again as the provider with "&PROVIDER_EMAIL_OTP_EMAIL&" and "&PROVIDER_EMAIL_OTP_PASSWORD&" goes to the Dashboard without a verification code

  @WEB @PROVIDER_TWO_STEP_VERIFICATION @PROVIDER_HAPPY_PATH @PP-LOG-03.04
  Scenario: 6 - Provider login using Authenticator OTP - Trust this device - OTP not asked on the trusted browser
    Given the provider is on the MMH login page with a cleared browser session
    And the provider Authenticator App code is generated from the secret key "&PROVIDER_AUTHENTICATOR_SECRECT_KEY&"
    When the provider enters "&PROVIDER_AUTHENTICATOR_EMAIL&" and "&PROVIDER_AUTHENTICATOR_PASSWORD&" on the provider login page
    And the provider signs in with the "Authenticator App" verification code and chooses "TRUST THIS DEVICE"
    And the provider signs out of the provider portal
    Then signing in again as the provider with "&PROVIDER_AUTHENTICATOR_EMAIL&" and "&PROVIDER_AUTHENTICATOR_PASSWORD&" goes to the Dashboard without a verification code

  @WEB @PROVIDER_TWO_STEP_VERIFICATION @PROVIDER_HAPPY_PATH @PP-LOG-03.03
  Scenario: 7 - Revoke the trusted device of this browser - Email OTP login and Authenticator login - OTP asked again after revoke
#   The browser may already be trusted (scenario 5 / 6): the first sign in enters the code only if asked and trusts the device.
#   Login 1: Email OTP
    Given the provider is on the MMH login page with a cleared browser session
    And the provider Email verification code is read from the mailbox "&PROVIDER_EMAIL_OTP_EMAIL&" with the key "&PROVIDER_EMAIL_SECERT_KEY&"
    And the provider enters "&PROVIDER_EMAIL_OTP_EMAIL&" and "&PROVIDER_EMAIL_OTP_PASSWORD&" on the provider login page
    And the provider signs in with two-step verification and chooses "TRUST THIS DEVICE"
    When the provider opens the Two-Step Verification settings from the header Profile menu
    And the provider revokes the current trusted device
    And the provider signs out of the provider portal
    Then signing in again as the provider with "&PROVIDER_EMAIL_OTP_EMAIL&" and "&PROVIDER_EMAIL_OTP_PASSWORD&" asks for the "Email" verification code
    And the provider signs out of the provider portal
#   Login 2: Authenticator OTP
    Given the provider is on the MMH login page with a cleared browser session
    And the provider Authenticator App code is generated from the secret key "&PROVIDER_AUTHENTICATOR_SECRECT_KEY&"
    And the provider enters "&PROVIDER_AUTHENTICATOR_EMAIL&" and "&PROVIDER_AUTHENTICATOR_PASSWORD&" on the provider login page
    And the provider signs in with two-step verification and chooses "TRUST THIS DEVICE"
    When the provider opens the Two-Step Verification settings from the header Profile menu
    And the provider revokes the current trusted device
    And the provider signs out of the provider portal
    Then signing in again as the provider with "&PROVIDER_AUTHENTICATOR_EMAIL&" and "&PROVIDER_AUTHENTICATOR_PASSWORD&" asks for the "Authenticator App" verification code

# Not in the new scenario list: switching the verification method (PP-LOG-03.07 / 03.08) would change the method of
# the dedicated Email OTP / Authenticator logins above, and PP-LOG-02.01 needs a brand-new provider account.
#  @WEB @PROVIDER_TWO_STEP_VERIFICATION @PROVIDER_HAPPY_PATH @PP-LOG-02.01
#  Scenario: PP-LOG-02.01 - New provider logs in with Email OTP (forced 2FA default) and lands on the Security page
#    Given As a user I am on MMH login Page
#    When the provider enters "&PROVIDER_2FA_NEW_USER_EMAIL&" and "&PROVIDER_2FA_NEW_USER_PASSWORD&" on the provider login page
#    And the provider signs in with two-step verification and chooses "ASK FOR A CODE EVERY TIME"
#    Then the provider verification code used at the last sign in was "Email"
#    And the provider lands on the Two-Step Verification page after the first sign in
#
#  @WEB @PROVIDER_TWO_STEP_VERIFICATION @PROVIDER_HAPPY_PATH @PP-LOG-02.02 @PP-LOG-03.08
#  Scenario: PP-LOG-02.02 / PP-LOG-03.08 - Switch to the Authenticator App and log in with the app code
#    Given As a user I am on MMH login Page
#    And the provider enters "&PROVIDER_AUTHENTICATOR_EMAIL&" and "&PROVIDER_AUTHENTICATOR_PASSWORD&" on the provider login page
#    And the provider signs in with the "Email" verification code and chooses "ASK FOR A CODE EVERY TIME"
#    When the provider opens the Two-Step Verification settings from the header Profile menu
#    And the provider switches the two-step verification method to "Authenticator App" and saves
#    Then the provider Two-Step Verification settings show "Authenticator App" as the preferred method
#    When the provider signs out of the provider portal
#    Then signing in again as the provider with "&PROVIDER_AUTHENTICATOR_EMAIL&" and "&PROVIDER_AUTHENTICATOR_PASSWORD&" asks for the "Authenticator App" verification code
#
#  @WEB @PROVIDER_TWO_STEP_VERIFICATION @PROVIDER_HAPPY_PATH @PP-LOG-03.07
#  Scenario: PP-LOG-03.07 - Switch to Email verification - Email code requested and accepted at next login
#    Given As a user I am on MMH login Page
#    And the provider enters "&PROVIDER_2FA_EMAIL&" and "&PROVIDER_2FA_PASSWORD&" on the provider login page
#    And the provider signs in with two-step verification and chooses "ASK FOR A CODE EVERY TIME"
#    When the provider opens the Two-Step Verification settings from the header Profile menu
#    And the provider switches the two-step verification method to "Email" and saves
#    Then the provider Two-Step Verification settings show "Email" as the preferred method
#    When the provider signs out of the provider portal
#    Then signing in again as the provider with "&PROVIDER_2FA_EMAIL&" and "&PROVIDER_2FA_PASSWORD&" asks for the "Email" verification code
