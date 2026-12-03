@WEB @MMH_REPORT_ADMIN
Feature: MMH Report Admin & Access Permission
  Source: MMH Provider Portal Happy Path Checklist V9.3.2 FINAL, rows 428-441,
  parent PP-RPT-04, Stage "17. Reporting", Module "MMH Report Admin & Access
  Permission", Scenario "National / DHB / PHO reports and access", baseline
  "Verified - Team", integration Reporting, priority P3.
  Preconditions (exact from the checklist rows): Helpdesk user; report access
  permission. Provided by the Background provider login.
  Variants and expected results (exact from the checklist rows, embedded in
  docs/migration/batches/rpt04/assignment.json):
    PP-RPT-04.01 (row 428) Grant report access role: Patient Portal Reports ->
      Access Permission -> Report Access Role -> email -> Add; log in as that
      provider. Expected: 'Role added to the user'; MMH Usage Report menu shown.
    PP-RPT-04.02 (row 429) Authorise user for a report: Access Permission ->
      select report -> select user -> add; log in as that user -> open report.
      Expected: User sees only authorised reports; others hidden.
    PP-RPT-04.03-.14 (rows 430-441) Report Admin -> select '<report name>' ->
      move user -> select DHB/PHO where required; MMH Usage Reports -> open
      report; Download Excel; download PDF. Expected: Summary grid, username
      and time zone shown; Excel and PDF download.
  LIVE BOUNDARY: granting a report access role (04.01), authorising a user for
  a report (04.02) and moving a user onto a report's access list (04.03-.14)
  are live access-permission mutations - they change who can access which
  report. They are authored only; execution requires the explicit approved
  helpdesk/report-admin scope and must target automation-owned provider/user
  fixtures, never a production account.
  EXPORT BOUNDARY: the Excel and PDF downloads (04.03-.14) are asserted via the
  suite's download-success indicator ("File downloaded successfully"); no
  file-content assertion is fabricated because the UI does not expose one.
  LOCATOR BOUNDARY: no live DOM session was available during authoring; all
  locators are convention-based (Angular Material patterns of the sibling
  provider pages PaymentReportPage / SehrAuditPage / PracticeDirectoryPage)
  and remain execution-pending live-DOM certification.

  Background: Helpdesk user with report access permission.
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_RPT_04_01
  Scenario: PP-RPT-04.01 - Grant report access role
    Given As a Provider I am on HomePage and navigate to Access Permission
    When I open the Report Access Role section and grant the report access role to the user with email "&RPT_04_ROLE_USER_EMAIL&"
    Then the role added to the user message is displayed
    And I log out of the Provider portal
    And As a user I am on MMH login Page
    And I enter "&RPT_04_ROLE_USER_EMAIL&" and "&RPT_04_ROLE_USER_PASSWORD&" For Beta
    And I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Then the MMH Usage Reports menu is displayed

  @PP_RPT_04_02
  Scenario: PP-RPT-04.02 - Authorise user for a report
    Given As a Provider I am on HomePage and navigate to Access Permission
    When I select the report "&RPT_04_AUTHORISED_REPORT&" and the user "&RPT_04_AUTHORISED_USER_EMAIL&" and add the report access
    Then the report "&RPT_04_AUTHORISED_REPORT&" is shown as authorised for the user
    And I log out of the Provider portal
    And As a user I am on MMH login Page
    And I enter "&RPT_04_AUTHORISED_USER_EMAIL&" and "&RPT_04_AUTHORISED_USER_PASSWORD&" For Beta
    And I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    When I open MMH Usage Reports
    Then the report "&RPT_04_AUTHORISED_REPORT&" is available in MMH Usage Reports
    And the unauthorised report "&RPT_04_UNAUTHORISED_REPORT&" is hidden from MMH Usage Reports
    And I open the report "&RPT_04_AUTHORISED_REPORT&" in MMH Usage Reports

  @MMH_REPORT_ADMIN_REPORTS
  Scenario Outline: PP-RPT-04.03 - PP-RPT-04.14 - Generate and verify an MMH usage report
    Given As a Provider I am on HomePage and navigate to Report Admin
    When I select the report "<REPORT_NAME>" in Report Admin and move the user "&RPT_04_REPORT_USER_EMAIL&" selecting DHB "&RPT_04_REPORT_DHB&" and PHO "&RPT_04_REPORT_PHO&" where required
    And I open MMH Usage Reports
    And I open the report "<REPORT_NAME>" in MMH Usage Reports
    Then the report "<REPORT_NAME>" summary grid is shown with the username "&EMAIL&" and the time zone
    And I download the report as Excel
    And I download the report as PDF

    @PP_RPT_04_03
    Examples: PP-RPT-04.03 - MMH National report by DHB (row 430)
      | REPORT_NAME |
      | MMH National report by DHB |

    @PP_RPT_04_04
    Examples: PP-RPT-04.04 - MMH DHB report by PHO (row 431)
      | REPORT_NAME |
      | MMH DHB report by PHO |

    @PP_RPT_04_05
    Examples: PP-RPT-04.05 - MMH PHO MoH Qtrly report (row 432)
      | REPORT_NAME |
      | MMH PHO MoH Qtrly report |

    @PP_RPT_04_06
    Examples: PP-RPT-04.06 - MMH PHO Ethnicity report (row 433)
      | REPORT_NAME |
      | MMH PHO Ethnicity report |

    @PP_RPT_04_07
    Examples: PP-RPT-04.07 - MMH National report by PHO (row 434)
      | REPORT_NAME |
      | MMH National report by PHO |

    @PP_RPT_04_08
    Examples: PP-RPT-04.08 - MMH DHB report by practice (row 435)
      | REPORT_NAME |
      | MMH DHB report by practice |

    @PP_RPT_04_09
    Examples: PP-RPT-04.09 - MMH PHO MoH Monthly report (row 436)
      | REPORT_NAME |
      | MMH PHO MoH Monthly report |

    @PP_RPT_04_10
    Examples: PP-RPT-04.10 - MMH PHO BIST report (row 437)
      | REPORT_NAME |
      | MMH PHO BIST report |

    @PP_RPT_04_11
    Examples: PP-RPT-04.11 - MMH National report by practice (row 438)
      | REPORT_NAME |
      | MMH National report by practice |

    @PP_RPT_04_12
    Examples: PP-RPT-04.12 - MMH PHO report by practice (row 439)
      | REPORT_NAME |
      | MMH PHO report by practice |

    @PP_RPT_04_13
    Examples: PP-RPT-04.13 - MMH PHO MoH Weekly report (row 440)
      | REPORT_NAME |
      | MMH PHO MoH Weekly report |

    @PP_RPT_04_14
    Examples: PP-RPT-04.14 - MMH ACC BIST Report (row 441)
      | REPORT_NAME |
      | MMH ACC BIST Report |
