Feature: Seek My Health

  @WEB @Mobile @SEEK_MY_HEALTH @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @PATIENT_SEEK_MY_HEALTH @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |


  # HP-CS-03.01 | Seek My Health | Seek My Health SSO, articles and bookmarks | SSO and no 'New' tag
  # Precondition (Excel): Logged in
  @WEB @PATIENT_SEEK_MY_HEALTH @HP_CS_03_01 @New_Happy_Path
  Scenario Template: HP-CS-03.01 - Seek My Health has no New tag and opens without a second login

    Given the left menu shows "<Seek My Health>" without a New tag
    When the patient opens Seek My Health from the left menu "<Seek My Health>"
    Then the patient is signed in to Seek My Health without a second login
    And the patient closes the Seek My Health window

    Examples:
      | Seek My Health      |
      | &SMH_SEEK_MY_HEALTH& |


  # HP-CS-03.02 | Seek My Health | Seek My Health SSO, articles and bookmarks | Articles, bookmark and print
  # Precondition (Excel): Logged in. Bookmarks need the patient to be signed in to Seek My Health through SSO.
  @WEB @PATIENT_SEEK_MY_HEALTH @HP_CS_03_02 @New_Happy_Path
  Scenario Template: HP-CS-03.02 - Search, bookmark, print and reopen a Seek My Health article

    Given the patient opens Seek My Health from the left menu "<Seek My Health>"
    When the patient searches and opens the article "<Article>"
    And the patient bookmarks the article
    And the patient prints the article
    Then the patient opens the article "<Article>" from My Bookmarks
    And the patient closes the Seek My Health window

    Examples:
      | Seek My Health       | Article       |
      | &SMH_SEEK_MY_HEALTH& | &SMH_ARTICLE& |
