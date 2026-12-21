Feature: Pre Screening Questionnaire


  @WEB @PROVIDER_HAPPY_PATH @PRE_SCREENING_QUESTIONNAIRE
  Scenario Template: User Successfully logs in to the MMH Provider Portal -Pre Screening Questionnaire

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |



  @WEB @PROVIDER_HAPPY_PATH @PRE_SCREENING_QUESTIONNAIRE @PP-APC-02.05
  Scenario Template:S1- Add Appointment Reason -Pre Screening Questionnaire

    Given As a Provider I am on HomePage and navigate to Pre Screening Questionnaire page
    And I select Health center"<HealthCentre>" and Location"<Location>"
    When I Enter Pre-Screening Information to be displayed while booking appointment"<Location>"
    And I log out of the Provider portal
    And As a user I am on Patient Portal login Page and I enter "<Patient_User_Login>" and "<Password>" For Beta I should see user successfully logs in to the MMH portal
    And I navigate to the "<Appointment>" page
    Then I select "<HealthCentre>" and "<Location>" and verify the Covid Pre-Screening popup is displayed
    Examples:
      | HealthCentre | Location                           | Appointment      | Patient_User_Login   | Password   |
      | &LOCATION&   | &PRE_SCREENING_QUESTIONNAIRE_DATA& | Book Appointment | &PATIENT_USER_LOGIN& | &PASSWORD& |