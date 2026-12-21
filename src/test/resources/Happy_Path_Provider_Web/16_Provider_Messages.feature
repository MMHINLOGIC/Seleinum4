Feature: Provider_Messages


  @WEB @PROVIDER_MESSAGES @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PP-MSG-01.01 @PP-MSG-01.13
  Scenario Template: S1-Provider Sending Message

    Given As a user I am on Doctor portal homepage and Navigate to Compose in Inbox module
    And As I enter the Compose "<Compose Details>"
    When I Click the send message and verify success pop up
    Then I navigate to Sent items and verify the Sent "<Compose Details>"

    Examples:
      | Compose Details            |
      | &RECEIVED_MESSAGE_DETAILS& |

  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PP-MSG-01.02
  Scenario Template: S2-Provider Save Message as Draft

    Given As a user I am on Doctor portal homepage and Navigate to Compose in Inbox module
    And As I enter the Compose "<Compose Details>"
    When I Click the Draft message and verify success pop up
    Then I navigate to Draft items and verify the Sent "<Compose Details>"

    Examples:
      | Compose Details            |
      | &RECEIVED_MESSAGE_DETAILS& |

  @WEB @PROVIDER_MESSAGES @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PP-MSG-01.05
  Scenario Template: S3- Provider Received Message & Provider Reply Message

    Given As a Existing user I am on HomePage and navigate to Compose Message
    And I enter the "<Compose Details>" to compose an email
    When I Click Patient Send Message Button then I should see message sent Successfully popup
    Then I navigate to Patient Sent items and verify the Sent "<Compose Details>"


    Examples:
      | Compose Details            |
      | &PROVIDER_COMPOSE_MESSAGE& |

  @WEB @PROVIDER_MESSAGES @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PP-MSG-01.05 @PP-MSG-01.06
  Scenario Template: S3- Provider Received Message & Provider Reply Message

    Given I navigate to provider portal and verify the Reply message "<Message Details>"
    When I navigate to inbox items and create a reply message "<Message Details>"
    Then I navigate to Sent Items and verify the reply message "<Message Details>"

    Examples:
      | Message Details                     |
      | &PROVIDER_RECEIVED_MESSAGE_DETAILS& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PP-COM-02.01
  Scenario Template: S4- Preparation for Group Message, Sending a Group of E-Mail's to the Patient from provider login

    Given As a user I am on Doctor portal homepage and Navigate to GroupMessage
    And I enter the Compose GroupMessage "<Message Details>"
    When I send the group message to the patient users

    Examples:
      | Message Details              |
      | &SENT_GROUP_MESSAGE_DETAILS& |

  @WEB @PROVIDER_MESSAGES @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PP-COM-02.01
  Scenario Template: S4- Preparation for Group Message, Sending a Group of E-Mail's to the Patient from provider login

    Given As a user I am on HomePage and navigate to GroupMessage
    Then I verify the provider sent "<Group Message Details>"
    Examples:
      | Group Message Details        |
      | &SENT_GROUP_MESSAGE_DETAILS& |

  @WEB @PROVIDER_MESSAGES @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PP-MSG-03.02
  Scenario Outline: S5- Provider Alert Settings
    Given As a user I am on Doctor portal HomePage and navigate to Messages Setting
    And I click the Alert Setting and select the "<Alert Type>"
    Then I click the Save Button

    Examples:
      | Alert Type            |
      | &PROVIDER_ALERT TYPE& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PP-MSG-03.03
  Scenario Outline: S6- Provider Signature Settings
    Given As a user I am on Doctor portal HomePage and navigate to Messages Setting
    And I click the Signature Setting and Enter the "<Signature Message>"
    When I click the Save Button
    Then I Should see the Provider Signature Based on "<Signature Message>" entered and signature must get auto populated in Compose mail

    Examples:
      | Signature Message            |
      | &PROVIDER_SIGNATURE MESSAGE& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PP-MSG-03.04
  Scenario Outline: S7- Provider Out Of Office Settings

    Given As a user I am on Doctor portal HomePage and navigate to Messages Setting
    And I click the Out of Office Settings and Enable Out Of Office Reply option
    And I select the Out of office "<Start Date>" and "<End Date>" and Enter the"<Message>"
    When I click the Save Button
    Then I Should Verify the Provider Out Of Office Reply "<Message>"

    Examples:
      | Start Date   | End Date   | Message                   |
      | &START DATE& | &END DATE& | &PROVIDER_OUT OF MESSAGE& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PP-MSG-03.05
  Scenario Outline: S8- Provider Automatic Reply Settings

    Given As a user I am on Doctor portal HomePage and navigate to Messages Setting
    And I click the Automatic Replies Settings and Enable Replies Settings option
    When I Enter the Automatic Replies "<Message>"
    Then I click the Save Button and Verify the Automatic Replies "<Message>"


    Examples:
      | Message                   |
      | &AUTOMATIC REPLY MESSAGE& |

  @WEB @PROVIDER_MESSAGES @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PP-MSG-03.05
  Scenario Outline: S8- Provider Automatic Reply Settings


    Given As a Existing user I am on HomePage and navigate to Compose Message
    When I enter the "<Compose Details>" to compose an email
    Then I Click Patient Send Message Button then I should see message sent Successfully popup


    Examples:
      | Compose Details            |
      | &PROVIDER_COMPOSE_MESSAGE& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PP-MSG-01.03
  Scenario Template: PP-MSG-01.03 Provider sends a saved Draft message and it is removed from Draft

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given As a user I am on Doctor portal homepage and Navigate to Compose in Inbox module
    And As I enter the Compose "<Compose Details>"
    When I Click the Draft message and verify success pop up
    Then I navigate to Draft items and verify the Sent "<Compose Details>"
    When the provider sends the opened provider Draft message
    Then the provider message "<Compose Details>" should be in Sent and removed from the provider Draft folder

    Examples:
      | Email Address      | Password   | Compose Details                                                                                                          |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | Automation1_HC1;Automation1_Loc1;Test Result;Patient;Auto Autochrisc1;MSG0103 Draft Send_RANDOM;MSG0103 Draft Body_RANDOM;MMHtest.jpg |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PP-MSG-01.04
  Scenario Template: PP-MSG-01.04 Provider deletes all Draft messages

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given As a user I am on Doctor portal homepage and Navigate to Compose in Inbox module
    And As I enter the Compose "<Compose Details>"
    When I Click the Draft message and verify success pop up
    Then I navigate to Draft items and verify the Sent "<Compose Details>"
    When the provider deletes all messages in the provider Draft folder
    Then the provider Draft folder should be cleared

    Examples:
      | Email Address      | Password   | Compose Details                                                                                                              |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | Automation1_HC1;Automation1_Loc1;Test Result;Patient;Auto Autochrisc1;MSG0104 Draft Delete_RANDOM;MSG0104 Draft Body_RANDOM;MMHtest.jpg |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PP-MSG-01.07
  Scenario Template: PP-MSG-01.07 Provider archives an Inbox message with the archive icon

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a Existing user I am on HomePage and navigate to Compose Message
    When I enter the "<Patient Message>" to compose an email
    And I Click Send Message Button
    Then I should see message sent Successfully popup
    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given the provider navigates to the provider Inbox messages list
    When the provider archives the provider Inbox message "<Patient Message>" using the archive icon
    Then the provider should see the message "<Patient Message>" in the provider "Archive" folder
    And the provider should not see the message "<Patient Message>" in the provider "Inbox" folder

    Examples:
      | V1 Portal | Patient Email        | Patient Password      | Email Address      | Password   | Patient Message                                                                                                                  |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | &EMAIL FOR DOCTOR& | &PASSWORD& | Automation1_HC1;Automation1_Loc1;Lab Result enquiry;Clinical Staff;Gp2White;MSG0107 Archive_RANDOM;MSG0107 Archive Body_RANDOM;MMHtest.jpg |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PP-MSG-01.08
  Scenario Template: PP-MSG-01.08 Provider moves an archived message back to the Inbox

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a Existing user I am on HomePage and navigate to Compose Message
    When I enter the "<Patient Message>" to compose an email
    And I Click Send Message Button
    Then I should see message sent Successfully popup
    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given the provider navigates to the provider Inbox messages list
    And the provider archives the provider Inbox message "<Patient Message>" using the archive icon
    And the provider should see the message "<Patient Message>" in the provider "Archive" folder
    When the provider selects the message "<Patient Message>" in the provider "Archive" folder and clicks "Move to inbox"
    Then the provider should see the message "<Patient Message>" in the provider "Inbox" folder
    And the provider should not see the message "<Patient Message>" in the provider "Archive" folder

    Examples:
      | V1 Portal | Patient Email        | Patient Password      | Email Address      | Password   | Patient Message                                                                                                                      |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | &EMAIL FOR DOCTOR& | &PASSWORD& | Automation1_HC1;Automation1_Loc1;Lab Result enquiry;Clinical Staff;Gp2White;MSG0108 Move Inbox_RANDOM;MSG0108 Move Inbox Body_RANDOM;MMHtest.jpg |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PP-MSG-01.09
  Scenario Template: PP-MSG-01.09 Provider bulk marks Inbox messages as read and unread

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a Existing user I am on HomePage and navigate to Compose Message
    When I enter the "<First Message>" to compose an email
    And I Click Send Message Button
    Then I should see message sent Successfully popup
    And As a Existing user I am on HomePage and navigate to Compose Message
    When I enter the "<Second Message>" to compose an email
    And I Click Send Message Button
    Then I should see message sent Successfully popup
    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given the provider navigates to the provider Inbox messages list
    When the provider selects the messages "<First Message>" and "<Second Message>" in the provider "Inbox" folder and clicks "Mark as read"
    Then the provider messages "<First Message>" and "<Second Message>" should be shown as "read" in the provider Inbox
    When the provider selects the messages "<First Message>" and "<Second Message>" in the provider "Inbox" folder and clicks "Mark as unread"
    Then the provider messages "<First Message>" and "<Second Message>" should be shown as "unread" in the provider Inbox

    Examples:
      | V1 Portal | Patient Email        | Patient Password      | Email Address      | Password   | First Message                                                                                                                    | Second Message                                                                                                                   |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | &EMAIL FOR DOCTOR& | &PASSWORD& | Automation1_HC1;Automation1_Loc1;Lab Result enquiry;Clinical Staff;Gp2White;MSG0109 Read One_RANDOM;MSG0109 Read One Body_RANDOM;MMHtest.jpg | Automation1_HC1;Automation1_Loc1;Lab Result enquiry;Clinical Staff;Gp2White;MSG0109 Read Two_RANDOM;MSG0109 Read Two Body_RANDOM;MMHtest.jpg |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PP-MSG-01.10
  Scenario Template: PP-MSG-01.10 Provider bulk moves Inbox messages to archive

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a Existing user I am on HomePage and navigate to Compose Message
    When I enter the "<First Message>" to compose an email
    And I Click Send Message Button
    Then I should see message sent Successfully popup
    And As a Existing user I am on HomePage and navigate to Compose Message
    When I enter the "<Second Message>" to compose an email
    And I Click Send Message Button
    Then I should see message sent Successfully popup
    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given the provider navigates to the provider Inbox messages list
    When the provider selects the messages "<First Message>" and "<Second Message>" in the provider "Inbox" folder and clicks "Move to archive"
    Then the provider should see the message "<First Message>" in the provider "Archive" folder
    And the provider should see the message "<Second Message>" in the provider "Archive" folder

    Examples:
      | V1 Portal | Patient Email        | Patient Password      | Email Address      | Password   | First Message                                                                                                                          | Second Message                                                                                                                         |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | &EMAIL FOR DOCTOR& | &PASSWORD& | Automation1_HC1;Automation1_Loc1;Lab Result enquiry;Clinical Staff;Gp2White;MSG0110 Bulk Archive One_RANDOM;MSG0110 Bulk One Body_RANDOM;MMHtest.jpg | Automation1_HC1;Automation1_Loc1;Lab Result enquiry;Clinical Staff;Gp2White;MSG0110 Bulk Archive Two_RANDOM;MSG0110 Bulk Two Body_RANDOM;MMHtest.jpg |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PP-MSG-01.11
  Scenario Template: PP-MSG-01.11 Provider message type filters All, SMS and Email in Inbox, Sent and Archive

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given the provider navigates to the provider Inbox messages list
    When the provider opens the provider "<Folder>" message folder
    Then the provider message type filter should be "All" by default
    And the provider applies the provider message type filter "SMS" and only matching messages are shown
    And the provider applies the provider message type filter "Email" and only matching messages are shown
    And the provider applies the provider message type filter "All" and only matching messages are shown

    Examples:
      | Email Address      | Password   | Folder  |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | Inbox   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | Sent    |
      | &EMAIL FOR DOCTOR& | &PASSWORD& | Archive |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PP-MSG-01.12
  Scenario Template: PP-MSG-01.12 Provider searches the messages

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Patient Email>" and "<Patient Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a Existing user I am on HomePage and navigate to Compose Message
    When I enter the "<Patient Message>" to compose an email
    And I Click Send Message Button
    Then I should see message sent Successfully popup
    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Given the provider navigates to the provider Inbox messages list
    When the provider searches the provider messages for the subject of "<Patient Message>"
    Then the provider message search results should show the message "<Patient Message>"

    Examples:
      | V1 Portal | Patient Email        | Patient Password      | Email Address      | Password   | Patient Message                                                                                                                    |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | &EMAIL FOR DOCTOR& | &PASSWORD& | Automation1_HC1;Automation1_Loc1;Lab Result enquiry;Clinical Staff;Gp2White;MSG0112 Search Msg_RANDOM;MSG0112 Search Body_RANDOM;MMHtest.jpg |

  # N/A (20-Dec-2026, user decision): the Inbox Session Settings "keep me logged in" section is not present in 9.3.7; PP-MSG-03.01 marked N/A in the checklist.
  #  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PP-MSG-03.01
  #  Scenario Template: PP-MSG-03.01 Provider Inbox Session Settings keep me logged in

  #    Given the provider is on the MMH login page with a cleared browser session
  #    When the provider enters "<Email Address>" and "<Password>" on the provider login page
  #    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
  #    Given As a user I am on Doctor portal HomePage and navigate to Messages Setting
  #    When the provider sets the Inbox Session Settings keep me logged in option to "<Keep Me Logged In>"
  #    And the provider saves the Inbox Settings and verifies the changes are saved
  #    Then the provider Inbox Session Settings keep me logged in option should be saved as "<Keep Me Logged In>"

  #    Examples:
  #      | Email Address      | Password   | Keep Me Logged In |
  #      | &EMAIL FOR DOCTOR& | &PASSWORD& | ON                |
