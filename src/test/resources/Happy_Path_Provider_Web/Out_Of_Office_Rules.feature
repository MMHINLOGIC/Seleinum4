@WEB @OUT_OF_OFFICE_RULES
Feature: Practice out of office hours rules

#  Migration batch msg07 — checklist rows 293-297, IDs PP-MSG-07.01-.05, module
#  "Out-of-office Rules" (stage 12. Secure Messaging & Inbox), channel Web,
#  priority P2, baseline "Verified – Team", patient_link HP-MSG-01, HP-RRP-01.
#  Source rows are embedded verbatim in docs/migration/batches/msg07/assignment.json.
#  Rule setting is PRACTICE LEVEL (Setup Modules -> Out of Office Rules -> Edit),
#  distinct from the provider-level Out of Office reply settings of batch msg04.
#  RUN-TIME PRECONDITION (source step 3 "Patient: act outside configured hours"):
#  every scenario must be executed INSIDE the practice's configured out-of-office
#  window (the automation cannot control the clock); see REPORT.md.
#  The provider-side step bindings and the patient-side binding marked NEW in
#  docs/migration/batches/msg07/integrations.md are proposals (this batch did not
#  edit the shared step files); the new data keys are proposed (append-only) in
#  docs/migration/batches/msg07/testdata-append.json.

  # PP-MSG-07.01 (checklist row 293) — variant "Secure messages outside hours – allow".
  # Steps: Setup Modules -> Out of Office Rules -> Edit; Set: Secure messages outside
  # hours – allow -> Save; Patient: act outside configured hours.
  # Expected: "Patient can send".
  @PP_MSG_07_01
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

  # PP-MSG-07.02 (checklist row 294) — variant "Secure messages outside hours – restrict".
  # Steps: Setup Modules -> Out of Office Rules -> Edit; Set: Secure messages outside
  # hours – restrict -> Save; Patient: act outside configured hours.
  # Expected: "Patient blocked with notice".
  @PP_MSG_07_02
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

  # PP-MSG-07.03 (checklist row 295) — variant "Schedule message for regular work hours".
  # Steps: Setup Modules -> Out of Office Rules -> Edit; Set: Schedule message for
  # regular work hours -> Save; Patient: act outside configured hours.
  # Expected: "Warning shown; delivered in work hours". The patient composes outside
  # hours, is warned, and the message is accepted and scheduled for delivery in the
  # regular work hours (delivery itself happens later in work hours — outside this
  # run's window; the scheduling is asserted through the warning plus the successful
  # send and Sent items verification).
  @PP_MSG_07_03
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

  # PP-MSG-07.04 (checklist row 296) — variant "RRP while out of office – allow".
  # Steps: Setup Modules -> Out of Office Rules -> Edit; Set: RRP while out of office
  # – allow -> Save; Patient: act outside configured hours.
  # Expected: "RRP allowed". Behaviorally identical to the committed PP-MSG-04.04
  # patient half (row 275, expected "RRP allowed") — the committed scenario chain is
  # reused; only the rule-setting steps differ (practice hours rule vs provider OOO).
  @PP_MSG_07_04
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

  # PP-MSG-07.05 (checklist row 297) — variant "RRP while out of office – restrict".
  # Steps: Setup Modules -> Out of Office Rules -> Edit; Set: RRP while out of office
  # – restrict -> Save; Patient: act outside configured hours.
  # Expected: "RRP blocked". Matches the committed PP-MSG-04.05 patient half (row 276,
  # expected "RRP blocked with notice") — the committed scenario chain is reused with
  # a msg07 notice key; only the rule-setting steps differ (practice hours rule vs
  # provider OOO).
  @PP_MSG_07_05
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
