Feature: Provider Support Centre (help guides, FAQs, training videos) and Order MMH Pamphlets
  Checklist stage '21. Help, Content & Support' (PP-HLP-01.01-.03, PP-HLP-02).
  The provider signs in once; every scenario starts from the left menu.

  @WEB @PROVIDER_HELP_SUPPORT @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HELP_SUPPORT @PROVIDER_HAPPY_PATH @PP-HLP-01.01
  Scenario: PP-HLP-01.01 - Support Centre Help guides open as PDF in a new window
    Given the provider opens "Support Centre" from the provider left menu
    When the provider opens the Support Centre section "Help guide"
    Then each provider help guide in "Administration;Clinical;Reception" opens as a PDF in a new window

  # "A|B" accepts either wording of a topic.
  @WEB @PROVIDER_HELP_SUPPORT @PROVIDER_HAPPY_PATH @PP-HLP-01.02
  Scenario: PP-HLP-01.02 - Support Centre FAQs
    Given the provider opens "Support Centre" from the provider left menu
    When the provider opens the Support Centre section "FAQs"
    Then the provider Support Centre FAQs show the topics "Appointments;RRP|Repeat Prescription;Logins & Passwords|Login;Health Records"

  @WEB @PROVIDER_HELP_SUPPORT @PROVIDER_HAPPY_PATH @PP-HLP-01.03
  Scenario: PP-HLP-01.03 - Support Centre Training videos
    Given the provider opens "Support Centre" from the provider left menu
    When the provider opens the Support Centre section "Training videos"
    Then the provider can play, pause, forward, rewind and full screen the first training video
    And the provider Explore all training videos lists the role videos "Administration;Clinical;Reception"

  @WEB @PROVIDER_HELP_SUPPORT @PROVIDER_HAPPY_PATH @PP-HLP-02
  Scenario: PP-HLP-02 - Order MMH Pamphlets
    Given the provider opens "Order MMH Pamphlets" from the provider left menu
    Then the provider pamphlet requests grid shows the columns "ID;Date;Type"
    When the provider opens the pamphlet order form with "Order MMH Pamphlets"
    And the provider completes the mandatory pamphlet order fields with quantity "10" and comments "Automation test - pamphlet order" and submits
    Then the new pamphlet request is listed in the provider pamphlet requests grid
