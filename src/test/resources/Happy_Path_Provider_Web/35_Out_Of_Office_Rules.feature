
Feature: Practice out of office hours rules

  @WEB @OUT_OF_OFFICE_RULES @PROVIDER_HAPPY_PATH @PP-MSG-07.01
  Scenario Template: PP-MSG-07.01 Practice out of office hours rules allow secure messages sent outside hours

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    And As a Provider I am on HomePage and navigate to Setup Modules Out of Office Rules and click Edit
    And I select the Out of Office Rules secure message outside hours option "<Secure Message Rule>"
    When I click the Save Button for the Out of Office Rules
    Given As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a Existing user I am on HomePage and navigate to Compose Message
    When I enter the "<Compose Details>" to compose an email
    And I Click Send Message Button
    Then I should see message sent Successfully popup
    And I navigate to Patient Sent items and verify the Sent "<Compose Details>"

    Examples:
      | Email Address      | Password   | Secure Message Rule                    | V1 Portal | Patient Email        | Patient Password       | Compose Details  |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | &MSG07_SECURE_MESSAGE_RULE_ALLOW&     | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR&  | &COMPOSE_MESSAGE& |


  @WEB @OUT_OF_OFFICE_RULES @PROVIDER_HAPPY_PATH @PP-MSG-07.02
  Scenario Template: PP-MSG-07.02 Practice out of office hours rules restrict secure messages sent outside hours

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    And As a Provider I am on HomePage and navigate to Setup Modules Out of Office Rules and click Edit
    And I select the Out of Office Rules secure message outside hours option "<Secure Message Rule>"
    When I click the Save Button for the Out of Office Rules
    Given As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a Existing user I am on HomePage and navigate to Compose Message
    When I select the out of office provider "<Compose Details>" on the Compose Message page
    Then I should see the out of hours secure message block notice "<Blocked Notice>" on the Patient Compose Message page

    Examples:
      | Email Address      | Password   | Secure Message Rule                       | V1 Portal | Patient Email        | Patient Password       | Compose Details  | Blocked Notice                      |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | &MSG07_SECURE_MESSAGE_RULE_RESTRICT&     | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR&  | &COMPOSE_MESSAGE& | &MSG07_SECURE_MESSAGE_BLOCKED_NOTICE& |


  @WEB @OUT_OF_OFFICE_RULES @PROVIDER_HAPPY_PATH @PP-MSG-07.03
  Scenario Template: PP-MSG-07.03 Practice out of office hours rules schedule messages sent outside hours for regular work hours

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    And As a Provider I am on HomePage and navigate to Setup Modules Out of Office Rules and click Edit
    And I select the Out of Office Rules secure message outside hours option "<Secure Message Rule>"
    When I click the Save Button for the Out of Office Rules
    Given As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a Existing user I am on HomePage and navigate to Compose Message
    When I enter the "<Compose Details>" to compose an email
    Then I should see the message will be delivered in regular work hours notice "<Schedule Notice>"
    And I Click Send Message Button
    Then I should see message sent Successfully popup
    And I navigate to Patient Sent items and verify the Sent "<Compose Details>"

    Examples:
      | Email Address      | Password   | Secure Message Rule                      | V1 Portal | Patient Email        | Patient Password       | Compose Details  | Schedule Notice                    |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | &MSG07_SECURE_MESSAGE_RULE_SCHEDULE&    | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR&  | &COMPOSE_MESSAGE& | &MSG07_SCHEDULE_WORK_HOURS_NOTICE& |


  @WEB @OUT_OF_OFFICE_RULES @PROVIDER_HAPPY_PATH @PP-MSG-07.04
  Scenario Template: PP-MSG-07.04 Practice out of office hours rules allow RRP requests while out of office

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    And As a Provider I am on HomePage and navigate to Setup Modules Out of Office Rules and click Edit
    And I select the Out of Office Rules RRP while out of office option "<RRP Rule>"
    When I click the Save Button for the Out of Office Rules
    Given As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    And I select the Medication details"<Medication Details>"
    And I should see the successful message and I navigate to view history of the Prescription
    Then I see the status for Patient to collect the Prescription"<Verification Medication Details>"

    Examples:
      | Email Address      | Password   | RRP Rule                            | V1 Portal | Patient Email        | Patient Password       | Medication Details                                  | Verification Medication Details                    |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | &MSG07_RRP_RULE_ALLOW&              | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR&  | &DATA FOR PATIENT TO COLLECT TO PRESCRIPTION&       | &VERIFICATION DATA FOR PATIENT TO COLLECT PRESCRIPTION& |


  @WEB @OUT_OF_OFFICE_RULES @PROVIDER_HAPPY_PATH @PP-MSG-07.05
  Scenario Template: PP-MSG-07.05 Practice out of office hours rules restrict RRP requests while out of office

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    And As a Provider I am on HomePage and navigate to Setup Modules Out of Office Rules and click Edit
    And I select the Out of Office Rules RRP while out of office option "<RRP Rule>"
    When I click the Save Button for the Out of Office Rules
    Given As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    When I request a Repeat Prescription with the Medication details "<Medication Details>"
    Then I should see the Repeat Prescription request is blocked with the out of office notice "<RRP Blocked Notice>"

    Examples:
      | Email Address      | Password   | RRP Rule                            | V1 Portal | Patient Email        | Patient Password       | Medication Details                                  | RRP Blocked Notice          |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | &MSG07_RRP_RULE_RESTRICT&          | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR&  | &DATA FOR PATIENT TO COLLECT TO PRESCRIPTION&       | &MSG07_RRP_BLOCKED_NOTICE& |
