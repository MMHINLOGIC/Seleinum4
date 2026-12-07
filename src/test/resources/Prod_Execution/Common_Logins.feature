Feature: Common Logins

  @WEB @Mobile @Logins @Jenkins
  Scenario Template: Changing machines timezone

    Given I change Windows "<TimeZone>"

    Examples:
      | TimeZone                  |
      | New Zealand Standard Time |



  @WEB @Mobile @Logins @Jenkins
  Scenario: User Successfully logs in to the EasyBooking MMH Portal.

    Given As a user I am on MMH Easy login Page
    When Verify Easy Booking Appointment Booking Page


  @WEB @Mobile @Logins @Jenkins
  Scenario Template: User Successfully logs in to the Beating the Blues MMH Portal.

    Given As a user I am on MMH Beating the Blues login Page
    Then I should see user successfully logs in to the MMH BTB Dashboard Page
    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |


#  @WEB @Mobile @APPOINTMENTS @Jenkins
#  Scenario Template: User Successfully logs in to the Health Marketplace MMH Portal.
#
#    Given As a user I am on MMH Health Marketplace login Page
#    And I enter "<Email Address>" and "<Password>" For Beta
#    When I click Market SignIn button
#
#    Examples:
#      | Email Address | Password   |
#      | &EMAIL&       | &PASSWORD& |


  @WEB @Mobile @Logins @Jenkins
  Scenario Template: User Successfully logs in to the MMH Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password   |  |
      | &EMAIL&       | &PASSWORD& |  |


  @WEB @Mobile @Logins @Jenkins
  Scenario: User Successfully Navigate to Help & Support Page and Verify the Chat Bot Actions

    Given As a user I am on HomePage
    And I Navigate to SeekMyHealth Page
    When I Navigate to MarketPlace Page
    And I Navigate to BTB Page
    And I Navigate to Help and Support Module Page
