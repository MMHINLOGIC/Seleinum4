Feature: Mobile_Help_And_Support_Scenarios

  @MOBILE @Mobile_Help_Support @HAPPY_PATH_MOBILE @HP_HS_03_09
  Scenario: HP-HS-03.09 - Read Patient Support without signing in
    Given I am on MMH Login screen
    When I open Patient Support from the signed-out MMH screen
    Then the public support page "&HP_HS_SUPPORT_URL&" opens and, where browser content is exposed, displays content headed "&HP_HS_SUPPORT_HEADING&"

  # Checklist: Help and Support -> Access frequently asked questions -> open the categories,
  # search the content, play/pause/seek/fullscreen a video, go back.
  # Scope on the remote emulator: the Help and Support tile hands over to Chrome and the portal
  # page is verified from the Chrome address bar, because Chrome does not publish the rendered
  # page (webview context switch is rejected there). The FAQ entry is opened from the page's own
  # accessibility nodes. The category browsing, content search and video play/pause/seek/
  # fullscreen checks are NOT asserted here: they need DOM access that this remote Chrome does
  # not expose, so the scenario records that limitation instead of faking the result.
  @MOBILE @Mobile_Help_Support @HAPPY_PATH_MOBILE @HP_HS_03_01
  Scenario: HP-HS-03.01 - FAQs and videos from Help and Support
    Given the patient is on the authenticated MMH Home screen
    When I open the Help and Support page from the MMH Home screen
    Then the Help and Support page "&HP_HS_HELP_CENTRE_URL&" opens in Chrome
    When I open the page entry "&HP_HS_FAQ_MENU&" from the Help and Support page
    Then the FAQ page "&HP_HS_FAQ_URL&" opens in Chrome
