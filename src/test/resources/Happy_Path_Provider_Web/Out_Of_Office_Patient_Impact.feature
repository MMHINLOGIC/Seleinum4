@WEB @OUT_OF_OFFICE_PATIENT_IMPACT
Feature: Provider Out Of Office patient impact

#  Migration batch msg04 — checklist rows 272-276, IDs PP-MSG-04.01-.05, module
#  "Provider Out of Office – patient impact" (stage 12. Secure Messaging & Inbox),
#  channel Web, baseline "Verified – Team". Source rows are embedded verbatim in
#  docs/migration/batches/msg04/assignment.json.
#  The provider-side step bindings and the patient-side step bindings marked NEW in
#  docs/migration/batches/msg04/integrations.md are proposals (this batch did not edit
#  the shared step files); the new data keys are proposed (append-only) in
#  docs/migration/batches/msg04/testdata-append.json.

  # PP-MSG-04.01 (checklist row 272) — variant "Allow patient to send message".
  # Steps: Provider: Settings -> Out of Office -> enable; Set: Allow patient to send
  # message -> Save; Patient: compose message to that provider.
  # Expected: "Patient can send; OOO notice shown".
  @PP_MSG_04_01
  Scenario Template: PP-MSG-04.01 Allow patient to send a message while the provider is out of office

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    And As a user I am on Doctor portal HomePage and navigate to Messages Setting
    And I click the Provider Out of Office Settings and Enable Out Of Office Reply option
    And I select the Out Of Office patient message option "<OOO Message Option>"
    And I enter the Provider Out Of Office message "<Out Of Office Message>"
    When I click the Save Button for the Provider Out Of Office settings
    Given As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a Existing user I am on HomePage and navigate to Compose Message
    When I enter the "<Compose Details>" to compose an email
    Then I should see the out of office notice "<Out Of Office Message>" on the Patient Compose Message page
    And I Click Send Message Button
    Then I should see message sent Successfully popup
    And I navigate to Patient Sent items and verify the Sent "<Compose Details>"

    Examples:
      | Email Address      | Password   | OOO Message Option               | Out Of Office Message      | V1 Portal | Patient Email        | Patient Password       | Compose Details  |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | &MSG04_OOO_MESSAGE_OPTION_ALLOW& | &PROVIDER_OUT OF MESSAGE& | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | &COMPOSE_MESSAGE& |

  # PP-MSG-04.02 (checklist row 273) — variant "Do not allow patient to send message".
  # Steps: Provider: Settings -> Out of Office -> enable; Set: Do not allow patient to
  # send message -> Save; Patient: compose a message to that provider; Patient: open an
  # older message from that provider -> Reply.
  # Expected: "Patient sees the out-of-office warning pop-up as soon as the provider is
  # selected (compose) or the reply view opens; message body is read-only and Send Message
  # is greyed out; no message is sent".
  @PP_MSG_04_02
  Scenario Template: PP-MSG-04.02 Do not allow patient to send a message while the provider is out of office

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    And As a user I am on Doctor portal HomePage and navigate to Messages Setting
    And I click the Provider Out of Office Settings and Enable Out Of Office Reply option
    And I select the Out Of Office patient message option "<OOO Message Option>"
    And I enter the Provider Out Of Office message "<Out Of Office Message>"
    When I click the Save Button for the Provider Out Of Office settings
    Given As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a Existing user I am on HomePage and navigate to Compose Message
    When I select the out of office provider "<Compose Details>" on the Compose Message page
    Then I should see the out of office warning popup "<Out Of Office Message>" with the message body read-only and the Send Message button is greyed out
    And I open an older message from the provider in the Patient Inbox and Reply and see the out of office warning popup "<Out Of Office Message>"

    Examples:
      | Email Address      | Password   | OOO Message Option                | Out Of Office Message      | V1 Portal | Patient Email        | Patient Password       | Compose Details  |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | &MSG04_OOO_MESSAGE_OPTION_BLOCK&  | &PROVIDER_OUT OF MESSAGE& | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR&  | &COMPOSE_MESSAGE& |

  # PP-MSG-04.03 (checklist row 274) — variant "Do not allow; deliver in regular work hours".
  # Steps: Provider: Settings -> Out of Office -> enable; Set: Do not allow; deliver in
  # regular work hours -> Save; Patient: compose message to that provider.
  # Expected: "Patient informed message is delivered in work hours".
  @PP_MSG_04_03
  Scenario Template: PP-MSG-04.03 Provider out of office informs the patient the message is delivered in regular work hours

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    And As a user I am on Doctor portal HomePage and navigate to Messages Setting
    And I click the Provider Out of Office Settings and Enable Out Of Office Reply option
    And I select the Out Of Office patient message option "<OOO Message Option>"
    And I enter the Provider Out Of Office message "<Out Of Office Message>"
    When I click the Save Button for the Provider Out Of Office settings
    Given As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a Existing user I am on HomePage and navigate to Compose Message
    When I select the out of office provider "<Compose Details>" on the Compose Message page
    Then I should see the message will be delivered in regular work hours notice "<Work Hours Notice>"

    Examples:
      | Email Address      | Password   | OOO Message Option               | Out Of Office Message      | Work Hours Notice               | V1 Portal | Patient Email        | Patient Password       | Compose Details  |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | &MSG04_OOO_MESSAGE_OPTION_DEFER& | &PROVIDER_OUT OF MESSAGE& | &MSG04_OOO_WORK_HOURS_NOTICE&  | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR&  | &COMPOSE_MESSAGE& |

  # PP-MSG-04.04 (checklist row 275) — variant "Allow patient to request RRP".
  # Steps: Provider: Settings -> Out of Office -> enable; Set: Allow patient to request
  # RRP -> Save; Patient: request RRP to that provider.
  # Expected: "RRP allowed".
  @PP_MSG_04_04
  Scenario Template: PP-MSG-04.04 Allow patient to request RRP while the provider is out of office

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    And As a user I am on Doctor portal HomePage and navigate to Messages Setting
    And I click the Provider Out of Office Settings and Enable Out Of Office Reply option
    And I select the Out Of Office patient RRP request option "<OOO RRP Option>"
    And I enter the Provider Out Of Office message "<Out Of Office Message>"
    When I click the Save Button for the Provider Out Of Office settings
    Given As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    And I select the Medication details"<Medication Details>"
    And I should see the successful message and I navigate to view history of the Prescription
    Then I see the status for Patient to collect the Prescription"<Verification Medication Details>"

    Examples:
      | Email Address      | Password   | OOO RRP Option                  | Out Of Office Message      | V1 Portal | Patient Email        | Patient Password       | Medication Details                                  | Verification Medication Details                    |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | &MSG04_OOO_RRP_OPTION_ALLOW&    | &PROVIDER_OUT OF MESSAGE& | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR&  | &DATA FOR PATIENT TO COLLECT TO PRESCRIPTION&      | &VERIFICATION DATA FOR PATIENT TO COLLECT PRESCRIPTION& |

  # PP-MSG-04.05 (checklist row 276) — variant "Do not allow patient to request RRP".
  # Steps: Provider: Settings -> Out of Office -> enable; Set: Do not allow patient to
  # request RRP -> Save; Patient: request RRP to that provider.
  # Expected: "RRP blocked with notice".
  @PP_MSG_04_05
  Scenario Template: PP-MSG-04.05 Do not allow patient to request RRP while the provider is out of office

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    And As a user I am on Doctor portal HomePage and navigate to Messages Setting
    And I click the Provider Out of Office Settings and Enable Out Of Office Reply option
    And I select the Out Of Office patient RRP request option "<OOO RRP Option>"
    And I enter the Provider Out Of Office message "<Out Of Office Message>"
    When I click the Save Button for the Provider Out Of Office settings
    Given As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    When I request a Repeat Prescription with the Medication details "<Medication Details>"
    Then I should see the Repeat Prescription request is blocked with the out of office notice "<RRP Blocked Notice>"

    Examples:
      | Email Address      | Password   | OOO RRP Option                  | Out Of Office Message      | V1 Portal | Patient Email        | Patient Password       | Medication Details                             | RRP Blocked Notice          |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | &MSG04_OOO_RRP_OPTION_BLOCK&   | &PROVIDER_OUT OF MESSAGE& | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR&  | &DATA FOR PATIENT TO COLLECT TO PRESCRIPTION&  | &MSG04_RRP_BLOCKED_NOTICE& |
