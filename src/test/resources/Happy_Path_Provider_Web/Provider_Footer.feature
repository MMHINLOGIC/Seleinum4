@WEB @PROVIDER_FOOTER
Feature: Logged-in provider portal footer links and copyright
  Source: PP-HLP-03.01 / PP-HLP-03.02 / PP-HLP-03.03 / PP-HLP-03.04 /
  PP-HLP-03.06 / PP-HLP-03.07 (Parent PP-HLP-03, Stage "21. Help, Content
  & Support", Module "Content & Footer", Scenario "Footer and content
  pages", sheet "Happy Path Checklist" of
  config/excel/MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx,
  rows 468-473; PP-HLP-03.05 is not part of this batch).
  Preconditions: provider signed in. This is the AUTHENTICATED portal
  footer, distinct from the login-page footer already covered by
  PP-ACT-02 (Login_Page.feature); no step here reuses or touches the
  login-page footer bindings.
  Each variant opens one footer link. The source expected result
  "Correct content shown; forms submit" is asserted as the destination
  page's expected content heading/text, plus - for the Support
  destination - the presence of its contact form ready for input.
  LIVE BOUNDARY: no support form is ever submitted in these scenarios.
  Form submission would send a live message outside the authorized
  scope; each scenario asserts the form is present and reachable only.
  LOCATOR BOUNDARY: no live DOM session was available during authoring
  (the logged-in portal requires two-step verification). The footer
  locators and link labels mirror the live-certified login-page footer
  pattern (footer.mainContent-footer, exact-label links, copyright p);
  they remain convention-based and execution-pending until certified
  against the logged-in portal DOM. Link labels are data-driven so a
  live certification can correct them without source changes.

  Background:
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_HLP_03_01
  Scenario: PP-HLP-03.01 - Footer Support
    When I open the provider portal footer link "&HLP03_SUPPORT_LINK_LABEL&"
    Then the provider portal footer destination matches "&HLP03_SUPPORT_URL&" and displays "&HLP03_SUPPORT_TEXT&"
    And the provider portal footer destination must present a ready support form without submitting it

  @PP_HLP_03_02
  Scenario: PP-HLP-03.02 - Footer FAQ
    When I open the provider portal footer link "&HLP03_FAQ_LINK_LABEL&"
    Then the provider portal footer destination matches "&HLP03_FAQ_URL&" and displays "&HLP03_FAQ_TEXT&"

  @PP_HLP_03_03
  Scenario: PP-HLP-03.03 - Footer Terms of Use
    When I open the provider portal footer link "&HLP03_TERMS_LINK_LABEL&"
    Then the provider portal footer destination matches "&HLP03_TERMS_URL&" and displays "&HLP03_TERMS_TEXT&"

  @PP_HLP_03_04
  Scenario: PP-HLP-03.04 - Footer Privacy Policy
    When I open the provider portal footer link "&HLP03_PRIVACY_LINK_LABEL&"
    Then the provider portal footer destination matches "&HLP03_PRIVACY_URL&" and displays "&HLP03_PRIVACY_TEXT&"

  @PP_HLP_03_06
  Scenario: PP-HLP-03.06 - Footer Security
    When I open the provider portal footer link "&HLP03_SECURITY_LINK_LABEL&"
    Then the provider portal footer destination matches "&HLP03_SECURITY_URL&" and displays "&HLP03_SECURITY_TEXT&"

  @PP_HLP_03_07
  Scenario: PP-HLP-03.07 - Footer Copyright
    # Mirrors the user-approved login-page clarification (PP-ACT-02.06):
    # the copyright notice is static footer text, not a link.
    Then the provider portal footer shows copyright "&HLP03_COPYRIGHT_TEXT&"
