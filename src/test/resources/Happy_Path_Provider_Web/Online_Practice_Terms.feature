@WEB @ONLINE_PRACTICE_TERMS
Feature: Online Practice T&Cs - Edit, publish and audit practice terms
  Source: MMH Provider Portal Happy Path Checklist V9.3.2 FINAL, rows 70-73,
  parent PP-PRA-02, Stage "6. Practice Setup", Module "Online Practice T&Cs",
  Scenario "Edit, publish and audit practice terms".
  Preconditions: Admin provider signed in (Background).
  Integration points: Patient Portal (activation, My Health Centre).
  LIVE BOUNDARY: PP-PRA-02.03 publishes the automation practice terms so
  patients see them. This is a live mutation authored only; it is intended to
  run solely against the automation practice health centre in an authorized
  execution, never against a production practice.

  Background:
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_PRA_02_01
  Scenario: PP-PRA-02.01 - Save as Final
    Given As a Provider I am on HomePage and navigate to Online Practice T&Cs
    When I select the health centre "&PRACTICE_TERMS_HEALTH_CENTRE&" and click Edit in the practice terms setup
    And I change the practice terms text to "&PRACTICE_TERMS_FINAL_TEXT&" and click Save as Final
    Then the practice terms Last Updated date and time is updated

  @PP_PRA_02_02
  Scenario: PP-PRA-02.02 - Save as Draft
    Given As a Provider I am on HomePage and navigate to Online Practice T&Cs
    When I select the health centre "&PRACTICE_TERMS_HEALTH_CENTRE&" and click Edit in the practice terms setup
    And I change the practice terms text to "&PRACTICE_TERMS_DRAFT_TEXT&" and click Save as Draft
    Then the practice terms are saved as draft only and not published

  @PP_PRA_02_03
  Scenario: PP-PRA-02.03 - Mark as final and publish
    Given As a Provider I am on HomePage and navigate to Online Practice T&Cs
    When I select the health centre "&PRACTICE_TERMS_HEALTH_CENTRE&" and click Edit in the practice terms setup
    And I change the practice terms text to "&PRACTICE_TERMS_PUBLISH_TEXT&" and click Save as Final
    And I click Mark as Final and Next in the practice terms setup
    And I keep the default Publish option and click Save, OK and Continue in the practice terms setup
    And As a user I am on Patient Portal login Page and I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD&" For Beta I should see user successfully logs in to the MMH portal
    Then the patient sees the published practice terms "&PRACTICE_TERMS_PUBLISH_TEXT&" in the My Health Centre terms

  @PP_PRA_02_04
  Scenario: PP-PRA-02.04 - View Audit
    Given As a Provider I am on HomePage and navigate to Online Practice T&Cs
    When I click View Audit and select the health centre "&PRACTICE_TERMS_HEALTH_CENTRE&" in the practice terms setup
    And I click More Info for the practice terms audit record
    Then the practice terms audit grid is displayed with the terms version shown
