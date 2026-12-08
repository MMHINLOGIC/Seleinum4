Feature: Mobile_Help_And_Support_Footer_Scenarios

  # The Help and Support tile opens the practice portal page in Chrome. Each
  # scenario follows one footer entry and confirms the destination that Chrome
  # reports in its address bar.

  @MOBILE @Mobile_Help_Support @HAPPY_PATH_MOBILE @HP_HS_03_04
  Scenario: HP-HS-03.04 - Terms of Use footer link opens the Terms of Use page
    Given I am on the signed-in MMH Home screen for the Help and Support footer
    When I open the footer link "&HP_HS_FOOTER_TERMS_OF_USE_LABEL&"
    Then Chrome shows the footer destination "&HP_HS_FOOTER_TERMS_OF_USE_URL&"

  @MOBILE @Mobile_Help_Support @HAPPY_PATH_MOBILE @HP_HS_03_05
  Scenario: HP-HS-03.05 - Privacy Policy footer link opens the Privacy Policy page
    Given I am on the signed-in MMH Home screen for the Help and Support footer
    When I open the footer link "&HP_HS_FOOTER_PRIVACY_POLICY_LABEL&"
    Then Chrome shows the footer destination "&HP_HS_FOOTER_PRIVACY_POLICY_URL&"

  @MOBILE @Mobile_Help_Support @HAPPY_PATH_MOBILE @HP_HS_03_06
  Scenario: HP-HS-03.06 - Code of Conduct footer link is available
    Given I am on the signed-in MMH Home screen for the Help and Support footer
    When I open the Help and Support page footer
    Then the Help and Support footer lists the link "&HP_HS_FOOTER_CODE_OF_CONDUCT_LABEL&"

  @MOBILE @Mobile_Help_Support @HAPPY_PATH_MOBILE @HP_HS_03_07
  Scenario: HP-HS-03.07 - Security footer link opens the Security page
    Given I am on the signed-in MMH Home screen for the Help and Support footer
    When I open the footer link "&HP_HS_FOOTER_SECURITY_LABEL&"
    Then Chrome shows the footer destination "&HP_HS_FOOTER_SECURITY_URL&"

  @MOBILE @Mobile_Help_Support @HAPPY_PATH_MOBILE @HP_HS_03_08
  Scenario: HP-HS-03.08 - Copyright notice is shown in the footer
    Given I am on the signed-in MMH Home screen for the Help and Support footer
    When I open the Help and Support page footer
    Then the Help and Support footer shows the copyright notice "&HP_HS_FOOTER_COPYRIGHT_TEXT&"
