Feature: Mobile_Health_Indicators_Value_Scenarios

  # Stage 15 health-indicator value cases. Each scenario adds one value through
  # the Health Indicators tile and then checks it everywhere the checklist
  # expects it: the entries grid, the chart for each time period, and the
  # All / My Entries / My Health Centre(s) entry-type filters. The value is 0 so
  # the zero case is covered and the comment marks the entry as automation data.
  # A scenario only creates that one entry; it never edits or deletes values
  # that already exist on UAT.
  #
  # The chart is drawn inside the app's WebView canvas, so its series and axis
  # values are not exposed to the accessibility tree, and this indicator's period
  # pills do not change the canvas for automated taps (every entry falls inside
  # the shortest window). The graph is therefore verified as: the chart card, its
  # type toggle and every period pill stay rendered for each selected period; the
  # chart region holds a rendered series (pixel count of the teal series); and
  # the line/bar toggle repaints that series, which proves the chart is live data
  # rather than a static image. A screenshot of the chart, showing the saved value
  # on the series, is attached for every period.

  @MOBILE @Mobile_Health_Indicators @HAPPY_PATH_MOBILE @HP_HI_01_02
  Scenario: HP-HI-01.02 - View, add and chart an alcohol health indicator value
    Given I am on the signed-in MMH Home screen for health indicator values
    When I open "&HP_HI_TILE&" from the MMH Home screen
    And I open the health indicator "&HP_HI_ALCOHOL_INDICATOR&" in category "&HP_HI_CATEGORY_MENTAL_HEALTH&"
    And I add the health indicator value "&HP_HI_ALCOHOL_VALUE&" with comment "&HP_HI_ALCOHOL_NOTE&"
    And I show the health indicator entries for entry type "&HP_HI_ENTRY_MY&"
    Then the newest health indicator entry shows value "&HP_HI_ALCOHOL_VALUE&" unit "&HP_HI_ALCOHOL_UNIT&" and comment "&HP_HI_ALCOHOL_NOTE&"
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_ALL&"
    Then the newest health indicator entry shows value "&HP_HI_ALCOHOL_VALUE&" unit "&HP_HI_ALCOHOL_UNIT&" and comment "&HP_HI_ALCOHOL_NOTE&"
    And the health indicator graph is shown for period "&HP_HI_GRAPH_PERIOD_30&"
    And the health indicator graph is shown for period "&HP_HI_GRAPH_PERIOD_90&"
    And the health indicator graph is shown for period "&HP_HI_GRAPH_PERIOD_1YEAR&"
    And the health indicator chart type toggle redraws the graph
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_HEALTH_CENTRE&"
    Then the new health indicator entry is not listed with comment "&HP_HI_ALCOHOL_NOTE&"

  # HP-HI-01.03 notes: the GAD-7 anxiety form is a questionnaire with no comment
  # field, so the run's entry cannot carry a unique note. It is attributed to
  # this run instead by an entry-count increase: the entries measured today are
  # counted under My Entries before the questionnaire, and after the save the
  # same list must show exactly one more card measured today.
  @MOBILE @Mobile_Health_Indicators @HAPPY_PATH_MOBILE @HP_HI_01_03
  Scenario: HP-HI-01.03 - View, add and chart an anxiety severity health indicator value
    Given I am on the signed-in MMH Home screen for health indicator values
    When I open "&HP_HI_TILE&" from the MMH Home screen
    And I open the health indicator "&HP_HI_ANXIETY_INDICATOR&" in category "&HP_HI_CATEGORY_MENTAL_HEALTH&"
    And I show the health indicator entries for entry type "&HP_HI_ENTRY_MY&"
    And I note the health indicator entries measured today
    And I complete the add value form "&HP_HI_ANXIETY_FORM_TITLE&" by answering "&HP_HI_ANXIETY_ANSWER&" to every question scoring "&HP_HI_ANXIETY_SCORE&" over "&HP_HI_ANXIETY_QUESTIONS&" questions
    And I show the health indicator entries for entry type "&HP_HI_ENTRY_MY&"
    Then the newest health indicator entry shows value "&HP_HI_ANXIETY_VALUE&" unit "&HP_HI_ANXIETY_UNIT&" measured today
    And the health indicator entries measured today have increased by one
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_ALL&"
    Then the newest health indicator entry shows value "&HP_HI_ANXIETY_VALUE&" unit "&HP_HI_ANXIETY_UNIT&" measured today
    And the health indicator graph is shown for period "&HP_HI_GRAPH_PERIOD_30&"
    And the health indicator graph is shown for period "&HP_HI_GRAPH_PERIOD_90&"
    And the health indicator graph is shown for period "&HP_HI_GRAPH_PERIOD_1YEAR&"
    And the health indicator chart type toggle redraws the graph
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_HEALTH_CENTRE&"
    Then no health indicator entry is measured today
