Feature: Alex Health Records


  @WEB @Mobile @APPOINTMENTS @Jenkins11
  Scenario Template: User Successfully logs in to the MMH Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password   | ui         |
      | &EMAIL&       | &PASSWORD& | &UI_EMAIL& |

  @WEB @Mobile @HEALTH_RECORDS @Jenkins11
  Scenario Template:S1-Patient to View Alex Health Records & Verify the ClinicNotes and Lab Results Page Loading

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