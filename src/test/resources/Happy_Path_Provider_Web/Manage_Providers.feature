Feature: Manage Providers

#  Background:Pref- User Successfully logs in to the Provider Portal.
#
#    Given As a user I am on Provider Portal login Page
#    And I enter "&EMAIL&" and "&PASSWORD&" For Beta
#    And I click SignIn button then I should see user successfully logs in to the MMH portal
#    When As a user I am on Patient Portal login Page
#    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD&" For Beta
#    Then I click SignIn button then I should see user successfully logs in to the MMH portal

#
#  @WEB @PROVIDER_HAPPY_PATH @MANAGE_PROVIDERS @PROVIDER_SCRIPT2
#  Scenario Template:S1-Manage Providers
#
#    Given As a Provider I am on HomePage and navigate to My Manage Providers page
#    And I should see doctor details in Manage Providers grid based on the select provider name "<Manage_Providers_Details>"
#    When I click the Edit Icon Edit Provider Type and verify Updated Successfully message "<Edit_Manage_Providers_Details>"
#    And As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
#    Then I select the Patient to collect Script Medication details"<Medication Details>" Verify patient should not able to view the Nurse "<Enable_Provider_data>"
#
#    Examples:
#      | Manage_Providers_Details   | Edit_Manage_Providers_Details   | Medication Details                                  | Enable_Provider_data    |
#      | &MANAGE_PROVIDERS_DETAILS& | &EDIT_MANAGE_PROVIDERS_DETAILS& | &DATA FOR PATIENT TO COLLECT TO PRESCRIPTION NURSE& | &ENABLED_PROVIDER_DATA& |


    ############################################################################################################################################################################################

  @WEB @PROVIDER_HAPPY_PATH @MANAGE_PROVIDERS @PROVIDER_SINGLE_SCREEN
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @MANAGE_PROVIDERS @PROVIDER_SINGLE_SCREEN
  Scenario Template:S1-Manage Providers

    Given As a Provider I am on HomePage and navigate to My Manage Providers page
    When I should see doctor details in Manage Providers grid based on the select provider name "<Manage_Providers_Details>"
    Then I click the Edit Icon Edit Provider Type and verify Updated Successfully message "<Edit_Manage_Providers_Details>"

    Examples:
      | Manage_Providers_Details   | Edit_Manage_Providers_Details   |
      | &MANAGE_PROVIDERS_DETAILS& | &EDIT_MANAGE_PROVIDERS_DETAILS& |

  @WEB @PROVIDER_HAPPY_PATH @MANAGE_PROVIDERS @PROVIDER_SINGLE_SCREEN
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @MANAGE_PROVIDERS @PROVIDER_SINGLE_SCREEN
  Scenario Template:S1-Manage Providers

    Given As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    Then I select the Patient to collect Script Medication details"<Medication Details>" Verify patient should not able to view the Nurse "<Enable_Provider_data>"

    Examples:
      | Medication Details                                  | Enable_Provider_data    |
      | &DATA FOR PATIENT TO COLLECT TO PRESCRIPTION NURSE& | &ENABLED_PROVIDER_DATA& |

  ############################################################################################################################
  # pra03 batch append (2026-12-03). Source: MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx,
  # sheet 'Happy Path Checklist', rows 74-75 (PP-PRA-03.01 Doctor, PP-PRA-03.02 Nurse).
  # Everything above this marker is pre-existing and unchanged.
  # PP-PRA-03.02 (Nurse) is already covered by the two S1-Manage Providers scenarios above
  # (provider edit to Nurse + patient RRP nurse-absence check); see
  # docs/migration/batches/pra03/REPORT.md. Only the Doctor variant is authored here.

  @WEB @PROVIDER_HAPPY_PATH @MANAGE_PROVIDERS @MANAGE_PROVIDERS_03 @PP_PRA_03_01
  Scenario: PP-PRA-03.01 - Set provider type Doctor and verify the doctor is offered in patient Repeat Prescription
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    And As a Provider I am on HomePage and navigate to My Manage Providers page
    And I search the staff "&MANAGE_PROVIDERS_PP_PRA_03_01_STAFF_DETAILS&" in Manage Providers grid and open the Edit provider type editor
    And I select the provider type "&MANAGE_PROVIDERS_PP_PRA_03_01_PROVIDER_TYPE&" and click Update to verify provider type updated successfully
    Then the Manage Providers grid must show the staff "&MANAGE_PROVIDERS_PP_PRA_03_01_STAFF_DETAILS&" with provider type "&MANAGE_PROVIDERS_PP_PRA_03_01_PROVIDER_TYPE&"
    And As a user Launch the "&URL&"
    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD FOR DOCTOR&"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    And I select the Patient to collect Script Medication details"&DATA FOR PATIENT TO COLLECT TO PRESCRIPTION NURSE&" Verify patient should able to view the Doctor "&ENABLED_PROVIDER_DATA&"

  # PP-PRA-03.02 (Nurse): the tagged legacy S1 pair proved fragile under the
  # per-scenario runners (Beta-login window dance); this scenario re-expresses
  # the same manual row with the live-proven parameterized machinery and the
  # patient-side nurse-absence assertion (sequencing: run BEFORE 03.01).
  @WEB @PROVIDER_HAPPY_PATH @MANAGE_PROVIDERS @MANAGE_PROVIDERS_03 @PP_PRA_03_02
  Scenario: PP-PRA-03.02 - Set provider type Nurse and verify the nurse is not offered in patient Repeat Prescription
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    And As a Provider I am on HomePage and navigate to My Manage Providers page
    And I search the staff "&MANAGE_PROVIDERS_PP_PRA_03_01_STAFF_DETAILS&" in Manage Providers grid and open the Edit provider type editor
    And I select the provider type "Nurse" and click Update to verify provider type updated successfully
    Then the Manage Providers grid must show the staff "&MANAGE_PROVIDERS_PP_PRA_03_01_STAFF_DETAILS&" with provider type "Nurse"
    And As a user Launch the "&URL&"
    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD FOR DOCTOR&"
    When I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    And I select the Patient to collect Script Medication details"&DATA FOR PATIENT TO COLLECT TO PRESCRIPTION NURSE&" Verify patient should not able to view the Nurse "&ENABLED_PROVIDER_DATA&"
