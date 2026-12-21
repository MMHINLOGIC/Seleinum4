Feature: Appointment Reason


  @WEB @APPOINTMENTS_REASON @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REASON
  Scenario Template: Prep- Canceling all the appointments

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" Future Appointments page
    And I canceling all the available appointments

    Examples:
      | Appointment           |
      | Upcoming Appointments |

  @WEB @APPOINTMENTS_REASON @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REASON @PP-APC-08.01
  Scenario Template:S1- Add Appointment Reason

    Given As a Provider I am on HomePage and navigate to Appointment Reason page
    And Verify health Centre "<Location>" and default reason list is displayed with edit and delete option
    When I Enter the new reason in the appointment reason textbox "<Data>"
    Then click on Save Button & verify new reason got added in the list "<Data>"


    Examples:
      | Location   | Data          |
      | &LOCATION& | &REASON_DATA& |

  @WEB @APPOINTMENTS_REASON @PROVIDER_SINGLE_SCREEN
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |


  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REASON @PP-APC-08.01
  Scenario Template:S1- Add Appointment Reason

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to the "<Appointment>" page
    When I enter the visit appointment details "<Appointment_Details>" & verify Appointment Reason "<Data>"
    Then I should see details of created appointment Reason "<Details_For_Appointment>" "<Future_Date>" and I should see booked appointment displayed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment_Details      | Data          | Appointment      | Details_For_Appointment     | Future_Date   | Appointment_Summary         |
      | &BOOK_VISIT_APPOINTMENT& | &REASON_DATA& | Book Appointment | &VISIT_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &VISIT_APPOINTMENT_SUMMARY& |

  @WEB @APPOINTMENTS_REASON @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |


  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REASON @PP-APC-08.02
  Scenario Template:S2- Edit Appointment Reason

    Given As a Provider I am on HomePage and navigate to Appointment Reason page
    And Verify health Centre "<Location>" and default reason list is displayed with edit and delete option
    And I click edit icon "<Data>" Update the new reason in the appointment reason textbox "<Upadte_Data>"
    When click on Update Button & verify Update reason got added in the list "<Upadte_Data>"


    Examples:
      | Location   | Upadte_Data          | Data          |
      | &LOCATION& | &UPADTE_REASON_DATA& | &REASON_DATA& |

  @WEB @APPOINTMENTS_REASON @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |


  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REASON @PP-APC-08.02
  Scenario Template:S2- Edit Appointment Reason


    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to the "<Appointment>" page
    When I enter the visit appointment details "<Appointment_Details>" & verify Appointment Reason "<Data>"
    Then I should see details of created appointment Reason "<Details_For_Appointment>" "<Future_Date>" and I should see booked appointment displayed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment_Details      | Appointment      | Details_For_Appointment     | Future_Date   | Appointment_Summary         | Data          |
      | &BOOK_VISIT_APPOINTMENT& | Book Appointment | &VISIT_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &VISIT_APPOINTMENT_SUMMARY& | &REASON_DATA& |

  @WEB @APPOINTMENTS_REASON @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REASON @PP-APC-08.03
  Scenario Template:S3- Delete Appointment Reason

    Given As a Provider I am on HomePage and navigate to Appointment Reason page
    And Verify health Centre "<Location>" and default reason list is displayed with edit and delete option
    And I Enter the new reason in the appointment reason textbox "<Data>"
    When click on Save Button & verify new reason got added in the list "<Data>"
    And I click Delete icon select yes to delete and verify deleted reason is not updated in the list "<Data>"


    Examples:
      | Location   | Data          |
      | &LOCATION& | &REASON_DATA& |


  @WEB @APPOINTMENTS_REASON @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |


  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REASON @PP-APC-08.03
  Scenario Template:S3- Delete Appointment Reason


    And As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to the "<Appointment>" page
    Then I enter the visit appointment details "<Appointment_Details>" & verify Appointment Reason "<Data>"
    And I should see details of created appointment Reason "<Details_For_Appointment>" "<Future_Date>" and I should see booked appointment displayed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment_Details      | Data          | Appointment      | Details_For_Appointment     | Future_Date   | Appointment_Summary         |
      | &BOOK_VISIT_APPOINTMENT& | &REASON_DATA& | Book Appointment | &VISIT_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &VISIT_APPOINTMENT_SUMMARY& |




  # PP-APC-08.04 (18 Dec 2026): runs as the ALEX provider (health centres Rainbow Medical Centre and Evo_3_46_Dev_HC)
  # and the ALEX patient; gp2white1 has only Automation1_HC1.
  @WEB @APPOINTMENTS_REASON @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal as the ALEX provider.

    Given the provider is on the MMH login page with a cleared browser session
    And the provider verification code is the fixed code "<OTP>"
    Then signing in again as the provider with "<Email Address>" and "<Password>" enters the verification code if asked and goes to the Dashboard
    Examples:
      | Email Address         | Password                 | OTP                 |
      | &ALEX_PROVIDER_EMAIL& | &ALEX_PROVIDER_PASSWORD& | &ALEX_PROVIDER_OTP& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REASON @PP-APC-08.04
  Scenario Template:S4- Add Appointment Reasons for multiple health centres

    Given As a Provider I am on HomePage and navigate to Appointment Reason page
    And Verify health Centre "<First_Health_Centre>" and default reason list is displayed with edit and delete option
    And I Enter the new reason in the appointment reason textbox "<First_Reason>"
    And click on Save Button & verify new reason got added in the list "<First_Reason>"
    When Verify health Centre "<Second_Health_Centre>" and default reason list is displayed with edit and delete option
    And I Enter the new reason in the appointment reason textbox "<Second_Reason>"
    Then click on Save Button & verify new reason got added in the list "<Second_Reason>"

    Examples:
      | First_Health_Centre            | First_Reason   | Second_Health_Centre            | Second_Reason  |
      | &APC_ALEX_FIRST_HEALTH_CENTRE& | APC HC1 Reason | &APC_ALEX_SECOND_HEALTH_CENTRE& | APC HC2 Reason |

  @WEB @APPOINTMENTS_REASON @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Patient Portal as the ALEX patient.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password        |
      | &URL&     | &ALEX_PATIENT_EMAIL& | &ALEX_PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REASON @PP-APC-08.04
  # Jenny (ALEX patient) is registered at Rainbow Medical Centre only, so the patient check covers that centre.
  Scenario Template:S4- Verify the patient sees only the Rainbow Medical Centre Appointment Reason

    Given As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    And the APC patient booking health centre is fixed to "<First_Health_Centre_Booking>"
    Then the APC patient reason list offers the reason "<First_Reason>"
    And the APC patient reason list does not offer the reason "<Second_Reason>"
    And the APC patient can type the reason "<Second_Reason>" and add it as their own reason

    Examples:
      | Appointment      | First_Health_Centre_Booking | First_Reason   | Second_Reason  |
      | Book Appointment | &APC_ALEX_FIRST_HC_BOOKING& | APC HC1 Reason | APC HC2 Reason |

  @WEB @APPOINTMENTS_REASON @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal as the ALEX provider.

    Given the provider is on the MMH login page with a cleared browser session
    And the provider verification code is the fixed code "<OTP>"
    Then signing in again as the provider with "<Email Address>" and "<Password>" enters the verification code if asked and goes to the Dashboard
    Examples:
      | Email Address         | Password                 | OTP                 |
      | &ALEX_PROVIDER_EMAIL& | &ALEX_PROVIDER_PASSWORD& | &ALEX_PROVIDER_OTP& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REASON
  Scenario Template:S4- Clean up - delete the Appointment Reasons added for multiple health centres

    Given As a Provider I am on HomePage and navigate to Appointment Reason page
    And Verify health Centre "<First_Health_Centre>" and default reason list is displayed with edit and delete option
    And I click Delete icon select yes to delete and verify deleted reason is not updated in the list "<First_Reason>"
    When Verify health Centre "<Second_Health_Centre>" and default reason list is displayed with edit and delete option
    Then I click Delete icon select yes to delete and verify deleted reason is not updated in the list "<Second_Reason>"

    Examples:
      | First_Health_Centre            | First_Reason   | Second_Health_Centre            | Second_Reason  |
      | &APC_ALEX_FIRST_HEALTH_CENTRE& | APC HC1 Reason | &APC_ALEX_SECOND_HEALTH_CENTRE& | APC HC2 Reason |
