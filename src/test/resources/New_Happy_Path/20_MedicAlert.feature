Feature: MedicAlert

  @WEB @Mobile @MEDICALERT @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @PATIENT_MEDICALERT @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |


  # HP-CS-04.01 | MedicAlert | Enrol and view MedicAlert profile | Enrol
  # Precondition (Excel): Logged in
  # Automated up to the MedicAlert enrolment site opening. Step 2 (complete details on MedicAlert.co.nz) is a real
  # third-party enrolment and is not submitted by automation.
  @WEB @PATIENT_MEDICALERT @HP_CS_04_01 @New_Happy_Path
  Scenario Template: HP-CS-04.01 - Enrol Now opens the MedicAlert enrolment site

    Given the patient opens MedicAlert from the left menu
    Then the MedicAlert page shows the information and Enrol Now for "<MedicAlert>"
    When the patient clicks Enrol Now and the MedicAlert site for "<MedicAlert>" opens
    Then the patient closes the MedicAlert site

    Examples:
      | MedicAlert       |
      | &MA_MEDICALERT& |
