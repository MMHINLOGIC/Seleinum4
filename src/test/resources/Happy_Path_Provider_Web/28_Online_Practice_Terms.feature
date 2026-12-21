
Feature: Online Practice T&Cs - Edit, publish and audit practice terms

  @WEB @ONLINE_PRACTICE_TERAMS @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @ONLINE_PRACTICE_TERAMS @PP-PRA-02.01
  Scenario: PP-PRA-02.01 - Save as Final
    Given As a Provider I am on HomePage and navigate to Online Practice T&Cs
    When I select the health centre "&PRACTICE_TERMS_HEALTH_CENTRE&" and click Edit in the practice terms setup
    And I change the practice terms text to "&PRACTICE_TERMS_FINAL_TEXT&" and click Save as Final
    Then the practice terms Last Updated date and time is updated

  @WEB @PROVIDER_HAPPY_PATH @ONLINE_PRACTICE_TERAMS @PP-PRA-02.02
  Scenario: PP-PRA-02.02 - Save as Draft
    Given As a Provider I am on HomePage and navigate to Online Practice T&Cs
    When I select the health centre "&PRACTICE_TERMS_HEALTH_CENTRE&" and click Edit in the practice terms setup
    And I change the practice terms text to "&PRACTICE_TERMS_DRAFT_TEXT&" and click Save as Draft
    Then the practice terms are saved as draft only and not published

  @WEB @PROVIDER_HAPPY_PATH @ONLINE_PRACTICE_TERAMS @PP-PRA-02.03
  Scenario: PP-PRA-02.03 - Mark as final and publish
    Given As a Provider I am on HomePage and navigate to Online Practice T&Cs
    When I select the health centre "&PRACTICE_TERMS_HEALTH_CENTRE&" and click Edit in the practice terms setup
    And I change the practice terms text to "&PRACTICE_TERMS_PUBLISH_TEXT&" and click Save as Final
    And I click Mark as Final and Next in the practice terms setup
    And I keep the default Publish option and click Save, OK and Continue in the practice terms setup
    And As a user I am on Patient Portal login Page and I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD&" For Beta I should see user successfully logs in to the MMH portal
    Then the patient sees the published practice terms "&PRACTICE_TERMS_PUBLISH_TEXT&" in the My Health Centre terms

  @WEB @PROVIDER_HAPPY_PATH @ONLINE_PRACTICE_TERAMS @PP-PRA-02.04
  Scenario: PP-PRA-02.04 - View Audit
    Given As a Provider I am on HomePage and navigate to Online Practice T&Cs
    When I click View Audit and select the health centre "&PRACTICE_TERMS_HEALTH_CENTRE&" in the practice terms setup
    And I click More Info for the practice terms audit record
    Then the practice terms audit grid is displayed with the terms version shown
