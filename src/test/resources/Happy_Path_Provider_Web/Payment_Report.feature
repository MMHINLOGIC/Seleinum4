@WEB @PAYMENT_REPORT
Feature: Payment Report
  Source: PP-PAY-03.01 / PP-PAY-03.02 (Parent PP-PAY-03, Stage "11. Online Payments",
  Module "Payment Report", Scenario "Review online payments",
  sheet "Happy Path Checklist" of
  config/excel/MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx, rows 245-246).
  Precondition: payments exist (Windcave integration); provider signed in.
  Steps 03.01: Reporting -> Payment Report -> health centre, location, status
  (Any/Approved/Declined), dates, text -> Search.
  Expected 03.01: payment details grid shown.
  Steps 03.02: Payment Report -> Export to PDF; Export to Excel.
  Expected 03.02: files download with grid data (asserted via the export
  download-success indicator and the displayed payment grid; no file-content
  assertion is fabricated because the UI does not expose one).
  LOCATOR BOUNDARY: the Reporting menu entry, the Payment Report search filters
  and the export controls are convention-based (mirroring the verified Angular
  Material patterns of OnlinePaymentSettingsPage and PracticeDirectoryPage);
  no live session was available for DOM certification, so they remain
  execution-pending.

  Background:
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_PAY_03_01
  Scenario: PP-PAY-03.01 - Search payments
    Given As a Provider I am on HomePage and navigate to the Payment Report page
    When I search the Payment Report for health centre "&HEALTH_CENTRE&" and location "&LOCATION&" with status "&PAYMENT_REPORT_SEARCH_STATUS&" from date "&PAYMENT_REPORT_FROM_DATE&" and to date "&PAYMENT_REPORT_TO_DATE&" and text "&PAYMENT_REPORT_SEARCH_TEXT&"
    Then I should see the payment details grid displayed with payment results

  @PP_PAY_03_02
  Scenario: PP-PAY-03.02 - Export PDF and Excel
    Given As a Provider I am on HomePage and navigate to the Payment Report page
    When I export the Payment Report to PDF
    And I export the Payment Report to Excel
    Then I should see the payment details grid displayed with payment results
