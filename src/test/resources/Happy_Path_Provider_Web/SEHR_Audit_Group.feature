@WEB @SEHR_AUDIT_GROUP
Feature: SEHR - Access Audit & Group
  Source: MMH Provider Portal Happy Path Checklist V9.3.2 FINAL, rows 352-356,
  parent PP-SEH-03, Stage "14. Shared Electronic Health Record (SEHR)",
  Module "SEHR – Access Audit & Group", Scenario "SEHR audit and group
  membership", baseline "Verified – Team", integration SEHR.
  Preconditions: SEHR admin provider signed in (Background).
  Variants and expected results (exact from the checklist rows, embedded in
  docs/migration/batches/sehr03/assignment.json):
    PP-SEH-03.01 (row 352, P2) Search access audit: SEHR -> Access Audit ->
      group, patient name/NHI, dates -> Search; Clear.
      Expected: audit records; clear resets filters.
    PP-SEH-03.02 (row 353, P2) Export access audit: Access Audit ->
      Export to Excel. Expected: Excel downloads.
    PP-SEH-03.03 (row 354, P2) Add practice to SEHR group: Manage SEHR Group ->
      search practices -> 'No' link -> Yes. Expected: practice added to group.
    PP-SEH-03.04 (row 355, P2) Add staff member to SEHR group: Practice ->
      Clinical/Non-clinical -> Create Staff -> email -> Add -> Yes.
      Expected: staff added as SEHR member.
    PP-SEH-03.05 (row 356, P3) View SEHR Group Settings: SEHR Group settings ->
      open care setting. Expected: care-setting summary shown.
  LIVE BOUNDARY: PP-SEH-03.03 and PP-SEH-03.04 are live SEHR group membership
  mutations (adding a practice and a staff member to the SEHR group). They are
  authored only; execution requires the explicit approved SEHR-admin scope and
  must target automation-owned practice/staff fixtures, never a production
  practice or a real staff record.
  EXPORT BOUNDARY: PP-SEH-03.02 asserts the export action's download-success
  indicator (suite convention "File downloaded successfully"); no file-content
  assertion is fabricated because the UI does not expose one.
  LOCATOR BOUNDARY: no live DOM session was available during authoring; all
  locators are convention-based (Angular Material patterns of the sibling
  provider pages) and remain execution-pending live-DOM certification.

  Background:
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_SEH_03_01
  Scenario: PP-SEH-03.01 - Search access audit
    Given As a Provider I am on HomePage and navigate to the SEHR Access Audit page
    When I search the Access Audit for group "&SEHR_AUDIT_GROUP&" with patient name or NHI "&SEHR_AUDIT_PATIENT&" from date "&SEHR_AUDIT_FROM_DATE&" and to date "&SEHR_AUDIT_TO_DATE&"
    Then I should see the access audit records displayed
    And I click Clear on the Access Audit search
    And the Access Audit search filters are reset

  @PP_SEH_03_02
  Scenario: PP-SEH-03.02 - Export access audit
    Given As a Provider I am on HomePage and navigate to the SEHR Access Audit page
    When I export the Access Audit to Excel
    Then the Access Audit export download success is displayed

  @PP_SEH_03_03
  Scenario: PP-SEH-03.03 - Add practice to SEHR group
    Given As a Provider I am on HomePage and navigate to Manage SEHR Group
    When I search practices in Manage SEHR Group for "&SEHR_GROUP_PRACTICE&"
    And I click the No link for the practice "&SEHR_GROUP_PRACTICE&" in the SEHR group practices list and confirm Yes
    Then the practice "&SEHR_GROUP_PRACTICE&" is shown as a member of the SEHR group

  @PP_SEH_03_04
  Scenario: PP-SEH-03.04 - Add staff member to SEHR group
    Given As a Provider I am on HomePage and navigate to Manage SEHR Group
    When I open the practice "&SEHR_GROUP_STAFF_PRACTICE&" and select the "&SEHR_GROUP_STAFF_TYPE&" tab in Manage SEHR Group
    And I click Create Staff and enter the email "&SEHR_GROUP_STAFF_EMAIL&" and click Add and confirm Yes
    Then the staff member "&SEHR_GROUP_STAFF_VERIFY&" is shown as a SEHR group member

  @PP_SEH_03_05
  Scenario: PP-SEH-03.05 - View SEHR Group Settings
    Given As a Provider I am on HomePage and navigate to SEHR Group Settings
    When I open the care setting "&SEHR_GROUP_CARE_SETTING&" in the SEHR Group Settings
    Then the care setting summary is displayed
