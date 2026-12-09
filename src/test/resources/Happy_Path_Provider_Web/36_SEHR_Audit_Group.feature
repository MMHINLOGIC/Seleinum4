
Feature: SEHR - Access Audit & Group


  @WEB @SEHR @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @SEHR @PP-SEH-03.01
  Scenario: PP-SEH-03.01 - Search access audit
    Given As a Provider I am on HomePage and navigate to the SEHR Access Audit page
    When I search the Access Audit for group "&SEHR_AUDIT_GROUP&" with patient name or NHI "&SEHR_AUDIT_PATIENT&" from date "&SEHR_AUDIT_FROM_DATE&" and to date "&SEHR_AUDIT_TO_DATE&"
    Then I should see the access audit records displayed
    And I click Clear on the Access Audit search
    And the Access Audit search filters are reset

  @WEB @PROVIDER_HAPPY_PATH @SEHR @PP-SEH-03.02
  Scenario: PP-SEH-03.02 - Export access audit
    Given As a Provider I am on HomePage and navigate to the SEHR Access Audit page
    When I export the Access Audit to Excel
    Then the Access Audit export download success is displayed

  @WEB @PROVIDER_HAPPY_PATH @SEHR @PP-SEH-03.03
  Scenario: PP-SEH-03.03 - Add practice to SEHR group
    Given As a Provider I am on HomePage and navigate to Manage SEHR Group
    When I search practices in Manage SEHR Group for "&SEHR_GROUP_PRACTICE&"
    And I click the No link for the practice "&SEHR_GROUP_PRACTICE&" in the SEHR group practices list and confirm Yes
    Then the practice "&SEHR_GROUP_PRACTICE&" is shown as a member of the SEHR group

  @WEB @PROVIDER_HAPPY_PATH @SEHR @PP-SEH-03.04
  Scenario: PP-SEH-03.04 - Add staff member to SEHR group
    Given As a Provider I am on HomePage and navigate to Manage SEHR Group
    When I open the practice "&SEHR_GROUP_STAFF_PRACTICE&" and select the "&SEHR_GROUP_STAFF_TYPE&" tab in Manage SEHR Group
    And I click Create Staff and enter the email "&SEHR_GROUP_STAFF_EMAIL&" and click Add and confirm Yes
    Then the staff member "&SEHR_GROUP_STAFF_VERIFY&" is shown as a SEHR group member

  @WEB @PROVIDER_HAPPY_PATH @SEHR @PP-SEH-03.05
  Scenario: PP-SEH-03.05 - View SEHR Group Settings
    Given As a Provider I am on HomePage and navigate to SEHR Group Settings
    When I open the care setting "&SEHR_GROUP_CARE_SETTING&" in the SEHR Group Settings
    Then the care setting summary is displayed
