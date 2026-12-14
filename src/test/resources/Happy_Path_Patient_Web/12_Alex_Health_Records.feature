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


  # HP-HR-03 ALEX Health Records: each page opens from the side menu and its table shows the patient's records.
  # Precondition: the ALEX patient (&ALEX_PATIENT_EMAIL&) has records in ALEX for every page below.

  @WEB @Mobile @ALEX_HEALTH_RECORDS @HP-HR-03 @New_Happy_Path @HP-HR-03.01
  Scenario Template: HP-HR-03.01 - ALEX Prescriptions page opens and shows the table records - Alex Health Records Module

    Given As a user I am on the Alex Patient HomePage
    When I open the Alex Health Records "<Page>" page
    Then I should see the Alex Health Records "<Page>" table records displayed
    Examples:
      | Page          |
      | Prescriptions |

  @WEB @Mobile @ALEX_HEALTH_RECORDS @HP-HR-03 @New_Happy_Path @HP-HR-03.02
  Scenario Template: HP-HR-03.02 - ALEX Allergies page opens and shows the table records - Alex Health Records Module

    Given As a user I am on the Alex Patient HomePage
    When I open the Alex Health Records "<Page>" page
    Then I should see the Alex Health Records "<Page>" table records displayed
    Examples:
      | Page      |
      | Allergies |

  @WEB @Mobile @ALEX_HEALTH_RECORDS @HP-HR-03 @New_Happy_Path @HP-HR-03.03
  Scenario Template: HP-HR-03.03 - ALEX Immunisations page opens and shows the table records - Alex Health Records Module

    Given As a user I am on the Alex Patient HomePage
    When I open the Alex Health Records "<Page>" page
    Then I should see the Alex Health Records "<Page>" table records displayed
    Examples:
      | Page          |
      | Immunisations |

  @WEB @Mobile @ALEX_HEALTH_RECORDS @HP-HR-03 @New_Happy_Path @HP-HR-03.04
  Scenario Template: HP-HR-03.04 - ALEX Conditions page opens and shows the table records - Alex Health Records Module

    Given As a user I am on the Alex Patient HomePage
    When I open the Alex Health Records "<Page>" page
    Then I should see the Alex Health Records "<Page>" table records displayed
    Examples:
      | Page       |
      | Conditions |

  @WEB @Mobile @ALEX_HEALTH_RECORDS @HP-HR-03 @New_Happy_Path @HP-HR-03.05
  Scenario Template: HP-HR-03.05 - ALEX Lab Results page opens and shows the table records - Alex Health Records Module

    Given As a user I am on the Alex Patient HomePage
    When I open the Alex Health Records "<Page>" page
    Then I should see the Alex Health Records "<Page>" table records displayed
    Examples:
      | Page        |
      | Lab Results |

  @WEB @Mobile @ALEX_HEALTH_RECORDS @HP-HR-03 @New_Happy_Path @HP-HR-03.07
  Scenario Template: HP-HR-03.07 - ALEX Clinician Notes page opens and shows the table records - Alex Health Records Module

    Given As a user I am on the Alex Patient HomePage
    When I open the Alex Health Records "<Page>" page
    Then I should see the Alex Health Records "<Page>" table records displayed
    Examples:
      | Page            |
      | Clinician Notes |
