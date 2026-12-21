Feature: Group Message Email

  # Group SVC: PP-COM-02.02 / PP-COM-02.03 (PP-COM-02.01 is in 16_Provider_Messages.feature)
  # Message Details = From;Provider;Gender;To;Subject;Body. The Subject column must match item 5 of Message Details.

  @WEB @PROVIDER_HAPPY_PATH @GROUP_MESSAGE_EMAIL @PP-COM-02.02
  Scenario Template:S1-Provider sends a Group Message email with an attachment to registered but not activated patients

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Provider_Email>" and "<Provider_Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a user I am on Doctor portal homepage and Navigate to GroupMessage
    And I enter the Compose GroupMessage "<Message Details>"
    And I enter the provider Group Message email age range "<Age_Range>"
    And I should see the provider Group Message email matching patient count
    And I attach the file "<Attachment>" to the provider Group Message email
    When I send the provider Group Message email and see the sent successfully message
    Then I should see the provider Group Message email "<Subject>" in the Sent tab

    Examples:
      | Provider_Email     | Provider_Password | Message Details                                                                                                                                    | Age_Range | Attachment  | Subject                       |
      | &EMAIL FOR DOCTOR& | &PASSWORD&        | Automation1_HC1;Any provider;No Preference;All Patients (Registered but not yet activated) to Patient Portal;GroupEmailNotActivated_RANDOM;Group Email Body_RANDOM | 18;99     | MMHtest.jpg | GroupEmailNotActivated_RANDOM |

  @WEB @PROVIDER_HAPPY_PATH @GROUP_MESSAGE_EMAIL @PP-COM-02.03
  Scenario Template:S2-Patient reads the Group Message email and the provider checks the read count and attachment

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Provider_Email>" and "<Provider_Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a user I am on Doctor portal homepage and Navigate to GroupMessage
    And I enter the Compose GroupMessage "<Message Details>"
    And I attach the file "<Attachment>" to the provider Group Message email
    And I send the provider Group Message email and see the sent successfully message
    When As a user Launch the "<V1 Portal>"
    And I enter "<Patient_Email>" and "<Patient_Password>"
    And I click login button
    And I should see user successfully logs in to the MMH portal
    And As a user I am on HomePage and navigate to GroupMessage
    And I verify the provider sent "<Message Details>"
    And the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Provider_Email>" and "<Provider_Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a user I am on Doctor portal homepage and Navigate to GroupMessage
    Then I should see the provider Group Message email "<Subject>" in the Sent tab
    And I should see the recipient read count of the provider Group Message email "<Subject>" is at least 1
    And I open the provider Group Message email "<Subject>" and download its attachment
    And I use Next and Previous on the opened provider Group Message email

    Examples:
      | Provider_Email     | Provider_Password | Message Details                                                                                                                              | Attachment  | V1 Portal | Patient_Email        | Patient_Password      | Subject                    |
      | &EMAIL FOR DOCTOR& | &PASSWORD&        | Automation1_HC1;Any provider;No Preference;All Patients (Registered and Activated) to Patient Portal;GroupEmailActivated_RANDOM;Group Email Body_RANDOM | MMHtest.jpg | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | GroupEmailActivated_RANDOM |
