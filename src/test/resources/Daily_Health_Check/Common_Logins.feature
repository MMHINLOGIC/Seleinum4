Feature: Common Logins

  @WEB @Mobile @Logins @Jenkins
  Scenario Template: Changing machines timezone

    Given I change Windows "<TimeZone>"

    Examples:
      | TimeZone                  |
      | New Zealand Standard Time |



  @WEB @Mobile @Logins @Jenkins @TC-016
  Scenario: User Successfully logs in to the EasyBooking MMH Portal.

    Given As a user I am on MMH Easy login Page
    When Verify Easy Booking Appointment Booking Page


  @WEB @Mobile @Logins @Jenkins @TC-005
  Scenario Template: User Successfully logs in to the Beating the Blues MMH Portal.

    Given As a user I am on MMH Beating the Blues login Page
    Then I should see user successfully logs in to the MMH BTB Dashboard Page
    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |



  @WEB @Mobile @Logins @Jenkins @TC-002
  Scenario Template: Existing user Log in with Authenticator App (Ask for a code every time (Authenticator App)) - OTP Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    And Microsoft Authenticator is configured
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    And I verify the Dashboard is displayed after login
    And I click Logout button and verify the successfully logged out popup

    Examples:
      | Email Address           | Password                 |
      | &AUTHENTICATOR_PATIENT& | &AUTHENTICATOR_PASSWORD& |


  @WEB @EmailOTP @Jenkins  @New_Happy_Path  @HP-LOG-02.01
  Scenario Template: User Successfully logs in using an OTP delivered by email.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    And Email OTP is configured
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    And I verify the Dashboard is displayed after login
    And I click Logout button and verify the successfully logged out popup

    Examples:
      | Email Address     | Password             | Trust Choice              |
      | &EMAIL_OTP_LOGIN& | &EMAIL_OTP_PASSWORD& | ASK FOR A CODE EVERY TIME |


  @WEB @Mobile @Logins  @Jenkins @TC-002
  Scenario Template: User Successfully logs in to the MMH Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password   |  |
      | &EMAIL&       | &PASSWORD& |  |


  @WEB @Mobile @Logins @Jenkins @TC-008 @TC-006 @TC-009
  Scenario: User Successfully Navigate to Help & Support Page and Verify the Chat Bot Actions

    Given As a user I am on HomePage
    And I Navigate to SeekMyHealth Page
    And I Navigate to Help and Support Module Page
