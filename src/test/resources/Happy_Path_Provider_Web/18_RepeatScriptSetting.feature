Feature: Repeat Script Setting


  @WEB @PROVIDER_RRPS @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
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

    Given As a user Launch the "<V1 Portal>"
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

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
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

    Given As a user Launch the "<V1 Portal>"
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

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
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

    Given As a user Launch the "<V1 Portal>"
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

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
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

    Given As a user Launch the "<V1 Portal>"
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







