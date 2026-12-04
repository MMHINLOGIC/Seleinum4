Feature: Language

  @WEB @Mobile @LANGUAGE @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @PATIENT_LANGUAGE @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |


  # HP-DSH-05 | Language | Change portal language | Single path
  # Precondition (Excel): Logged in. The language is switched back at the end so later scenarios run in English.
  @WEB @PATIENT_LANGUAGE @HP_DSH_05 @New_Happy_Path
  Scenario Template: HP-DSH-05 - Change the portal language

    When the patient selects the language in "<Language>"
    Then the portal text switches to the language in "<Language>"
    When the patient switches back to the original language in "<Language>"
    Then the portal text is back in the original language in "<Language>"

    Examples:
      | Language      |
      | &LANG_MAORI& |
