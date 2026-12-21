Feature: RRP_Script_Fee_Settings



  @WEB @PROVIDER_RRP_SCRIPT_FEE_SETTING @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |



  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_RRP_SCRIPT_FEE_SETTING @PP-RRP-02.01 @PP-RRP-02.02 @PP-RRP-02.03 @PP-RRP-02.04
  Scenario Template: S2-create Provider RRP Script Instructions Fees(Patient to Collect Script Fees) (Send Script by Post) (Send Send Script to Pharmacy) (Deliver Meds by Pharmacy) (Deliver via Zoom Pharmacy) Setup & verify it in Patient Portal

    Given As a Provider I am on HomePage and navigate to RRP Script Instructions in "<System_Menu>"
    And I navigate to RRP Script Instructions Settings and click the edit button Select Health center "<Health_Centre>"
    And I click Edit on a location record in Grid & Selected Location must be auto-populated
      | &EDIT_LOCATION_DATA& |
    When I click Patient to Collect Script checkbox &Enter Service Option Name Fees and Description for all four service option
      | &EDIT_PATIENT_TO_COLLECT_SCRIPT& |
    When I click Send Script by Post checkbox &Enter Service Option Name Fees and Description for all four service option
      | &EDIT_PATIENT_TO_COLLECT_SCRIPT& |
    When I click Send Send Script to Pharmacy checkbox &Enter Service Option Name Fees and Description for all four service option
      | &EDIT_PATIENT_TO_COLLECT_SCRIPT& |
    When I click Deliver Meds by Pharmacy checkbox &Enter Service Option Name Fees and Description for all four service option
      | &EDIT_PATIENT_TO_COLLECT_SCRIPT& |


    Examples:
      | System_Menu             | Health_Centre |
      | RRP Script Fee Settings | &LOCATION&    |


  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_RRP_SCRIPT_FEE_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_RRP_SCRIPT_FEE_SETTING @PP-RRP-01.16 @PP-RRP-02.01
  Scenario Template: S3-create Provider RRP Script Instructions Fees(Patient to Collect Script Fees) Setup & verify it in Patient Portal

    Given As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    And I select the Patient to collect Script Medication details"<Medication Details>" "<Patient to Collect Script DropDown Details>"
    When I should see the successful message and I navigate to view history of the Prescription
    Then I see the status for Patient to collect the Prescription"<Verification Medication Details>"
    Examples:
      | Verification Medication Details                         | Patient to Collect Script DropDown Details   | Medication Details                            |
      | &VERIFICATION DATA FOR PATIENT TO COLLECT PRESCRIPTION& | &PATIENT_TO_COLLECT_SCRIPT_DROPDOWN_DETAILS& | &DATA FOR PATIENT TO COLLECT TO PRESCRIPTION& |

  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_RRP_SCRIPT_FEE_SETTING @PP-RRP-02.02
  Scenario Template: S4-create Provider RRP Script Instructions Fees(Send Script by Post Fees) Setup & verify it in Patient Portal

    And As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    Then I select the Send Script By Post Medication details"<Medication Details>" "<Patient to Collect Script DropDown Details>"
    And I should see the successful message and I navigate to view history of the Prescription
    And I see the status for Patient to collect the Prescription"<Verification Medication Details>"
    Examples:
      | Medication Details             | Verification Medication Details             | Patient to Collect Script DropDown Details   |
      | &DATA FOR SENT SCRIPT BY POST& | &VERIFICATION DATA FOR SENT SCRIPT BY POST& | &PATIENT_TO_COLLECT_SCRIPT_DROPDOWN_DETAILS& |


  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_RRP_SCRIPT_FEE_SETTING @PP-RRP-02.03
  Scenario Template: S5-create Provider RRP Script Instructions Fees(Send Script to Pharmacy) Setup & verify it in Patient Portal

    Given As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    And I select the Medication details for Sent Script by Pharmacy "<Medication Details>" "<Patient to Collect Script DropDown Details>"
    When I should see the successful message and I navigate to view history of the Prescription
    Then I see the status for Patient to collect the Prescription"<Verification Medication Details>"
    Examples:
      | Medication Details                                 | Verification Medication Details                 | Patient to Collect Script DropDown Details   |
      | &DATA FOR PRESCRIPTION BY SENT SCRIPT TO PHARMACY& | &VERIFICATION DATA FOR SENT SCRIPT TO PHARMACY& | &PATIENT_TO_COLLECT_SCRIPT_DROPDOWN_DETAILS& |

  @WEB @PROVIDER_RRP_SCRIPT_FEE_SETTING @PROVIDER_HAPPY_PATH @PP-RRP-02.04
  Scenario Template: S6-create Provider RRP Script Instructions Fees(Deliver Meds by Pharmacy) Setup & verify it in Patient Portal

    Given As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    And I select the Deliver Meds by Pharmacy Medication details"<Medication Details>" "<Patient to Collect Script DropDown Details>"
    When I should see the successful message and I navigate to view history of the Prescription
    Then I see the status for Deliver Meds by Pharmacy "<Verification Medication Details>"
    Examples:
      | Medication Details                   | Verification Medication Details                   | Patient to Collect Script DropDown Details   |
      | &DATA FOR DELIVERY MEDS BY PHARMACY& | &VERIFICATION DATA FOR DELIVERY MEDS BY PHARMACY& | &PATIENT_TO_COLLECT_SCRIPT_DROPDOWN_DETAILS& |








  # ===================== Group SVC: PP-RRP-02.05 / 02.07 =====================
  # Each scenario logs in by itself and switches the location-wise fee setup back to No at the end.

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_RRP_SCRIPT_FEE_SETTING @PP-RRP-02.05
  Scenario Template: S7-Location-wise Deliver via Zoom Pharmacy fee is shown to the patient

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Provider_Email>" and "<Provider_Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a Provider I am on HomePage and navigate to RRP Script Instructions in "<System_Menu>"
    And I set the provider RRP location-wise fee setup to "Yes"
    And I navigate to RRP Script Instructions Settings and click the edit button Select Health center "<Health_Centre>"
    And I click Edit on a location record in Grid & Selected Location must be auto-populated
      | &EDIT_LOCATION_DATA& |
    And I click Deliver via Zoom Pharmacy checkbox &Enter Service Option Name Fees and Description for all four service option
      | Urgent/Same day;210;Next Day;310;48 Hours;410;72 Hours;510 |
    When As a user Launch the "<V1 Portal>"
    And I enter "<Patient_Email>" and "<Patient_Password>"
    And I click login button
    And I should see user successfully logs in to the MMH portal
    And As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    And I fill the patient New RRP request location, provider and script instruction "<RRP_Request>"
    And I select the patient New RRP delivery address "<Delivery_Address>"
    And I select the patient New RRP script urgency containing "<Urgency>"
    Then I should see the patient New RRP fee "<Expected_Fee>" displayed
    # Restore: location-wise fee setup back to No
    And the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Provider_Email>" and "<Provider_Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a Provider I am on HomePage and navigate to RRP Script Instructions in "<System_Menu>"
    And I set the provider RRP location-wise fee setup to "No"

    Examples:
      | Provider_Email     | Provider_Password | System_Menu             | Health_Centre | V1 Portal | Patient_Email        | Patient_Password      | RRP_Request                                           | Delivery_Address         | Urgency  | Expected_Fee |
      | &EMAIL FOR DOCTOR& | &PASSWORD&        | RRP Script Fee Settings | &LOCATION&    | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | Automation1_Loc1;Gp2White;Deliver via Zoom Pharmacy | 1: 123, Auckland Central | 48 Hours | $410.00      |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_RRP_SCRIPT_FEE_SETTING @PP-RRP-02.07
  Scenario Template: S8-Location-wise fees with no Under 14 charges show no fee to an under 14 patient

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Provider_Email>" and "<Provider_Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a Provider I am on HomePage and navigate to RRP Script Instructions in "<System_Menu>"
    And I set the provider RRP location-wise fee setup to "Yes"
    And As a Provider I am on HomePage and navigate to Repeat Script Settings in "<Settings_Menu>"
    And I click the edit button and set the provider RRP Under 14 charges "No" and Under 14 fee "0" for "<Details>"
    When As a user Launch the "<V1 Portal>"
    And I enter "<Under14_Patient_Email>" and "<Patient_Password>"
    And I click login button
    And I should see user successfully logs in to the MMH portal
    And As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    And I fill the patient New RRP request location, provider and script instruction "<RRP_Request>"
    Then I should see the patient New RRP script urgency fees "<Expected_Fees>"
    # Restore: location-wise fee setup back to No
    And the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Provider_Email>" and "<Provider_Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a Provider I am on HomePage and navigate to RRP Script Instructions in "<System_Menu>"
    And I set the provider RRP location-wise fee setup to "No"

    Examples:
      | Provider_Email     | Provider_Password | System_Menu             | Settings_Menu          | Details                       | V1 Portal | Under14_Patient_Email         | Patient_Password      | RRP_Request                                          | Expected_Fees |
      | &EMAIL FOR DOCTOR& | &PASSWORD&        | RRP Script Fee Settings | Repeat Script Settings | &REPEAT_SCRIPT_SETTINGS_DATA& | &URL&     | &RRP_UNDER_14_PATIENT_LOGIN& | &PASSWORD FOR DOCTOR& | Automation1_Loc3;Gp6 White;Patient to Collect Script | $0.00         |
