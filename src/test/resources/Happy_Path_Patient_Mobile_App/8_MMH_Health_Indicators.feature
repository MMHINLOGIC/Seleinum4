Feature: Mobile_Health_Indicators_Scenarios

  # HP-HI-01.01 variant "Summary view" (Stage 15, P3).
  #
  # Live observation on remoteemulator1 (MMH Android UAT build): the checklist's
  # "All / Active / Inactive" tabs do NOT exist in the mobile app. Health
  # Indicators opens an in-app category list (Physical Health, Mental health and
  # addictions, Heart health, Breathing); a category lists indicator cards with
  # the latest value and measured date; an indicator opens a summary with a
  # chart, Entries/About tabs, 30 Days / 90 Days / 1 Year period filters, an
  # Entry Type dropdown and a line/bar chart toggle. The real tabs, entry cards
  # and Entry Type filter are asserted below. PMS data is read-only here: no
  # indicator is added or modified.
  #
  # Stage-15 graph checks are excluded per user decision facts f185/f187
  # (2026-12-09): period chart rendering and the line/bar chart toggle are out
  # of scope, so the chart is not verified in this scenario.

  @MOBILE @HAPPY_PATH_MOBILE @Mobile_Health_Indicators @HP_HI_01_01
  Scenario: HP-HI-01.01 - View, add and chart health indicators (Summary view)
    Given I am on the signed-in MMH Home screen for health indicators
    When I open My Health Indicators from the Home screen showing categories "&HP_HI_CATEGORIES&"
    Then the Health Indicators screen lists the categories "&HP_HI_CATEGORIES&"
    When I open the "&HP_HI_SUMMARY_CATEGORY&" category and view the "&HP_HI_SUMMARY_INDICATOR&" summary
    Then the indicator summary verifies the "&HP_HI_ENTRY_TYPE_FILTERED&" entry filter
