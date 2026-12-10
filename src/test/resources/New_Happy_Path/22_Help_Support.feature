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


  # HP-HS-02.01 | Help & Support | Virtual assistant and support request | Answer helped (no CRM ticket created)
  @WEB @PATIENT_HELP_SUPPORT @New_Happy_Path @HP-HS-02.01
  Scenario Template: HP-HS-02.01 - Virtual assistant - the answer helped - Help Support Module

    Given the patient opens Help & Support from the left menu
    And the patient selects the support option "<Support Option>"
    When the patient asks the virtual assistant "<Question>"
    And the patient clicks the virtual assistant button "Yes, it helped"
    Then the virtual assistant shows "glad we could help"
    And the patient clicks the virtual assistant button "Go to Dashboard"

    Examples:
      | Support Option        | Question                          |
      | Help with MMH        | How do I book an appointment?    |


  # HP-HS-02.02 / HP-HS-02.03 | Help & Support | Virtual assistant and support request | Still need help - with / without file (CRM ticket created)
  @WEB @PATIENT_HELP_SUPPORT @New_Happy_Path
  Scenario Template: <Test Case ID> - Virtual assistant - still need help - Submit Support Request <Attachment> - Help Support Module

    Given the patient opens Help & Support from the left menu
    And the patient selects the support option "<Support Option>"
    When the patient asks the virtual assistant "<Question>"
    And the patient clicks the virtual assistant button "No, I still need help"
    And the patient submits a support request "<Support Request>"
    Then the virtual assistant shows "Support Request Submitted"

    @HP-HS-02.02
    Examples: With file
      | Test Case ID | Attachment | Support Option        | Question                       | Support Request                                                  |
      | HP-HS-02.02  | with file  | Help with MMH        | How do I book an appointment? | Automation test - unable to book an appointment;MMHtest.jpg |

    @HP-HS-02.03
    Examples: Without file
      | Test Case ID | Attachment   | Support Option        | Question                       | Support Request                                 |
      | HP-HS-02.03  | without file | Help with MMH        | How do I book an appointment? | Automation test - unable to book an appointment |


  # HP-HS-03.06 | Help & Support | FAQs, help videos and footer links | Footer: Terms of Use > Code of Conduct
  @WEB @PATIENT_HELP_SUPPORT @New_Happy_Path @HP-HS-03.06
  Scenario: HP-HS-03.06 - Footer Terms of Use - Code of Conduct page opens - Help Support Module

    Given As a Existing user I am on HomePage and navigate to Dashboard Page
    Then the patient opens Code of Conduct from the footer and the page with URL containing "code-of-conduct" opens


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


  @WEB @PATIENT_HELP_SUPPORT  @New_Happy_Path @HP-HS-02.06
  Scenario Template: HP-HS-02.02 - FAQs, help videos and footer links– without file

    Given the patient is signed out and on the Sign In page
    When the patient clicks the Sign In page link in "<Support Link>"
    Then the support page in "<Support Link>" opens without sign-in or two-step verification

    Examples:
      | Support Link            |
      | &HS_TECHNICAL_SUPPORT& |
