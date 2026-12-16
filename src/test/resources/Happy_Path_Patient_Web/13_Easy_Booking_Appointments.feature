Feature: Easy Booking

  # Easy Booking starts signed out on the practice search page, so this feature has no login scenario:
  # the patient signs in inside the booking flow (step 'Have an MMH account? Yes -> Log in').
  # Every scenario starts by clearing the session, so it does not depend on the scenario before it.
  # Not automated (outside the browser): the PMS booking, and the confirmation and reminder emails.


  # HP-EB-01.01 | Landing page | Search a location or staff on the Easy Booking landing page | Search by location
  # Precondition (Excel): Easy Booking enabled
  # The Excel also expects a map; it is not shown on UAT, so it is logged and not asserted.


  @WEB @EASY_BOOKING  @New_Happy_Path
  Scenario Template: Pre - User Successfully logs in to the MMH Portal - Non Alex Appointments

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password   | ui         |
      | &EMAIL&       | &PASSWORD& | &UI_EMAIL& |

  @WEB @EASY_BOOKING  @New_Happy_Path
  Scenario Template: Prep- Canceling all the appointments - Non Alex Appointments

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" Future Appointments page
    And I canceling all the available appointments

    Examples:
      | Appointment           |
      | Upcoming Appointments |


  @WEB @EASY_BOOKING  @New_Happy_Path @HP-EB-01.01
  Scenario Template: HP-EB-01.01 - Search a location and view its details and services - Easy Booking Module

    Given the patient opens the Easy Booking practice search signed out "&EB_URL&"
    When the patient searches Easy Booking for the location in "<Location>"
    Then the location in "<Location>" is listed in the Easy Booking results
    When the patient opens More Info for the location in "<Location>"
    Then the location details, opening hours and contacts are shown for "<Location>"
    When the patient opens the Easy Booking "Services" tab
    Then the location services are listed

    Examples:
      | Location            |
      | &EB_LOCATION_SEARCH& |


  # HP-EB-01.02 | Landing page | Search a location or staff on the Easy Booking landing page | Search by staff
  # Precondition (Excel): Easy Booking enabled
  # A staff search result has no More Info link, so More Info is opened for the location the staff member works at.
  @WEB @EASY_BOOKING  @New_Happy_Path @HP-EB-01.02
  Scenario Template: HP-EB-01.02 - Search a staff member and open and close the staff panel - Easy Booking Module

    Given the patient opens the Easy Booking practice search signed out "&EB_URL&"
    When the patient searches Easy Booking for the staff member in "<Staff>"
    Then the staff member in "<Staff>" is listed under Medical Staff
    When the patient opens More Info for the staff member's location in "<Staff>"
    And the patient opens the Easy Booking "Team" tab
    And the patient opens the staff panel in "<Staff>"
    Then the staff panel shows the staff details in "<Staff>"
    And the patient closes the staff panel and the Team list is shown again in "<Staff>"

    Examples:
      | Staff             |
      | &EB_STAFF_SEARCH& |


  # HP-EB-02.01 | Registered patient | Easy Booking through Sign In | Rule A (Pay at Health Centre)
  # Precondition (Excel): Registered MMH patient
  # Books a real appointment (first free slot of the provider) on UAT.
  @WEB @EASY_BOOKING @New_Happy_Path @HP-EB-02.01
  Scenario Template: HP-EB-02.01 - Easy Booking through Sign In with Pay at Health Centre - Easy Booking Module

    Given the patient opens the Easy Booking practice search signed out "&EB_URL&"
    When the patient searches Easy Booking for the location in "<Booking>"
    And the patient clicks Book Now for the location in "<Booking>"
    And the patient enters the Easy Booking appointment details in "<Booking>"
    And the patient selects the provider and the first available slot in "<Booking>"
    And the patient continues the Easy Booking and answers "No" to pre-screening
    Then the Easy Booking summary shows the selected slot in "<Booking>"
    When the patient answers "Yes" to the Easy Booking question "Have we seen you at this clinic previously?"
    And the patient answers "Yes" to the Easy Booking question "Do you have a Manage My Health account?"
    And the patient signs in to complete the Easy Booking with "&EMAIL&" and "&PASSWORD&"
    Then the Easy Booking payment page shows the selected slot in "<Booking>"
    When the patient selects the payment option and books the appointment in "<Booking>"
    Then the booked appointment is listed in Upcoming Appointments for "<Booking>"
    And the Notifications panel lists the booking notification "&EB_BOOKING_NOTIFICATION&"

    Examples:
      | Booking             |
      | &EB_BOOKING_RULE_A& |


  # HP-EB-02.02 | Registered patient | Easy Booking through Sign In | Service-based (Minutes)
  # Precondition (Excel): Registered MMH patient
  # Same flow as HP-EB-02.01; the service duration in minutes is checked on the summary and payment pages.
  # Books a real appointment (first free slot of the provider) on UAT.
  @WEB @EASY_BOOKING  @New_Happy_Path @HP-EB-02.02
  Scenario Template: HP-EB-02.02 - Easy Booking through Sign In for a service booked in minutes - Easy Booking Module

    Given the patient opens the Easy Booking practice search signed out "&EB_URL&"
    When the patient searches Easy Booking for the location in "<Booking>"
    And the patient clicks Book Now for the location in "<Booking>"
    And the patient enters the Easy Booking appointment details in "<Booking>"
    And the patient selects the provider and the first available slot in "<Booking>"
    And the patient continues the Easy Booking and answers "No" to pre-screening
    Then the Easy Booking summary shows the selected slot in "<Booking>"
    When the patient answers "Yes" to the Easy Booking question "Have we seen you at this clinic previously?"
    And the patient answers "Yes" to the Easy Booking question "Do you have a Manage My Health account?"
    And the patient signs in to complete the Easy Booking with "&EMAIL&" and "&PASSWORD&"
    Then the Easy Booking payment page shows the selected slot in "<Booking>"
    When the patient selects the payment option and books the appointment in "<Booking>"
    Then the booked appointment is listed in Upcoming Appointments for "<Booking>"
    And the Notifications panel lists the booking notification "&EB_BOOKING_NOTIFICATION&"

    Examples:
      | Booking                     |
      | &EB_BOOKING_SERVICE_MINUTES& |


  # HP-EB-03.02 | Sign Up | Easy Booking through Sign Up | Already registered account
  # Precondition (Excel): Patient without an MMH account (here: the email entered on Sign Up is already registered)
  # Books a real appointment (first free slot of the provider) on UAT.
  @WEB @EASY_BOOKING @HAPPY_PATH @PATIENT_EASY_BOOKING @HP_EB_03_02 @New_Happy_Path @HP-EB-03.02
  Scenario Template: HP-EB-03.02 - Easy Booking through Sign Up with an already registered email - Easy Booking Module

    Given the patient opens the Easy Booking practice search signed out "&EB_URL&"
    When the patient searches Easy Booking for the location in "<Booking>"
    And the patient clicks Book Now for the location in "<Booking>"
    And the patient enters the Easy Booking appointment details in "<Booking>"
    And the patient selects the provider and the first available slot in "<Booking>"
    And the patient continues the Easy Booking and answers "No" to pre-screening
    Then the Easy Booking summary shows the selected slot in "<Booking>"
    When the patient answers "Yes" to the Easy Booking question "Have we seen you at this clinic previously?"
    And the patient answers "No" to the Easy Booking question "Do you have a Manage My Health account?"
    And the patient enters the registered email "&EB_EMAIL&" on Easy Booking Sign Up
    Then Easy Booking Sign Up shows that the email already exists
    When the patient clicks Sign In on the email already exists message
    And the patient signs in to complete the Easy Booking with "&EMAIL&" and "&PASSWORD&"
    Then the Easy Booking payment page shows the selected slot in "<Booking>"
    When the patient selects the payment option and books the appointment in "<Booking>"
    Then the booked appointment is listed in Upcoming Appointments for "<Booking>"

    Examples:
      | Booking              |
      | &EB_BOOKING_SIGN_UP& |
