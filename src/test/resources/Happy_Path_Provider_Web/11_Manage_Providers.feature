Feature: Manage Providers

  @WEB @MANAGE_PROVIDERS @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @MANAGE_PROVIDERS
  Scenario Template:S1-Manage Providers

    Given As a Provider I am on HomePage and navigate to My Manage Providers page
    When I should see doctor details in Manage Providers grid based on the select provider name "<Manage_Providers_Details>"
    Then I click the Edit Icon Edit Provider Type and verify Updated Successfully message "<Edit_Manage_Providers_Details>"

    Examples:
      | Manage_Providers_Details   | Edit_Manage_Providers_Details   |
      | &MANAGE_PROVIDERS_DETAILS& | &EDIT_MANAGE_PROVIDERS_DETAILS& |

  @WEB @PROVIDER_HAPPY_PATH @MANAGE_PROVIDERS
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @MANAGE_PROVIDERS @PP-PRA-03.02
  Scenario Template:S1-Manage Providers

    Given As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    Then I select the Patient to collect Script Medication details"<Medication Details>" Verify patient should not able to view the Nurse "<Enable_Provider_data>"

    Examples:
      | Medication Details                                  | Enable_Provider_data    |
      | &DATA FOR PATIENT TO COLLECT TO PRESCRIPTION NURSE& | &ENABLED_PROVIDER_DATA& |


  @WEB @PROVIDER_HAPPY_PATH @MANAGE_PROVIDERS @PP-PRA-03.02
  Scenario: PP-PRA-03.02 - Set provider type Nurse and verify the nurse is not offered in patient Repeat Prescription
    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "&EMAIL FOR DOCTOR&" and "&PASSWORD&" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a Provider I am on HomePage and navigate to My Manage Providers page
    And I search the staff "&MANAGE_PROVIDERS_PP_PRA_03_01_STAFF_DETAILS&" in Manage Providers grid and open the Edit provider type editor
    And I select the provider type "Nurse" and click Update to verify provider type updated successfully
    Then the Manage Providers grid must show the staff "&MANAGE_PROVIDERS_PP_PRA_03_01_STAFF_DETAILS&" with provider type "Nurse"
    And the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "&URL&"
    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD FOR DOCTOR&"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    And I select the Patient to collect Script Medication details"&DATA FOR PATIENT TO COLLECT TO PRESCRIPTION NURSE&" Verify patient should not able to view the Nurse "&ENABLED_PROVIDER_DATA&"

  @WEB @PROVIDER_HAPPY_PATH @MANAGE_PROVIDERS @PP-PRA-03.01
  Scenario: PP-PRA-03.01 - Set provider type Doctor and verify the doctor is offered in patient Repeat Prescription
    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "&EMAIL FOR DOCTOR&" and "&PASSWORD&" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a Provider I am on HomePage and navigate to My Manage Providers page
    And I search the staff "&MANAGE_PROVIDERS_PP_PRA_03_01_STAFF_DETAILS&" in Manage Providers grid and open the Edit provider type editor
    And I select the provider type "&MANAGE_PROVIDERS_PP_PRA_03_01_PROVIDER_TYPE&" and click Update to verify provider type updated successfully
    Then the Manage Providers grid must show the staff "&MANAGE_PROVIDERS_PP_PRA_03_01_STAFF_DETAILS&" with provider type "&MANAGE_PROVIDERS_PP_PRA_03_01_PROVIDER_TYPE&"
    And the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "&URL&"
    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD FOR DOCTOR&"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    And I select the Patient to collect Script Medication details"&DATA FOR PATIENT TO COLLECT TO PRESCRIPTION NURSE&" Verify patient should able to view the Doctor "&ENABLED_PROVIDER_DATA&"

