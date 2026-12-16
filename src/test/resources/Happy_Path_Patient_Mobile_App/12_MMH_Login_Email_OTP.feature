Feature: Mobile_App_Email_OTP_Login

  # HP-LOG-02.01 (Happy Path Checklist - Mobile, V9_3_2_FINAL):
  # "Log in with Email OTP (forced 2FA default)" - Existing user.
  # The OTP patient signs in with the portal credentials; the app MUST ask for
  # the emailed one-time code (a straight-to-Home outcome fails this case), the
  # fresh code is read from that patient's own inbox (never a fixed code), the
  # optional "Trust This Device" prompt is answered with the keep-untrusted
  # choice, and the dashboard is verified structurally.
  @MOBILE @HAPPY_PATH_MOBILE @Mobile_Login @HP_LOG_02_01
  Scenario: HP-LOG-02.01 - Log in with Email OTP (forced 2FA default) - existing user

    Given I am on MMH Login screen
    And I enter "&EMAIL_OTP_LOGIN&" and "&EMAIL_OTP_PASSWORD&" in login screen
    When I sign in and wait for the Two-Step Verification email screen
    Then the fresh verification code from the "&EMAIL_OTP_LOGIN&" mailbox is entered and verified
    And I answer Trust This Device with "&HP_LOG_TRUST_ANSWER&" if asked
    And I should see MMH Home screen
