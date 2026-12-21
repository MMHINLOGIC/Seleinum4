Feature: Video Consultations


  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS
  Scenario Template: Prep- Canceling all the appointments

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" Future Appointments page
    And I canceling all the available appointments

    Examples:
      | Appointment           |
      | Upcoming Appointments |

  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |


  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS
  Scenario Template:S1-Provider Video Consultations & Provider Search Booked Appointments

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Appointments Menu and I click the Book Appointment
    And I navigate to Book Appointment Page Enter the Video Appointments Detail "<Appointment_Details>"
    When I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>" and I should see booked appointment displayed under the future tab "<Appointment_Summary>"
    Then As a user I am on Patient Portal login Page and I enter "<Patient_User_Login>" and "<Password>" For Beta I should see user successfully logs in to the MMH portal


    Examples:
      | Appointment_Details      | Details_For_Appointment     | Future_Date   | Appointment_Summary         | Patient_User_Login | Password   |
      | &BOOK_VIDEO_APPOINTMENT& | &VIDEO_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &VIDEO_APPOINTMENT_SUMMARY& | &EMAIL&            | &PASSWORD& |

  @WEB @VIDEO_CONSULTATIONS @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS @PP-VCS-03.01 @PP-VCS-03.02
  Scenario Template:S1-Provider Video Consultations & Provider Search Booked Appointments


    Given As a Provider I am on HomePage and navigate to Video Consultations page
    Then I should see Video consultations details in My appointments grid based on the select provider name "<My_Appointment_Details>"

    Examples:
      | My_Appointment_Details   |
      | &MY_APPOINTMENT_DETAILS& |

  # ===================== Group SVC: PP-VCS-03.03 =====================
  # Precondition: the patient has a video appointment booked for today with the provider (see the report).

  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS @PP-VCS-03.03
  Scenario Template:S5-Provider joins the patient video consultation from My Appointments

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Provider_Email>" and "<Provider_Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a Provider I am on HomePage and navigate to My Appointment page
    When I search the provider My Appointments for the video appointments of today "<Search_Details>"
    And I click Join on the provider My Appointments video appointment of the patient "<Patient_Name>"
    Then I should see the provider video consultation call opened
    And I close the provider video consultation call window

    Examples:
      | Provider_Email     | Provider_Password | Search_Details                           | Patient_Name      |
      | &EMAIL FOR DOCTOR& | &PASSWORD&        | Automation1_HC1;Automation1_Loc1;GP2WHITE | AUTO AUTOCHRISC1 |
