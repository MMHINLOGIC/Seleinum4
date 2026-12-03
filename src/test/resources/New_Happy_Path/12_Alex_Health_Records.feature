Feature: Alex Health Records

  @WEB @Mobile @HEALTH_RECORDS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @New_Happy_Path
  Scenario Template: Changing machines timezone

    Given I change Windows "<TimeZone>"

    Examples:
      | TimeZone                  |
      | New Zealand Standard Time |


  @WEB @Mobile @ALEX_Health_Records @ALEX_HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE1 @REVAMP @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address        | Password        |
      | &ALEX_PATIENT_EMAIL& | &ALEX_PASSWORD& |

  @WEB @Mobile @HEALTH_RECORDS1 @HAPPY_PATH1 @HAPPY_PATH_MOBILE_RESPONSE @New_Happy_Path
  Scenario Template:S1-Patient to View Health Records & Verify the Prescription Entries from Health Centre Medicine Details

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