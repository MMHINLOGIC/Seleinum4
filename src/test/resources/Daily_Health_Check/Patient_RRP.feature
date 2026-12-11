Feature: Patient Repeat Request Prescription


#  @WEB @Mobile @RRP @Jenkins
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

  @WEB @Mobile @RRP @Jenkins @TC-013
  Scenario Outline: S2- Patient to collect the Prescription

    Given As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    When I select the Medication details"<Medication Details>"
    Then I should see the successful message and I navigate to view history of the Prescription
    Examples:
      | Medication Details                            |
      | &DATA FOR PATIENT TO COLLECT TO PRESCRIPTION& |