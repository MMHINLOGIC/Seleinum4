Feature: MMH Report Admin & Access Permission


  @WEB @MMH_REPORT_ADMIN @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address        | Password                |
      | &REPORT_ADMIN_EMAIL& | &REPORT_ADMIN_PASSWORD& |

  # NEED LOGINS (24-Dec-2026, user): PP-RPT-04.01 / 04.02 need the Patient Portal Reports -> Access Permission /
  # Report Admin pages; the Report Admin login on UAT 9.3.7 has no such menu (checked: full side menu logged).
  #@WEB @PROVIDER_HAPPY_PATH @MMH_REPORT_ADMIN @PP-LOG-03.02 @PP-OUT-01.01 @PP-OUT-01.02 @PP-RPT-04.01
  #Scenario: PP-RPT-04.01 - Grant report access role
  #  Given As a Provider I am on HomePage and navigate to Access Permission
  #  When I open the Report Access Role section and grant the report access role to the user with email "&RPT_04_ROLE_USER_EMAIL&"
  #  Then the role added to the user message is displayed
  #  And I log out of the Provider portal
  #  And the provider is on the MMH login page with a cleared browser session
  #  When the provider enters "&RPT_04_ROLE_USER_EMAIL&" and "&RPT_04_ROLE_USER_PASSWORD&" on the provider login page
  #  Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
  #  Then the MMH Usage Reports menu is displayed

  #@WEB @PROVIDER_HAPPY_PATH @MMH_REPORT_ADMIN @PP-LOG-03.02 @PP-OUT-01.01 @PP-RPT-04.02
  #Scenario: PP-RPT-04.02 - Authorise user for a report
  #  Given As a Provider I am on HomePage and navigate to Access Permission
  #  When I select the report "&RPT_04_AUTHORISED_REPORT&" and the user "&RPT_04_AUTHORISED_USER_EMAIL&" and add the report access
  #  Then the report "&RPT_04_AUTHORISED_REPORT&" is shown as authorised for the user
  #  And I log out of the Provider portal
  #  And the provider is on the MMH login page with a cleared browser session
  #  When the provider enters "&RPT_04_AUTHORISED_USER_EMAIL&" and "&RPT_04_AUTHORISED_USER_PASSWORD&" on the provider login page
  #  Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
  #  When I open MMH Usage Reports
  #  Then the report "&RPT_04_AUTHORISED_REPORT&" is available in MMH Usage Reports
  #  And the unauthorised report "&RPT_04_UNAUTHORISED_REPORT&" is hidden from MMH Usage Reports
  #  And I open the report "&RPT_04_AUTHORISED_REPORT&" in MMH Usage Reports

  # 24-Dec-2026 (user): the usage reports open from the side menu "Ministry Reports" (page "Manage My Health usage
  # reports"). Each report is selected under Select Report, its summary grid (Username + date/time) is verified and
  # it is downloaded with EXPORT EXCEL and EXPORT PDF (the file must arrive in config/downloads).
  # UAT names the PHO/DHB reports after real organisations; the checklist row each one covers is in its Examples title.
  @WEB @PROVIDER_HAPPY_PATH @MMH_REPORT_ADMIN
  Scenario Outline: PP-RPT-04.03 - PP-RPT-04.13 - Generate and download an MMH usage report - <REPORT_NAME>
    When I open MMH Usage Reports
    And I open the report "<REPORT_NAME>" in MMH Usage Reports
    Then the report "<REPORT_NAME>" summary grid is shown with the username and the date and time
    And I download the report as Excel
    And I download the report as PDF
    And I clean up the Downloads folder

    @PP_RPT_04_03 @PP-RPT-04.03
    Examples: PP-RPT-04.03 - MMH National report by DHB (row 430)
      | REPORT_NAME                |
      | MMH National report by DHB |

    # PP-RPT-04.04 MMH DHB report by PHO (row 431): NEED LOGINS - not offered to the Report Admin login on UAT.

    @PP_RPT_04_05 @PP-RPT-04.05
    Examples: PP-RPT-04.05 - MMH PHO MoH Qtrly report (row 432)
      | REPORT_NAME                                 |
      | Alliance Health Plus - ADHB MoH qtrly report |

    @PP_RPT_04_06 @PP-RPT-04.06
    Examples: PP-RPT-04.06 - MMH PHO Ethnicity report (row 433)
      | REPORT_NAME                                 |
      | Alliance Health Plus - ADHB Ethnicity report |

    # PP-RPT-04.07 MMH National report by PHO (row 434): NEED LOGINS - not offered to the Report Admin login on UAT.

    @PP_RPT_04_08 @PP-RPT-04.08
    Examples: PP-RPT-04.08 - MMH DHB report by practice (row 435)
      | REPORT_NAME                     |
      | Auckland DHB report by practice |

    @PP_RPT_04_09 @PP-RPT-04.09
    Examples: PP-RPT-04.09 - MMH PHO MoH Monthly report (row 436)
      | REPORT_NAME                                     |
      | Alliance Health Plus - CMDHB MoH report by month |

    # PP-RPT-04.10 MMH PHO BIST report (row 437): NEED LOGINS - not offered to the Report Admin login on UAT.

    @PP_RPT_04_11 @PP-RPT-04.11
    Examples: PP-RPT-04.11 - MMH National report by practice (row 438)
      | REPORT_NAME                     |
      | MMH National report by practice |

    @PP_RPT_04_12 @PP-RPT-04.12
    Examples: PP-RPT-04.12 - MMH PHO report by practice (row 439)
      | REPORT_NAME                                    |
      | Alliance Health Plus - ADHB report by practice |
      | Auckland PHO Limited report by practice        |

    @PP_RPT_04_13 @PP-RPT-04.13
    Examples: PP-RPT-04.13 - MMH PHO MoH Weekly report (row 440)
      | REPORT_NAME                                    |
      | Alliance Health Plus - CMDHB MoH report by week |

  # PP-RPT-04.14: the ACC BIST Report page has no EXPORT PDF button (Excel only) - PDF step removed (24-Dec, user).
  @WEB @PROVIDER_HAPPY_PATH @MMH_REPORT_ADMIN @PP_RPT_04_14 @PP-RPT-04.14
  Scenario: PP-RPT-04.14 - MMH ACC BIST Report - Generate and download as Excel
    When I open MMH Usage Reports
    And I open the report "ACC BIST Report" in MMH Usage Reports
    Then the report "ACC BIST Report" summary grid is shown with the username and the date and time
    And I download the report as Excel
    And I clean up the Downloads folder
