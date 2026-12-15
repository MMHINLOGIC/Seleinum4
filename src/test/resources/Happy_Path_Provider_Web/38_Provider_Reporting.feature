Feature: Provider Reporting - Usage Query, Usage Reports and Staff List


  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |
  # ---------------------------------------------------------------- Usage Query

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-01
  Scenario: PP-RPT-01 - Run usage query - Search and export
    Given As a Provider I open "Usage Query" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    And I enter the Usage Query filters "&RPT_01_USAGE_QUERY_FILTERS&" and click Search
    Then the report grid must show the columns "&RPT_01_USAGE_QUERY_COLUMNS&" with data rows containing "&RPT_01_EXPECTED_ROW_TEXT&"
    And I export the report to "Excel" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-02
  Scenario: PP-RPT-02 - Run usage query - Service Type Active / Inactive
    Given As a Provider I open "Usage Query" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    And I select the Usage Query service type status "Active" and click Search
    Then the Service Type list and the report grid must show only the "Active" services
    When I select the Usage Query service type status "Inactive" and click Search
    Then the Service Type list and the report grid must show only the "Inactive" services

  # ---------------------------------------------------------------- Usage Reports
  # Report labels are the live UI labels. Reports with filters keep their default
  # filters (location, staff, last month) and are searched.

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-02.01
  Scenario: PP-RPT-02.01 - Report 1: Patient Registration Overview
    Given As a Provider I open "Usage Reports" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    And I select the usage report "Report 1: Patient Registration Overview" and click Search when required
    Then the report grid must show the columns "&RPT_02_01_COLUMNS&"
    And I export the report to "PDF" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"
    And I export the report to "Excel" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-02.02
  Scenario: PP-RPT-02.02 - Report 2: Patient Registration - Ethnicity Breakdown
    Given As a Provider I open "Usage Reports" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    And I select the usage report "Report 2: Patient Registration - Ethnicity Breakdown" and click Search when required
    Then the report grid must show the columns "&RPT_02_02_COLUMNS&"
    And I export the report to "PDF" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"
    And I export the report to "Excel" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-02.03
  Scenario: PP-RPT-02.03 - Report 3: Patient List - Not Registered on MMH
    Given As a Provider I open "Usage Reports" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    And I select the usage report "Report 3: Patient List - Not Registered on MMH" and click Search when required
    Then the report grid must show the columns "&RPT_02_03_COLUMNS&"
    And I export the report to "PDF" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"
    And I export the report to "Excel" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-02.04
  Scenario: PP-RPT-02.04 - Report 4: Patient List - Registered and Activated
    Given As a Provider I open "Usage Reports" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    And I select the usage report "Report 4: Patient List - Registered and Activated" and click Search when required
    Then the report grid must show the columns "&RPT_02_04_COLUMNS&"
    And I export the report to "PDF" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"
    And I export the report to "Excel" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-02.05
  Scenario: PP-RPT-02.05 - Report 5: Patient List - Registered and Yet To Activate
    Given As a Provider I open "Usage Reports" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    And I select the usage report "Report 5: Patient List - Registered and Yet To Activate" and click Search when required
    Then the report grid must show the columns "&RPT_02_05_COLUMNS&"
    And I export the report to "PDF" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"
    And I export the report to "Excel" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-02.06
  Scenario: PP-RPT-02.06 - Report 6: Patient List - Suspended
    Given As a Provider I open "Usage Reports" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    And I select the usage report "Report 6: Patient List - Suspended" and click Search when required
    Then the report grid must show the columns "&RPT_02_06_COLUMNS&"
    And I export the report to "PDF" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"
    And I export the report to "Excel" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-02.07
  Scenario: PP-RPT-02.07 - Report 7: Staff Activation Overview
    Given As a Provider I open "Usage Reports" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    And I select the usage report "Report 7: Staff Activation Overview" and click Search when required
    Then the report grid must show the columns "&RPT_02_07_COLUMNS&"
    And I export the report to "PDF" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"
    And I export the report to "Excel" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-02.08
  Scenario: PP-RPT-02.08 - Report 8: Patient Login Count
    Given As a Provider I open "Usage Reports" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    And I select the usage report "Report 8: Patient Login Count" and click Search when required
    Then the report grid must show the columns "&RPT_02_08_COLUMNS&"
    And I export the report to "PDF" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"
    And I export the report to "Excel" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-02.09
  Scenario: PP-RPT-02.09 - Report 9: Staff Login Count
    Given As a Provider I open "Usage Reports" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    And I select the usage report "Report 9: Staff Login Count" and click Search when required
    Then the report grid must show the columns "&RPT_02_09_COLUMNS&"
    And I export the report to "PDF" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"
    And I export the report to "Excel" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-02.10
  Scenario: PP-RPT-02.10 - Report 10: Secure Mail usage by patient
    Given As a Provider I open "Usage Reports" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    And I select the usage report "Report 10: Secure Mail usage by patient" and click Search when required
    Then the report grid must show the columns "&RPT_02_10_COLUMNS&"
    And I export the report to "PDF" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"
    And I export the report to "Excel" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-02.11
  Scenario: PP-RPT-02.11 - Report 11: Secure Mail usage by staff
    Given As a Provider I open "Usage Reports" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    And I select the usage report "Report 11: Secure Mail usage by staff" and click Search when required
    Then the report grid must show the columns "&RPT_02_11_COLUMNS&"
    And I export the report to "PDF" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"
    And I export the report to "Excel" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-02.12
  Scenario: PP-RPT-02.12 - Report 12: Online Appointment Usage
    Given As a Provider I open "Usage Reports" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    And I select the usage report "Report 12: Online Appointment Usage" and click Search when required
    Then the report grid must show the columns "&RPT_02_12_COLUMNS&"
    And I export the report to "PDF" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"
    And I export the report to "Excel" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-02.13
  Scenario: PP-RPT-02.13 - Report 13: Repeat Prescription Usage
    Given As a Provider I open "Usage Reports" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    And I select the usage report "Report 13: Repeat Prescription Usage" and click Search when required
    Then the report grid must show the columns "&RPT_02_13_COLUMNS&"
    And I export the report to "PDF" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"
    And I export the report to "Excel" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-02.14
  Scenario: PP-RPT-02.14 - Report 14: Patient Registered by
    Given As a Provider I open "Usage Reports" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    And I select the usage report "Report 14: Patient Registered by" and click Search when required
    Then the report grid must show the columns "&RPT_02_14_COLUMNS&"
    And I export the report to "PDF" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"
    And I export the report to "Excel" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-02.15
  Scenario: PP-RPT-02.15 - Report 15: Patient Default Provider
    Given As a Provider I open "Usage Reports" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    And I select the usage report "Report 15: Patient Default Provider" and click Search when required
    Then the report grid must show the columns "&RPT_02_15_COLUMNS&"
    And I export the report to "PDF" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"
    And I export the report to "Excel" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-02.16
  Scenario: PP-RPT-02.16 - Report 16: Video Consultations Usage
    Given As a Provider I open "Usage Reports" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    And I select the usage report "Report 16: Video Consultations Usage" and click Search when required
    Then the report grid must show the columns "&RPT_02_16_COLUMNS&"
    And I export the report to "PDF" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"
    And I export the report to "Excel" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-02.17
  Scenario: PP-RPT-02.17 - Report 17: Patient List - Linked Patients
    Given As a Provider I open "Usage Reports" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    And I select the usage report "Report 17: Patient List - Linked Patients" and click Search when required
    Then the report grid must show the columns "&RPT_02_17_COLUMNS&"
    And I export the report to "PDF" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"
    And I export the report to "Excel" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-02.18
  Scenario: PP-RPT-02.18 - Report 18: Patient List - Incorrect / Opted out Mobile Numbers
    Given As a Provider I open "Usage Reports" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    And I select the usage report "Report 18: Patient List - Incorrect / Opted out Mobile Numbers" and click Search when required
    Then the report grid must show the columns "&RPT_02_18_COLUMNS&"
    And I export the report to "PDF" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"
    And I export the report to "Excel" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-02.19
  Scenario: PP-RPT-02.19 - Report 19: Sent SMS Logs
    Given As a Provider I open "Usage Reports" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    And I select the usage report "Report 19: Sent SMS Logs" and click Search when required
    Then the report grid must show the columns "&RPT_02_19_COLUMNS&"
    And I export the report to "PDF" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"
    And I export the report to "Excel" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-02.20
  Scenario: PP-RPT-02.20 - Report 20: Data Breach Report
    Given As a Provider I open "Usage Reports" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    And I select the usage report "Report 20: Data Breach Report" and click Search when required
    Then the report grid must show the columns "&RPT_02_20_COLUMNS&"
    And I export the report to "PDF" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"
    And I export the report to "Excel" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-02.21
  Scenario: PP-RPT-02.21 - Report 21: NES-Based Data Breach Report
    Given As a Provider I open "Usage Reports" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    And I select the usage report "Report 21: NES-Based Data Breach Report" and click Search when required
    Then the report grid must show the columns "&RPT_02_21_COLUMNS&"
    And I export the report to "PDF" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"
    And I export the report to "Excel" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"

  # ---------------------------------------------------------------- Staff List

  @WEB @PROVIDER_REPORTING @PROVIDER_HAPPY_PATH @PP-RPT-03
  Scenario: PP-RPT-03 - Staff list - View and export
    Given As a Provider I open "Staff List" under Reporting
    When I select the health centre "&RPT_HEALTH_CENTRE&" on the report page
    Then the report grid must show the columns "&RPT_03_STAFF_LIST_COLUMNS&" with data rows
    And I export the report to "PDF" and should see the message "&RPT_EXPORT_SUCCESS_MESSAGE&"
