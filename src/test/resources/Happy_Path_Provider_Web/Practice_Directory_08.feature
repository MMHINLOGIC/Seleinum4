@WEB @PRACTICE_DIRECTORY
Feature: Practice Directory - Fees
  Source: PP-PRA-01.08 (Parent PP-PRA-01, Stage "6. Practice Setup",
  Module "Setup Practice Directory", Scenario "Maintain the practice directory",
  Variant "Fees - online fee structure").
  Precondition: Admin provider signed in.
  Steps: Fees tab -> add Fees and Online Fees -> In clinic, Video, Phone for
  registered and casual patients -> weekday and weekend, business and
  after-hours -> ACC, CSC, HUHC, ACC+CSC -> Save.
  Expected result: Fee structure saved.
  Integration points: Patient Portal (connect / Easy Booking pages) -> HP-HC-01, HP-HC-02, HP-EB-01.
  NOTE: the fee matrix dimensions weekday and weekend, business and
  after-hours, and the funding types ACC, CSC, HUHC, ACC+CSC cannot be
  mapped to concrete form controls without live DOM certification; the
  authored binding uses the documented provisional appointment-type x
  patient-type fee schema (see the pra01-rest batch report).

  Background:
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_PRA_01_08
  Scenario: PP-PRA-01.08 - Fees - online fee structure
    Given As a Provider I am on HomePage and navigate to My Practice Directory page
    When I open the Fees tab and add the in-clinic fee structure "&PP_PRA_01_08_FEES_DETAILS&"
    And I add the online fee structure "&PP_PRA_01_08_ONLINE_FEES_DETAILS&"
    And I click Save on the Fees form
    Then I should see the saved fee structure "&PP_PRA_01_08_FEES_VERIFY&" in the Practice Directory
