Feature: Mobile_Help_And_Support_Scenarios

  @MOBILE @Mobile_Help_Support @HAPPY_PATH_MOBILE @HP_HS_03_09
  Scenario: HP-HS-03.09 - Read Patient Support without signing in
    When I open Patient Support from the signed-out MMH screen
    Then the public support page "&HP_HS_SUPPORT_URL&" displays content headed "&HP_HS_SUPPORT_HEADING&"
