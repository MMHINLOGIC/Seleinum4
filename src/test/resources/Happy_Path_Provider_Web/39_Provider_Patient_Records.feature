Feature: Provider Patient Records - Search Patient, Health Summary, Journal and Health Indicators


  @WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  # ---------------------------------------------------------------- Find a patient

  @WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH
  Scenario: PP-PAT-01.01 - Find a patient - Search by name
    Given As a Provider I open Search Patients
    When I search the patient by name "&PAT_01_NAME_SEARCH&" with Auto Suggest off
    # 24-Dec-2026 (user): the UAT name search returns no records - verify the "No records available" message is displayed.
    Then the patient search results must show the message "No records available"

  @WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH @PP-PAT-01.02
  Scenario: PP-PAT-01.02 - Find a patient - Auto-suggest
    Given As a Provider I open Search Patients
    When I search the patient "&PAT_SEARCH_PATIENT&" with Auto Suggest and select the suggestion
    Then the patient details card of "&PAT_PATIENT_NAME&" must open
    When I open "View Health Summary" from the patient record
    Then the Health Summary must open with the tabs "&PAT_03_SUMMARY_TABS&"

  @WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH @PP-PAT-01.03
  Scenario: PP-PAT-01.03 - Find a patient - Advanced search
    Given As a Provider I open Search Patients
    When I enable Advanced Search and search with "&PAT_01_ADVANCED_SEARCH&"
    # 24-Dec-2026 (user): the UAT advanced search returns no records - verify the "No records available" message is displayed.
    Then the patient search results must show the message "No records available"

  # ---------------------------------------------------------------- Patient record actions

  @WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH @PP-PAT-02.01
  Scenario: PP-PAT-02.01 - Patient record - Send email from record
    Given As a user I am on Provider Portal homepage and Navigate to Search Patient
    And As I enter the Search Patient details "&PAT06_SEARCH_PATIENT&"
    When I Click the Search button and verify the search results
    And I open the Patient record from the search results
    And I click the Send a Message button on the Patient record
    And I select the Location, Service Name, Subject, Body and Attach file "&PAT06_SEND_MESSAGE_DETAILS&"
    And I click the Send Message button and verify the message sent successfully popup
    And I navigate to the Provider Inbox from the Patient record
    Then I navigate to Sent items and verify the Sent "&PAT06_SEND_MESSAGE_DETAILS&"

  @WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH @PP-PAT-02.02
  Scenario: PP-PAT-02.02 - Patient record - View goals
    Given As a Provider I open the patient record "&PAT_SEARCH_PATIENT&"
    When I open "View Goals" from the patient record
    Then the goals must be shown for each filter "&PAT_02_GOAL_FILTERS&"

  # MANUAL (24-Dec-2026, user): the address marker on UAT 9.3.7 is a plain icon with no link - no Google map opens.
  # Checked manually (no checklist row of its own).
  #@WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH @PP-PAT-02.03
  #Scenario: PP-PAT-02.03 - Patient record - Address map
  #  Given As a Provider I open the patient record "&PAT_SEARCH_PATIENT&"
  #  Then the address map icon must open the Google map of the patient location

  # ---------------------------------------------------------------- Health Summary
  # Tab names are the live UI labels; the column lists come from the test data.

  @WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH @PP-PAT-03.01
  Scenario: PP-PAT-03.01 - Health Summary - Record type: Medications
    Given As a Provider I open the patient record "&PAT_SEARCH_PATIENT&"
    When I open "View Health Summary" from the patient record
    And I open the "Prescriptions" tab
    Then the Health Centre entries must show the columns "&PAT_03_01_PRESCRIPTIONS_COLUMNS&" and the Location Name in the grid and in More Info
    And the patient entries must be displayed when the tab offers them

  @WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH @PP-PAT-03.02
  Scenario: PP-PAT-03.02 - Health Summary - Record type: Allergies
    Given As a Provider I open the patient record "&PAT_SEARCH_PATIENT&"
    When I open "View Health Summary" from the patient record
    And I open the "Allergies" tab
    Then the Health Centre entries must show the columns "&PAT_03_02_ALLERGIES_COLUMNS&" and the Location Name in the grid and in More Info
    And the patient entries must be displayed when the tab offers them

  @WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH @PP-PAT-03.03
  Scenario: PP-PAT-03.03 - Health Summary - Record type: Classification
    Given As a Provider I open the patient record "&PAT_SEARCH_PATIENT&"
    When I open "View Health Summary" from the patient record
    And I open the "Conditions" tab
    Then the Health Centre entries must show the columns "&PAT_03_03_CONDITIONS_COLUMNS&" and the Location Name in the grid and in More Info
    And the patient entries must be displayed when the tab offers them

  @WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH @PP-PAT-03.04
  Scenario: PP-PAT-03.04 - Health Summary - Record type: Immunisation
    Given As a Provider I open the patient record "&PAT_SEARCH_PATIENT&"
    When I open "View Health Summary" from the patient record
    And I open the "Immunisations" tab
    Then the Health Centre entries must show the columns "&PAT_03_04_IMMUNISATIONS_COLUMNS&" and the Location Name in the grid and in More Info
    And the patient entries must be displayed when the tab offers them

  # MANUAL (24-Dec-2026, user): the Clinician Notes tab count shows records but the Health Centre entries grid loads 0 and has no Location Name column.
  #@WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH @PP-PAT-03.05
  #Scenario: PP-PAT-03.05 - Health Summary - Record type: Clinical Notes
  #  Given As a Provider I open the patient record "&PAT_SEARCH_PATIENT&"
  #  When I open "View Health Summary" from the patient record
  #  And I open the "Clinician Notes" tab
  #  Then the Health Centre entries must show the columns "&PAT_03_05_CLINICIAN_NOTES_COLUMNS&" and the Location Name in the grid and in More Info
  #  And the patient entries must be displayed when the tab offers them

  @WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH @PP-PAT-03.06
  Scenario: PP-PAT-03.06 - Health Summary - Record type: Lab Results
    Given As a Provider I open the patient record "&PAT_SEARCH_PATIENT&"
    When I open "View Health Summary" from the patient record
    And I open the "Lab Results" tab
    Then the Health Centre entries must show the columns "&PAT_03_06_LAB_RESULTS_COLUMNS&" and the Location Name in the grid and in More Info
    And the patient entries must be displayed when the tab offers them

  @WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH @PP-PAT-03.07
  Scenario: PP-PAT-03.07 - Health Summary - Record type: Recalls
    Given As a Provider I open the patient record "&PAT_SEARCH_PATIENT&"
    When I open "View Health Summary" from the patient record
    And I open the "Recalls" tab
    Then the Health Centre entries must show the columns "&PAT_03_07_RECALLS_COLUMNS&" and the Location Name in the grid and in More Info
    And the patient entries must be displayed when the tab offers them

  # ---------------------------------------------------------------- Journal

  # MANUAL (24-Dec-2026, user): the patient has no shared journal entries on UAT (View Journal (0)).
  #@WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH @PP-PAT-05.01
  #Scenario: PP-PAT-05.01 - Journal - Shared journal records
  #  Given As a Provider I open the patient record "&PAT_SEARCH_PATIENT&"
  #  When I open "View Journal" from the patient record
  #  Then the journal must show the shared entries with More Info

  # ---------------------------------------------------------------- Health Indicators

  @WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH @PP-PAT-06.01
  Scenario: PP-PAT-06.01 - Health Indicators - View all 17 indicators
    Given As a Provider I open the patient record "&PAT_SEARCH_PATIENT&"
    When I open "View Health Indicator" from the patient record
    Then the Health Indicators must show the indicator tabs "&PAT_06_INDICATOR_TABS&" each with the grid columns "&PAT_06_GRID_COLUMNS&"

  @WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH @PP-PAT-06.19
  Scenario: PP-PAT-06.19 - Health Indicators - Graph filters
    Given As a Provider I open the patient record "&PAT_SEARCH_PATIENT&"
    When I open "View Health Indicator" from the patient record
    And I open the health indicator tab "Summary"
    And I apply the health indicator graph filter "&PAT_06_19_ALL_LINE_FILTER&"
    Then the graph must plot "&PAT_06_19_ALL_LINE_FILTER&" as a "Line Chart"
    When I apply the health indicator graph filter "&PAT_06_19_ALL_BAR_FILTER&"
    Then the graph must plot "&PAT_06_19_ALL_BAR_FILTER&" as a "Bar Chart"
    When I apply the health indicator graph filter "&PAT_06_19_PATIENT_FILTER&"
    And I apply the health indicator graph filter "&PAT_06_19_HEALTH_CENTRE_FILTER&"
    Then the graph must plot "&PAT_06_19_HEALTH_CENTRE_FILTER&" as a "Line Chart"
    And the graphs for "&PAT_06_19_PATIENT_FILTER&" and "&PAT_06_19_HEALTH_CENTRE_FILTER&" must differ

  # ---------------------------------------------------------------- Health Indicators: add and edit (PP-PAT-06.02 - 06.18)
  # One data-driven outline; each indicator is its own tagged Examples block.
  # Indicator data = Tab;Type;Add values;Edit value;Add row text;Edit row text;Patient category;Patient tab

  @WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH
  Scenario Outline: PP-PAT-06.xx - Health Indicators - Add and edit: <Indicator Name>
    Given As a Provider I open the patient record "&PAT_SEARCH_PATIENT&"
    When I open "View Health Indicator" from the patient record
    And I open the health indicator tab "<Indicator>"
    Then the indicator grid must show the columns "&PAT_06_GRID_COLUMNS&"
    When I click Add New for the health indicator "<Indicator>"
    And I enter the health indicator values "<Indicator>" and Confirm & Save
    Then today's provider entry for "<Indicator>" must be listed
    When I edit today's provider entry for "<Indicator>"
    Then the edited entry for "<Indicator>" must be listed

    @PP-PAT-06.02
    Examples: Alcohol
      | Indicator Name | Indicator           |
      | Alcohol        | &PAT_06_02_ALCOHOL& |

    @PP-PAT-06.03
    Examples: Anxiety Severity
      | Indicator Name   | Indicator                    |
      | Anxiety Severity | &PAT_06_03_ANXIETY_SEVERITY& |

    @PP-PAT-06.04
    Examples: Drinking Survey
      | Indicator Name  | Indicator                   |
      | Drinking Survey | &PAT_06_04_DRINKING_SURVEY& |

    @PP-PAT-06.05
    Examples: Depression
      | Indicator Name | Indicator              |
      | Depression     | &PAT_06_05_DEPRESSION& |

    @PP-PAT-06.06
    Examples: Blood Pressure
      | Indicator Name | Indicator                  |
      | Blood Pressure | &PAT_06_06_BLOOD_PRESSURE& |

    @PP-PAT-06.07
    Examples: Blood Sugar
      | Indicator Name | Indicator               |
      | Blood Sugar    | &PAT_06_07_BLOOD_SUGAR& |

    @PP-PAT-06.08
    Examples: BMI
      | Indicator Name | Indicator       |
      | BMI            | &PAT_06_08_BMI& |

    @PP-PAT-06.10
    Examples: HDL
      | Indicator Name | Indicator       |
      | HDL            | &PAT_06_10_HDL& |

    @PP-PAT-06.11
    Examples: LDL
      | Indicator Name | Indicator       |
      | LDL            | &PAT_06_11_LDL& |

    @PP-PAT-06.12
    Examples: Height
      | Indicator Name | Indicator          |
      | Height         | &PAT_06_12_HEIGHT& |

    @PP-PAT-06.13
    Examples: Peak Flow
      | Indicator Name | Indicator             |
      | Peak Flow      | &PAT_06_13_PEAK_FLOW& |

    @PP-PAT-06.14
    Examples: Smoking
      | Indicator Name | Indicator           |
      | Smoking        | &PAT_06_14_SMOKING& |

    @PP-PAT-06.15
    Examples: Total Cholesterol
      | Indicator Name    | Indicator                     |
      | Total Cholesterol | &PAT_06_15_TOTAL_CHOLESTEROL& |

    @PP-PAT-06.16
    Examples: Triglycerides
      | Indicator Name | Indicator                 |
      | Triglycerides  | &PAT_06_16_TRIGLYCERIDES& |

    @PP-PAT-06.17
    Examples: Waist Size
      | Indicator Name | Indicator              |
      | Waist Size     | &PAT_06_17_WAIST_SIZE& |

    @PP-PAT-06.18
    Examples: Weight
      | Indicator Name | Indicator          |
      | Weight         | &PAT_06_18_WEIGHT& |

  # HbA1c also checks the measurement unit on the Add New form and in the grid.
  @WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH @PP-PAT-06.09
  Scenario: PP-PAT-06.09 - Health Indicators - Add and edit: HbA1c
    Given As a Provider I open the patient record "&PAT_SEARCH_PATIENT&"
    When I open "View Health Indicator" from the patient record
    And I open the health indicator tab "&PAT_06_09_HBA1C&"
    Then the indicator grid must show the columns "&PAT_06_GRID_COLUMNS&"
    When I click Add New for the health indicator "&PAT_06_09_HBA1C&"
    And the Add New form must show the measurement unit "&PAT_06_09_HBA1C_UNIT&"
    And I enter the health indicator values "&PAT_06_09_HBA1C&" and Confirm & Save
    Then today's provider entry for "&PAT_06_09_HBA1C&" must be listed
    And today's entry for "&PAT_06_09_HBA1C&" must show the unit "&PAT_06_09_HBA1C_UNIT&"
    When I edit today's provider entry for "&PAT_06_09_HBA1C&"
    Then the edited entry for "&PAT_06_09_HBA1C&" must be listed

  # ---------------------------------------------------------------- Patient: Health Indicators

  @WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH @PP-PAT-02.01
  Scenario: PP-PAT-02.01 - Patient receives the message sent from the patient record
    Given As a user I am on HomePage and navigate to Inbox
    When I verify received "&PAT06_SEND_MESSAGE_DETAILS&" in the Patient Inbox

  @WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH
  Scenario Outline: PP-PAT-06.xx - Patient sees the provider <Indicator Name> entry
    Given As a Patient I open the Health Centre entries of the health indicator "<Indicator>"
    Then the patient must see the provider entry for "<Indicator>"

    @PP-PAT-06.02
    Examples: Alcohol
      | Indicator Name | Indicator           |
      | Alcohol        | &PAT_06_02_ALCOHOL& |

    @PP-PAT-06.03
    Examples: Anxiety Severity
      | Indicator Name   | Indicator                    |
      | Anxiety Severity | &PAT_06_03_ANXIETY_SEVERITY& |

    @PP-PAT-06.04
    Examples: Drinking Survey
      | Indicator Name  | Indicator                   |
      | Drinking Survey | &PAT_06_04_DRINKING_SURVEY& |

    @PP-PAT-06.05
    Examples: Depression
      | Indicator Name | Indicator              |
      | Depression     | &PAT_06_05_DEPRESSION& |

    @PP-PAT-06.06
    Examples: Blood Pressure
      | Indicator Name | Indicator                  |
      | Blood Pressure | &PAT_06_06_BLOOD_PRESSURE& |

    @PP-PAT-06.07
    Examples: Blood Sugar
      | Indicator Name | Indicator               |
      | Blood Sugar    | &PAT_06_07_BLOOD_SUGAR& |

    @PP-PAT-06.08
    Examples: BMI
      | Indicator Name | Indicator       |
      | BMI            | &PAT_06_08_BMI& |

    @PP-PAT-06.09
    Examples: HbA1c
      | Indicator Name | Indicator         |
      | HbA1c          | &PAT_06_09_HBA1C& |

    @PP-PAT-06.10
    Examples: HDL
      | Indicator Name | Indicator       |
      | HDL            | &PAT_06_10_HDL& |

    @PP-PAT-06.11
    Examples: LDL
      | Indicator Name | Indicator       |
      | LDL            | &PAT_06_11_LDL& |

    @PP-PAT-06.12
    Examples: Height
      | Indicator Name | Indicator          |
      | Height         | &PAT_06_12_HEIGHT& |

    @PP-PAT-06.13
    Examples: Peak Flow
      | Indicator Name | Indicator             |
      | Peak Flow      | &PAT_06_13_PEAK_FLOW& |

    @PP-PAT-06.14
    Examples: Smoking
      | Indicator Name | Indicator           |
      | Smoking        | &PAT_06_14_SMOKING& |

    @PP-PAT-06.15
    Examples: Total Cholesterol
      | Indicator Name    | Indicator                     |
      | Total Cholesterol | &PAT_06_15_TOTAL_CHOLESTEROL& |

    @PP-PAT-06.16
    Examples: Triglycerides
      | Indicator Name | Indicator                 |
      | Triglycerides  | &PAT_06_16_TRIGLYCERIDES& |

    @PP-PAT-06.17
    Examples: Waist Size
      | Indicator Name | Indicator              |
      | Waist Size     | &PAT_06_17_WAIST_SIZE& |

    @PP-PAT-06.18
    Examples: Weight
      | Indicator Name | Indicator          |
      | Weight         | &PAT_06_18_WEIGHT& |

  # ---------------------------------------------------------------- Provider: delete the entries

  @WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |


  @WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH
  Scenario Outline: PP-PAT-06.xx - Health Indicators - Delete the provider <Indicator Name> entry
    Given As a Provider I open the patient record "&PAT_SEARCH_PATIENT&"
    When I open "View Health Indicator" from the patient record
    And I delete today's provider entries for "<Indicator>"
    Then no provider entry of today must remain for "<Indicator>"

    @PP-PAT-06.02
    Examples: Alcohol
      | Indicator Name | Indicator           |
      | Alcohol        | &PAT_06_02_ALCOHOL& |

    @PP-PAT-06.03
    Examples: Anxiety Severity
      | Indicator Name   | Indicator                    |
      | Anxiety Severity | &PAT_06_03_ANXIETY_SEVERITY& |

    @PP-PAT-06.04
    Examples: Drinking Survey
      | Indicator Name  | Indicator                   |
      | Drinking Survey | &PAT_06_04_DRINKING_SURVEY& |

    @PP-PAT-06.05
    Examples: Depression
      | Indicator Name | Indicator              |
      | Depression     | &PAT_06_05_DEPRESSION& |

    @PP-PAT-06.06
    Examples: Blood Pressure
      | Indicator Name | Indicator                  |
      | Blood Pressure | &PAT_06_06_BLOOD_PRESSURE& |

    @PP-PAT-06.07
    Examples: Blood Sugar
      | Indicator Name | Indicator               |
      | Blood Sugar    | &PAT_06_07_BLOOD_SUGAR& |

    @PP-PAT-06.09
    Examples: HbA1c
      | Indicator Name | Indicator         |
      | HbA1c          | &PAT_06_09_HBA1C& |

    @PP-PAT-06.10
    Examples: HDL
      | Indicator Name | Indicator       |
      | HDL            | &PAT_06_10_HDL& |

    @PP-PAT-06.11
    Examples: LDL
      | Indicator Name | Indicator       |
      | LDL            | &PAT_06_11_LDL& |

    @PP-PAT-06.12
    Examples: Height
      | Indicator Name | Indicator          |
      | Height         | &PAT_06_12_HEIGHT& |

    @PP-PAT-06.13
    Examples: Peak Flow
      | Indicator Name | Indicator             |
      | Peak Flow      | &PAT_06_13_PEAK_FLOW& |

    @PP-PAT-06.14
    Examples: Smoking
      | Indicator Name | Indicator           |
      | Smoking        | &PAT_06_14_SMOKING& |

    @PP-PAT-06.15
    Examples: Total Cholesterol
      | Indicator Name    | Indicator                     |
      | Total Cholesterol | &PAT_06_15_TOTAL_CHOLESTEROL& |

    @PP-PAT-06.16
    Examples: Triglycerides
      | Indicator Name | Indicator                 |
      | Triglycerides  | &PAT_06_16_TRIGLYCERIDES& |

    @PP-PAT-06.17
    Examples: Waist Size
      | Indicator Name | Indicator              |
      | Waist Size     | &PAT_06_17_WAIST_SIZE& |

    @PP-PAT-06.18
    Examples: Weight
      | Indicator Name | Indicator          |
      | Weight         | &PAT_06_18_WEIGHT& |

  # BMI also creates Height and Weight entries; remove those too.
  @WEB @PROVIDER_PATIENT_RECORDS @PROVIDER_HAPPY_PATH @PP-PAT-06.08
  Scenario: PP-PAT-06.08 - Health Indicators - Delete the provider BMI entry
    Given As a Provider I open the patient record "&PAT_SEARCH_PATIENT&"
    When I open "View Health Indicator" from the patient record
    And I delete today's provider entries for "&PAT_06_08_BMI&"
    Then no provider entry of today must remain for "&PAT_06_08_BMI&"
    And I delete today's provider entries created by BMI on the tabs "&PAT_06_08_BMI_CREATED_TABS&"
