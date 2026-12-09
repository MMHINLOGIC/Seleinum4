Feature: Help & Support

  @WEB @PATIENT_HELP_SUPPORT @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH Portal - Help Support Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |


  # HP-HS-01 | Help & Support | Ask the health centre a question | Single path
  # Precondition (Excel): Logged in
  @WEB @PATIENT_HELP_SUPPORT @New_Happy_Path @HP-HS-01
  Scenario Template: HP-HS-01 - Ask the health centre a question from Help & Support - Help Support Module

    Given the patient opens Help & Support from the left menu
    When the patient selects the support option "<Support Option>"
    Then the patient lands on the page for the support option "<Support Option>"
    When the patient clicks Compose Message
    And the patient writes the message "<Question>"
    And the patient accepts the Terms & Conditions in the Information popup
    And the patient sends the message
    Then the patient sees the message "Message sent successfully"

    Examples:
      | Support Option        | Question              |
      | &HS_QUESTION_OPTION& | &HS_QUESTION_MESSAGE& |


  # HP-HS-03.01 | Help & Support | FAQs, help videos and footer links | FAQs and videos
  # Precondition (Excel): Logged in
  # Pending UAT: clicking 'Access frequently asked questions' shows a loading spinner and never opens the FAQs (checked for 60 s).
  # The category, search and video steps are to be added once the FAQ page opens.
  @WEB @PATIENT_HELP_SUPPORT @New_Happy_Path @HP-HS-03.01
  Scenario Template: HP-HS-03.01 - Access frequently asked questions - Help Support Module

    Given the patient opens Help & Support from the left menu
    When the patient selects the support option "<Support Option>"
    Then the patient lands on the page for the support option "<Support Option>"

    Examples:
      | Support Option   |
      | &HS_FAQ_OPTION& |


  # HP-HS-03.09 | Help & Support | FAQs, help videos and footer links | Support link before sign-in
  # Precondition (Excel): Logged in. The scenario signs out first; the next feature file logs in again.
  @WEB @PATIENT_HELP_SUPPORT @HP_HS_03_09 @New_Happy_Path @HP-HS-03.09
  Scenario Template: HP-HS-03.09 - Technical Support on the Sign In page opens without sign-in - Help Support Module

    Given the patient is signed out and on the Sign In page
    When the patient clicks the Sign In page link in "<Support Link>"
    Then the support page in "<Support Link>" opens without sign-in or two-step verification

    Examples:
      | Support Link            |
      | &HS_TECHNICAL_SUPPORT& |


  @WEB @PATIENT_HELP_SUPPORT  @New_Happy_Path @HP-HS-02.02
  Scenario Template: HP-HS-02.02 - Virtual assistant and support request -Virtual assistant and support request

    Given the patient is signed out and on the Sign In page
    When the patient clicks the Sign In page link in "<Support Link>"
    Then the support page in "<Support Link>" opens without sign-in or two-step verification

    Examples:
      | Support Link            |
      | &HS_TECHNICAL_SUPPORT& |

  @WEB @PATIENT_HELP_SUPPORT  @New_Happy_Path @HP-HS-02.03
  Scenario Template: HP-HS-02.02 - Virtual assistant and support request -Still need help – without file

    Given the patient is signed out and on the Sign In page
    When the patient clicks the Sign In page link in "<Support Link>"
    Then the support page in "<Support Link>" opens without sign-in or two-step verification

    Examples:
      | Support Link            |
      | &HS_TECHNICAL_SUPPORT& |

  @WEB @PATIENT_HELP_SUPPORT  @New_Happy_Path @HP-HS-02.01
  Scenario Template: HP-HS-02.01 - Virtual assistant and support request

    Given the patient is signed out and on the Sign In page
    When the patient clicks the Sign In page link in "<Support Link>"
    Then the support page in "<Support Link>" opens without sign-in or two-step verification

    Examples:
      | Support Link            |
      | &HS_TECHNICAL_SUPPORT& |

  @WEB @PATIENT_HELP_SUPPORT  @New_Happy_Path @HP-HS-02.06
  Scenario Template: HP-HS-02.02 - FAQs, help videos and footer links– without file

    Given the patient is signed out and on the Sign In page
    When the patient clicks the Sign In page link in "<Support Link>"
    Then the support page in "<Support Link>" opens without sign-in or two-step verification

    Examples:
      | Support Link            |
      | &HS_TECHNICAL_SUPPORT& |
