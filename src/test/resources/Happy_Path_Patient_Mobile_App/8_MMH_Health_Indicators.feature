Feature: Mobile_Health_Indicators_Scenarios



  @MOBILE @HAPPY_PATH_MOBILE @Mobile_Health_Indicators @HP_HI_01_01
  Scenario: HP-HI-01.01 - View, add and chart health indicators (Summary view)
    Given I am on the signed-in MMH Home screen for health indicators
    When I open My Health Indicators from the Home screen showing categories "&HP_HI_CATEGORIES&"
    Then the Health Indicators screen lists the categories "&HP_HI_CATEGORIES&"
    When I open the "&HP_HI_SUMMARY_CATEGORY&" category and view the "&HP_HI_SUMMARY_INDICATOR&" summary
    Then the indicator summary verifies the "&HP_HI_ENTRY_TYPE_FILTERED&" entry filter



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
    Then the health indicator entry added by this run is not listed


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
    Then the health indicator entry added by this run is not listed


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
    Then the health indicator entry added by this run is not listed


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
