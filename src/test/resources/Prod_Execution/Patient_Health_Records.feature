Feature: Patient My Health Records
#
#  @WEB @Mobile @HEALTH_RECORDS @Jenkins
#  Scenario Template: User Successfully logs in to the MMH Portal.
#
#    Given As a user I am on MMH login Page
#    And I enter "<Email Address>" and "<Password>" For Beta
#    When I click SignIn button
#    Then I should see user successfully logs in to the MMH portal
#    Examples:
#      | Email Address | Password   |
#      | &EMAIL&       | &PASSWORD& |

  @WEB @Mobile @HEALTH_RECORDS @Jenkins
  Scenario Template:S1-Patient to View Health Records & Verify the Prescription Entries from Health Centre Medicine Details

    Given As a user I am on HomePage
    And I navigate to the Prescription "<Prescription>" page
    And I navigate to the "<Allergies>"Allergies page
    When I navigate to the "<Immunisations>"Immunisations page
    And I navigate to the "<Conditions>" Conditions page
    And I navigate to the "<Lab Results>" Lab Results page
    Then I navigate to the "<ClinicNotes>"Clinic Notes page
    And I navigate to the "<Recalls>" Recalls page
    And I navigate to the "<Health Summary>" Health Summary
    And I click Export Health Summary
    And I navigate to the Homepage
    Examples:
      | Prescription  | Allergies | Immunisations | Conditions | ClinicNotes     | Lab Results | Health Summary | Recalls |
      | Prescriptions | Allergies | Immunisations | Conditions | Clinician Notes | Lab Results | Summary        | Recalls |

  @WEB @Mobile @HEALTH_RECORDS @Jenkins
  Scenario: S2-Patient to View Health Records & Verify the Lab Results Entries from Health Centre Medicine Details

    Given As a user I am on HomePage
    When I navigate to the Lab Results page
    And I click on the Lab Results Check Download PDF and Excel Button and I verify that both files are downloaded correctly
      | &LAB_RESULT_TABLE_DATA& | &TEST_RESULT_ICON_DATA& | &TEST_RESULT_ICON_DATA& |






