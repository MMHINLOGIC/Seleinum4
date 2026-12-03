@WEB @LOGIN_PAGE @PROVIDER_HAPPY_PATH
Feature: Provider login page footer links and copyright
  Source: Provider Portal Happy Path V9.3.2, Happy Path Checklist rows 8-13.
  These scenarios require no login credentials and submit no support form.

  Background:
    Given the provider login footer is opened using "&URL&"

  @PP_ACT_02_01
  Scenario: PP-ACT-02.01 - Open Terms of Use
    When I open provider login footer link "Terms of Use"
    Then the provider login footer destination matches "&LOGIN_PAGE_TERMS_URL&" and displays "&LOGIN_PAGE_TERMS_TEXT&"

  @PP_ACT_02_02
  Scenario: PP-ACT-02.02 - Open Business Terms and Conditions
    When I open provider login footer link "Business Terms & Conditions"
    Then the provider login footer destination matches "&LOGIN_PAGE_BUSINESS_TERMS_URL&" and displays "&LOGIN_PAGE_BUSINESS_TERMS_TEXT&"

  @PP_ACT_02_03
  Scenario: PP-ACT-02.03 - Open Privacy Policy
    When I open provider login footer link "Privacy Policy"
    Then the provider login footer destination matches "&LOGIN_PAGE_PRIVACY_URL&" and displays "&LOGIN_PAGE_PRIVACY_TEXT&"

  @PP_ACT_02_04
  Scenario: PP-ACT-02.04 - Open Systems and Security
    When I open provider login footer link "Systems & Security"
    Then the provider login footer destination matches "&LOGIN_PAGE_SECURITY_URL&" and displays "&LOGIN_PAGE_SECURITY_TEXT&"

  @PP_ACT_02_05
  Scenario: PP-ACT-02.05 - Open Technical Support
    When I open provider login footer link "Technical Support"
    Then the provider login footer destination matches "&LOGIN_PAGE_SUPPORT_URL&" and displays "&LOGIN_PAGE_SUPPORT_TEXT&"

  @PP_ACT_02_06
  Scenario: PP-ACT-02.06 - Verify the visible copyright notice
    # User-approved clarification on 2026-12-03: copyright is static text, not a link.
    Then the provider login footer shows copyright "&LOGIN_PAGE_COPYRIGHT_TEXT&"
