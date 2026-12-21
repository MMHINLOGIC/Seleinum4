
Feature: Practice out of office hours rules

  @WEB @OUT_OF_OFFICE_RULES @PROVIDER_HAPPY_PATH @PP-MSG-07.01
  Scenario Template: PP-MSG-07.01 Practice out of office hours rules allow secure messages sent outside hours

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a Provider I am on HomePage and navigate to Setup Modules Out of Office Rules and click Edit
    And I select the Out of Office Rules secure message outside hours option "<Secure Message Rule>"
    When I click the Save Button for the Out of Office Rules
    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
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

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a Provider I am on HomePage and navigate to Setup Modules Out of Office Rules and click Edit
    And I select the Out of Office Rules secure message outside hours option "<Secure Message Rule>"
    When I click the Save Button for the Out of Office Rules
    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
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

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a Provider I am on HomePage and navigate to Setup Modules Out of Office Rules and click Edit
    And I select the Out of Office Rules secure message outside hours option "<Secure Message Rule>"
    When I click the Save Button for the Out of Office Rules
    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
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

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a Provider I am on HomePage and navigate to Setup Modules Out of Office Rules and click Edit
    And I select the Out of Office Rules RRP while out of office option "<RRP Rule>"
    When I click the Save Button for the Out of Office Rules
    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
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

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a Provider I am on HomePage and navigate to Setup Modules Out of Office Rules and click Edit
    And I select the Out of Office Rules RRP while out of office option "<RRP Rule>"
    When I click the Save Button for the Out of Office Rules
    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    When I request a Repeat Prescription with the Medication details "<Medication Details>"
    Then I should see the Repeat Prescription request is blocked with the out of office notice "<RRP Blocked Notice>"

    Examples:
      | Email Address      | Password   | RRP Rule                            | V1 Portal | Patient Email        | Patient Password       | Medication Details                                  | RRP Blocked Notice          |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | &MSG07_RRP_RULE_RESTRICT&          | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR&  | &DATA FOR PATIENT TO COLLECT TO PRESCRIPTION&       | &MSG07_RRP_BLOCKED_NOTICE& |


  @WEB @OUT_OF_OFFICE_RULES @PROVIDER_HAPPY_PATH @PP-MSG-04.01
  Scenario Template: PP-MSG-04.01 Provider out of office allows the patient to send a message

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given As a user I am on Doctor portal HomePage and navigate to Messages Setting
    And I click the Provider Out of Office Settings and Enable Out Of Office Reply option
    And I enter the Provider Out Of Office message "<Out Of Office Message>"
    And I select the Out Of Office patient message option "<Patient Message Option>"
    When I click the Save Button for the Provider Out Of Office settings
    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a Existing user I am on HomePage and navigate to Compose Message
    When I enter the "<Compose Details>" to compose an email
    Then I should see the out of office notice "<Out Of Office Notice>" on the Patient Compose Message page
    And I Click Send Message Button
    Then I should see message sent Successfully popup
    And I navigate to Patient Sent items and verify the Sent "<Compose Details>"
    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given As a user I am on Doctor portal HomePage and navigate to Messages Setting
    And I disable the Provider Out Of Office reply and save the Provider Out Of Office settings

    Examples:
      | Email Address      | Password   | Out Of Office Message         | Patient Message Option        | V1 Portal | Patient Email        | Patient Password      | Compose Details                                                                                                                    | Out Of Office Notice |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | MSG0401 Out of Office_RANDOM | Allow patient to send message | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | Automation1_HC1;Automation1_Loc1;Lab Result enquiry;Clinical Staff;Gp2White;MSG0401 OOO Allow_RANDOM;MSG0401 OOO Allow Body_RANDOM;MMHtest.jpg | out of office        |


  @WEB @OUT_OF_OFFICE_RULES @PROVIDER_HAPPY_PATH @PP-MSG-04.02
  Scenario Template: PP-MSG-04.02 Provider out of office does not allow the patient to send a message

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given As a user I am on Doctor portal HomePage and navigate to Messages Setting
    And I click the Provider Out of Office Settings and Enable Out Of Office Reply option
    And I enter the Provider Out Of Office message "<Out Of Office Message>"
    And I select the Out Of Office patient message option "<Patient Message Option>"
    When I click the Save Button for the Provider Out Of Office settings
    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a Existing user I am on HomePage and navigate to Compose Message
    When I select the out of office provider "<Compose Details>" on the Compose Message page
    Then I should see the out of office warning popup "<Out Of Office Warning>" with the message body read-only and the Send Message button is greyed out
    And I open an older message from the provider in the Patient Inbox and Reply and see the out of office warning popup "<Out Of Office Warning>"
    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given As a user I am on Doctor portal HomePage and navigate to Messages Setting
    And I disable the Provider Out Of Office reply and save the Provider Out Of Office settings

    Examples:
      | Email Address      | Password   | Out Of Office Message         | Patient Message Option               | V1 Portal | Patient Email        | Patient Password      | Compose Details                                                                                                                    | Out Of Office Warning |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | MSG0402 Out of Office_RANDOM | Do not allow patient to send message | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | Automation1_HC1;Automation1_Loc1;Lab Result enquiry;Clinical Staff;Gp2White;MSG0402 OOO Block_RANDOM;MSG0402 OOO Block Body_RANDOM;MMHtest.jpg | out of office         |


  @WEB @OUT_OF_OFFICE_RULES @PROVIDER_HAPPY_PATH @PP-MSG-04.03
  Scenario Template: PP-MSG-04.03 Provider out of office does not allow and delivers the patient message in regular work hours

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given As a user I am on Doctor portal HomePage and navigate to Messages Setting
    And I click the Provider Out of Office Settings and Enable Out Of Office Reply option
    And I enter the Provider Out Of Office message "<Out Of Office Message>"
    And I select the Out Of Office patient message option "<Patient Message Option>"
    When I click the Save Button for the Provider Out Of Office settings
    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a Existing user I am on HomePage and navigate to Compose Message
    When I enter the "<Compose Details>" to compose an email
    Then I should see the message will be delivered in regular work hours notice "<Work Hours Notice>"
    And I Click Send Message Button
    Then I should see message sent Successfully popup
    And I navigate to Patient Sent items and verify the Sent "<Compose Details>"
    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given As a user I am on Doctor portal HomePage and navigate to Messages Setting
    And I disable the Provider Out Of Office reply and save the Provider Out Of Office settings

    Examples:
      | Email Address      | Password   | Out Of Office Message         | Patient Message Option        | V1 Portal | Patient Email        | Patient Password      | Compose Details                                                                                                                        | Work Hours Notice |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | MSG0403 Out of Office_RANDOM | deliver in regular work hours | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | Automation1_HC1;Automation1_Loc1;Lab Result enquiry;Clinical Staff;Gp2White;MSG0403 OOO Work Hours_RANDOM;MSG0403 OOO Work Hours Body_RANDOM;MMHtest.jpg | work hours        |


  @WEB @OUT_OF_OFFICE_RULES @PROVIDER_HAPPY_PATH @PP-MSG-04.04
  Scenario Template: PP-MSG-04.04 Provider out of office allows the patient to request RRP

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given As a user I am on Doctor portal HomePage and navigate to Messages Setting
    And I click the Provider Out of Office Settings and Enable Out Of Office Reply option
    And I enter the Provider Out Of Office message "<Out Of Office Message>"
    And I select the Out Of Office patient RRP request option "<RRP Option>"
    When I click the Save Button for the Provider Out Of Office settings
    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    And I select the Medication details"<Medication Details>"
    And I should see the successful message and I navigate to view history of the Prescription
    Then I see the status for Patient to collect the Prescription"<Verification Medication Details>"
    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given As a user I am on Doctor portal HomePage and navigate to Messages Setting
    And I disable the Provider Out Of Office reply and save the Provider Out Of Office settings

    Examples:
      | Email Address      | Password   | Out Of Office Message         | RRP Option                   | V1 Portal | Patient Email        | Patient Password      | Medication Details                            | Verification Medication Details                         |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | MSG0404 Out of Office_RANDOM | Allow patient to request RRP | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | &DATA FOR PATIENT TO COLLECT TO PRESCRIPTION& | &VERIFICATION DATA FOR PATIENT TO COLLECT PRESCRIPTION& |


  @WEB @OUT_OF_OFFICE_RULES @PROVIDER_HAPPY_PATH @PP-MSG-04.05
  Scenario Template: PP-MSG-04.05 Provider out of office does not allow the patient to request RRP

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given As a user I am on Doctor portal HomePage and navigate to Messages Setting
    And I click the Provider Out of Office Settings and Enable Out Of Office Reply option
    And I enter the Provider Out Of Office message "<Out Of Office Message>"
    And I select the Out Of Office patient RRP request option "<RRP Option>"
    When I click the Save Button for the Provider Out Of Office settings
    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    When the patient selects the RRP location and out of office provider "<RRP Location And Provider>" on the Request New Script page
    Then the patient should see the RRP request blocked by the provider out of office notice "<RRP Blocked Notice>"
    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given As a user I am on Doctor portal HomePage and navigate to Messages Setting
    And I disable the Provider Out Of Office reply and save the Provider Out Of Office settings

    Examples:
      | Email Address      | Password   | Out Of Office Message         | RRP Option                          | V1 Portal | Patient Email        | Patient Password      | RRP Location And Provider  | RRP Blocked Notice |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | MSG0405 Out of Office_RANDOM | Do not allow patient to request RRP | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | Automation1_Loc1;Gp2White | out of office      |
