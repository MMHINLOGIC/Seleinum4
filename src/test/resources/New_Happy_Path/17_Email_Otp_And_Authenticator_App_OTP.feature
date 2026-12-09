Feature: OTP

  @WEB @Mobile @OTP @HP-LOG-06.05
  Scenario Template: Existing user Log in with Email OTP (forced 2FA default) (Ask for a code every time (Authenticator App)) - OTP Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    And Microsoft Authenticator is configured
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address           | Password                 |  |
      | &AUTHENTICATOR_PATIENT& | &AUTHENTICATOR_PASSWORD& |  |


  @WEB @Mobile @OTP @HP-LOG-02.02
  Scenario Template: New user Log in with Email OTP (forced 2FA default) (Trust a device Authenticator App) - OTP Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    And Microsoft Authenticator is configured
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address           | Password                 |  |
      | &AUTHENTICATOR_PATIENT& | &AUTHENTICATOR_PASSWORD& |  |


  @WEB @Mobile @OTP @HP-LOG-07.02
  Scenario Template: Existing user Log in with Email OTP Switch to Authenticator App - OTP Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    And Microsoft Authenticator is configured
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password   |  |
      | &EMAIL&       | &PASSWORD& |  |


  @WEB @Mobile @OTP @HP-LOG-06.01
  Scenario Template: Existing user Log in with Email OTP  (Trust a device  Email OTP )

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    And Microsoft Authenticator is configured
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password   |  |
      | &EMAIL&       | &PASSWORD& |  |


  @WEB @EmailOTP @APPOINTMENTS @HAPPY_PATH @CodeCheck @HP-LOG-02.01
  Scenario Template: User Successfully logs in using an OTP delivered by email.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    And Email OTP is configured
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address       | Password               |  |
      | &EMAIL_OTP_LOGIN&   | &EMAIL_OTP_PASSWORD&   |  |




  @WEB @Mobile @OTP @HP-LOG-07.01
  Scenario Template: Existing user Log in with Authenticator App Switch to Switch to Email - OTP Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    And Microsoft Authenticator is configured
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password   |  |
      | &EMAIL&       | &PASSWORD& |  |

    @WEB @Mobile @OTP @HP-LOG-07.02
  Scenario Template: Existing user Log in with Email OTP Switch to Authenticator App - OTP Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    And Microsoft Authenticator is configured
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password   |  |
      | &EMAIL&       | &PASSWORD& |  |

