Feature: Patient Messages

  @WEB @PATIENT_MESSAGES  @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH Portal - Patient Messages Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |


  # HP-MSG-01.01 | Compose | Compose and send a message with attachment | Free message, default location enabled
  # Precondition (Excel): Messaging enabled
  @WEB @PATIENT_MESSAGES  @New_Happy_Path @HP-PRV-01.03 @HP-MSG-01.01
  Scenario Template: HP-MSG-01.01 - Compose and send a message with attachment - Patient Messages Module

    Given the patient opens Compose from the Messages Inbox
    Then the Compose form shows the default health centre and location for "<Compose Details>"
    When the patient writes the message "<Compose Details>"
    And the patient attaches the file in "<Compose Details>"
    And the patient accepts the Terms & Conditions in the Information popup
    And the patient sends the message
    Then the patient sees the message "Message sent successfully"
    And the sent message "<Compose Details>" is listed in Sent with the recipient read status

    Examples:
      | Compose Details      |
      | &PM_COMPOSE_MESSAGE& |


  # HP-MSG-01.03 | Compose | Compose and send a message with attachment | Paid message service
  # Precondition (Excel): Messaging enabled. Set <Paid Service> in Compose Details to a message service that has a fee for
  # Automation1_HC1 / Automation1_Loc1, and the amount in Payment Details (first value) to that fee.
  @WEB @PATIENT_MESSAGES  @New_Happy_Path @HP-MSG-01.03
  Scenario Template: HP-MSG-01.03 - Compose and send a paid message with attachment - Patient Messages Module

    Given the patient opens Compose from the Messages Inbox
    When the patient writes the message "<Compose Details>"
    And the patient attaches the file in "<Compose Details>"
    And the patient accepts the Terms & Conditions in the Information popup
    And the patient sends the message
    And I enter the card details and confirm payment "<Payment Details>"
    Then the sent message "<Compose Details>" is listed in Sent with the recipient read status

    Examples:
      | Compose Details                                                                                                         | Payment Details |
      | Automation1_HC1;Automation1_Loc1;Paid Message Service;Clinical Staff;Gp2White;Patient Paid Msg_RANDOM;Patient Paid Msg Body_RANDOM;MMHtest.jpg | &CARD_DETAILS&  |


  # HP-MSG-02 | Inbox | Receive, read and download an attachment | Single path
  # Precondition (Excel): Provider sent a message
  @WEB @PATIENT_MESSAGES  @New_Happy_Path @HP-MSG-02
  Scenario Template: HP-MSG-02 - Receive, read and download an attachment - Patient Messages Module

    Given the patient opens the Messages Inbox
    When the patient opens the provider message "<Inbox Message>"
    Then the patient downloads the attachment of "<Inbox Message>" successfully

    Examples:
      | Inbox Message      |
      | &PM_INBOX_MESSAGE& |


  # HP-MSG-04 | Draft | Save and manage drafts | Single path
  # Precondition (Excel): Messaging enabled
  @WEB @PATIENT_MESSAGES  @New_Happy_Path @HP-MSG-04
  Scenario Template: HP-MSG-04 - Save and manage drafts - Patient Messages Module

    Given the patient opens Compose from the Messages Inbox
    When the patient writes the message "<Draft Details>"
    And the patient saves the message as a draft
    Then the draft "<Draft Details>" is listed in the Draft folder
    When the patient deletes all drafts
    Then the Draft folder is empty

    Examples:
      | Draft Details      |
      | &PM_DRAFT_MESSAGE& |


  # HP-MSG-05 | Reply | Message reply, Time limit | Reply time limit
  # Precondition (Excel): Reply time limit exceeded
  # Pending setup: no reply time limit is configured for the test practice on UAT (Reply is enabled on messages 3+ months old).
  @WEB @PATIENT_MESSAGES  @New_Happy_Path @HP-MSG-05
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
  @WEB @PATIENT_MESSAGES  @New_Happy_Path @HP-MSG-06
  Scenario Template: HP-MSG-06 - Out of office warning shown and message can still be sent - Patient Messages Module

    Given the patient opens Compose from the Messages Inbox
    When the patient writes the message "<Compose Details>"
    Then the out-of-office notice is displayed
    When the patient accepts the Terms & Conditions in the Information popup
    And the patient sends the message
    Then the patient sees the message "Message sent successfully"

    Examples:
      | Compose Details                |
      | &PM_OOO_ALLOW_SUBMIT_MESSAGE& |


  # HP-MSG-08.01 | Compose | Message a provider who is out of office | Restrict submit - compose
  # Precondition (Excel): Provider out of office with 'Display warning and restrict submitting the secure message'
  # Pending setup: no provider is out of office for the test practice on UAT.
  @WEB @PATIENT_MESSAGES  @New_Happy_Path @HP-MSG-08.01
  Scenario Template: HP-MSG-08.01 - Out of office restrict submit on compose - Patient Messages Module

    Given the patient opens Compose from the Messages Inbox
    When the patient selects the recipient "<Compose Details>"
    Then the out-of-office notice is displayed
    When the patient closes the out-of-office warning pop-up
    Then the message body is read-only and Send Message is disabled

    Examples:
      | Compose Details                   |
      | &PM_OOO_RESTRICT_SUBMIT_MESSAGE& |


  # HP-MSG-08.02 | Reply | Message a provider who is out of office | Restrict submit - reply to an older message
  # Precondition (Excel): Provider out of office with the restrict rule; an older message from that provider in the Inbox
  # Pending setup: no provider is out of office for the test practice on UAT.
  @WEB @PATIENT_MESSAGES  @New_Happy_Path @HP-MSG-08.02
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
  @WEB @PATIENT_MESSAGES  @New_Happy_Path @HP-MSG-08.03
  Scenario Template: HP-MSG-08.03 - Out of office warning and delivery scheduled in working hours - Patient Messages Module

    Given the patient opens Compose from the Messages Inbox
    When the patient writes the message "<Compose Details>"
    Then the out-of-office notice is displayed
    When the patient accepts the Terms & Conditions in the Information popup
    And the patient sends the message
    Then the patient sees the message "Message sent successfully"

    Examples:
      | Compose Details                     |
      | &PM_OOO_SCHEDULE_DELIVERY_MESSAGE& |


  # HP-MSG-05.02 | Group / Sent / Archive | Group messages, sent items and archive | Sent
  # Precondition (Excel): Messages in each folder. Uses the message sent in HP-MSG-01.01.
  @WEB @PATIENT_MESSAGES  @New_Happy_Path @HP-MSG-05.02
  Scenario Template: HP-MSG-05.02 - Move a sent message to Archive - Patient Messages Module

    Given the patient opens the "Sent" folder in Messages
    When the patient moves the sent message "<Compose Details>" to Archive
    Then the message "<Compose Details>" is listed in Archive

    Examples:
      | Compose Details      |
      | &PM_COMPOSE_MESSAGE& |
