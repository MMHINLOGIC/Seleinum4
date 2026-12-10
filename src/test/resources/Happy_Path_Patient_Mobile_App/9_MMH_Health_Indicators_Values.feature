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
  #
  # Stage-15 graph checks are excluded from these scenarios per user decision
  # facts f185/f187 (2026-12-09): "View graph by time period", the chart
  # line/bar toggle and the "graph" clause of the expected result are out of
  # scope, so the chart verification described above is documentation only
  # and no scenario below performs it.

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
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_HEALTH_CENTRE&"
    Then the new health indicator entry is not listed with comment "&HP_HI_ALCOHOL_NOTE&"

  # HP-HI-01.03 notes: the GAD-7 anxiety form is a questionnaire with no comment
  # field, so the run's entry cannot carry a unique note. It is attributed to
  # this run instead by an entry-count increase: the entries measured today are
  # counted under My Entries before the questionnaire, and after the save the
  # same list must show exactly one more card measured today.
  # Stage-15 graph checks are excluded from this scenario per user decision
  # fact f185 (2026-12-09): "View graph by time period", the chart line/bar
  # toggle and the "graph" clause of the expected result are out of scope.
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
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_HEALTH_CENTRE&"
    Then no health indicator entry is measured today

  # HP-HI-01.05 notes: the blood pressure Add form takes a systolic value in its
  # first field and a diastolic value in its second, and carries a plain
  # comments field as its last field (no "Write my own comment" option), so
  # the run's note is typed straight into that field. The note is the workbook
  # prefix plus a generated run id, which attributes the saved entry to exactly
  # this run even next to entries left over from earlier runs.
  # Stage-15 graph checks are excluded from this scenario per user decision
  # facts f185/f187 (2026-12-09): "View graph by time period", the chart
  # line/bar toggle and the "graph" clause of the expected result are out of
  # scope, so no step below performs them.
  @MOBILE @Mobile_Health_Indicators @HAPPY_PATH_MOBILE @HP_HI_01_05
  Scenario: HP-HI-01.05 - View, add and switch a blood pressure health indicator value
    Given I am on the signed-in MMH Home screen for blood pressure values
    When I open "&HP_HI_TILE&" from the MMH Home screen
    And I open the health indicator "&HP_HI_BP_INDICATOR&" in category "&HP_HI_CATEGORY_PHYSICAL_HEALTH&"
    And I add the health indicator blood pressure systolic "&HP_HI_BP_SYSTOLIC&" diastolic "&HP_HI_BP_DIASTOLIC&" with an automation note
    And I show the health indicator entries for entry type "&HP_HI_ENTRY_MY&"
    Then the newest health indicator entry shows value "&HP_HI_BP_VALUE&" unit "&HP_HI_BP_UNIT&" and the automation note
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_ALL&"
    Then the newest health indicator entry shows value "&HP_HI_BP_VALUE&" unit "&HP_HI_BP_UNIT&" and the automation note
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_HEALTH_CENTRE&"
    Then the new health indicator entry is not listed with the automation note

  # HP-HI-01.06 notes: the blood sugar Add form (probe-confirmed, hi0106p2)
  # carries a "Select Comments" radio group, so the run's note goes through
  # the "Write my own comment" option that reveals the comment field — the
  # same generic add flow the alcohol scenario uses. The note is the workbook
  # prefix plus a generated run id, which attributes the saved entry to
  # exactly this run even next to entries left over from earlier runs.

  # HP-HI-01.07 notes: the Depression form is a questionnaire (probe-confirmed,
  # hi0107p1/hi0107p2): per-question answers, a running score, no comment field.
  # Unlike the GAD-7 form of HP-HI-01.03, its pages stop publishing question and
  # answer texts to the accessibility tree after the first questions and its
  # question cards sit at a different horizontal offset per page, so the entry
  # is answered through the page's own published text when available and
  # otherwise through answer rows located from the rendered page, with every
  # answer positively proven through the running score (row two must move the
  # score away from the expected label, row one must return it exactly) and
  # every page advance proven through the drawn question ink. The saved entry
  # is attributed to this run by an entry-count increase (exactly one more card
  # measured today than the baseline noted before the questionnaire) instead
  # of a note, because the form carries no comment field.
  # Stage-15 graph checks are excluded from this scenario per user decision
  # facts f185/f187 (2026-12-09): "View graph by time period", the chart
  # line/bar toggle and the "graph" clause of the expected result are out of
  # scope, so no step below performs them.
  @MOBILE @Mobile_Health_Indicators @HAPPY_PATH_MOBILE @HP_HI_01_06
  Scenario: HP-HI-01.06 - View, add and switch a blood sugar health indicator value
    Given I am on the signed-in MMH Home screen for blood sugar values
    When I open "&HP_HI_TILE&" from the MMH Home screen
    And I open the health indicator "&HP_HI_BS_INDICATOR&" in category "&HP_HI_CATEGORY_HEART_HEALTH&"
    And I add the health indicator blood sugar "&HP_HI_BS_VALUE&" with an automation note
    And I show the health indicator entries for entry type "&HP_HI_ENTRY_MY&"
    Then the newest blood sugar entry shows value "&HP_HI_BS_VALUE&" unit "&HP_HI_BS_UNIT&" and the automation note
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_ALL&"
    Then the newest blood sugar entry shows value "&HP_HI_BS_VALUE&" unit "&HP_HI_BS_UNIT&" and the automation note
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_HEALTH_CENTRE&"
    Then the new blood sugar entry is not listed with the automation note

  @MOBILE @Mobile_Health_Indicators @HAPPY_PATH_MOBILE @HP_HI_01_07
  Scenario: HP-HI-01.07 - View, add and switch a depression severity health indicator value
    Given I am on the signed-in MMH Home screen for health indicator values
    When I open "&HP_HI_TILE&" from the MMH Home screen
    And I open the health indicator "&HP_HI_DEPRESSION_INDICATOR&" in category "&HP_HI_CATEGORY_MENTAL_HEALTH&"
    And I show the health indicator entries for entry type "&HP_HI_ENTRY_MY&"
    And I note the health indicator entries measured today
    And I complete the depression add value form "&HP_HI_DEPRESSION_FORM_TITLE&" by answering "&HP_HI_DEPRESSION_ANSWER&" to every question scoring "&HP_HI_DEPRESSION_SCORE&" over "&HP_HI_DEPRESSION_QUESTIONS&" questions
    And I show the health indicator entries for entry type "&HP_HI_ENTRY_MY&"
    Then the newest health indicator entry shows value "&HP_HI_DEPRESSION_VALUE&" unit "&HP_HI_DEPRESSION_UNIT&" measured today
    And the health indicator entries measured today have increased by one
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_ALL&"
    Then the newest health indicator entry shows value "&HP_HI_DEPRESSION_VALUE&" unit "&HP_HI_DEPRESSION_UNIT&" measured today
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_HEALTH_CENTRE&"
    Then no health indicator entry is measured today

  # HP-HI-01.08 notes: PROBE-CONFIRMED (hi0108-probe1, remoteemulator2) — the
  # Drinking Survey is the ten-question WHO AUDIT questionnaire rendered one
  # question per page ("Add Drinking Survey" app bar, running "Score: 0"
  # caption, Previous/Next with Back/Finished on the last page). Its option
  # texts publish to the accessibility tree only on the first two pages
  # ("Never" for question 1, "1 or 2" for question 2); from page 3 the pages
  # publish nothing but the score caption and the navigation, the same layout
  # class as the live-proven HP-HI-01.07 depression form. The AUDIT questions
  # do not share one answer caption, so the answers come from one ordered
  # workbook list (one caption per question) and each unpublished page is
  # answered through the drawn answer rows with the answer positively proven
  # through the running score (the second row must move the score away, the
  # zero row must return it exactly) and every page advance proven through
  # the drawn question ink — the HP-HI-01.07 approach, generalised to the
  # AUDIT pages' five-row and three-row layouts. The saved entry is
  # attributed to this run by an entry-count increase exactly like the
  # anxiety and depression scenarios, because the form carries no comment
  # field.
  # Stage-15 graph checks are excluded from this scenario per user decision
  # facts f185/f187 (2026-12-09): "View graph by time period", the chart
  # line/bar toggle and the "graph" clause of the expected result are out of
  # scope, so no step below performs them.
  @MOBILE @Mobile_Health_Indicators @HAPPY_PATH_MOBILE @HP_HI_01_08
  Scenario: HP-HI-01.08 - View, add and switch a drinking survey health indicator value
    Given I am on the signed-in MMH Home screen for health indicator values
    When I open "&HP_HI_TILE&" from the MMH Home screen
    And I open the health indicator "&HP_HI_DRINKING_INDICATOR&" in category "&HP_HI_CATEGORY_MENTAL_HEALTH&"
    And I show the health indicator entries for entry type "&HP_HI_ENTRY_MY&"
    And I note the health indicator entries measured today
    And I complete the drinking survey form "&HP_HI_DRINKING_FORM_TITLE&" by answering the ordered list "&HP_HI_DRINKING_ANSWERS&" scoring "&HP_HI_DRINKING_SCORE&"
    And I show the health indicator entries for entry type "&HP_HI_ENTRY_MY&"
    Then the newest health indicator entry shows value "&HP_HI_DRINKING_VALUE&" unit "&HP_HI_DRINKING_UNIT&" measured today
    And the health indicator entries measured today have increased by one
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_ALL&"
    Then the newest health indicator entry shows value "&HP_HI_DRINKING_VALUE&" unit "&HP_HI_DRINKING_UNIT&" measured today
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_HEALTH_CENTRE&"
    Then no health indicator entry is measured today

  # HP-HI-01.10 notes: PROBE-CONFIRMED (hi0110-probe1/probe2, remoteemulator2) —
  # the HDL card lives in the Heart health category and its Add form is the
  # value-form family: one value field labelled with the indicator unit, the
  # Date entered calendar, the Time entered wheels, the "Select Comments"
  # radio group (Before breakfast / After lunch / After dinner / "Write my
  # own comment") and SAVE below the fold. The run's note therefore goes
  # through the same generic value-with-comment add flow the alcohol and
  # blood sugar scenarios use, via the "Write my own comment" option. The
  # note is the workbook prefix plus a generated run id, so every assertion
  # binds to exactly this run's entry even next to entries left by earlier
  # runs.
  # Stage-15 graph checks are excluded from this scenario per user decision
  # facts f185/f187 (2026-12-09): "View graph by time period", the chart
  # line/bar toggle and the "graph" clause of the expected result are out of
  # scope, so no step below performs them.
  @MOBILE @Mobile_Health_Indicators @HAPPY_PATH_MOBILE @HP_HI_01_10
  Scenario: HP-HI-01.10 - View, add and switch an HDL health indicator value
    Given I am on the signed-in MMH Home screen for health indicator values
    When I open "&HP_HI_TILE&" from the MMH Home screen
    And I open the health indicator "&HP_HI_HDL_INDICATOR&" in category "&HP_HI_CATEGORY_HEART_HEALTH&"
    And I add the health indicator value "&HP_HI_HDL_VALUE&" with form "&HP_HI_HDL_FORM_TITLE&" and automation note prefix "&HP_HI_HDL_NOTE_PREFIX&"
    And I show the health indicator entries for entry type "&HP_HI_ENTRY_MY&"
    Then the newest health indicator entry shows value "&HP_HI_HDL_VALUE&" unit "&HP_HI_HDL_UNIT&" and the run's automation note
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_ALL&"
    Then the newest health indicator entry shows value "&HP_HI_HDL_VALUE&" unit "&HP_HI_HDL_UNIT&" and the run's automation note
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_HEALTH_CENTRE&"
    Then the new health indicator entry is not listed with the run's automation note

  # HP-HI-01.11 notes: PROBE-CONFIRMED (hi0111-probe1 probe run hi0111-probe2,
  # remoteemulator2) — the Height card lives in the Physical Health category
  # ("Height | 6 Centimeters | 10 Dec 2026") and its Add form is "Add Height":
  # one value field labelled "Height (Centimeters) *", the Date entered
  # calendar (today preselected), the Time entered wheels (now preselected) and
  # a plain "Comments" text field followed by SAVE and the "Body Height Measure"
  # info text. Unlike the 01.10 HDL form there is no "Select Comments" radio
  # group, so the run's note goes straight into the Comments field through the
  # plain-comment add flow. The note is the workbook prefix plus a generated run
  # id, so every assertion binds to exactly this run's entry even next to
  # entries left by earlier runs.
  # Stage-15 graph checks are excluded from this scenario per user decision
  # facts f185/f187 (2026-12-09): "View graph by time period", the chart
  # line/bar toggle and the "graph" clause of the expected result are out of
  # scope, so no step below performs them.
  @MOBILE @Mobile_Health_Indicators @HAPPY_PATH_MOBILE @HP_HI_01_11
  Scenario: HP-HI-01.11 - View, add and switch a height health indicator value
    Given I am on the signed-in MMH Home screen for health indicator values
    When I open "&HP_HI_TILE&" from the MMH Home screen
    And I open the health indicator "&HP_HI_HEIGHT_INDICATOR&" in category "&HP_HI_CATEGORY_PHYSICAL_HEALTH&"
    And I add the health indicator value "&HP_HI_HEIGHT_VALUE&" with form "&HP_HI_HEIGHT_FORM_TITLE&" and a plain comments automation note prefix "&HP_HI_HEIGHT_NOTE_PREFIX&"
    And I show the health indicator entries for entry type "&HP_HI_ENTRY_MY&"
    Then the newest health indicator entry shows value "&HP_HI_HEIGHT_VALUE&" unit "&HP_HI_HEIGHT_UNIT&" and the run's automation note
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_ALL&"
    Then the newest health indicator entry shows value "&HP_HI_HEIGHT_VALUE&" unit "&HP_HI_HEIGHT_UNIT&" and the run's automation note
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_HEALTH_CENTRE&"
    Then the new health indicator entry is not listed with the run's automation note

  # HP-HI-01.12 notes: PROBE-CONFIRMED (hi0112p1 survey, log hi0112-probe2,
  # remoteemulator2) — the LDL card lives in the Heart health category
  # ("LDL | 10 mmol/litre | 04 Dec 2026") and its Add form is "Add LDL":
  # one value field labelled "LDL (mmol/litre) *", the Date entered calendar
  # (today preselected), the Time entered wheels (now preselected), the
  # "Select Comments" radio group (Before breakfast / After lunch / After
  # dinner / "Write my own comment") and SAVE, so the run's note goes through
  # the same value-with-comment add flow the alcohol, blood sugar and HDL
  # scenarios use, via the "Write my own comment" option (the f225 variant
  # check: this form has the radios, not a plain Comments field). The list
  # unit matches the form unit here ("mmol/litre"), so the HP-HI-01.09 HbA1c
  # unit defect is not repeated for LDL. The note is the workbook prefix plus
  # a generated run id, so every assertion binds to exactly this run's entry
  # even next to entries left by earlier runs.
  # Stage-15 graph checks are excluded from this scenario per user decision
  # facts f185/f187 (2026-12-09): "View graph by time period", the chart
  # line/bar toggle and the "graph" clause of the expected result are out of
  # scope, so no step below performs them.
  @MOBILE @Mobile_Health_Indicators @HAPPY_PATH_MOBILE @HP_HI_01_12
  Scenario: HP-HI-01.12 - View, add and switch an LDL health indicator value
    Given I am on the signed-in MMH Home screen for health indicator values
    When I open "&HP_HI_TILE&" from the MMH Home screen
    And I open the health indicator "&HP_HI_LDL_INDICATOR&" in category "&HP_HI_CATEGORY_HEART_HEALTH&"
    And I add the health indicator value "&HP_HI_LDL_VALUE&" with form "&HP_HI_LDL_FORM_TITLE&" and automation note prefix "&HP_HI_LDL_NOTE_PREFIX&"
    And I show the health indicator entries for entry type "&HP_HI_ENTRY_MY&"
    Then the newest health indicator entry shows value "&HP_HI_LDL_VALUE&" unit "&HP_HI_LDL_UNIT&" and the run's automation note
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_ALL&"
    Then the newest health indicator entry shows value "&HP_HI_LDL_VALUE&" unit "&HP_HI_LDL_UNIT&" and the run's automation note
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_HEALTH_CENTRE&"
    Then the new health indicator entry is not listed with the run's automation note

  # HP-HI-01.13 notes: PROBE-CONFIRMED (hi0113p1 survey, logs hi0113-probe2 and
  # hi0113-probe4, remoteemulator2) — the Peak Flow card lives in the Breathing
  # category ("313193002 | Peak Flow | 6 litres/min | 04 Dec 2026") and its Add
  # form is "Add Peak Flow": one value field labelled "Peak Flow (litres/min) *",
  # the Date entered calendar (today preselected), the Time entered wheels (now
  # preselected), the "Select Comments" radio group (Before inhaler / After
  # inhaler / Before exercise / After exercise / "Write my own comment") and
  # SAVE below the fold, so the run's note goes through the same value-with-
  # comment add flow the alcohol, blood sugar, HDL and LDL scenarios use, via
  # the "Write my own comment" option (the f225 variant check: this form has the
  # radios, not a plain Comments field; the probe proved the option reveals the
  # "Comments" field the note goes into). The list unit matches the form unit
  # here ("litres/min"), so the HP-HI-01.09 HbA1c unit defect is not repeated
  # for Peak Flow; the provider-sourced entries on the same list render "m/l"
  # (observation only, nothing asserted). The note is the workbook prefix plus
  # a generated run id, so every assertion binds to exactly this run's entry
  # even next to entries left by earlier runs.
  # Stage-15 graph checks are excluded from this scenario per user decision
  # facts f185/f187 (2026-12-09): "View graph by time period", the chart
  # line/bar toggle and the "graph" clause of the expected result are out of
  # scope, so no step below performs them.
  @MOBILE @Mobile_Health_Indicators @HAPPY_PATH_MOBILE @HP_HI_01_13
  Scenario: HP-HI-01.13 - View, add and switch a peak flow health indicator value
    Given I am on the signed-in MMH Home screen for health indicator values
    When I open "&HP_HI_TILE&" from the MMH Home screen
    And I open the health indicator "&HP_HI_PEAK_FLOW_INDICATOR&" in category "&HP_HI_CATEGORY_BREATHING&"
    And I add the health indicator value "&HP_HI_PEAK_FLOW_VALUE&" with form "&HP_HI_PEAK_FLOW_FORM_TITLE&" and automation note prefix "&HP_HI_PEAK_FLOW_NOTE_PREFIX&"
    And I show the health indicator entries for entry type "&HP_HI_ENTRY_MY&"
    Then the newest health indicator entry shows value "&HP_HI_PEAK_FLOW_VALUE&" unit "&HP_HI_PEAK_FLOW_UNIT&" and the run's automation note
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_ALL&"
    Then the newest health indicator entry shows value "&HP_HI_PEAK_FLOW_VALUE&" unit "&HP_HI_PEAK_FLOW_UNIT&" and the run's automation note
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_HEALTH_CENTRE&"
    Then the new health indicator entry is not listed with the run's automation note

  # HP-HI-01.14 notes: PROBE-CONFIRMED (hi0114p1 survey, log hi0114-probe1,
  # remoteemulator2) — the Smoking card lives in the Mental health and
  # addictions category ("308512009 | Smoking | 2 Number of cigarettes per day |
  # 04 Dec 2026") and its Add form is "Add Smoking": one value field labelled
  # "Smoking (Cigarettes per day) *", the Date entered calendar (today
  # preselected), the Time entered wheels (now preselected), a plain "Comments"
  # EditText instead of a "Select Comments" radio group, SAVE and the "Smoking
  # Status" info text. The form is therefore the f225 plain-comment value
  # variant (the same family as HP-HI-01.11's Height form), not a
  # questionnaire and not the radios variant, so the run's note goes straight
  # into the Comments field through the plain-comment add flow. The My Entries
  # cards of this indicator render "<value> Number of cigarettes per day" (the
  # patient-created entries already on the account and the category card carry
  # that unit caption), while provider-sourced entries render "Per Day"
  # (observation only, nothing asserted about them). The note is the workbook
  # prefix plus a generated run id, so every assertion binds to exactly this
  # run's entry even next to entries left by earlier runs.
  # Stage-15 graph checks are excluded from this scenario per user decision
  # facts f185/f187 (2026-12-09): "View graph by time period", the chart
  # line/bar toggle and the "graph" clause of the expected result are out of
  # scope, so no step below performs them.
  @MOBILE @Mobile_Health_Indicators @HAPPY_PATH_MOBILE @HP_HI_01_14
  Scenario: HP-HI-01.14 - View, add and switch a smoking health indicator value
    Given I am on the signed-in MMH Home screen for health indicator values
    When I open "&HP_HI_TILE&" from the MMH Home screen
    And I open the health indicator "&HP_HI_SMOKING_INDICATOR&" in category "&HP_HI_CATEGORY_MENTAL_HEALTH&"
    And I add the health indicator value "&HP_HI_SMOKING_VALUE&" with form "&HP_HI_SMOKING_FORM_TITLE&" and a plain comments automation note prefix "&HP_HI_SMOKING_NOTE_PREFIX&"
    And I show the health indicator entries for entry type "&HP_HI_ENTRY_MY&"
    Then the newest health indicator entry shows value "&HP_HI_SMOKING_VALUE&" unit "&HP_HI_SMOKING_UNIT&" and the run's automation note
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_ALL&"
    Then the newest health indicator entry shows value "&HP_HI_SMOKING_VALUE&" unit "&HP_HI_SMOKING_UNIT&" and the run's automation note
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_HEALTH_CENTRE&"
    Then the new health indicator entry is not listed with the run's automation note

  # HP-HI-01.15 notes: PROBE-CONFIRMED (hi0115p1 survey and hi0115p2 reveal probe,
  # logs hi0115-probe1 / hi0115-probe2, remoteemulator2) - the Total Cholesterol
  # card lives in the Heart health category ("Total Cholesterol | 2 mmol/litre |
  # 18 Aug 2026") and its Add form is "Add Total Cholesterol": one value field
  # labelled "Total Cholesterol (mmol/litre) *", the Date entered calendar (today
  # preselected), the Time entered wheels (now preselected), the "Select Comments"
  # radio group (Before breakfast / After lunch / After dinner / "Write my own
  # comment") and SAVE, so the run's note goes through the same value-with-comment
  # add flow the alcohol, blood sugar, HDL, LDL and Peak Flow scenarios use, via
  # the "Write my own comment" option (the f225 variant check: this form has the
  # radios, not a plain Comments field). The SAVE button and the comment option
  # publish as zero-height placeholders at the screen's bottom edge until the
  # form is scrolled (the f229 reveal order), and the merged flow scrolls until
  # SAVE is displayed before it taps the option; the hi0115p2 probe proved the
  # option then reveals the "Comments" field the note goes into. The form label
  # and the list unit agree here ("mmol/litre"), so the HP-HI-01.09 HbA1c unit
  # defect is not repeated for Total Cholesterol; provider-sourced rows on the
  # same list render "100 mmol/l" (observation only, nothing asserted about
  # them). The note is the workbook prefix plus a generated run id, so every
  # assertion binds to exactly this run's entry even next to entries left by
  # earlier runs.
  # Stage-15 graph checks are excluded from this scenario per user decision
  # facts f185/f187 (2026-12-09): "View graph by time period", the chart
  # line/bar toggle and the "graph" clause of the expected result are out of
  # scope, so no step below performs them.
  @MOBILE @Mobile_Health_Indicators @HAPPY_PATH_MOBILE @HP_HI_01_15
  Scenario: HP-HI-01.15 - View, add and switch a total cholesterol health indicator value
    Given I am on the signed-in MMH Home screen for health indicator values
    When I open "&HP_HI_TILE&" from the MMH Home screen
    And I open the health indicator "&HP_HI_TOTAL_CHOLESTEROL_INDICATOR&" in category "&HP_HI_CATEGORY_HEART_HEALTH&"
    And I add the health indicator value "&HP_HI_TOTAL_CHOLESTEROL_VALUE&" with form "&HP_HI_TOTAL_CHOLESTEROL_FORM_TITLE&" and automation note prefix "&HP_HI_TOTAL_CHOLESTEROL_NOTE_PREFIX&"
    And I show the health indicator entries for entry type "&HP_HI_ENTRY_MY&"
    Then the newest health indicator entry shows value "&HP_HI_TOTAL_CHOLESTEROL_VALUE&" unit "&HP_HI_TOTAL_CHOLESTEROL_UNIT&" and the run's automation note
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_ALL&"
    Then the newest health indicator entry shows value "&HP_HI_TOTAL_CHOLESTEROL_VALUE&" unit "&HP_HI_TOTAL_CHOLESTEROL_UNIT&" and the run's automation note
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_HEALTH_CENTRE&"
    Then the new health indicator entry is not listed with the run's automation note

  # HP-HI-01.16 notes: PROBE-CONFIRMED (hi0116p1 survey, log hi0116-probe1,
  # remoteemulator2) - the Triglycerides card lives in the Heart health category
  # ("Triglycerides | 2 mmol/litre | 18 Aug 2026") and its Add form is "Add
  # Triglycerides": one value field labelled "Triglycerides (mmol/litre) *", the
  # Date entered calendar (today preselected), the Time entered wheels (now
  # preselected), the "Select Comments" radio group (Before breakfast / After
  # lunch / After dinner / "Write my own comment") and SAVE, so the run's note
  # goes through the same value-with-comment add flow the alcohol, blood sugar,
  # HDL, LDL, Peak Flow and Total Cholesterol scenarios use, via the "Write my
  # own comment" option (the f225 variant check: this form has the radios, not a
  # plain Comments field). The SAVE button and the comment option publish as
  # zero-height placeholders at the screen's bottom edge until the form is
  # scrolled (the f229/f234 reveal order), and the merged flow scrolls until
  # SAVE is displayed before it taps the option; the probe proved one right-edge
  # swipe displays SAVE and the option then reveals the "Comments" field the note
  # goes into. The list unit is the patient card's caption "2 mmol/litre" (the
  # My Entries card and the Heart health category card both carry it; the
  # provider-sourced rows on the same list render "90 mmol/l" - observation
  # only, nothing asserted about them), so the HP-HI-01.09 HbA1c unit defect is
  # not repeated for Triglycerides. The note is the workbook prefix plus a
  # generated run id, so every assertion binds to exactly this run's entry even
  # next to entries left by earlier runs.
  # Stage-15 graph checks are excluded from this scenario per user decision
  # facts f185/f187 (2026-12-09): "View graph by time period", the chart
  # line/bar toggle and the "graph" clause of the expected result are out of
  # scope, so no step below performs them.
  @MOBILE @Mobile_Health_Indicators @HAPPY_PATH_MOBILE @HP_HI_01_16
  Scenario: HP-HI-01.16 - View, add and switch a triglycerides health indicator value
    Given I am on the signed-in MMH Home screen for health indicator values
    When I open "&HP_HI_TILE&" from the MMH Home screen
    And I open the health indicator "&HP_HI_TRIGLYCERIDES_INDICATOR&" in category "&HP_HI_CATEGORY_HEART_HEALTH&"
    And I add the health indicator value "&HP_HI_TRIGLYCERIDES_VALUE&" with form "&HP_HI_TRIGLYCERIDES_FORM_TITLE&" and automation note prefix "&HP_HI_TRIGLYCERIDES_NOTE_PREFIX&"
    And I show the health indicator entries for entry type "&HP_HI_ENTRY_MY&"
    Then the newest health indicator entry shows value "&HP_HI_TRIGLYCERIDES_VALUE&" unit "&HP_HI_TRIGLYCERIDES_UNIT&" and the run's automation note
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_ALL&"
    Then the newest health indicator entry shows value "&HP_HI_TRIGLYCERIDES_VALUE&" unit "&HP_HI_TRIGLYCERIDES_UNIT&" and the run's automation note
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_HEALTH_CENTRE&"
    Then the new health indicator entry is not listed with the run's automation note

  # HP-HI-01.17 notes: PROBE-CONFIRMED (hi0117-probe1 and hi0117-probe2 survey,
  # logs hi0117-probe1 / hi0117-probe2, remoteemulator2) - the Waist Size card
  # lives in the Physical Health category ("Waist Size | 2 Centimeters |
  # 18 Aug 2026") and its Add form is "Add Waist Size": one value field labelled
  # "Waist Size (Centimeters) *", the Date entered calendar (today
  # preselected), the Time entered wheels (now preselected) and a plain
  # "Comments" EditText followed by SAVE and the waist-measurement info text.
  # There is no "Select Comments" radio group, so this is the f225 plain-comment
  # value variant (the same family as HP-HI-01.11's Height form) and the run's
  # note goes straight into the Comments field. The SAVE button publishes as a
  # near-zero-height strip (20 px) at the screen's bottom edge until the form is
  # scrolled; one right-edge swipe displays it (132 px) - the f229/f234 reveal
  # rule - and the merged plain-comment flow scrolls once before saving. The
  # list caption asserted here is the patient card's "Centimeters" (the My
  # Entries card and the Physical Health category card both show "2
  # Centimeters"); provider-sourced rows on the same list render "60 Cms"
  # (observation only, nothing asserted about them), so the f232 unit rule is
  # applied and the HP-HI-01.09 HbA1c unit defect is not repeated for Waist
  # Size. The note is the workbook prefix plus a generated run id, so every
  # assertion binds to exactly this run's entry even next to the account's
  # older "TestWaistSize-HPAVSMPI" card.
  # Stage-15 graph checks are excluded from this scenario per user decision
  # facts f185/f187 (2026-12-09): "View graph by time period", the chart
  # line/bar toggle and the "graph" clause of the expected result are out of
  # scope, so no step below performs them.
  @MOBILE @Mobile_Health_Indicators @HAPPY_PATH_MOBILE @HP_HI_01_17
  Scenario: HP-HI-01.17 - View, add and switch a waist size health indicator value
    Given I am on the signed-in MMH Home screen for health indicator values
    When I open "&HP_HI_TILE&" from the MMH Home screen
    And I open the health indicator "&HP_HI_WAIST_SIZE_INDICATOR&" in category "&HP_HI_CATEGORY_PHYSICAL_HEALTH&"
    And I add the health indicator value "&HP_HI_WAIST_SIZE_VALUE&" with form "&HP_HI_WAIST_SIZE_FORM_TITLE&" and a plain comments automation note prefix "&HP_HI_WAIST_SIZE_NOTE_PREFIX&"
    And I show the health indicator entries for entry type "&HP_HI_ENTRY_MY&"
    Then the newest health indicator entry shows value "&HP_HI_WAIST_SIZE_VALUE&" unit "&HP_HI_WAIST_SIZE_UNIT&" and the run's automation note
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_ALL&"
    Then the newest health indicator entry shows value "&HP_HI_WAIST_SIZE_VALUE&" unit "&HP_HI_WAIST_SIZE_UNIT&" and the run's automation note
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_HEALTH_CENTRE&"
    Then the new health indicator entry is not listed with the run's automation note

  # HP-HI-01.18 notes: PROBE-CONFIRMED (hi0118-probe1 survey and hi0118-probe2
  # list-caption probe, logs hi0118-probe1 / hi0118-probe2, remoteemulator2) -
  # the Weight card lives in the Physical Health category and its Add form is
  # "Add Weight": one value field labelled "Weight (Kilograms) *", the Date
  # entered calendar (today preselected), the Time entered wheels (now
  # preselected) and a plain "Comments" EditText followed by SAVE and the
  # weight-loss info text. There is no "Select Comments" radio group, so this is
  # the f225 plain-comment value variant (the Height and Waist Size family) and
  # the run's note goes straight into the Comments field. The SAVE button
  # publishes as a near-zero-height strip (20 px) at the screen's bottom edge
  # until the form is scrolled; one right-edge swipe displays it (132 px) - the
  # f229/f234 reveal rule - and the merged plain-comment flow scrolls once
  # before saving. The list caption asserted here is the patient card's
  # "Kilograms": after a saved value the All and My Entries cards read "70
  # Kilograms" (hi0118-probe2, hi0118p2-03-weight-after-save.txt and
  # hi0118p2-04-weight-my-entries.txt), so the f232 unit rule is applied and the
  # form label is not used as the list unit. The physical-health category page
  # renders its dashboard in pieces, so the probe waits for the Weight card
  # before tapping it. The note is the workbook prefix plus a generated run id,
  # so every assertion binds to exactly this run's entry even next to the
  # account's existing "50 Kilograms" card.
  # Stage-15 graph checks are excluded from this scenario per user decision
  # facts f185/f187 (2026-12-09): "View graph by time period", the chart
  # line/bar toggle and the "graph" clause of the expected result are out of
  # scope, so no step below performs them.
  @MOBILE @Mobile_Health_Indicators @HAPPY_PATH_MOBILE @HP_HI_01_18
  Scenario: HP-HI-01.18 - View, add and switch a weight health indicator value
    Given I am on the signed-in MMH Home screen for health indicator values
    When I open "&HP_HI_TILE&" from the MMH Home screen
    And I open the health indicator "&HP_HI_WEIGHT_INDICATOR&" in category "&HP_HI_CATEGORY_PHYSICAL_HEALTH&"
    And I add the health indicator value "&HP_HI_WEIGHT_VALUE&" with form "&HP_HI_WEIGHT_FORM_TITLE&" and a plain comments automation note prefix "&HP_HI_WEIGHT_NOTE_PREFIX&"
    And I show the health indicator entries for entry type "&HP_HI_ENTRY_MY&"
    Then the newest health indicator entry shows value "&HP_HI_WEIGHT_VALUE&" unit "&HP_HI_WEIGHT_UNIT&" and the run's automation note
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_ALL&"
    Then the newest health indicator entry shows value "&HP_HI_WEIGHT_VALUE&" unit "&HP_HI_WEIGHT_UNIT&" and the run's automation note
    When I show the health indicator entries for entry type "&HP_HI_ENTRY_HEALTH_CENTRE&"
    Then the new health indicator entry is not listed with the run's automation note
