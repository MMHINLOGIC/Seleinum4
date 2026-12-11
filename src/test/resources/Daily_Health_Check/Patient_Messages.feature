Feature: Messages


#  @WEB @Mobile @MESSAGES @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE
#  Scenario Template: User Successfully logs in to the MMH Portal.
#
#    Given As a user I am on MMH login Page
#    And I enter "<Email Address>" and "<Password>" For Beta
#    When I click SignIn button
#    Then I should see user successfully logs in to the MMH portal
#
#    Examples:
#      | Email Address | Password   |
#      | &EMAIL&       | &PASSWORD& |

  @WEB @Mobile @MESSAGES @Jenkins
  Scenario Template: S1- Patient Sending Message

    Given As a Existing user I am on HomePage and navigate to Compose Message
    And I enter the "<Compose Details>" to compose an email
    When I Click Send Message Button
    Then I should see message sent Successfully popup


    Examples:
      | Compose Details   |
      | &COMPOSE_MESSAGE& |