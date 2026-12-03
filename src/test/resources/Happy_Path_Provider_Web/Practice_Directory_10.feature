@WEB @PRACTICE_DIRECTORY
Feature: Practice Directory - Patient view of directory
  Source: PP-PRA-01.10 (Parent PP-PRA-01, Stage "6. Practice Setup",
  Module "Setup Practice Directory", Scenario "Maintain the practice directory",
  Variant "Patient view of directory").
  Precondition: Admin provider signed in.
  Steps: log in as patient -> Connect to Health Centre -> search practice ->
  check details and fees on Book Appointment and on public search and
  Easy Booking.
  Expected result: Patient sees updated practice name, staff, hours, services,
  facilities, fees, documents.
  Integration points: Patient Portal (connect / Easy Booking pages) -> HP-HC-01, HP-HC-02, HP-EB-01.
  NOTE: the public search and Easy Booking fee check is BLOCKED: no existing
  page, binding or certified locator exists for the public search surface and
  no live DOM discovery was available during authoring. The scenario asserts
  the patient-portal directory view and the Book Appointment fees; the
  public-search leg must be added after live DOM certification (see the
  pra01-rest batch report).

  Background:
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_PRA_01_10
  Scenario: PP-PRA-01.10 - Patient view of directory
    And As a user Launch the "&URL&"
    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD FOR DOCTOR&"
    And I click login button
    Then I should see user successfully logs in to the MMH portal
    When I open Connect to a Health Centre and search for the practice "&HEALTH_CENTRE&"
    And I open the practice overview in the patient view
    Then I should see the updated practice directory details "&PP_PRA_01_10_DIRECTORY_VERIFY&" in the patient view
    And I verify the practice fees "&PP_PRA_01_10_FEES_VERIFY&" on Book Appointment
