Feature: OTP

  @WEB @EmailOTP  @New_Happy_Path  @HP-LOG-06.05
  Scenario Template: Existing user Log in with Authenticator App OTP - Ask for a code every time - OTP asked again on the same browser - OTP Module

    Given As a user I am on MMH login Page
    And Microsoft Authenticator is configured
    And I enter "<Email Address>" and "<Password>" on the login page
    When I sign in, complete the verification code and choose "<Trust Choice>"
    And the patient signs out of the portal
    Then signing in again with "<Email Address>" and "<Password>" asks for the "<Method>" verification code
    Examples:
      | Email Address           | Password                 | Trust Choice              | Method            |
      | &AUTHENTICATOR_PATIENT& | &AUTHENTICATOR_PASSWORD& | ASK FOR A CODE EVERY TIME | Authenticator App |


  @WEB @EmailOTP  @New_Happy_Path  @HP-LOG-02.01
  Scenario Template: User Successfully logs in using an OTP delivered by email.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    And Email OTP is configured
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address     | Password             | Trust Choice              |
      | &EMAIL_OTP_LOGIN& | &EMAIL_OTP_PASSWORD& | ASK FOR A CODE EVERY TIME |


  # Needs a newly activated patient (first login). Fill NEW_ACTIVATED_USER_EMAIL / NEW_ACTIVATED_USER_PASSWORD in testdata sheet 2 before running.
#  @WEB @EmailOTP  @New_Happy_Path  @HP-LOG-02.02
#  Scenario Template: New user Log in with Email OTP (forced 2FA default) - lands on the Security page - OTP Module
#
#    Given As a user I am on MMH login Page
#    And Email OTP is configured
#    And I enter "<Email Address>" and "<Password>" on the login page
#    When I sign in, complete the verification code and choose "<Trust Choice>"
#    Then the patient lands on the Security page to set up two-step verification
#    Examples:
#      | Email Address               | Password                       | Trust Choice              |
#      | &NEW_ACTIVATED_USER_EMAIL&  | &NEW_ACTIVATED_USER_PASSWORD&  | ASK FOR A CODE EVERY TIME |


  @WEB @Mobile @OTP @EmailOTP @New_Happy_Path @HP-LOG-06.01
  Scenario Template: Existing user Log in with Email OTP - Trust this device - OTP not asked on the trusted browser - OTP Module

    Given As a user I am on MMH login Page
    And Email OTP is configured
    And I enter "<Email Address>" and "<Password>" on the login page
    When I sign in, complete the verification code and choose "<Trust Choice>"
    And the patient signs out of the portal
    Then signing in again with "<Email Address>" and "<Password>" goes to the Dashboard without a verification code
    Examples:
      | Email Address     | Password             | Trust Choice      |
      | &EMAIL_OTP_LOGIN& | &EMAIL_OTP_PASSWORD& | TRUST THIS DEVICE |


  @WEB @EmailOTP  @New_Happy_Path  @HP-LOG-06.02
  Scenario Template: Existing user Log in with Email OTP - Ask for a code every time - OTP asked again on the same browser - OTP Module

    Given As a user I am on MMH login Page
    And Email OTP is configured
    And I enter "<Email Address>" and "<Password>" on the login page
    When I sign in, complete the verification code and choose "<Trust Choice>"
    And the patient signs out of the portal
    Then signing in again with "<Email Address>" and "<Password>" asks for the "<Method>" verification code
    Examples:
      | Email Address     | Password             | Trust Choice              | Method |
      | &EMAIL_OTP_LOGIN& | &EMAIL_OTP_PASSWORD& | ASK FOR A CODE EVERY TIME | Email  |


  @WEB @EmailOTP @TrustDeviceRevoke @New_Happy_Path
  Scenario Template: Existing user Trust this device - Dashboard displayed - Revoke the trusted device of this browser - OTP Module

    Given As a user I am on MMH login Page
    And <OTP Setup>
    And I enter "<Email Address>" and "<Password>" on the login page
    When I sign in, complete the verification code and choose "<Trust Choice>"
    Then the patient Dashboard page is displayed
    When the patient opens Two-Step Verification from the Profile menu
    Then the patient revokes the current trusted device
    Examples:
      | Email Address           | Password                 | Trust Choice      | OTP Setup                          |
      | &EMAIL_OTP_LOGIN&       | &EMAIL_OTP_PASSWORD&     | TRUST THIS DEVICE | Email OTP is configured            |
      | &AUTHENTICATOR_PATIENT& | &AUTHENTICATOR_PASSWORD& | TRUST THIS DEVICE | Microsoft Authenticator is configured |


  @WEB @EmailOTP  @New_Happy_Path  @HP-LOG-06.03
  Scenario Template: Existing user Trust a device and revoke it - OTP asked again after revoke - OTP Module

    Given As a user I am on MMH login Page
    And Email OTP is configured
    And I enter "<Email Address>" and "<Password>" on the login page
    And I sign in, complete the verification code and choose "<Trust Choice>"
    When the patient opens Security settings
    And the patient revokes the current trusted device
    And the patient signs out of the portal
    Then signing in again with "<Email Address>" and "<Password>" asks for the "<Method>" verification code
    Examples:
      | Email Address     | Password             | Trust Choice      | Method |
      | &EMAIL_OTP_LOGIN& | &EMAIL_OTP_PASSWORD& | TRUST THIS DEVICE | Email  |


  @WEB @EmailOTP  @New_Happy_Path  @HP-LOG-06.04
  Scenario Template: Existing user Log in with Authenticator App OTP - Trust this device - OTP not asked on the trusted browser - OTP Module

    Given As a user I am on MMH login Page
    And Microsoft Authenticator is configured
    And I enter "<Email Address>" and "<Password>" on the login page
    When I sign in, complete the verification code and choose "<Trust Choice>"
    And the patient signs out of the portal
    Then signing in again with "<Email Address>" and "<Password>" goes to the Dashboard without a verification code
    Examples:
      | Email Address           | Password                 | Trust Choice      |
      | &AUTHENTICATOR_PATIENT& | &AUTHENTICATOR_PASSWORD& | TRUST THIS DEVICE |


  # Run HP-LOG-07.02 before HP-LOG-07.01: 07.02 switches the Email OTP user to the Authenticator App (secret read from the set-up page),
  # 07.01 switches the same user back to Email, so the account ends as it started.
  @WEB @EmailOTP  @New_Happy_Path  @HP-LOG-07.02
  Scenario Template: Existing user Switch verification method from Email to Authenticator App in Security settings - OTP Module

    Given As a user I am on MMH login Page
    And Email OTP is configured
    And I enter "<Email Address>" and "<Password>" on the login page
    And I sign in, complete the verification code and choose "<Trust Choice>"
    When the patient opens Security settings
    And the patient switches the verification method to "<Method>"
    And the patient signs out of the portal
    Then signing in again with "<Email Address>" and "<Password>" asks for the "<Method>" verification code
    Examples:
      | Email Address     | Password             | Trust Choice              | Method            |
      | &EMAIL_OTP_LOGIN& | &EMAIL_OTP_PASSWORD& | ASK FOR A CODE EVERY TIME | Authenticator App |


  @WEB @EmailOTP  @New_Happy_Path  @HP-LOG-07.01
  Scenario Template: Existing user Switch verification method from Authenticator App to Email in Security settings - OTP Module

    Given As a user I am on MMH login Page
    And Email OTP is configured
    And I enter "<Email Address>" and "<Password>" on the login page
    And I sign in, complete the verification code and choose "<Trust Choice>"
    When the patient opens Security settings
    And the patient switches the verification method to "<Method>"
    And the patient signs out of the portal
    Then signing in again with "<Email Address>" and "<Password>" asks for the "<Method>" verification code
    Examples:
      | Email Address     | Password             | Trust Choice              | Method |
      | &EMAIL_OTP_LOGIN& | &EMAIL_OTP_PASSWORD& | ASK FOR A CODE EVERY TIME | Email  |
