Feature: Messages

  @WEB @Mobile @MESSAGES  @New_Happy_Path
  Scenario Template: Changing machines timezone

    Given I change Windows "<TimeZone>"

    Examples:
      | TimeZone                  |
      | New Zealand Standard Time |

  @WEB @Mobile @MESSAGES  @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH Portal - Messages Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |



  @WEB @Mobile @MESSAGES  @New_Happy_Path
  Scenario Template: S2- Patient Save Message as Draft - Messages Module

    Given As a Existing user I am on HomePage and navigate to Compose Message
    And I enter the "<Details>" to compose an email
    When I Click Draft Message Button
    Then I should see message Drop Successfully popup
    And I navigate to Patient Draft items and verify the Draft "<Details>"

    Examples:
      | Details         |
      | &DRAFT_MESSAGE& |

  @WEB @Mobile @MESSAGES  @New_Happy_Path
  Scenario Template: S3- Preparation for Received Message, Login as a Provider user - Messages Module

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address      | Password              |
      | &URL&     | &EMAIL FOR DOCTOR& | &PASSWORD FOR DOCTOR& |

  @WEB @Mobile @MESSAGES  @New_Happy_Path
  Scenario Template: S3- Preparation for Received Message, Sending a EMail to the Patient from provider login - Messages Module

    Given As a user I am on Doctor portal homepage and Navigate to Compose in Inbox module
    And As I enter the Compose "<Message Details>"
    When I Click the send message and verify success pop up
    Then I navigate to Sent items and verify the Sent "<Message Details>"
    And I log out from Doctor Portal

    Examples:
      | Message Details            |
      | &RECEIVED_MESSAGE_DETAILS& |

  @WEB @Mobile @MESSAGES  @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH v2 Portal as patient user - Messages Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |

  @WEB @Mobile @MESSAGES  @New_Happy_Path @HP-MSG-02
  Scenario Outline: S3- User verify the Received Message - Messages Module
    Given As a user I am on HomePage and navigate to Inbox
    When I verify received "<Message>" in the Patient Inbox
    Then I download the attachment file and delete the downloaded attachment file

    Examples:
      | Message                    |
      | &RECEIVED_MESSAGE_DETAILS& |

  @WEB @Mobile @MESSAGES  @New_Happy_Path @HP-MSG-03
  Scenario Template: S4- User Verifies the Patient Reply Message - Messages Module

    Given As a user I am on HomePage and navigate to Inbox
    And I click the Received message and I "<Reply>" to the received message
    When I Click the Reply send message
    Then I should verify the sent reply message in Sent items

    Examples:
      | Reply           |
      | &REPLY MESSAGE& |

  @WEB @Mobile @MESSAGES  @New_Happy_Path
  Scenario Template: S5-  Preparation for Group Message, Login as a Provider user - Messages Module

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address      | Password              |
      | &URL&     | &EMAIL FOR DOCTOR& | &PASSWORD FOR DOCTOR& |

  @WEB @Mobile @MESSAGES  @New_Happy_Path
  Scenario Template: S5- Preparation for Group Message, Sending a Group of E-Mail's to the Patient from provider login- Messages Module

    Given As a user I am on Doctor portal homepage and Navigate to GroupMessage
    When I enter the Compose GroupMessage "<Message Details>"
    Then I send the group message to the patient users
    And I log out from Doctor Portal

    Examples:
      | Message Details              |
      | &SENT_GROUP_MESSAGE_DETAILS& |

  @WEB @Mobile @MESSAGES  @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH v2 Portal as Patient. - Messages Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |

  @WEB @Mobile @MESSAGES  @New_Happy_Path
  Scenario Template: S5-  User verifies the Patient Group Message - Messages Module

    Given As a user I am on HomePage and navigate to GroupMessage
    And I verify the provider sent "<Group Message Details>"

    Examples:
      | Group Message Details        |
      | &SENT_GROUP_MESSAGE_DETAILS& |



  @WEB @Mobile @MESSAGES  @New_Happy_Path @HP-MSG-07.02
  Scenario Outline: S8- Patient Signature Settings - Messages Module
    Given As a user I am on HomePage and navigate to Messages Setting
    And I click the Signature Setting and Enter the "<Signature Message>"
    When I click the Save Button
    Then I Should see the Signature Based on "<Signature Message>" entered and signature must get auto populated in Compose mail

    Examples:
      | Signature Message   |
      | &SIGNATURE MESSAGE& |

  @WEB @Mobile @MESSAGES  @New_Happy_Path @HP-MSG-07.04
  Scenario Outline: S10- Patient Automatic Reply Settings - Messages Module

    Given As a user I am on HomePage and navigate to Messages Setting
    And I click the Automatic Replies Settings and Enable Replies Settings option
    And I Enter the Automatic Replies "<Message>"
    When I click the Save Button
    Then I Should Verify the Automatic Replies "<Message>"

    Examples:
      | Message                   |
      | &AUTOMATIC REPLY MESSAGE& |

  @WEB @Mobile @MESSAGES  @New_Happy_Path
  Scenario Template: S10- Preparation for Patient Automatic Reply Settings, Login as a Provider user - Messages Module

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address      | Password              |
      | &URL&     | &EMAIL FOR DOCTOR& | &PASSWORD FOR DOCTOR& |

  @WEB @Mobile @MESSAGES  @New_Happy_Path @HP-MSG-07.04
  Scenario Template: S10- Patient verifies the Automatic Reply Messages - Messages Module

    Given As a user I am on Doctor portal homepage and Navigate to Compose in Inbox module
    And I enter the Compose Mail"<Message Details>"
    When I Click the send message and verify success pop up
    Then I Should verify the Patient "<Automatic Reply Message>" in the Inbox
    And I log out from Doctor Portal

    Examples:
      | Message Details             | Automatic Reply Message   |
      | &AUTOMATIC_MESSAGE_DETAILS& | &AUTOMATIC REPLY MESSAGE& |

  @WEB @Mobile @MESSAGES  @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH v2 Portal as Patient.- Messages Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |

  @WEB @Mobile @MESSAGES  @New_Happy_Path @HP-MSG-07.03
  Scenario Outline: S9- Patient Out Of Office Settings - Messages Module

    Given As a user I am on HomePage and navigate to Messages Setting
    And I click the Out of Office Settings and Enable Out Of Office Reply option
    And I select the Out of office "<Start Date>" and "<End Date>" and Enter the"<Message>"
    When I click the Save Button
    Then I Should Verify the Out Of Office Reply "<Message>"

    Examples:
      | Start Date   | End Date   | Message          |
      | &START DATE& | &END DATE& | &OUT OF MESSAGE& |

  @WEB @Mobile @MESSAGES  @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH Portal - Messages Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |


  @WEB @Mobile @MESSAGES  @New_Happy_Path @HP-MSG-07.01
  Scenario Outline: S7- Patient Alert Settings - Messages Module
    Given As a user I am on HomePage and navigate to Messages Setting
    And I click the Alert Setting and select the "<Alert Type>"
    Then I click the Save Button

    Examples:
      | Alert Type   |
      | &ALERT TYPE& |

  @WEB @Mobile @MESSAGES  @New_Happy_Path @HP-MSG-01.01 @HP-MSG-01.02
  Scenario Template: S1- Patient Sending Message - Messages Module

    Given As a Existing user I am on HomePage and navigate to Compose Message
    And I enter the "<Compose Details>" to compose an email
    When I Click Send Message Button
    Then I should see message sent Successfully popup
    And I navigate to Patient Sent items and verify the Sent "<Compose Details>"

    Examples:
      | Compose Details   |
      | &COMPOSE_MESSAGE& |


  #============================================================================

  @WEB @Mobile @MESSAGES  @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH Portal. - Messages Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |






#    Note: {
#    51:Select multiple messages in inbox & click mark as read
#    These test Case Covered The Scenario NO: S4
#  }

  @WEB @Mobile @MESSAGES  @New_Happy_Path @HP-MSG-06.02
  Scenario: S4- User Select Multiple message in Inbox and Click Mark as Unread - Messages Module
    Given As a user I am on HomePage and navigate to Inbox
    And I Select multiple messages in the Inbox
    When I Click Mark as UnRead
    Then I should verify the UnRead Messages

#    Note: {
#    52:Select multiple messages in inbox & click mark as unread
#    These test Case Covered The Scenario NO: S5
#  }
  @WEB @Mobile @MESSAGES  @New_Happy_Path @HP-MSG-06.01
  Scenario: S5- User Select Multiple message in Inbox and Click Mark as Read - Messages Module
    Given As a user I am on HomePage and navigate to Inbox
    And I Select multiple messages in the Inbox
    When I Click Mark as Read
    Then I should verify the Read Messages


#    Note: {
#    52:Select Multiple message in Inbox and Click Move into Archive
#    These test Case Covered The Scenario NO: S6
#  }
  @WEB @Mobile @MESSAGES  @New_Happy_Path @HP-MSG-05.03 @HP-MSG-06.03
  Scenario: S6- User Select Multiple message in Inbox and Click Move into Archive - Messages Module
    Given As a user I am on HomePage and navigate to Inbox
    And I Select multiple messages in the Inbox
    When I Click Archive
    Then I should see the Archive Success Pop message

#    Note: {
#    54:Messages saved to sent must be displayed under draft
#    55:Click Delete All under draft
#    These test Case Covered The Scenario NO: S7
#  }


  @WEB @MESSAGES  @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH Portal - Patient Messages Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |




  # HP-MSG-05 | Reply | Message reply, Time limit | Reply time limit
  # Precondition (Excel): Reply time limit exceeded
  # Pending setup: no reply time limit is configured for the test practice on UAT (Reply is enabled on messages 3+ months old).
  @WEB @MESSAGES  @New_Happy_Path @HP-MSG-05
  Scenario Template: HP-MSG-05 - Reply is disabled after the reply time limit - Patient Messages Module

    Given the patient opens the Messages Inbox
    When the patient opens the provider message "<Inbox Message>"
    Then Reply is disabled for the message

    Examples:
      | Inbox Message                 |
      | &PM_REPLY_TIME_LIMIT_MESSAGE& |


  # HP-MSG-06 | Compose | Out of office | Out of office - warn but allow submit
  # Precondition (Excel): Provider is out of office with 'Display an out-of-office warning but allow to submit'
  # Pending setup: no provider is out of office for the test practice on UAT.
  @WEB @MESSAGES  @New_Happy_Path @HP-MSG-06
  Scenario Template: HP-MSG-06 - Out of office warning shown and message can still be sent - Patient Messages Module

    Given the patient opens Compose from the Messages Inbox
    When the patient writes the message "<Compose Details>"
    Then the out-of-office notice is displayed
    When the patient accepts the Terms & Conditions in the Information popup
    And the patient sends the message
    Then the patient sees the message "Message sent successfully"

    Examples:
      | Compose Details               |
      | &PM_OOO_ALLOW_SUBMIT_MESSAGE& |


  # HP-MSG-08.01 | Compose | Message a provider who is out of office | Restrict submit - compose
  # Precondition (Excel): Provider out of office with 'Display warning and restrict submitting the secure message'
  # Pending setup: no provider is out of office for the test practice on UAT.
  @WEB @MESSAGES  @New_Happy_Path @HP-MSG-08.01
  Scenario Template: HP-MSG-08.01 - Out of office restrict submit on compose - Patient Messages Module

    Given the patient opens Compose from the Messages Inbox
    When the patient selects the recipient "<Compose Details>"
    Then the out-of-office notice is displayed
    When the patient closes the out-of-office warning pop-up
    Then the message body is read-only and Send Message is disabled

    Examples:
      | Compose Details                  |
      | &PM_OOO_RESTRICT_SUBMIT_MESSAGE& |


  # HP-MSG-08.02 | Reply | Message a provider who is out of office | Restrict submit - reply to an older message
  # Precondition (Excel): Provider out of office with the restrict rule; an older message from that provider in the Inbox
  # Pending setup: no provider is out of office for the test practice on UAT.
  @WEB @MESSAGES  @New_Happy_Path @HP-MSG-08.02
  Scenario Template: HP-MSG-08.02 - Out of office restrict submit on reply - Patient Messages Module

    Given the patient opens the Messages Inbox
    When the patient opens the provider message "<Inbox Message>"
    And the patient clicks Reply
    Then the out-of-office notice is displayed
    When the patient closes the out-of-office warning pop-up
    Then the message body is read-only and Send Message is disabled

    Examples:
      | Inbox Message                   |
      | &PM_OOO_RESTRICT_REPLY_MESSAGE& |


  # HP-MSG-08.03 | Compose | Message a provider who is out of office | Warn and schedule delivery in working hours
  # Precondition (Excel): Provider out of office with 'warn and schedule delivery during working hours'; test outside working hours
  # Pending setup: no provider is out of office for the test practice on UAT.
  @WEB @MESSAGES  @New_Happy_Path @HP-MSG-08.03
  Scenario Template: HP-MSG-08.03 - Out of office warning and delivery scheduled in working hours - Patient Messages Module

    Given the patient opens Compose from the Messages Inbox
    When the patient writes the message "<Compose Details>"
    Then the out-of-office notice is displayed
    When the patient accepts the Terms & Conditions in the Information popup
    And the patient sends the message
    Then the patient sees the message "Message sent successfully"

    Examples:
      | Compose Details                    |
      | &PM_OOO_SCHEDULE_DELIVERY_MESSAGE& |




   
