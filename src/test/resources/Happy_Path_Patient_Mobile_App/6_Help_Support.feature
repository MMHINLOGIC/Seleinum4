Feature: Mobile_Help_And_Support_Scenarios

  @MOBILE @Mobile_Help_Support @HAPPY_PATH_MOBILE @HP_HS_03_09
  Scenario: HP-HS-03.09 - Read Patient Support without signing in
    Given I am on MMH Login screen
    When I open Patient Support from the signed-out MMH screen
    Then the public support page "&HP_HS_SUPPORT_URL&" opens and, where browser content is exposed, displays content headed "&HP_HS_SUPPORT_HEADING&"


  @MOBILE @Mobile_Help_Support @HAPPY_PATH_MOBILE @HP_HS_03_01
  Scenario: HP-HS-03.01 - FAQs and videos from Help and Support
    Given the patient is on the authenticated MMH Home screen
    When I open the Help and Support page from the MMH Home screen
    Then the Help and Support page "&HP_HS_HELP_CENTRE_URL&" opens in Chrome
    When I open the page entry "&HP_HS_FAQ_MENU&" from the Help and Support page
    Then the FAQ page "&HP_HS_FAQ_URL&" opens in Chrome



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
  Scenario: HP-HS-03.06 - Terms of Use page opens the Code of Conduct page
    Given I am on the signed-in MMH Home screen for the Help and Support footer
    When I open the footer link "&HP_HS_FOOTER_TERMS_OF_USE_LABEL&"
    Then Chrome shows the footer destination "&HP_HS_FOOTER_TERMS_OF_USE_URL&"
    When I follow the link "&HP_HS_FOOTER_CODE_OF_CONDUCT_LABEL&" on the open page
    Then Chrome shows the footer destination "&HP_HS_FOOTER_CODE_OF_CONDUCT_URL&"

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

  @MOBILE @Mobile_Help_Support @HAPPY_PATH_MOBILE @HP_HS_03_02
  Scenario: HP-HS-03.02 - Support footer link opens the Support page
    Given I am on the signed-in MMH Home screen for the Help and Support footer
    When I open the footer link "&HP_HS_FOOTER_SUPPORT_LABEL&"
    Then Chrome shows the footer destination "&HP_HS_FOOTER_SUPPORT_URL&"

  @MOBILE @Mobile_Help_Support @HAPPY_PATH_MOBILE @HP_HS_03_03
  Scenario: HP-HS-03.03 - FAQ footer link opens the FAQ page
    Given I am on the signed-in MMH Home screen for the Help and Support footer
    When I open the footer link "&HP_HS_FOOTER_FAQ_LABEL&"
    Then Chrome shows the footer destination "&HP_HS_FOOTER_FAQ_URL&"
