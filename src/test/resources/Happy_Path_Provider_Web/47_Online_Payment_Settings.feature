Feature: Online Payment Settings for Repeat Prescriptions

  # Group SVC: PP-PAY-02.03 / PP-PAY-02.04
  # Each scenario logs in by itself and puts the changed settings back at the end.

  @WEB @PROVIDER_HAPPY_PATH @ONLINE_PAYMENT_SETTINGS @PP-PAY-02.03
  Scenario Template:S1-Provider enables Online Payments for RRP and the patient pays online

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Provider_Email>" and "<Provider_Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a Provider I am on HomePage and navigate to online payments setting page
    When I enable Online Payments for RRP with the payment terms "<Payment_Terms>" and save for the health centre "<Location>"
    And I navigate to RRP setting page verify the Payonline or Payhealthcentre options displayed
    And As a Provider I am on HomePage and navigate to Repeat Script Settings in "<System_Menu>"
    And I click the edit button and changing the Payment Settings to Pay online as per Patient to Collect Script requirements"<Patient_Script_Instructions>"
    And the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Patient_Email>" and "<Patient_Password>"
    And I click login button
    And I should see user successfully logs in to the MMH portal
    And I navigate to patient portal and verify the change
    Then I should see the only show Pay Now Button on Patient to Collect Script"<Script_Instructions>","<Script_Urgencies>","<Medication Details>" and "<Location Details>","<Card_Details>"
    # Restore: Repeat Script Settings back to Rule A with Pay at Health Centre
    And the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Provider_Email>" and "<Provider_Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a Provider I am on HomePage and navigate to Repeat Script Settings in "<System_Menu>"
    And I click the edit button and changing the data as per Rule A"<Details>"
    And I click the edit button and changing the Payment Settings as per Patient to Collect Script requirements"<Patient_Script_Instructions>"

    Examples:
      | Provider_Email     | Provider_Password | Payment_Terms             | Location   | System_Menu            | Patient_Script_Instructions | Details                       | V1 Portal | Patient_Email        | Patient_Password      | Script_Instructions   | Script_Urgencies   | Medication Details                            | Location Details                      | Card_Details          |
      | &EMAIL FOR DOCTOR& | &PASSWORD&        | RRPPaymentTerms_RANDOM    | &LOCATION& | Repeat Script Settings | &PATIENT_TO_COLLECT_SCRIPT& | &REPEAT_SCRIPT_SETTINGS_DATA& | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | &SCRIPT_INSTRUCTIONS& | &SCRIPT_URGENCIES& | &DATA FOR PATIENT TO COLLECT TO PRESCRIPTION& | &PATIENT_REPEAT_SCRIPT_SETTINGS_DATA& | &CREDIT CARD DETAILS& |

  @WEB @PROVIDER_HAPPY_PATH @ONLINE_PAYMENT_SETTINGS @PP-PAY-02.04
  Scenario Template:S2-Provider disables Online Payments for RRP and the patient can only pay at the health centre

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Provider_Email>" and "<Provider_Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a Provider I am on HomePage and navigate to online payments setting page
    When I disable Online Payments for RRP with the payment terms "<Payment_Terms>" and save for the health centre "<Location>"
    Then I navigate to RRP setting page verify the only show Payhealthcentre options displayed
    And the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Patient_Email>" and "<Patient_Password>"
    And I click login button
    And I should see user successfully logs in to the MMH portal
    And I navigate to patient portal and verify the change
    And I should see the only show Pay at Health center Button on Patient to Collect Script"<Script_Instructions>","<Script_Urgencies>","<Medication Details>" and "<Location Details>"
    # Restore: Online Payments for RRP back on
    And the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Provider_Email>" and "<Provider_Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a Provider I am on HomePage and navigate to online payments setting page
    And I enable Online Payments for RRP with the payment terms "<Payment_Terms>" and save for the health centre "<Location>"

    Examples:
      | Provider_Email     | Provider_Password | Payment_Terms          | Location   | V1 Portal | Patient_Email        | Patient_Password      | Script_Instructions   | Script_Urgencies   | Medication Details                            | Location Details                      |
      | &EMAIL FOR DOCTOR& | &PASSWORD&        | RRPPaymentTerms_RANDOM | &LOCATION& | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | &SCRIPT_INSTRUCTIONS& | &SCRIPT_URGENCIES& | &DATA FOR PATIENT TO COLLECT TO PRESCRIPTION& | &PATIENT_REPEAT_SCRIPT_SETTINGS_DATA& |
