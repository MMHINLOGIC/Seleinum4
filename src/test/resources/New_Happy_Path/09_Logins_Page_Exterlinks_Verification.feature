Feature: Logins_Page_External_Links_Verification

  @WEB @Mobile @Logins  @New_Happy_Path
  Scenario Template: Changing machines timezone

    Given I change Windows "<TimeZone>"

    Examples:
      | TimeZone                  |
      | New Zealand Standard Time |

  @WEB @Mobile @Logins  @New_Happy_Path @HP-LOG-01 @HP-LOG-06.02
  Scenario Template: User Successfully logs in to the MMH Portal - Logins_Page_External_Links_Verification Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |


  @WEB @Mobile @Logins  @New_Happy_Path @HP-HS-03.02 @HP-HS-03.03 @HP-HS-03.04 @HP-HS-03.05 @HP-HS-03.07 @HP-HS-03.08
  Scenario: S1- Navigate to Logins Page Verify the Support,FAQ,Terms of Use,Privacy Policy,Security and Copyright - Logins_Page_External_Links_Verification Module

    Given As a Existing user I am on HomePage and navigate to Dashboard Page
    And Click on the support text and verify that it redirects to the correct page
    And Click on the FAQ text and verify that it redirects to the correct page
    When Click on the Terms of Use text and verify that it redirects to the correct page
    And Click on the Privacy Policy text and verify that it redirects to the correct page
    And Click on the Security text and verify that it redirects to the correct page
    Then Click on the CopyRight text and verify that it redirects to the correct page


  @WEB @Mobile @Logins  @New_Happy_Path @HP-CS-01.01 @HP-CS-02.02 @HP-CS-02.03

  Scenario: S2- Navigate to Connected Service and view All displayed Connected Service - Logins_Page_External_Links_Verification Module

    Given As a Existing user I am on HomePage and navigate to Connected Service Page
    And Navigate to Women's Refuge and verify that it redirects to the correct page
    And Navigate to fertilityassociates and verify that it redirects to the correct page
    And Navigate to healthvision and verify that it redirects to the correct page
    And Navigate to beyondradiology and verify that it redirects to the correct page
    And Navigate to stjohn and verify that it redirects to the correct page
    And Navigate to advocacy and verify that it redirects to the correct page
    And Navigate to telepsychnetwork and verify that it redirects to the correct page
    And Navigate to skininstitute and verify that it redirects to the correct page
    When Navigate to access and verify that it redirects to the correct page
    And Navigate to radiology and verify that it redirects to the correct page
    And Navigate to total-care-health and verify that it redirects to the correct page
    And Navigate to bayaudiology and verify that it redirects to the correct page
    And Navigate to carehq and verify that it redirects to the correct page
    And Navigate to dilworth and verify that it redirects to the correct page
    And Navigate to seekmyhealth and verify that it redirects to the correct page
    Then Navigate to myacc and verify that it redirects to the correct page
    And Navigate to MyHealthAccount and verify that it redirects to the correct page
    And Navigate to healthpoint and verify that it redirects to the correct page
    And Navigate to healthify and verify that it redirects to the correct page


