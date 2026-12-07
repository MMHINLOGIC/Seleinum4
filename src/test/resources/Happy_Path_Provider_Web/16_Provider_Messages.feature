Feature: Provider_Messages


  @WEB @PROVIDER_MESSAGES @PROVIDER_HAPPY_PATH @PROVIDER_SINGLE_SCREEN
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PROVIDER_SINGLE_SCREEN
  Scenario Template: S1-Provider Sending Message

    Given As a user I am on Doctor portal homepage and Navigate to Compose in Inbox module
    And As I enter the Compose "<Compose Details>"
    When I Click the send message and verify success pop up
    Then I navigate to Sent items and verify the Sent "<Compose Details>"

    Examples:
      | Compose Details            |
      | &RECEIVED_MESSAGE_DETAILS& |

  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PROVIDER_SINGLE_SCREEN
  Scenario Template: S2-Provider Save Message as Draft

    Given As a user I am on Doctor portal homepage and Navigate to Compose in Inbox module
    And As I enter the Compose "<Compose Details>"
    When I Click the Draft message and verify success pop up
    Then I navigate to Draft items and verify the Sent "<Compose Details>"

    Examples:
      | Compose Details            |
      | &RECEIVED_MESSAGE_DETAILS& |

  @WEB @PROVIDER_MESSAGES @PROVIDER_HAPPY_PATH @PROVIDER_SINGLE_SCREEN @Jenkins
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PROVIDER_SINGLE_SCREEN @Jenkins
  Scenario Template: S3- Provider Received Message & Provider Reply Message

    Given As a Existing user I am on HomePage and navigate to Compose Message
    And I enter the "<Compose Details>" to compose an email
    When I Click Patient Send Message Button then I should see message sent Successfully popup
    Then I navigate to Patient Sent items and verify the Sent "<Compose Details>"


    Examples:
      | Compose Details            |
      | &PROVIDER_COMPOSE_MESSAGE& |

  @WEB @PROVIDER_MESSAGES @PROVIDER_HAPPY_PATH @PROVIDER_SINGLE_SCREEN @Jenkins
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB  @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PROVIDER_SINGLE_SCREEN @Jenkins
  Scenario Template: S3- Provider Received Message & Provider Reply Message

    Given I navigate to provider portal and verify the Reply message "<Message Details>"
    When I navigate to inbox items and create a reply message "<Message Details>"
    Then I navigate to Sent Items and verify the reply message "<Message Details>"

    Examples:
      | Message Details                     |
      | &PROVIDER_RECEIVED_MESSAGE_DETAILS& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PROVIDER_SINGLE_SCREEN
  Scenario Template: S4- Preparation for Group Message, Sending a Group of E-Mail's to the Patient from provider login

    Given As a user I am on Doctor portal homepage and Navigate to GroupMessage
    And I enter the Compose GroupMessage "<Message Details>"
    When I send the group message to the patient users

    Examples:
      | Message Details              |
      | &SENT_GROUP_MESSAGE_DETAILS& |

  @WEB @PROVIDER_MESSAGES @PROVIDER_HAPPY_PATH @PROVIDER_SINGLE_SCREEN
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PROVIDER_SINGLE_SCREEN
  Scenario Template: S4- Preparation for Group Message, Sending a Group of E-Mail's to the Patient from provider login

    Given As a user I am on HomePage and navigate to GroupMessage
    Then I verify the provider sent "<Group Message Details>"
    Examples:
      | Group Message Details        |
      | &SENT_GROUP_MESSAGE_DETAILS& |

  @WEB @PROVIDER_MESSAGES @PROVIDER_HAPPY_PATH @PROVIDER_SINGLE_SCREEN
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PROVIDER_SINGLE_SCREEN
  Scenario Outline: S5- Provider Alert Settings
    Given As a user I am on Doctor portal HomePage and navigate to Messages Setting
    And I click the Alert Setting and select the "<Alert Type>"
    Then I click the Save Button

    Examples:
      | Alert Type            |
      | &PROVIDER_ALERT TYPE& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PROVIDER_SINGLE_SCREEN
  Scenario Outline: S6- Provider Signature Settings
    Given As a user I am on Doctor portal HomePage and navigate to Messages Setting
    And I click the Signature Setting and Enter the "<Signature Message>"
    When I click the Save Button
    Then I Should see the Provider Signature Based on "<Signature Message>" entered and signature must get auto populated in Compose mail

    Examples:
      | Signature Message            |
      | &PROVIDER_SIGNATURE MESSAGE& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PROVIDER_SINGLE_SCREEN
  Scenario Outline: S7- Provider Out Of Office Settings

    Given As a user I am on Doctor portal HomePage and navigate to Messages Setting
    And I click the Out of Office Settings and Enable Out Of Office Reply option
    And I select the Out of office "<Start Date>" and "<End Date>" and Enter the"<Message>"
    When I click the Save Button
    Then I Should Verify the Provider Out Of Office Reply "<Message>"

    Examples:
      | Start Date   | End Date   | Message                   |
      | &START DATE& | &END DATE& | &PROVIDER_OUT OF MESSAGE& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PROVIDER_SINGLE_SCREEN
  Scenario Outline: S8- Provider Automatic Reply Settings

    Given As a user I am on Doctor portal HomePage and navigate to Messages Setting
    And I click the Automatic Replies Settings and Enable Replies Settings option
    When I Enter the Automatic Replies "<Message>"
    Then I click the Save Button and Verify the Automatic Replies "<Message>"


    Examples:
      | Message                   |
      | &AUTOMATIC REPLY MESSAGE& |

  @WEB @PROVIDER_MESSAGES @PROVIDER_HAPPY_PATH @PROVIDER_SINGLE_SCREEN
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_MESSAGES @PROVIDER_SINGLE_SCREEN
  Scenario Outline: S8- Provider Automatic Reply Settings


    Given As a Existing user I am on HomePage and navigate to Compose Message
    When I enter the "<Compose Details>" to compose an email
    Then I Click Patient Send Message Button then I should see message sent Successfully popup


    Examples:
      | Compose Details            |
      | &PROVIDER_COMPOSE_MESSAGE& |

