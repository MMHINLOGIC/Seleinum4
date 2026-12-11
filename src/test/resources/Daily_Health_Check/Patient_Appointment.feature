Feature: Patient Appointments


#  @WEB @Mobile @APPOINTMENTS @Jenkins
#  Scenario Template: User Successfully logs in to the MMH Portal.
#
#    Given As a user I am on MMH login Page
#    And I enter "<Email Address>" and "<Password>" For Beta
#    When I click SignIn button
#    Then I should see user successfully logs in to the MMH portal
#    Examples:
#      | Email Address | Password   | ui         |
#      | &EMAIL&       | &PASSWORD& | &UI_EMAIL& |

  @WEB @Mobile @APPOINTMENTS @Jenkins @TC-012
  Scenario Template: Prep- Canceling all the appointments

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" Future Appointments page
    And I canceling all the available appointments

    Examples:
      | Appointment           |
      | Upcoming Appointments |

  @WEB @Mobile @APPOINTMENTS @Jenkins @TC-012
  Scenario Template: S5 - Patient Booking Appointment - Using Card Payment

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" page
    And I enter the visit appointment details "<Appointment_Details>"
    When I click confirm button
    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"

    Examples:
      | Appointment      | Appointment_Details                         | Details_For_Appointment                        | Future_Date   |
      | Book Appointment | &BOOK_VISIT_APPOINTMENT_USING_CARD_PAYMENT& | &VISIT_APPOINTMENT_DETAILS_USING_CARD_PAYMENT& | &FUTURE_DATE& |

  @WEB @APP @APPOINTMENTS @Jenkins @TC-012
  Scenario Template: S5 - Patient Booking Appointment - Using Card Payment

    And I select payment option "<Payment_Option>"
    And I accept the terms & conditions and confirm my booking
    And I see page navigated to the payment option
    When I enter the card details and confirm payment "<Payment_Details>"
    Then I should see payment has been processed successfully with appointment details "<Appointment_Details>" "<Future_Date>"

    Examples:
      | Payment_Option   | Payment_Details | Appointment_Details        | Future_Date   |
      | &PAYMENT_OPTION& | &CARD_DETAILS&  | &CARD_APPOINTMENT_DETAILS& | &FUTURE_DATE& |


