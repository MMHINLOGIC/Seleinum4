
Feature: Logged-in provider portal footer links and copyright


  # PP-ACT-02.02 is a login-page (signed-out) footer link, so it runs before the sign in below.
  # "As a user I am on MMH login Page" clears the browser session; @LOGIN_PAGE makes the After hook
  # close the opened destination window and refocus the login window.
  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH @LOGIN_PAGE @PP-ACT-02.02
  Scenario: PP-ACT-02.02 - Login page footer Business Terms & Conditions
    Given As a user I am on MMH login Page
    And the provider login footer is opened using "&URL&"
    When I open provider login footer link "Business Terms & Conditions"
    Then the provider login footer destination matches "&LOGIN_PAGE_BUSINESS_TERMS_URL&" and displays "&LOGIN_PAGE_BUSINESS_TERMS_TEXT&"

  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH @PP-LOG-01.01 @PP-LOG-01.02
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH @PP-ACT-02.05 @PP-HLP-03.01
  Scenario: PP-HLP-03.01 - Footer Support
    When I open the provider portal footer link "&HLP03_SUPPORT_LINK_LABEL&"
    Then the provider portal footer destination matches "&HLP03_SUPPORT_URL&" and displays "&HLP03_SUPPORT_TEXT&"
    And the provider portal footer destination must present a ready support form without submitting it

  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH @PP-HLP-03.02
  Scenario: PP-HLP-03.02 - Footer FAQ
    When I open the provider portal footer link "&HLP03_FAQ_LINK_LABEL&"
    Then the provider portal footer destination matches "&HLP03_FAQ_URL&" and displays "&HLP03_FAQ_TEXT&"

  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH @PP-ACT-02.01 @PP-HLP-03.03
  Scenario: PP-HLP-03.03 - Footer Terms of Use
    When I open the provider portal footer link "&HLP03_TERMS_LINK_LABEL&"
    Then the provider portal footer destination matches "&HLP03_TERMS_URL&" and displays "&HLP03_TERMS_TEXT&"

  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH @PP-ACT-02.03 @PP-HLP-03.04
  Scenario: PP-HLP-03.04 - Footer Privacy Policy
    When I open the provider portal footer link "&HLP03_PRIVACY_LINK_LABEL&"
    Then the provider portal footer destination matches "&HLP03_PRIVACY_URL&" and displays "&HLP03_PRIVACY_TEXT&"

  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH @PP-ACT-02.04 @PP-HLP-03.06
  Scenario: PP-HLP-03.06 - Footer Security
    When I open the provider portal footer link "&HLP03_SECURITY_LINK_LABEL&"
    Then the provider portal footer destination matches "&HLP03_SECURITY_URL&" and displays "&HLP03_SECURITY_TEXT&"

  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH @PP-ACT-02.06 @PP-HLP-03.07
  Scenario: PP-HLP-03.07 - Footer Copyright
    # Mirrors the user-approved login-page clarification (PP-ACT-02.06):
    # the copyright notice is static footer text, not a link.
    Then the provider portal footer shows copyright "&HLP03_COPYRIGHT_TEXT&"
