Feature: Setup_Services


  @WEB @PROVIDER_SETUP_SERVICES @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES @PP-MSG-01.01 @PP-MSG-05.03 @PP-MSG-05.10
  Scenario Template: S1- Provider Add New Service (Initiated by Clinical and applies to Staff)
    Given As a Provider I am on HomePage and navigate to Setup services in "<Setup_Modules>"
    And I click the Add new Button then select the setup services all details "<Setup_Service>"
    When I click Provider Inbox Button then create a compose message to patient "<Message Details>"


    Examples:
      | Setup_Modules    | Setup_Service        | Message Details            |
      | Secure Messaging | &SETUP_SERVICE_DATA& | &RECEIVED_MESSAGE_DETAILS& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |


  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES @PP-MSG-01.01 @PP-MSG-05.03
  Scenario Template: S1- Provider Add New Service (Initiated by Clinical and applies to Staff)

    And As a Existing user I am on HomePage and navigate to Compose Message
    And As a user I am on HomePage and navigate to Inbox
    Then I verify received Message "<Message>" in the Patient Inbox

    Examples:
      | Message           |
      | &MESSAGE_DETAILS& |

  @WEB @PROVIDER_SETUP_SERVICES @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |


  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES @PP-MSG-05.04
  Scenario Template: S2- Provider Add New Service (Initiated by Clinical and applies to Patient)
    Given As a Provider I am on HomePage and navigate to Setup services in "<Setup_Modules>"
    And I click the Add new Button then select the setup services Patient radio button "<Setup_Service>"

    Examples:
      | Setup_Modules    | Setup_Service        |
      | Secure Messaging | &SETUP_SERVICE_DATA& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES @PP-MSG-05.04
  Scenario Template: S2- Provider Add New Service (Initiated by Clinical and applies to Patient)

    Given As a Existing user I am on HomePage and navigate to Compose Message
    And I enter the "<Message Details>" to compose an email
    When I Click Send Message Button

    Examples:
      | Message Details           |
      | &COMPOSE_MESSAGE_DETAILS& |

  @WEB @PROVIDER_SETUP_SERVICES @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES @PP-MSG-05.04
  Scenario Template: S2- Provider Add New Service (Initiated by Clinical and applies to Patient)

    Given I navigate to provider portal and verify the Patient message "<Message>"
    Examples:
      | Message                   |
      | &PATIENT_MESSAGE_DETAILS& |

  @WEB @PROVIDER_SETUP_SERVICES @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES @PP-MSG-05.05
  Scenario Template: S3-Provider Add New Service (Initiated by Non-Clinical and applies to Patient)
    Given As a Provider I am on HomePage and navigate to Setup services in "<Setup_Modules>"
    Then I click the Add new Button then select the setup services Non Clinical "<Setup_Service>"

    Examples:
      | Setup_Modules    | Setup_Service        |
      | Secure Messaging | &SETUP_SERVICE_DATA& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES @PP-MSG-05.05
  Scenario Template: S3-Provider Add New Service (Initiated by Non-Clinical and applies to Patient)

    Given As a Existing user I am on HomePage and navigate to Compose Message
    And I enter the "<Message Details>" to compose an email
    When I Click Send Message Button



    Examples:
      | Message Details           |
      | &COMPOSE_MESSAGE_DETAILS& |

  @WEB @PROVIDER_SETUP_SERVICES @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES @PP-MSG-05.05
  Scenario Template: S3-Provider Add New Service (Initiated by Non-Clinical and applies to Patient)

    Given I navigate to provider portal and verify the Patient message "<Message>"


    Examples:
      | Message                   |
      | &PATIENT_MESSAGE_DETAILS& |

  @WEB @PROVIDER_SETUP_SERVICES @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES @PP-MSG-05.06
  Scenario Template: S4- Provider Add New Service (Initiated by Non-Clinical and applies to Staff)
    Given As a Provider I am on HomePage and navigate to Setup services in "<Setup_Modules>"
    When I click the Add new Button then select the setup services Non Clinical to Patient Staff "<Setup_Service>"
    Then I click Provider Inbox Button then create a compose message to patient "<Message Details>"

    Examples:
      | Setup_Modules    | Setup_Service        | Message Details                |
      | Secure Messaging | &SETUP_SERVICE_DATA& | &NON_CLINICAL_MESSAGE_DETAILS& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES @PP-MSG-05.06
  Scenario Template: S4- Provider Add New Service (Initiated by Non-Clinical and applies to Staff)

    And As a Existing user I am on HomePage and navigate to Compose Message
    When As a user I am on HomePage and navigate to Inbox
    Then I verify received Message "<Message>" in the Patient Inbox
    Examples:
      | Message                       |
      | &NONCLINICAL_MESSAGE_DETAILS& |

  @WEB @PROVIDER_SETUP_SERVICES @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES @PP-MSG-05.07
  Scenario Template: S5- Provider  Allow Patient to Reply
    Given As a Provider I am on HomePage and navigate to Setup services in "<Setup_Modules>"
    And I click the Add new Button then select the setup services all details "<Setup_Service>"
    Then I click Provider Inbox Button then create a compose message to patient "<Message Details>"

    Examples:
      | Setup_Modules    | Setup_Service        | Message Details                 |
      | Secure Messaging | &SETUP_SERVICE_DATA& | &ALLOW_PATIENT_MESSAGE_DETAILS& |


  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES @PP-MSG-05.07
  Scenario Template: S5- Provider  Allow Patient to Reply

    Given As a Existing user I am on HomePage and navigate to Compose Message
    And As a user I am on HomePage and navigate to Inbox
    When I verify received Message "<Message>" in the Patient Inbox
    Then I Click Reply button and Send Reply message to provider "<Reply Message>"

    Examples:
      | Message                        | Reply Message              |
      | &ALLOWPATIENT_MESSAGE_DETAILS& | &RECEIVED_MESSAGE_DETAILS& |

  @WEB @PROVIDER_SETUP_SERVICES @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES @PP-MSG-05.07
  Scenario Template: S5- Provider  Allow Patient to Reply

    Given As a user I am on Doctor portal homepage and Navigate to Provider inbox "<Reply Message>"
    Examples:
      | Reply Message              |
      | &RECEIVED_MESSAGE_DETAILS& |

  @WEB @PROVIDER_SETUP_SERVICES @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES @PP-MSG-05.08
  Scenario Template: S6- Provider Do Not Allow Patient to Reply
    Given As a Provider I am on HomePage and navigate to Setup services in "<Setup_Modules>"
    And I click the Add new Button then select the setup services Do Not Allow to patient to Reply  "<Setup_Service>"
    Then I click Provider Inbox Button then create a compose message to patient "<Message Details>"


    Examples:
      | Setup_Modules    | Setup_Service        | Message Details                          |
      | Secure Messaging | &SETUP_SERVICE_DATA& | &SETUP_SERVICE_RECEIVED_MESSAGE_DETAILS& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |


  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES @PP-MSG-05.08
  Scenario Template: S6- Provider Do Not Allow Patient to Reply

    Given As a Existing user I am on HomePage and navigate to Compose Message
    And As a user I am on HomePage and navigate to Inbox
    When I verify received Message "<Message>" in the Patient Inbox
    Then I Click Reply button and verify Excepted Message Displayed

    Examples:
      | Message           |
      | &MESSAGE_DETAILS& |

  @WEB @PROVIDER_SETUP_SERVICES @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |


  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES @PP-MSG-05.10
  Scenario Template: S7 -Provider Restrict to patient default location
    Given As a Provider I am on HomePage and navigate to Setup services in "<Setup_Modules>"
    And I click the Add new Button then select the setup services Restrict to patient default location "<Setup_Service>"
    When I click Provider Inbox Button then create a compose message to provider "<Message Details>"


    Examples:
      | Setup_Modules    | Setup_Service        | Message Details            |
      | Secure Messaging | &SETUP_SERVICE_DATA& | &RECEIVED_MESSAGE_DETAILS& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES
  Scenario Template: S7 -Provider Restrict to patient default location

    When As a Existing user I am on HomePage and navigate to Patient Compose Message
    And As a user I am on HomePage and navigate to Inbox
    Then I verify received Message "<Message>" in the Patient Inbox

    Examples:
      | Message           |
      | &MESSAGE_DETAILS& |




  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES @PP-MSG-05.01
  Scenario Template: PP-MSG-05.01 Provider views the existing active and inactive Secure Messaging services

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given As a Provider I am on HomePage and navigate to Setup services in "<Setup_Modules>"
    When I select the health centre "<Health Centre>" on the provider Setup Services list
    Then the provider Setup Services list should show the services with Active and Inactive status, description and terms

    Examples:
      | Email Address      | Password   | Setup_Modules    | Health Centre   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | Secure Messaging | Automation1_HC1 |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES @PP-MSG-05.02
  Scenario Template: PP-MSG-05.02 Only active services applied to each audience are shown in provider and patient Compose

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given As a Provider I am on HomePage and navigate to Setup services in "<Setup_Modules>"
    And I click the Add new Button then create the provider Secure Messaging service "<Setup_Service>" with the options "AppliesTo=Patient;NameSuffix=MSG0502 Inactive"
    And I remember the created provider Secure Messaging service as "INACTIVE"
    Given As a Provider I am on HomePage and navigate to Setup services in "<Setup_Modules>"
    And I select the health centre "<Health Centre>" on the provider Setup Services list
    When I open the provider Secure Messaging service "INACTIVE" for edit from the Setup Services list
    And I set the opened provider Secure Messaging service to Inactive and save it
    Given As a Provider I am on HomePage and navigate to Setup services in "<Setup_Modules>"
    And I click the Add new Button then create the provider Secure Messaging service "<Setup_Service>" with the options "AppliesTo=Patient;NameSuffix=MSG0502 Patient"
    And I remember the created provider Secure Messaging service as "ACTIVE PATIENT"
    Given As a Provider I am on HomePage and navigate to Setup services in "<Setup_Modules>"
    And I click the Add new Button then create the provider Secure Messaging service "<Setup_Service>" with the options "AppliesTo=Staff;NameSuffix=MSG0502 Staff"
    And I remember the created provider Secure Messaging service as "ACTIVE STAFF"
    Given As a user I am on Doctor portal homepage and Navigate to Compose in Inbox module
    Then the Compose Service Name list for "<Health Centre And Location>" should offer the provider Secure Messaging service "ACTIVE STAFF"
    And the Compose Service Name list for "<Health Centre And Location>" should not offer the provider Secure Messaging service "INACTIVE"
    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a Existing user I am on HomePage and navigate to Compose Message
    Then the Compose Service Name list for "<Health Centre And Location>" should offer the provider Secure Messaging service "ACTIVE PATIENT"
    And the Compose Service Name list for "<Health Centre And Location>" should not offer the provider Secure Messaging service "ACTIVE STAFF"
    And the Compose Service Name list for "<Health Centre And Location>" should not offer the provider Secure Messaging service "INACTIVE"

    Examples:
      | Email Address      | Password   | Setup_Modules    | Setup_Service        | Health Centre   | Health Centre And Location       | V1 Portal | Patient Email        | Patient Password      |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | Secure Messaging | &SETUP_SERVICE_DATA& | Automation1_HC1 | Automation1_HC1;Automation1_Loc1 | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES @PP-MSG-05.09
  Scenario Template: PP-MSG-05.09 Restrict to patient default location Yes offers the service only at the default location

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given As a Provider I am on HomePage and navigate to Setup services in "<Setup_Modules>"
    And I click the Add new Button then create the provider Secure Messaging service "<Setup_Service>" with the options "AppliesTo=Patient;Restrict=Yes;NameSuffix=MSG0509 Default Loc"
    And I remember the created provider Secure Messaging service as "RESTRICTED"
    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a Existing user I am on HomePage and navigate to Compose Message
    Then the Compose Service Name list for "<Default Location>" should offer the provider Secure Messaging service "RESTRICTED"
    And the Compose Service Name list for "<Other Location>" should not offer the provider Secure Messaging service "RESTRICTED"

    Examples:
      | Email Address      | Password   | Setup_Modules    | Setup_Service        | V1 Portal | Patient Email        | Patient Password      | Default Location                 | Other Location                   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | Secure Messaging | &SETUP_SERVICE_DATA& | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | Automation1_HC1;Automation1_Loc1 | Automation1_HC1;Automation1_Loc2 |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES @PP-MSG-05.11
  Scenario Template: PP-MSG-05.11 Chargeable Secure Messaging service shows the cost and terms to the patient

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given As a Provider I am on HomePage and navigate to Setup services in "<Setup_Modules>"
    And I click the Add new Button then create the provider Secure Messaging service "<Setup_Service>" with the options "AppliesTo=Patient;Chargeable=Yes;Cost=<Cost>;Terms=<Terms>;NameSuffix=MSG0511 Chargeable"
    And I remember the created provider Secure Messaging service as "CHARGEABLE"
    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a Existing user I am on HomePage and navigate to Compose Message
    Then the Compose Service Name list for "<Health Centre And Location>" should offer the provider Secure Messaging service "CHARGEABLE"
    And the patient Compose should show the cost "<Cost>" and terms "<Terms>" for the provider Secure Messaging service "CHARGEABLE"

    Examples:
      | Email Address      | Password   | Setup_Modules    | Setup_Service        | Cost  | Terms                             | V1 Portal | Patient Email        | Patient Password      | Health Centre And Location       |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | Secure Messaging | &SETUP_SERVICE_DATA& | 15.00 | MSG0511 chargeable service terms | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | Automation1_HC1;Automation1_Loc1 |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES @PP-MSG-05.12
  Scenario Template: PP-MSG-05.12 Edited Secure Messaging service changes are shown in Compose

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given As a Provider I am on HomePage and navigate to Setup services in "<Setup_Modules>"
    And I click the Add new Button then create the provider Secure Messaging service "<Setup_Service>" with the options "AppliesTo=Patient;NameSuffix=MSG0512 Edit"
    And I remember the created provider Secure Messaging service as "EDITED"
    Given As a Provider I am on HomePage and navigate to Setup services in "<Setup_Modules>"
    And I select the health centre "<Health Centre>" on the provider Setup Services list
    When I open the provider Secure Messaging service "EDITED" for edit from the Setup Services list
    And I rename the opened provider Secure Messaging service with the suffix "<Edited Suffix>" and save it
    Then I should see the provider Secure Messaging service "EDITED" on the Setup Services list
    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a Existing user I am on HomePage and navigate to Compose Message
    Then the Compose Service Name list for "<Health Centre And Location>" should offer the provider Secure Messaging service "EDITED"

    Examples:
      | Email Address      | Password   | Setup_Modules    | Setup_Service        | Health Centre   | Edited Suffix | V1 Portal | Patient Email        | Patient Password      | Health Centre And Location       |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | Secure Messaging | &SETUP_SERVICE_DATA& | Automation1_HC1 | Updated       | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | Automation1_HC1;Automation1_Loc1 |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES @PP-MSG-05.13
  Scenario Template: PP-MSG-05.13 Message reply time limit Yes is saved with the selected time limit

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given As a Provider I am on HomePage and navigate to Setup services in "<Setup_Modules>"
    And I click the Add new Button then create the provider Secure Messaging service "<Setup_Service>" with the options "AppliesTo=Patient;AllowReply=Yes;ReplyTimeLimit=<Reply Time Limit>;NameSuffix=MSG0513 Reply Limit"
    And I remember the created provider Secure Messaging service as "REPLY LIMIT YES"
    Given As a Provider I am on HomePage and navigate to Setup services in "<Setup_Modules>"
    And I select the health centre "<Health Centre>" on the provider Setup Services list
    When I open the provider Secure Messaging service "REPLY LIMIT YES" for edit from the Setup Services list
    Then the opened provider Secure Messaging service should have the Message reply time limit saved as "<Reply Time Limit>"

    Examples:
      | Email Address      | Password   | Setup_Modules    | Setup_Service        | Health Centre   | Reply Time Limit |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | Secure Messaging | &SETUP_SERVICE_DATA& | Automation1_HC1 | Yes:24           |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_SETUP_SERVICES @PP-MSG-05.14
  Scenario Template: PP-MSG-05.14 Message reply time limit No is saved without a time limit

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given As a Provider I am on HomePage and navigate to Setup services in "<Setup_Modules>"
    And I click the Add new Button then create the provider Secure Messaging service "<Setup_Service>" with the options "AppliesTo=Patient;AllowReply=Yes;ReplyTimeLimit=No;NameSuffix=MSG0514 No Reply Limit"
    And I remember the created provider Secure Messaging service as "REPLY LIMIT NO"
    Given As a Provider I am on HomePage and navigate to Setup services in "<Setup_Modules>"
    And I select the health centre "<Health Centre>" on the provider Setup Services list
    When I open the provider Secure Messaging service "REPLY LIMIT NO" for edit from the Setup Services list
    Then the opened provider Secure Messaging service should have the Message reply time limit saved as "No"

    Examples:
      | Email Address      | Password   | Setup_Modules    | Setup_Service        | Health Centre   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | Secure Messaging | &SETUP_SERVICE_DATA& | Automation1_HC1 |
