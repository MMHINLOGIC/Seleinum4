Feature:MyHealth_Indicators

  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path
  Scenario Template: Changing machines timezone

    Given I change Windows "<TimeZone>"

    Examples:
      | TimeZone                  |
      | New Zealand Standard Time |

  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path
  Scenario Template:Pref- User Successfully logs in to the beta v2 Portal - MyHealth_Indicators Module
    Given As a user I am on beta MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password              |
      | &EMAIL_MMH&   | &PASSWORD_FOR_HEALTH& |

  @WEB @MY_HEALTH_INDICATORS1 @New_Happy_Path1 @HP-HI-01.01
  Scenario:S1-Patient can view all the Active & Inactive My Health Indicators Records in the card view - MyHealth_Indicators Module

    Given As a Existing user I am on HomePage and I click the My Health Indicators
    When I Click on Active to view all active indicators in card view
      | &HI_CARD_DETAILS& |
    Then I Click on Inactive to view all inactive indicators in card view
      | &HI_CARD_DETAILS& |


  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path @HP-HI-01.02 @HP-HI-02.01 @HP-HI-02.02 @HP-HI-02.03 @HP-HI-02.04
  Scenario Template: S2-Existing Patient Verify Medicine details and validate Add, edit, delete, change status, set reminder,privacy settings in My entries Alcohol Details - MyHealth_Indicators Module

    Given As a Existing user I am on HomePage and I click the My Health Indicators
    And I click the view summary button & Navigate to My Health indicators from the Alcohol
    And I click on add new Button & Enter the Alcohol Medicine Details
      | &ALCOHOL_MY_ENTRIES_DATA& |
    When I click on the menu in the Alcohol card & set a reminder
      | &ALCOHOL_CARD_DATA&     |
      | &ALCOHOL_REMINDER_DATA& |
    And I change the status to Active and Inactive from the My entries Alcohol Details
      | &ALCOHOL_CARD_DATA& |
    And I click on menu in Alcohol card & change privacy settings
      | &ALCOHOL_PRIVACY_SETTINGS_DATA& |
    Then I should see all the Alcohol My Entries Medicine details in the grid view
      | &ALCOHOL_MY_ENTRIES_DATA& |
    And I click on "<Edit Icon>" edit icon & I Edit Alcohol of My Entries records "<Records>"
    And I click on Delete Icon "<Edit Icon>"& I verify the Alcohol My Entries Record is deleted
    Examples:
      | Edit Icon                      | Records                |
      | &EDIT_ALCOHOL_MY_ENTRIES_DATA& | &EDIT_ALCOHOL_DETAILS& |


  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path @HP-HI-01.03
  Scenario Template: S3-Existing Patient Verify Medicine details and validate Add, edit, delete, change status, set reminder,privacy settings in My entries Anxiety Severity Details - MyHealth_Indicators Module

    Given As a Existing user I am on HomePage and I click the My Health Indicators
    And I click the view summary button & Navigate to My Health indicators from the Anxiety Severity
    And I click on add new Button & Enter the Anxiety Severity Medicine Details
      | &ANXIETY_MY_ENTRIES_DATA& |
    When I click on the menu in the Anxiety Severity card & set a reminder
      | &ANXIETY_CARD_DATA&     |
      | &ANXIETY_REMINDER_DATA& |
    And I change the status to Active and Inactive from the My entries Anxiety Severity Details
      | &ANXIETY_CARD_DATA& |
    And I click on menu in Anxiety Severity card & change privacy settings
      | &ANXIETY_PRIVACY_SETTINGS_DATA& |
    Then I should see all the Anxiety Severity My Entries Medicine details in the grid view
      | &ANXIETY_MY_ENTRIES_DATA& |
    And I click on "<Edit Icon>" edit icon & I Edit Anxiety Severity of My Entries records "<Records>"
    And I click on Delete Icon "<Records>"& I verify the Anxiety Severity My Entries Record is deleted
    Examples:
      | Edit Icon                      | Records                |
      | &EDIT_ANXIETY_MY_ENTRIES_DATA& | &EDIT_ANXIETY_DETAILS& |


  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path
  Scenario Template:Pref- User Successfully logs in to the beta v2 Portal - MyHealth_Indicators Module
    Given As a user I am on beta MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password              |
      | &EMAIL_MMH&   | &PASSWORD_FOR_HEALTH& |

  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path @HP-HI-01.05
  Scenario Template: S5-Existing Patient Verify Medicine details and validate Add, edit, delete, change status, set reminder,privacy settings in My entries Blood Pressure Details - MyHealth_Indicators Module

    Given As a Existing user I am on HomePage and I click the My Health Indicators
    And I click the view summary button & Navigate to My Health indicators from the Blood Pressure
    And I click on add new Button & Enter the Blood Pressure Medicine Details
      | &BLOOD_PRESSURE_MY_ENTRIES_DATA& |
    When I click on the menu in the Blood Pressure card & set a reminder
      | &BLOOD_PRESSURE_CARD_DATA&     |
      | &BLOOD_PRESSURE_REMINDER_DATA& |
    And I change the status to Active and Inactive from the My entries Blood Pressure Details
      | &BLOOD_PRESSURE_CARD_DATA& |
    And I click on menu in  Blood Pressure card & change privacy settings
      | &BLOOD_PRESSURE_PRIVACY_SETTINGS_DATA& |
    Then I should see all the Blood Pressure My Entries Medicine details in the grid view
      | &BLOOD_PRESSURE_MY_ENTRIES_DATA& |
    And I click on "<Edit Icon>" edit icon & I Edit Blood Pressure of My Entries records "<Records>"
    And I click on Delete Icon "<Edit Icon>"& I verify the Blood Pressure My Entries Record is deleted
    Examples:
      | Edit Icon                             | Records                 |
      | &EDIT_BLOOD_PRESSURE_MY_ENTRIES_DATA& | &EDIT_SYSTOLIC_DETAILS& |


  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path @HP-HI-01.06
  Scenario Template: S6-Existing Patient Verify Medicine details and validate Add, edit, delete, change status, set reminder,privacy settings in My entries Blood Sugar Details - MyHealth_Indicators Module

    Given As a Existing user I am on HomePage and I click the My Health Indicators
    And I click the view summary button & Navigate to My Health indicators from the Blood Sugar
    And I click on add new Button & Enter the Blood Sugar Medicine Details
      | &BLOOD_SUGAR_MY_ENTRIES_DATA& |
    When I click on the menu in the Blood Sugar card & set a reminder
      | &BLOOD_SUGAR_CARD_DATA&     |
      | &BLOOD_SUGAR_REMINDER_DATA& |
    And I change the status to Active and Inactive from the My entries Blood Sugar Details
      | &BLOOD_SUGAR_CARD_DATA& |
    And I click on menu in Blood Sugar card & change privacy settings
      | &BLOOD_SUGAR_PRIVACY_SETTINGS_DATA& |
    Then I should see all the Blood Sugar My Entries Medicine details in the grid view
      | &BLOOD_SUGAR_MY_ENTRIES_DATA& |
    And I click on "<Edit Icon>" edit icon & I Edit Blood Sugar of My Entries records "<Records>"
    And I click on Delete Icon "<Edit Icon>"& I verify the Blood Sugar My Entries Record is deleted
    Examples:
      | Edit Icon                          | Records                    |
      | &EDIT_BLOOD_SUGAR_MY_ENTRIES_DATA& | &EDIT_BLOOD_SUGAR_DETAILS& |

  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path
  Scenario Template:Pref- User Successfully logs in to the beta v2 Portal - MyHealth_Indicators Module
    Given As a user I am on beta MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password              |
      | &EMAIL_MMH&   | &PASSWORD_FOR_HEALTH& |

  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path @HP-HI-01.07
  Scenario Template: S8-Existing Patient Verify Medicine details and validate Add, edit, delete, change status, set reminder,privacy settings in My entries Depression Details - MyHealth_Indicators Module

    Given As a Existing user I am on HomePage and I click the My Health Indicators
    And I click the view summary button & Navigate to My Health indicators from the Depression
    And I click on add new Button & Enter the Depression Medicine Details
      | &DEPRESSION_MY_ENTRIES_DATA& |
    When I click on the menu in the Depression card & set a reminder
      | &DEPRESSION_CARD_DATA&     |
      | &DEPRESSION_REMINDER_DATA& |
    And I change the status to Active and Inactive from the My entries Depression Details
      | &DEPRESSION_CARD_DATA& |
    And I click on menu in Depression card & change privacy settings
      | &DEPRESSION_PRIVACY_SETTINGS_DATA& |
    Then I should see all the Depression My Entries Medicine details in the grid view
      | &DEPRESSION_MY_ENTRIES_DATA& |
    And I click on "<Edit Icon>" edit icon & I Edit Depression of My Entries records "<Records>"
    And I click on Delete Icon "<Records>"& I verify the Depression My Entries Record is deleted
    Examples:
      | Edit Icon                         | Records                   |
      | &EDIT_DEPRESSION_MY_ENTRIES_DATA& | &EDIT_DEPRESSION_DETAILS& |


  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path @HP-HI-01.08
  Scenario Template: S9-Existing Patient Verify Medicine details and validate Add, edit, delete, change status, set reminder,privacy settings in My entries Drinking Survey Details - MyHealth_Indicators Module

    Given As a Existing user I am on HomePage and I click the My Health Indicators
    And I click the view summary button & Navigate to My Health indicators from the Drinking Survey
    And I click on add new Button & Enter the Drinking Survey Medicine Details
      | &DRINKING_SURVEY_MY_ENTRIES_DATA& |
    When I click on the menu in the Drinking Survey card & set a reminder
      | &DRINKING_SURVEY_CARD_DATA&     |
      | &DRINKING_SURVEY_REMINDER_DATA& |
    And I change the status to Active and Inactive from the My entries Drinking Survey Details
      | &DRINKING_SURVEY_CARD_DATA& |
    And I click on menu in Drinking Survey card & change privacy settings
      | &DRINKING_SURVEY_PRIVACY_SETTINGS_DATA& |
    Then I should see all the Drinking Survey My Entries Medicine details in the grid view
      | &DRINKING_SURVEY_MY_ENTRIES_DATA& |
    And I click on "<Edit Icon>" edit icon & I Edit Drinking Survey of My Entries records "<Records>"
    And I click on Delete Icon "<Records>"& I verify the Drinking Survey My Entries Record is deleted
    Examples:
      | Edit Icon                              | Records                        |
      | &EDIT_DRINKING_SURVEY_MY_ENTRIES_DATA& | &EDIT_DRINKING_SURVEY_DETAILS& |


  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path @HP-HI-01.09
  Scenario Template: S11-Existing Patient Verify Medicine details and validate Add, edit, delete, change status, set reminder,privacy settings in My entries HBA1C Details - MyHealth_Indicators Module

    Given As a Existing user I am on HomePage and I click the My Health Indicators
    And I click the view summary button & Navigate to My Health indicators from the HBAC
    And I click on add new Button & Enter the HBAC Medicine Details
      | &HBA1C_MY_ENTRIES_DATA& |
    When I click on the menu in the HBAC card & set a reminder
      | &HBA1C_CARD_DATA&     |
      | &HBA1C_REMINDER_DATA& |
    And I change the status to Active and Inactive from the My entries HBAC Details
      | &HBA1C_CARD_DATA& |
    And I click on menu in HBAC card & change privacy settings
      | &HBA1C_PRIVACY_SETTINGS_DATA& |
    Then I should see all the HBAC My Entries Medicine details in the grid view
      | &HBA1C_MY_ENTRIES_DATA& |
    And I click on "<Edit Icon>" edit icon & I Edit HBAC of My Entries records "<Records>"
    And I click on Delete Icon "<Edit Icon>"& I verify the HBAC My Entries Record is deleted
    Examples:
      | Edit Icon                    | Records              |
      | &EDIT_HBA1C_MY_ENTRIES_DATA& | &EDIT_HBA1C_DETAILS& |

  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path
  Scenario Template:Pref- User Successfully logs in to the beta v2 Portal - MyHealth_Indicators Module
    Given As a user I am on beta MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password              |
      | &EMAIL_MMH&   | &PASSWORD_FOR_HEALTH& |


  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path @HP-HI-01.10
  Scenario Template: S12-Existing Patient Verify Medicine details and validate Add, edit, delete, change status, set reminder,privacy settings in My entries HDL Details - MyHealth_Indicators Module

    Given As a Existing user I am on HomePage and I click the My Health Indicators
    And I click the view summary button & Navigate to My Health indicators from the HDL
    And I click on add new Button & Enter the HDL Medicine Details
      | &HDL_MY_ENTRIES_DATA& |
    When I click on the menu in the HDL card & set a reminder
      | &HDL_CARD_DATA&     |
      | &HDL_REMINDER_DATA& |
    And I change the status to Active and Inactive from the My entries HDL Details
      | &HDL_CARD_DATA& |
    And I click on menu in HDL card & change privacy settings
      | &HDL_PRIVACY_SETTINGS_DATA& |
    Then I should see all the HDL My Entries Medicine details in the grid view
      | &HDL_MY_ENTRIES_DATA& |
    And I click on "<Edit Icon>" edit icon & I Edit HDL of My Entries records "<Records>"
    And I click on Delete Icon "<Edit Icon>"& I verify the HDL My Entries Record is deleted
    Examples:
      | Edit Icon                  | Records            |
      | &EDIT_HDL_MY_ENTRIES_DATA& | &EDIT_HDL_DETAILS& |


  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path @HP-HI-01.12
  Scenario Template: S14-Existing Patient Verify Medicine details and validate Add, edit, delete, change status, set reminder,privacy settings in My entries LDL Details - MyHealth_Indicators Module

    Given As a Existing user I am on HomePage and I click the My Health Indicators
    And I click the view summary button & Navigate to My Health indicators from the LDL
    And I click on add new Button & Enter the LDL Medicine Details
      | &LDL_MY_ENTRIES_DATA& |
    When I click on the menu in the LDL card & set a reminder
      | &LDL_CARD_DATA&     |
      | &LDL_REMINDER_DATA& |
    And I change the status to Active and Inactive from the My entries LDL Details
      | &LDL_CARD_DATA& |
    And I click on menu in LDL card & change privacy settings
      | &LDL_PRIVACY_SETTINGS_DATA& |
    Then I should see all the LDL My Entries Medicine details in the grid view
      | &LDL_MY_ENTRIES_DATA& |
    And I click on "<Edit Icon>" edit icon & I Edit LDL of My Entries records "<Records>"
    And I click on Delete Icon "<Edit Icon>"& I verify the LDL My Entries Record is deleted
    Examples:
      | Edit Icon                  | Records            |
      | &EDIT_LDL_MY_ENTRIES_DATA& | &EDIT_LDL_DETAILS& |


  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path
  Scenario Template:Pref- User Successfully logs in to the beta v2 Portal - MyHealth_Indicators Module
    Given As a user I am on beta MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password              |
      | &EMAIL_MMH&   | &PASSWORD_FOR_HEALTH& |


  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path @HP-HI-01.13
  Scenario Template: S15-Existing Patient Verify Medicine details and validate Add, edit, delete, change status, set reminder,privacy settings in My entries Peak Flow Details - MyHealth_Indicators Module

    Given As a Existing user I am on HomePage and I click the My Health Indicators
    And I click the view summary button & Navigate to My Health indicators from the Peak Flow
    And I click on add new Button & Enter the Peak Flow Medicine Details
      | &PEAK_FLOW_MY_ENTRIES_DATA& |
    When I click on the menu in the Peak Flow card & set a reminder
      | &PEAK_FLOW_CARD_DATA&     |
      | &PEAK_FLOW_REMINDER_DATA& |
    And I change the status to Active and Inactive from the My entries Peak Flow Details
      | &PEAK_FLOW_CARD_DATA& |
    And I click on menu in Peak Flow card & change privacy settings
      | &PEAK_FLOW_PRIVACY_SETTINGS_DATA& |
    Then I should see all the Peak Flow My Entries Medicine details in the grid view
      | &PEAK_FLOW_MY_ENTRIES_DATA& |
    And I click on "<Edit Icon>" edit icon & I Edit Peak Flow of My Entries records "<Records>"
    And I click on Delete Icon "<Edit Icon>"& I verify the Peak Flow My Entries Record is deleted
    Examples:
      | Edit Icon                        | Records                  |
      | &EDIT_PEAK_FLOW_MY_ENTRIES_DATA& | &EDIT_PEAK_FLOW_DETAILS& |


  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path @HP-HI-01.14
  Scenario Template: S16-Existing Patient Verify Medicine details and validate Add, edit, delete, change status, set reminder,privacy settings in My entries Smoking Details - MyHealth_Indicators Module

    Given As a Existing user I am on HomePage and I click the My Health Indicators
    And I click the view summary button & Navigate to My Health indicators from the Smoking
    And I click on add new Button & Enter the Smoking Medicine Details
      | &SMOKING_MY_ENTRIES_DATA& |
    When I click on the menu in the Smoking card & set a reminder
      | &SMOKING_CARD_DATA&     |
      | &SMOKING_REMINDER_DATA& |
    And I change the status to Active and Inactive from the My entries Smoking Details
      | &SMOKING_CARD_DATA& |
    And I click on menu in Smoking card & change privacy settings
      | &SMOKING_PRIVACY_SETTINGS_DATA& |
    Then I should see all the Smoking My Entries Medicine details in the grid view
      | &SMOKING_MY_ENTRIES_DATA& |
    And I click on "<Edit Icon>" edit icon & I Edit Smoking of My Entries records "<Records>"
    And I click on Delete Icon "<Edit Icon>"& I verify the Smoking My Entries Record is deleted
    Examples:
      | Edit Icon                      | Records                |
      | &EDIT_SMOKING_MY_ENTRIES_DATA& | &EDIT_SMOKING_DETAILS& |

  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path
  Scenario Template:Pref- User Successfully logs in to the beta v2 Portal - MyHealth_Indicators Module
    Given As a user I am on beta MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password              |
      | &EMAIL_MMH&   | &PASSWORD_FOR_HEALTH& |


  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path @HP-HI-01.15
  Scenario Template: S17-Existing Patient Verify Medicine details and validate Add, edit, delete, change status, set reminder,privacy settings in My entries Total Cholesterol Details

    Given As a Existing user I am on HomePage and I click the My Health Indicators
    And I click the view summary button & Navigate to My Health indicators from the Total Cholesterol
    And I click on add new Button & Enter the Total Cholesterol Medicine Details
      | &TOTAL_CHOLESTEROL_MY_ENTRIES_DATA& |
    When I click on the menu in the Total Cholesterol card & set a reminder
      | &TOTAL_CHOLESTEROL_CARD_DATA&     |
      | &TOTAL_CHOLESTEROL_REMINDER_DATA& |
    And I change the status to Active and Inactive from the My entries Total Cholesterol Details
      | &TOTAL_CHOLESTEROL_CARD_DATA& |
    And I click on menu in Total Cholesterol card & change privacy settings
      | &TOTAL_CHOLESTEROL_PRIVACY_SETTINGS_DATA& |
    Then I should see all the Total Cholesterol My Entries Medicine details in the grid view
      | &TOTAL_CHOLESTEROL_MY_ENTRIES_DATA& |
    And I click on "<Edit Icon>" edit icon & I EditTotal Cholesterol of My Entries records "<Records>"
    And I click on Delete Icon "<Edit Icon>"& I verify the Total Cholesterol My Entries Record is deleted
    Examples:
      | Edit Icon                                | Records                          |
      | &EDIT_TOTAL_CHOLESTEROL_MY_ENTRIES_DATA& | &EDIT_TOTAL_CHOLESTEROL_DETAILS& |


  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path @HP-HI-01.16
  Scenario Template: S18-Existing Patient Verify Medicine details and validate Add, edit, delete, change status, set reminder,privacy settings in My entries Triglycerides Details

    Given As a Existing user I am on HomePage and I click the My Health Indicators
    And I click the view summary button & Navigate to My Health indicators from the Triglycerides
    And I click on add new Button & Enter the Triglycerides Medicine Details
      | &TRIGLYCERIDES_MY_ENTRIES_DATA& |
    When I click on the menu in the Triglycerides card & set a reminder
      | &TRIGLYCERIDES_CARD_DATA&     |
      | &TRIGLYCERIDES_REMINDER_DATA& |
    And I change the status to Active and Inactive from the My entries Triglycerides Details
      | &TRIGLYCERIDES_CARD_DATA& |
    And I click on menu in Triglycerides card & change privacy settings
      | &TRIGLYCERIDES_PRIVACY_SETTINGS_DATA& |
    Then I should see all the Triglycerides My Entries Medicine details in the grid view
      | &TRIGLYCERIDES_MY_ENTRIES_DATA& |
    And I click on "<Edit Icon>" edit icon & I Edit Triglycerides of My Entries records "<Records>"
    And I click on Delete Icon "<Edit Icon>"& I verify the Triglycerides My Entries Record is deleted
    Examples:
      | Edit Icon                            | Records                      |
      | &EDIT_TRIGLYCERIDES_MY_ENTRIES_DATA& | &EDIT_TRIGLYCERIDES_DETAILS& |

  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path
  Scenario Template:Pref- User Successfully logs in to the beta v2 Portal - MyHealth_Indicators Module
    Given As a user I am on beta MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password              |
      | &EMAIL_MMH&   | &PASSWORD_FOR_HEALTH& |


  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path @HP-HI-01.17
  Scenario Template: S19-Existing Patient Verify Medicine details and validate Add, edit, delete, change status, set reminder,privacy settings in My entries Waist Size Details - MyHealth_Indicators Module

    Given As a Existing user I am on HomePage and I click the My Health Indicators
    And I click the view summary button & Navigate to My Health indicators from the Waist Size
    And I click on add new Button & Enter the Waist Size Medicine Details
      | &WAIST_SIZE_MY_ENTRIES_DATA& |
    When I click on the menu in the Waist Size card & set a reminder
      | &WAIST_SIZE_CARD_DATA&     |
      | &WAIST_SIZE_REMINDER_DATA& |
    And I change the status to Active and Inactive from the My entries Waist Size Details
      | &WAIST_SIZE_CARD_DATA& |
    And I click on menu in Waist Size & change privacy settings
      | &WAIST_SIZE_PRIVACY_SETTINGS_DATA& |
    Then I should see all the Waist Size My Entries Medicine details in the grid view
      | &WAIST_SIZE_MY_ENTRIES_DATA& |
    And I click on "<Edit Icon>" edit icon & I Edit Waist Size of My Entries records "<Records>"
    And I click on Delete Icon "<Edit Icon>"& I verify the Waist Size My Entries Record is deleted
    Examples:
      | Edit Icon                         | Records                   |
      | &EDIT_WAIST_SIZE_MY_ENTRIES_DATA& | &EDIT_WAIST_SIZE_DETAILS& |


  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path @HP-HI-01.04
  Scenario Template: S20-Existing Patient Verify Medicine details and validate Add, edit, delete, change status, set reminder,privacy settings in My entries BMI Details - MyHealth_Indicators Module

    Given As a Existing user I am on HomePage and I click the My Health Indicators
    And I click the view summary button & Navigate to My Health indicators from the BMI
    And I click on add new Button & Enter the BMI Medicine Details
      | &BMI_MY_ENTRIES_DATA& |
    When I click on the menu in the BMI card & set a reminder
      | &BMI_CARD_DATA&     |
      | &BMI_REMINDER_DATA& |
    And I change the status to Active and Inactive from the My entries BMI Details
      | &BMI_CARD_DATA& |
    And I click on menu in BMI & change privacy settings
      | &BMI_PRIVACY_SETTINGS_DATA& |
    Then I should see all the BMI My Entries Medicine details in the grid view
      | &BMI_MY_ENTRIES_DATA& |
    And I click on "<Edit Icon>" edit icon & I Edit BMI of My Entries records "<Records>"
    And I click on Delete Icon "<Edit Icon>"& I verify the BMI My Entries Record is deleted
    Examples:
      | Edit Icon                  | Records                   |
      | &EDIT_BMI_MY_ENTRIES_DATA& | &EDIT_BMI_HEIGHT_DETAILS& |


  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path
  Scenario Template:Pref- User Successfully logs in to the beta v2 Portal - MyHealth_Indicators Module
    Given As a user I am on beta MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password              |
      | &EMAIL_MMH&   | &PASSWORD_FOR_HEALTH& |


  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path @HP-HI-01.11
  Scenario Template: S21-Existing Patient Verify Medicine details and validate Add, edit, delete, change status, set reminder,privacy settings in My entries Height card Details - MyHealth_Indicators Module

    Given As a Existing user I am on HomePage and I click the My Health Indicators
    And I click the view summary button & Navigate to My Health indicators from the Height card
    When I click on the menu in the Height card card & set a reminder
      | &HEIGHT_CARD_SURVEY_CARD_DATA&     |
      | &HEIGHT_CARD_SURVEY_REMINDER_DATA& |
    And I change the status to Active and Inactive from the My entries Height card Details
      | &HEIGHT_CARD_SURVEY_CARD_DATA& |
    And I click on menu in Height & change privacy settings
      | &HEIGHT_PRIVACY_SETTINGS_DATA& |
    Then I should see all the Height card My Entries Medicine details in the grid view
      | &HEIGHT_CARD_SURVEY_MY_ENTRIES_DATA& |
    And I click on "<Edit Icon>" edit icon & I Edit Height card of My Entries records "<Records>"
    And I click on Delete Icon "<Edit Icon>"& I verify the Height card My Entries Record is deleted
    Examples:
      | Edit Icon                          | Records                    |
      | &EDIT_HEIGHT_CARD_MY_ENTRIES_DATA& | &EDIT_HEIGHT_CARD_DETAILS& |


  @WEB @MY_HEALTH_INDICATORS @New_Happy_Path @HP-HI-01.18
  Scenario Template: S22-Existing Patient Verify Medicine details and validate Add, edit, delete, change status, set reminder,privacy settings in My entries Weight card Details - MyHealth_Indicators Module

    Given As a Existing user I am on HomePage and I click the My Health Indicators
    And I click the view summary button & Navigate to My Health indicators from the Weight card
    When I click on the menu in the Weight card card & set a reminder
      | &WEIGHT_CARD_DATA&          |
      | &WEIGHT_CARD_REMINDER_DATA& |
    And I change the status to Active and Inactive from the My entries Weight card Details
      | &WEIGHT_CARD_DATA& |
    And I click on menu in Weight & change privacy settings
      | &WEIGHT_PRIVACY_SETTINGS_DATA& |
    Then I should see all the Weight card My Entries Medicine details in the grid view
      | &WEIGHT_CARD_SURVEY_MY_ENTRIES_DATA& |
    And I click on "<Edit Icon>" edit icon & I Edit Weight card of My Entries records "<Records>"
    And I click on Delete Icon "<Records>"& I verify the Weight card My Entries Record is deleted
    Examples:
      | Edit Icon                          | Records                    |
      | &EDIT_WEIGHT_CARD_MY_ENTRIES_DATA& | &EDIT_WEIGHT_CARD_DETAILS& |







