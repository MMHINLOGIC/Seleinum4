Feature: Alex Health Records

  @WEB @Mobile @ALEX_HEALTH_RECORDS @New_Happy_Path
  Scenario Template: Changing machines timezone

    Given I change Windows "<TimeZone>"

    Examples:
      | TimeZone                  |
      | New Zealand Standard Time |


  @WEB @Mobile @ALEX_HEALTH_RECORDS @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH Portal - Alex Health Records Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address        | Password        |
      | &ALEX_PATIENT_EMAIL& | &ALEX_PASSWORD& |

  @WEB @Mobile @ALEX_HEALTH_RECORDS @New_Happy_Path @HP-HR-01.01
  Scenario Template:S1-Patient to View Health Records & Verify the Prescription Entries from Health Centre Medicine Details - Alex Health Records Module

    Given As a user I am on HomePage
    When I navigate to the Prescription "<Prescription>" page
    Then I should see all the Prescription Entries From Health center Medicine Details in a grid view
      | &PRESCRIPTION_TABLE_DATA& |
    And I click on the more info icon on the grid & view the details of the prescription added
      | &PRESCRIPTION_TABLE_DATA& | &PRESCRIPTION_ICON_DATA& | &PRESCRIPTION_MOBILE_ICON_DATA& |
    And I click on the Check Download PDF and Excel Button and I verify that both files are downloaded correctly
      | &PRESCRIPTION_TABLE_DATA& | &PRESCRIPTION_ICON_DATA& | &PRESCRIPTION_MOBILE_ICON_DATA& |
    And I navigate to the Homepage
    Examples:
      | Prescription  |
      | Prescriptions |

  # HP-HR-03 ALEX records: instant update, refresh, New badge, last-received time
  # Precondition: the record is updated in ALEX for the ALEX patient (&ALEX_PATIENT_EMAIL&) within the last 24 hours.

  @WEB @Mobile @ALEX_HEALTH_RECORDS @HP-HR-03 @New_Happy_Path @HP-HR-03.01
  Scenario Template: HP-HR-03.01 - ALEX record Prescriptions shows the New badge and last received time after Refresh - Alex Health Records Module

    Given As a user I am on HomePage
    When I navigate to the Prescription "<Prescription>" page
    And the patient clicks Refresh on the Health Records page
    Then the ALEX record in "<Record>" is shown with the New badge
    And the Health Centre info frame shows the last received date and time in "<InfoFrame>"
    And I navigate to the Homepage
    Examples:
      | Prescription  | Record                         | InfoFrame            |
      | Prescriptions | &ALEX_HR_PRESCRIPTIONS_RECORD& | &ALEX_HR_INFO_FRAME& |

  @WEB @Mobile @ALEX_HEALTH_RECORDS @HP-HR-03 @New_Happy_Path @HP-HR-03.02
  Scenario Template: HP-HR-03.02 - ALEX record Allergies shows the New badge and last received time after Refresh - Alex Health Records Module

    Given As a user I am on HomePage
    When I navigate to the "<Allergies>"Allergies page dropdown
    And the patient clicks Refresh on the Health Records page
    Then the ALEX record in "<Record>" is shown with the New badge
    And the Health Centre info frame shows the last received date and time in "<InfoFrame>"
    And I navigate to the Homepage
    Examples:
      | Allergies | Record                     | InfoFrame            |
      | Allergies | &ALEX_HR_ALLERGIES_RECORD& | &ALEX_HR_INFO_FRAME& |

  @WEB @Mobile @ALEX_HEALTH_RECORDS @HP-HR-03 @New_Happy_Path @HP-HR-03.03
  Scenario Template: HP-HR-03.03 - ALEX record Immunisations shows the New badge and last received time after Refresh - Alex Health Records Module

    Given As a user I am on HomePage
    When I navigate to the "<Immunisations>"Immunisations page dropdown
    And the patient clicks Refresh on the Health Records page
    Then the ALEX record in "<Record>" is shown with the New badge
    And the Health Centre info frame shows the last received date and time in "<InfoFrame>"
    And I navigate to the Homepage
    Examples:
      | Immunisations | Record                         | InfoFrame            |
      | Immunisations | &ALEX_HR_IMMUNISATIONS_RECORD& | &ALEX_HR_INFO_FRAME& |

  @WEB @Mobile @ALEX_HEALTH_RECORDS @HP-HR-03 @New_Happy_Path @HP-HR-03.04
  Scenario Template: HP-HR-03.04 - ALEX record Classification shows the New badge and last received time after Refresh - Alex Health Records Module

    Given As a user I am on HomePage
    When I navigate to the "<Conditions>" Conditions page Dropdown
    And the patient clicks Refresh on the Health Records page
    Then the ALEX record in "<Record>" is shown with the New badge
    And the Health Centre info frame shows the last received date and time in "<InfoFrame>"
    And I navigate to the Homepage
    Examples:
      | Conditions | Record                          | InfoFrame            |
      | Conditions | &ALEX_HR_CLASSIFICATION_RECORD& | &ALEX_HR_INFO_FRAME& |

  @WEB @Mobile @ALEX_HEALTH_RECORDS @HP-HR-03 @New_Happy_Path @HP-HR-03.05
  Scenario Template: HP-HR-03.05 - ALEX record Lab Results shows the New badge and last received time after Refresh - Alex Health Records Module

    Given As a user I am on HomePage
    When I navigate to the Lab Results page
    And the patient clicks Refresh on the Health Records page
    Then the ALEX record in "<Record>" is shown with the New badge
    And the Health Centre info frame shows the last received date and time in "<InfoFrame>"
    And I navigate to the Homepage
    Examples:
      | Record                       | InfoFrame            |
      | &ALEX_HR_LAB_RESULTS_RECORD& | &ALEX_HR_INFO_FRAME& |

  @WEB @Mobile @ALEX_HEALTH_RECORDS @HP-HR-03 @New_Happy_Path @HP-HR-03.06
  Scenario Template: HP-HR-03.06 - ALEX record Recalls shows the New badge and last received time after Refresh - Alex Health Records Module

    Given As a user I am on HomePage
    When I navigate to the Recalls page
    And the patient clicks Refresh on the Health Records page
    Then the ALEX record in "<Record>" is shown with the New badge
    And the Health Centre info frame shows the last received date and time in "<InfoFrame>"
    And I navigate to the Homepage
    Examples:
      | Record                   | InfoFrame            |
      | &ALEX_HR_RECALLS_RECORD& | &ALEX_HR_INFO_FRAME& |

  @WEB @Mobile @ALEX_HEALTH_RECORDS @HP-HR-03 @New_Happy_Path @HP-HR-03.07
  Scenario Template: HP-HR-03.07 - ALEX record Clinician Notes shows the New badge and last received time after Refresh - Alex Health Records Module

    Given As a user I am on HomePage
    When I navigate to the "<ClinicNotes>"Clinic Notes page dropdown
    And the patient clicks Refresh on the Health Records page
    Then the ALEX record in "<Record>" is shown with the New badge
    And the Health Centre info frame shows the last received date and time in "<InfoFrame>"
    And I navigate to the Homepage
    Examples:
      | ClinicNotes     | Record                           | InfoFrame            |
      | Clinician Notes | &ALEX_HR_CLINICIAN_NOTES_RECORD& | &ALEX_HR_INFO_FRAME& |
