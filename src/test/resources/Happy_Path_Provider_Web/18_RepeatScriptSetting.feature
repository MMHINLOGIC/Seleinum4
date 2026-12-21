Feature: Repeat Script Setting


  @WEB @PROVIDER_RRPS @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |




  @WEB @PROVIDER_RRPS @PROVIDER_HAPPY_PATH @PP-RRP-01.01 @PP-RRP-01.05 @PP-RRP-01.10 @PP-RRP-01.11 @PP-RRP-01.13 @PP-RRP-01.16
  Scenario Outline: S2- RRP Script Settings Default Provider - Rule A
    Given As a Provider I am on HomePage and navigate to Repeat Script Settings in "<System_Menu>"
    And I click the edit button and changing the data as per Rule A"<Details>"
    And I click the edit button and changing the Payment Settings as per Patient to Collect Script requirements"<Patient_Script_Instructions>"

    Examples:
      | System_Menu            | Details                       | Patient_Script_Instructions |
      | Repeat Script Settings | &REPEAT_SCRIPT_SETTINGS_DATA& | &PATIENT_TO_COLLECT_SCRIPT& |

  @WEB @PROVIDER_RRPS @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |


  @WEB @PROVIDER_RRPS @PROVIDER_HAPPY_PATH @PP-RRP-01.01 @PP-RRP-01.05 @PP-RRP-01.10 @PP-RRP-01.11 @PP-RRP-01.13 @PP-RRP-01.16
  Scenario Outline: S2- RRP Script Settings - Patient to Collect Script

    When I navigate to patient portal and verify the change
    Then I should see the only show Pay at Health center Button on Patient to Collect Script"<Script_Instructions>","<Script_Urgencies>","<Medication Details>" and "<Location Details>"
    Examples:
      | Script_Instructions   | Script_Urgencies   | Medication Details                            | Location Details                      |
      | &SCRIPT_INSTRUCTIONS& | &SCRIPT_URGENCIES& | &DATA FOR PATIENT TO COLLECT TO PRESCRIPTION& | &PATIENT_REPEAT_SCRIPT_SETTINGS_DATA& |

  @WEB @PROVIDER_RRPS @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_RRPS @PROVIDER_HAPPY_PATH @PP-RRP-01.02 @PP-RRP-01.06 @PP-RRP-01.14
  Scenario Outline: S3- RRP Script Settings Default Provider - Rule B
    Given As a Provider I am on HomePage and navigate to Repeat Script Settings in "<System_Menu>"
    And I click the edit button and changing the data as per Rule B"<Details>"
    And I click the edit button and changing the data as per Send Script by Post requirements"<Patient_Script_Instructions>"

    Examples:
      | System_Menu            | Details                       | Patient_Script_Instructions |
      | Repeat Script Settings | &REPEAT_SCRIPT_SETTINGS_DATA& | &SEND_SCRIPT_BY_POST&       |

  @WEB @PROVIDER_RRPS @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |


  @WEB @PROVIDER_RRPS @PROVIDER_HAPPY_PATH @PP-RRP-01.02 @PP-RRP-01.06 @PP-RRP-01.14
  Scenario Outline: S3- RRP Script Settings - Send Script by Post
    Given I navigate to patient portal and verify the change
    Then I should see the only show Pay Now Button on Send Script by Post"<Script_Instructions>","<Script_Urgencies>","<Medication Details>" and "<Location Details>","<Card_Details>"
    Examples:
      | Script_Instructions   | Script_Urgencies   | Medication Details             | Location Details                      | Card_Details          |
      | &SCRIPT_INSTRUCTIONS& | &SCRIPT_URGENCIES& | &DATA FOR SENT SCRIPT BY POST& | &PATIENT_REPEAT_SCRIPT_SETTINGS_DATA& | &CREDIT CARD DETAILS& |

  @WEB @PROVIDER_RRPS @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |


  @WEB @PROVIDER_RRPS @PROVIDER_HAPPY_PATH @PP-RRP-01.03 @PP-RRP-01.07 @PP-RRP-01.15
  Scenario Outline: S4- RRP Script Settings Default Provider - Rule C
    Given As a Provider I am on HomePage and navigate to Repeat Script Settings in "<System_Menu>"
    And I click the edit button and changing the data as per Rule C"<Details>"
    And I click the edit button and changing the data as per Send Script to Pharmacy requirements"<Patient_Script_Instructions>"

    Examples:
      | System_Menu            | Details                       | Patient_Script_Instructions |
      | Repeat Script Settings | &REPEAT_SCRIPT_SETTINGS_DATA& | &SEND_SCRIPT_TO_PHARMACY&   |

  @WEB @PROVIDER_RRPS @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_RRPS @PROVIDER_HAPPY_PATH @PP-RRP-01.03 @PP-RRP-01.07 @PP-RRP-01.15
  Scenario Outline: S4- RRP Script Settings - Send Script to Pharmacy

    Given I navigate to patient portal and verify the change
    Then I should see the changes based on Send Script to Pharmacy"<Script_Instructions>","<Script_Urgencies>","<Medication Details>" and "<Location Details>"
    Examples:
      | Script_Instructions   | Script_Urgencies   | Medication Details                                 | Location Details                      |
      | &SCRIPT_INSTRUCTIONS& | &SCRIPT_URGENCIES& | &DATA FOR PRESCRIPTION BY SENT SCRIPT TO PHARMACY& | &PATIENT_REPEAT_SCRIPT_SETTINGS_DATA& |

  @WEB @PROVIDER_RRPS @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_RRPS @PROVIDER_HAPPY_PATH @PP-RRP-01.04 @PP-RRP-01.08
  Scenario Outline: S5- RRP Script Settings - Restrict to Named Provider in each Location
    Given As a Provider I am on HomePage and navigate to Repeat Script Settings in "<System_Menu>"
    And I click the edit button and changing the data restricting to Named Provider in each Location"<Details>"
    And I click the edit button and changing the data as per Deliver Meds By Pharmacy requirements"<Patient_Script_Instructions>"

    Examples:
      | System_Menu            | Details                       | Patient_Script_Instructions |
      | Repeat Script Settings | &REPEAT_SCRIPT_SETTINGS_DATA& | &DELIVER_MEDS_BY_PHARMACY&  |

  @WEB @PROVIDER_RRPS @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |


  @WEB @PROVIDER_RRPS @PROVIDER_HAPPY_PATH @PP-RRP-01.04 @PP-RRP-01.08
  Scenario Outline: S5- RRP Script Settings - Deliver Meds by Pharmacy
    When I navigate to patient portal and verify the change
    Then I should see the changes based on Deliver Meds By Pharmacy"<Script_Instructions>","<Script_Urgencies>","<Medication Details>" and "<Location Details>","<Data_Details>"
    Examples:
      | Script_Instructions   | Script_Urgencies   | Medication Details                   | Location Details                      | Data_Details                  |
      | &SCRIPT_INSTRUCTIONS& | &SCRIPT_URGENCIES& | &DATA FOR DELIVERY MEDS BY PHARMACY& | &PATIENT_REPEAT_SCRIPT_SETTINGS_DATA& | &REPEAT_SCRIPT_SETTINGS_INFO& |








  # ===================== Group SVC: PP-RRP-01.12 / 01.17 / 02.06 =====================
  # Each scenario logs in by itself so the ID tag can be run on its own.

  @WEB @PROVIDER_RRPS @PROVIDER_HAPPY_PATH @PP-RRP-01.12
  Scenario Outline: S6- RRP Script Settings - Reason for RRP is optional for the patient
    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Provider_Email>" and "<Provider_Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a Provider I am on HomePage and navigate to RRP Script Instructions in "<Fee_Menu>"
    And I navigate to RRP Script Instructions Settings and click the edit button Select Health center "&LOCATION&"
    And I set the provider RRP location-wise fee setup to "No"
    And As a Provider I am on HomePage and navigate to Repeat Script Settings in "<System_Menu>"
    And I click the edit button and set the provider RRP reason as non-mandatory "<Details>"
    When As a user Launch the "<V1 Portal>"
    And I enter "<Patient_Email>" and "<Patient_Password>"
    And I click login button
    And I should see user successfully logs in to the MMH portal
    And As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    And I fill the patient New RRP request location, provider and script instruction "<RRP_Request>"
    Then I should see the patient New RRP reason field is optional
    And I submit the patient New RRP for the medication "<Medication>" without a reason and pay at the health centre
    # Restore: reason for RRP back to mandatory
    And the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Provider_Email>" and "<Provider_Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a Provider I am on HomePage and navigate to Repeat Script Settings in "<System_Menu>"
    And I click the edit button and set the provider RRP reason as mandatory "<Details>"

    Examples:
      | Provider_Email     | Provider_Password | Fee_Menu                | System_Menu            | Details                       | V1 Portal | Patient_Email        | Patient_Password      | RRP_Request                                          | Medication                   |
      | &EMAIL FOR DOCTOR& | &PASSWORD&        | RRP Script Fee Settings | Repeat Script Settings | &REPEAT_SCRIPT_SETTINGS_DATA& | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | Automation1_Loc1;Gp2White;Patient to Collect Script | Trasylol 500,000KIU/50ml Inj |

  @WEB @PROVIDER_RRPS @PROVIDER_HAPPY_PATH @PP-RRP-01.17
  Scenario Outline: S7- RRP Script Settings - Same Patient to Collect Script fees at every location
    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Provider_Email>" and "<Provider_Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a Provider I am on HomePage and navigate to RRP Script Instructions in "<Fee_Menu>"
    And I navigate to RRP Script Instructions Settings and click the edit button Select Health center "&LOCATION&"
    And I set the provider RRP location-wise fee setup to "No"
    And As a Provider I am on HomePage and navigate to Repeat Script Settings in "<System_Menu>"
    And I click the edit button and changing the data as per Rule A"<Details>"
    And I click the edit button and changing the Payment Settings as per Patient to Collect Script requirements"<Patient_Script_Instructions>"
    When As a user Launch the "<V1 Portal>"
    And I enter "<Patient_Email>" and "<Patient_Password>"
    And I click login button
    And I should see user successfully logs in to the MMH portal
    And As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    And I fill the patient New RRP request location, provider and script instruction "<First_Location_Request>"
    Then I should see the patient New RRP script urgency fees "<Expected_Fees>"
    And I fill the patient New RRP request location, provider and script instruction "<Second_Location_Request>"
    And I should see the patient New RRP script urgency fees "<Expected_Fees>"

    Examples:
      | Provider_Email     | Provider_Password | Fee_Menu                | System_Menu            | Details                       | Patient_Script_Instructions | V1 Portal | Patient_Email        | Patient_Password      | First_Location_Request                              | Second_Location_Request                             | Expected_Fees                           |
      | &EMAIL FOR DOCTOR& | &PASSWORD&        | RRP Script Fee Settings | Repeat Script Settings | &REPEAT_SCRIPT_SETTINGS_DATA& | &PATIENT_TO_COLLECT_SCRIPT& | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | Automation1_Loc1;Gp2White;Patient to Collect Script | Automation1_Loc2;Gp2White;Patient to Collect Script | $1,022.00;$1,033.00;$1,044.00;$1,055.00 |

  @WEB @PROVIDER_RRPS @PROVIDER_HAPPY_PATH @PP-RRP-02.06
  Scenario Outline: S8- RRP Script Settings - No Under 14 charges when location-wise fees are off
    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Provider_Email>" and "<Provider_Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a Provider I am on HomePage and navigate to RRP Script Instructions in "<Fee_Menu>"
    And I navigate to RRP Script Instructions Settings and click the edit button Select Health center "&LOCATION&"
    And I set the provider RRP location-wise fee setup to "No"
    And As a Provider I am on HomePage and navigate to Repeat Script Settings in "<System_Menu>"
    And I click the edit button and set the provider RRP Under 14 charges "No" and Under 14 fee "0" for "<Details>"
    When As a user Launch the "<V1 Portal>"
    And I enter "<Under14_Patient_Email>" and "<Patient_Password>"
    And I click login button
    And I should see user successfully logs in to the MMH portal
    And As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    And I fill the patient New RRP request location, provider and script instruction "<RRP_Request>"
    Then I should see the patient New RRP script urgency fees "<Expected_Fees>"

    Examples:
      | Provider_Email     | Provider_Password | Fee_Menu                | System_Menu            | Details                       | V1 Portal | Under14_Patient_Email         | Patient_Password      | RRP_Request                                          | Expected_Fees |
      | &EMAIL FOR DOCTOR& | &PASSWORD&        | RRP Script Fee Settings | Repeat Script Settings | &REPEAT_SCRIPT_SETTINGS_DATA& | &URL&     | &RRP_UNDER_14_PATIENT_LOGIN& | &PASSWORD FOR DOCTOR& | Automation1_Loc3;Gp6 White;Patient to Collect Script | $0.00         |
