@WEB @DIAGNOSTIC
Feature: Live DOM diagnostics for locator certification
  Temporary diagnostic scenario: dumps the authenticated provider portal
  page sources to target/diag-*.html so convention-based locators can be
  certified against the real UAT DOM. Not a checklist testcase.

  Background:
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @DIAG_01
  Scenario: Dump provider home menu and Practice Directory page
    When I dump the current page source to "diag-home.html"
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I dump the current page source to "diag-practice-directory.html"

  @DIAG_02
  Scenario: Dump the Add Edit Staff area
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I click the Add Edit Staff link in the Practice Directory
    When I dump the current page source to "diag-add-edit-staff.html"

  @DIAG_04
  Scenario: Dump the Add Staff form and the T&Cs page raw
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I click the Add Edit Staff link in the Practice Directory
    When I dump the current page source to "diag-add-staff-form.html"
    When I open the Online Practice T&Cs menu without verifying the header
    When I dump the current page source to "diag-practice-terms.html"
