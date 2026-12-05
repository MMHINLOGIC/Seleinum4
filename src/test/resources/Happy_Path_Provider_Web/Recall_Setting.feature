Feature: Recall Setting



  @WEB @RECALL_SETTING @PROVIDER_HAPPY_PATH @PROVIDER_SINGLE_SCREEN @Jenkins
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |


  @WEB @RECALL_SETTING @PROVIDER_HAPPY_PATH @PROVIDER_SINGLE_SCREEN @Jenkins
  Scenario Template:S1-Provider Enable Recall Remainder

    Given As a Provider I am on HomePage and navigate to Recall Setting page
    When I click edit button select the Recall Setting Health centre "<Location>"
    Then I enter the number of days recall reminder text box and click save button "<Recall_Reminder_Details>"

    Examples:
      | Location   | Recall_Reminder_Details |
      | &LOCATION& | 1                       |

  @WEB @PROVIDER_HAPPY_PATH @RECALL_SETTING  @PROVIDER_SINGLE_SCREEN @Jenkins
  Scenario Template:S2-Provider Disable Recall Remainder

    Given As a Provider I am on HomePage and navigate to Recall Setting page
    And I click edit button select the Recall Setting Health centre "<Location>" Disable Recalls Remainder No button
    When I enter the number of days recall reminder text box and click save button "<Recall_Reminder_Details>"

    Examples:
      | Location   | Recall_Reminder_Details |
      | &LOCATION& | 1                       |





