Feature: Provider login with two-step verification, trusted devices and verification method settings
  Checklist stage '2. Login & Two-Step Verification' (PP-LOG-02.01-.03, PP-LOG-03.01, .03, .04, .05, .07, .08, .10).
  Uses a dedicated two-step verification provider (&PROVIDER_2FA_EMAIL&), never the shared &EMAIL FOR DOCTOR&
  account, because the verification method is switched here. Run the scenarios in file order: the account starts
  with Email as its method, PP-LOG-02.02 / 03.08 switches it to the Authenticator App and PP-LOG-03.07 (last)
  switches it back to Email, so every run ends where it started.
  Every scenario starts with "As a user I am on MMH login Page", which clears the browser session (and therefore
  the trusted-device cookie of the previous scenario). Re-login inside a scenario keeps the cookies.

  @WEB @PROVIDER_TWO_STEP_VERIFICATION @PROVIDER_HAPPY_PATH @PP-LOG-02.01
  Scenario: PP-LOG-02.01 - New provider logs in with Email OTP (forced 2FA default) and lands on the Security page
    # Needs a newly activated provider (first login): &PROVIDER_2FA_NEW_USER_EMAIL& / &PROVIDER_2FA_NEW_USER_PASSWORD&.
    Given As a user I am on MMH login Page
    When the provider enters "&PROVIDER_2FA_NEW_USER_EMAIL&" and "&PROVIDER_2FA_NEW_USER_PASSWORD&" on the provider login page
    And the provider signs in with two-step verification and chooses "ASK FOR A CODE EVERY TIME"
    Then the provider verification code used at the last sign in was "Email"
    And the provider lands on the Two-Step Verification page after the first sign in

  @WEB @PROVIDER_TWO_STEP_VERIFICATION @PROVIDER_HAPPY_PATH @PP-LOG-03.01
  Scenario: PP-LOG-03.01 - Email OTP - Trust this device - OTP not asked on the trusted browser
    Given As a user I am on MMH login Page
    When the provider enters "&PROVIDER_2FA_EMAIL&" and "&PROVIDER_2FA_PASSWORD&" on the provider login page
    And the provider signs in with the "Email" verification code and chooses "TRUST THIS DEVICE"
    And the provider signs out of the provider portal
    Then signing in again as the provider with "&PROVIDER_2FA_EMAIL&" and "&PROVIDER_2FA_PASSWORD&" goes to the Dashboard without a verification code

  @WEB @PROVIDER_TWO_STEP_VERIFICATION @PROVIDER_HAPPY_PATH @PP-LOG-03.03
  Scenario: PP-LOG-03.03 - Revoke the trusted device - OTP asked again after revoke
    Given As a user I am on MMH login Page
    And the provider enters "&PROVIDER_2FA_EMAIL&" and "&PROVIDER_2FA_PASSWORD&" on the provider login page
    And the provider signs in with the "Email" verification code and chooses "TRUST THIS DEVICE"
    When the provider opens the Two-Step Verification settings from the header Profile menu
    And the provider revokes the current trusted device
    And the provider signs out of the provider portal
    Then signing in again as the provider with "&PROVIDER_2FA_EMAIL&" and "&PROVIDER_2FA_PASSWORD&" asks for the "Email" verification code

  # PP-LOG-02.02 (switch to the Authenticator App, scan the QR / confirm the app code, log out, log in with the app code)
  # and PP-LOG-03.08 (switch to Authenticator App verification, save, log out / log in) are the same flow.
  # The app used is the framework TOTP generator (cap.utilities.AuthenticatorApp) fed with the set-up key shown
  # next to the QR code; record "AuthenticatorApp (RFC 6238 TOTP)" as the app in the Evidence.
  @WEB @PROVIDER_TWO_STEP_VERIFICATION @PROVIDER_HAPPY_PATH @PP-LOG-02.02 @PP-LOG-03.08
  Scenario: PP-LOG-02.02 / PP-LOG-03.08 - Switch to the Authenticator App and log in with the app code
    Given As a user I am on MMH login Page
    And the provider enters "&PROVIDER_2FA_EMAIL&" and "&PROVIDER_2FA_PASSWORD&" on the provider login page
    And the provider signs in with the "Email" verification code and chooses "ASK FOR A CODE EVERY TIME"
    When the provider opens the Two-Step Verification settings from the header Profile menu
    And the provider switches the two-step verification method to "Authenticator App" and saves
    Then the provider Two-Step Verification settings show "Authenticator App" as the preferred method
    When the provider signs out of the provider portal
    Then signing in again as the provider with "&PROVIDER_2FA_EMAIL&" and "&PROVIDER_2FA_PASSWORD&" asks for the "Authenticator App" verification code

  @WEB @PROVIDER_TWO_STEP_VERIFICATION @PROVIDER_HAPPY_PATH @PP-LOG-03.04
  Scenario: PP-LOG-03.04 - Authenticator OTP - Trust this device - OTP not asked on the trusted browser
    Given As a user I am on MMH login Page
    When the provider enters "&PROVIDER_2FA_EMAIL&" and "&PROVIDER_2FA_PASSWORD&" on the provider login page
    And the provider signs in with the "Authenticator App" verification code and chooses "TRUST THIS DEVICE"
    And the provider signs out of the provider portal
    Then signing in again as the provider with "&PROVIDER_2FA_EMAIL&" and "&PROVIDER_2FA_PASSWORD&" goes to the Dashboard without a verification code

  @WEB @PROVIDER_TWO_STEP_VERIFICATION @PROVIDER_HAPPY_PATH @PP-LOG-03.05
  Scenario: PP-LOG-03.05 - Ask for a code every time (Authenticator App) - OTP asked again
    Given As a user I am on MMH login Page
    When the provider enters "&PROVIDER_2FA_EMAIL&" and "&PROVIDER_2FA_PASSWORD&" on the provider login page
    And the provider signs in with the "Authenticator App" verification code and chooses "ASK FOR A CODE EVERY TIME"
    And the provider signs out of the provider portal
    Then signing in again as the provider with "&PROVIDER_2FA_EMAIL&" and "&PROVIDER_2FA_PASSWORD&" asks for the "Authenticator App" verification code

  # PP-LOG-02.03 web part only: the Authenticator App is the method preferred on the web (set by PP-LOG-02.02).
  # Steps 2-3 (sign in on the MOBILE APP and enter the authenticator code there; mobile asks for the web-preferred
  # method) need the native app and are NOT automated by this web runner - see the SEC report.
  @WEB @PROVIDER_TWO_STEP_VERIFICATION @PROVIDER_HAPPY_PATH @PP-LOG-02.03
  Scenario: PP-LOG-02.03 - Authenticator App is the preferred method on the web (mobile app part manual)
    Given As a user I am on MMH login Page
    And the provider enters "&PROVIDER_2FA_EMAIL&" and "&PROVIDER_2FA_PASSWORD&" on the provider login page
    And the provider signs in with the "Authenticator App" verification code and chooses "ASK FOR A CODE EVERY TIME"
    When the provider opens the Two-Step Verification settings from the header Profile menu
    Then the provider Two-Step Verification settings show "Authenticator App" as the preferred method

  @WEB @PROVIDER_TWO_STEP_VERIFICATION @PROVIDER_HAPPY_PATH @PP-LOG-03.10
  Scenario: PP-LOG-03.10 - At least one verification method stays enabled
    Given As a user I am on MMH login Page
    And the provider enters "&PROVIDER_2FA_EMAIL&" and "&PROVIDER_2FA_PASSWORD&" on the provider login page
    And the provider signs in with two-step verification and chooses "ASK FOR A CODE EVERY TIME"
    When the provider opens the Two-Step Verification settings from the header Profile menu
    Then the provider cannot disable the last two-step verification method

  # Last scenario: switches the account back to Email, its starting method.
  @WEB @PROVIDER_TWO_STEP_VERIFICATION @PROVIDER_HAPPY_PATH @PP-LOG-03.07
  Scenario: PP-LOG-03.07 - Switch to Email verification - Email code requested and accepted at next login
    Given As a user I am on MMH login Page
    And the provider enters "&PROVIDER_2FA_EMAIL&" and "&PROVIDER_2FA_PASSWORD&" on the provider login page
    And the provider signs in with two-step verification and chooses "ASK FOR A CODE EVERY TIME"
    When the provider opens the Two-Step Verification settings from the header Profile menu
    And the provider switches the two-step verification method to "Email" and saves
    Then the provider Two-Step Verification settings show "Email" as the preferred method
    When the provider signs out of the provider portal
    Then signing in again as the provider with "&PROVIDER_2FA_EMAIL&" and "&PROVIDER_2FA_PASSWORD&" asks for the "Email" verification code
