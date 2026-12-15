
Feature: Configure Services - Service Based Appointments

  @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When the ALEX provider clicks Sign In and enters the verification code "<OTP>"
    Then the provider Dashboard page is displayed
    Examples:
      | Email Address         | Password                 | OTP                 |
      | &ALEX_PROVIDER_EMAIL& | &ALEX_PROVIDER_PASSWORD& | &ALEX_PROVIDER_OTP& |

  # Clean-up (15/12/26): before the PP-SVC-01 scenarios create their fixtures, delete the services left by
  # earlier runs (first the services, including "Click to configure service_<id>" placeholders, then the
  # categories). Only names starting with "Automation_SVC01" are touched.
  @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP_SVC_01_CLEANUP
  Scenario: PP-SVC-01 Clean-up - Delete Automation_SVC01 services and categories
    Given As a Provider I am on HomePage and navigate to Configure Services page
    When I delete all the services starting with "Automation_SVC01" on the Configure Services page
    And I delete all the service categories starting with "Automation_SVC01" on the Configure Services page
    Then no service or service category starting with "Automation_SVC01" should be displayed on the Configure Services page
    When I delete all the services starting with "Automation_SVC02" on the Configure Services page
    And I delete all the service categories starting with "Automation_SVC02" on the Configure Services page
    Then no service or service category starting with "Automation_SVC02" should be displayed on the Configure Services page

  @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP-SVC-01.01
  Scenario: PP-SVC-01.01 - Enable Service Based Appointments toggle
    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    When I enable the Service Based Appointments toggle and click Save
    Then I click Configure Services and the Configure Services page should be displayed

  @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP-SVC-01.02
  Scenario: PP-SVC-01.02 - Add service category
    Given As a Provider I am on HomePage and navigate to Configure Services page
    When I add the service category "&SVC01_02_CATEGORY_NAME&"
    Then I should see the service category "&SVC01_02_CATEGORY_NAME&" saved on the Configure Services page

  @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP-SVC-01.03
  Scenario: PP-SVC-01.03 - Set category visible to patients
    Given As a Provider I am on HomePage and navigate to Configure Services page
    When I add the service category "&SVC01_03_CATEGORY_NAME&" and set it visible to patients
    Then I should see the service category "&SVC01_03_CATEGORY_NAME&" saved as visible to patients on the Configure Services page

  @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP-SVC-01.04
  Scenario: PP-SVC-01.04 - Create service with name, subtitle, description, icon and duration
    Given As a Provider I am on HomePage and navigate to Configure Services page
    When I create the service with the details "&SVC01_04_CREATE_SERVICE_DATA&"
    Then I should see the service created with the details "&SVC01_04_CREATE_SERVICE_DATA&" on the Configure Services page

  @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH
  Scenario Outline: PP-SVC-01.05 to PP-SVC-01.08 - Configure service consultation mode
    Given As a Provider I am on HomePage and navigate to Configure Services page
    When I create the service with the consultation mode "<Consultation_Mode_Data>"
    Then I should see the consultation mode saved for the service "<Consultation_Mode_Data>"

    # PP-SVC-01.05 - Consultation mode: Visit (expected: Visit offered for the service).
    @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP_SVC_01_05 @PP-SVC-01.05
    Examples: PP-SVC-01.05 Visit
      | Consultation_Mode_Data             |
      | &SVC01_05_CONSULTATION_MODE_VISIT& |

    # PP-SVC-01.06 - Consultation mode: Phone (expected: Phone offered).
    @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP_SVC_01_06 @PP-SVC-01.06
    Examples: PP-SVC-01.06 Phone
      | Consultation_Mode_Data              |
      | &SVC01_06_CONSULTATION_MODE_PHONE& |

    # PP-SVC-01.07 - Consultation mode: Video (expected: Video offered).
    @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP_SVC_01_07 @PP-SVC-01.07
    Examples: PP-SVC-01.07 Video
      | Consultation_Mode_Data               |
      | &SVC01_07_CONSULTATION_MODE_VIDEO& |

    # PP-SVC-01.08 - Consultation mode: All - Visit, Video and Phone
    # (expected: patient sees Visit, Video and Phone for the service).
    @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP_SVC_01_08 @PP-SVC-01.08
    Examples: PP-SVC-01.08 All
      | Consultation_Mode_Data            |
      | &SVC01_08_CONSULTATION_MODE_ALL& |

  @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH
  Scenario Outline: PP-SVC-01.09 to PP-SVC-01.13 - Configure service booking route
    Given As a Provider I am on HomePage and navigate to Configure Services page
    When I create the service with the booking route "<Booking_Route_Data>"
    Then I should see the booking route saved for the service "<Booking_Route_Data>"

    # PP-SVC-01.09 - Booking route: My Usual Provider (expected: route offered to patient).
    @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP_SVC_01_09 @PP-SVC-01.09
    Examples: PP-SVC-01.09 My Usual Provider
      | Booking_Route_Data                       |
      | &SVC01_09_BOOKING_ROUTE_MY_USUAL_PROVIDER& |

    # PP-SVC-01.10 - Booking route: By Provider (expected: route offered).
    @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP_SVC_01_10 @PP-SVC-01.10
    Examples: PP-SVC-01.10 By Provider
      | Booking_Route_Data                 |
      | &SVC01_10_BOOKING_ROUTE_BY_PROVIDER& |

    # PP-SVC-01.11 - Booking route: Earliest Available (expected: route offered).
    @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP_SVC_01_11 @PP-SVC-01.11
    Examples: PP-SVC-01.11 Earliest Available
      | Booking_Route_Data                         |
      | &SVC01_11_BOOKING_ROUTE_EARLIEST_AVAILABLE& |

    # PP-SVC-01.12 - Booking route: By Location (expected: route offered).
    @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP_SVC_01_12 @PP-SVC-01.12
    Examples: PP-SVC-01.12 By Location
      | Booking_Route_Data                   |
      | &SVC01_12_BOOKING_ROUTE_BY_LOCATION& |

    # PP-SVC-01.13 - Booking route: Usual Location (expected: usual-location option offered).
    @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP_SVC_01_13 @PP-SVC-01.13
    Examples: PP-SVC-01.13 Usual Location
      | Booking_Route_Data                    |
      | &SVC01_13_BOOKING_ROUTE_USUAL_LOCATION& |

  # ------------------------------------------------------------------
  # Batch svc01b: PP-SVC-01.14 to PP-SVC-01.26, checklist rows 163-175
  # (docs/migration/batches/svc01b/assignment.json). Same coverage
  # decision as svc01a: step 3 of every source row is the patient-side
  # "Book Appointment -> Services tab" verification (patient link
  # HP-APT-06), owned by batch svc02 (Service_Booking_E2E); these
  # scenarios assert the provider-side persisted configuration on the
  # Configure Services page. Every scenario creates its own
  # automation-owned category/service fixture so no scenario depends on
  # another's mutation; deletion targets only automation-owned names and
  # the page object refuses to delete when the exact-match guard finds
  # the target missing or ambiguous. The &SVC01_XX_SERVICE_DATA& keys
  # extend the svc01a create payload: the reused create binding consumes
  # only fields 0..5, the svc01b bindings consume their documented suffix
  # fields (see ConfigureServicesPage).
  # ------------------------------------------------------------------

  @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP_SVC_01_14 @PP-SVC-01.14
  Scenario: PP-SVC-01.14 - Configure service fees for registered, casual, weekend and after hours
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC01_14_CATEGORY_NAME&"
    And I create the service with the details "&SVC01_14_SERVICE_DATA&"
    When I configure the service fees "&SVC01_14_SERVICE_DATA&"
    Then I should see the service fees saved as "&SVC01_14_SERVICE_DATA&" on the Configure Services page

  @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP_SVC_01_15 @PP-SVC-01.15
  Scenario: PP-SVC-01.15 - Enable Favourite Service for a service
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC01_15_CATEGORY_NAME&"
    And I create the service with the details "&SVC01_15_SERVICE_DATA&"
    When I enable the Favourite Service toggle for the service "&SVC01_15_SERVICE_DATA&"
    Then I should see the Favourite Service enabled for the service "&SVC01_15_SERVICE_DATA&"

  @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP_SVC_01_16 @PP-SVC-01.16
  Scenario: PP-SVC-01.16 - Change service and category position with drag and drop
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC01_16_CATEGORY_1_NAME&"
    And I add the service category "&SVC01_16_CATEGORY_2_NAME&"
    And I create the service with the details "&SVC01_16_SERVICE_1_DATA&"
    And I create the service with the details "&SVC01_16_SERVICE_2_DATA&"
    When I drag and drop the service "&SVC01_16_SERVICE_2_DATA&" above the service "&SVC01_16_SERVICE_1_DATA&"
    And I drag and drop the category "&SVC01_16_CATEGORY_2_NAME&" above the category "&SVC01_16_CATEGORY_1_NAME&"
    Then the service "&SVC01_16_SERVICE_2_DATA&" should be displayed above the service "&SVC01_16_SERVICE_1_DATA&"
    And the category "&SVC01_16_CATEGORY_2_NAME&" should be displayed above the category "&SVC01_16_CATEGORY_1_NAME&"

  @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP_SVC_01_17 @PP-SVC-01.17
  Scenario: PP-SVC-01.17 - Clone a service
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC01_17_CATEGORY_NAME&"
    And I create the service with the details "&SVC01_17_SERVICE_DATA&"
    When I clone the service "&SVC01_17_SERVICE_DATA&"
    Then I should see the cloned service displayed as per the existing service "&SVC01_17_SERVICE_DATA&"

  @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP_SVC_01_18 @PP-SVC-01.18
  Scenario: PP-SVC-01.18 - Edit service and service category
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC01_18_CATEGORY_NAME&"
    And I create the service with the details "&SVC01_18_CREATE_SERVICE_DATA&"
    When I edit the service "&SVC01_18_CREATE_SERVICE_DATA&" with the updated details "&SVC01_18_EDIT_SERVICE_DATA&"
    And I edit the service category "&SVC01_18_CATEGORY_NAME&" to "&SVC01_18_CATEGORY_NEW_NAME&"
    Then I should see the service "&SVC01_18_EDIT_SERVICE_DATA&" updated on the Configure Services page
    And I should see the service category "&SVC01_18_CATEGORY_NEW_NAME&" saved on the Configure Services page

  @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP_SVC_01_19 @PP-SVC-01.19
  Scenario: PP-SVC-01.19 - Delete service
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC01_19_CATEGORY_NAME&"
    And I create the service with the details "&SVC01_19_SERVICE_DATA&"
    When I delete the service "&SVC01_19_SERVICE_DATA&"
    Then the service "&SVC01_19_SERVICE_DATA&" should not be displayed on the Configure Services page

  @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP_SVC_01_20 @PP-SVC-01.20
  Scenario: PP-SVC-01.20 - Delete category
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC01_20_CATEGORY_NAME&"
    When I delete the service category "&SVC01_20_CATEGORY_NAME&"
    Then the service category "&SVC01_20_CATEGORY_NAME&" should not be displayed on the Configure Services page

  @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP_SVC_01_21 @PP-SVC-01.21
  Scenario: PP-SVC-01.21 - Copy Pricing from a location to a service
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC01_21_CATEGORY_NAME&"
    And I create the service with the details "&SVC01_21_SERVICE_DATA&"
    When I copy the pricing for the service "&SVC01_21_SERVICE_DATA&"
    Then I should see the copied pricing saved for the service "&SVC01_21_SERVICE_DATA&"

  # PP-SVC-01.22/.23 share identical behavior (open the service, select
  # the duration type, Next, Update service) and an identical
  # provider-side expected result (the duration type persists for the
  # service); only the duration type value differs, hence one Scenario
  # Outline with per-case Examples.
  @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH
  Scenario Outline: PP-SVC-01.22 to PP-SVC-01.23 - Configure service duration as slot or minutes based
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "<Category_Name>"
    And I create the service with the details "<Service_Data>"
    When I configure the service duration type "<Service_Data>"
    Then I should see the duration type saved for the service "<Service_Data>"

    # PP-SVC-01.22 - Slot based duration (expected: the booking flow for
    # the service follows the slot based configuration).
    @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP_SVC_01_22 @PP-SVC-01.22
    Examples: PP-SVC-01.22 Slot
      | Category_Name | Service_Data |
      | &SVC01_22_CATEGORY_NAME& | &SVC01_22_SERVICE_DATA& |

    # PP-SVC-01.23 - Minutes based duration (expected: the booking flow
    # for the service follows the minutes based configuration).
    @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP_SVC_01_23 @PP-SVC-01.23
    Examples: PP-SVC-01.23 Minutes
      | Category_Name | Service_Data |
      | &SVC01_23_CATEGORY_NAME& | &SVC01_23_SERVICE_DATA& |

  @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP_SVC_01_24 @PP-SVC-01.24
  Scenario: PP-SVC-01.24 - Select service providers for the service location
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC01_24_CATEGORY_NAME&"
    And I create the service with the details "&SVC01_24_SERVICE_DATA&"
    When I select the providers for the service "&SVC01_24_SERVICE_DATA&"
    Then I should see the service providers saved for the service "&SVC01_24_SERVICE_DATA&"

  @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP_SVC_01_25 @PP-SVC-01.25
  Scenario: PP-SVC-01.25 - Select service locations
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC01_25_CATEGORY_NAME&"
    And I create the service with the details "&SVC01_25_SERVICE_DATA&"
    When I select the locations for the service "&SVC01_25_SERVICE_DATA&"
    Then I should see the service locations saved for the service "&SVC01_25_SERVICE_DATA&"

  @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP_SVC_01_26 @PP-SVC-01.26
  Scenario: PP-SVC-01.26 - Enable service
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC01_26_CATEGORY_NAME&"
    And I create the service with the details "&SVC01_26_SERVICE_DATA&"
    When I enable the service "&SVC01_26_SERVICE_DATA&"
    Then I should see the service "&SVC01_26_SERVICE_DATA&" enabled on the Configure Services page

  # ------------------------------------------------------------------
  # Group SVC: PP-SVC-02.01 to PP-SVC-02.03 "Service booking end to end"
  # (checklist: Patient Book Appointment -> Services tab -> select service ->
  # route -> slot -> Confirm; Provider My Appointments -> search; expected
  # "Booking created and visible in MMH and PMS").
  # The Background signs in the ALEX admin; these flows use the Automation1
  # practice data contract of batch svc02 (SVC02_* keys, patient
  # ALEX_PATIENT_EMAIL, provider ALEX_PROVIDER_EMAIL with OTP), so each scenario signs the
  # ALEX admin out first. Each scenario creates its own automation-owned
  # category / service fixture. PMS visibility cannot be checked from the web
  # portal (gap); MMH visibility is asserted in the provider My Appointments grid.
  # ------------------------------------------------------------------

  @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP-SVC-02.01
  Scenario: PP-SVC-02.01 - Service booking end to end - Favourite service
    Given the SVC02 service names are unique for this run
    And I log out of the Provider portal
    And As a user I am on MMH login Page
    And I enter "&ALEX_PROVIDER_EMAIL&" and "&ALEX_PROVIDER_PASSWORD&" For Beta
    And the ALEX provider clicks Sign In and enters the verification code "&ALEX_PROVIDER_OTP&"
    And the provider Dashboard page is displayed
    And As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC02_01_CATEGORY_NAME&" and set it visible to patients
    And I create the service with the details "&SVC02_01_SERVICE_DATA&"
    And I enable the Favourite Service toggle for the service "&SVC02_01_SERVICE_DATA&"
    And I should see the Favourite Service enabled for the service "&SVC02_01_SERVICE_DATA&"
    And I enable the service "&SVC02_01_SERVICE_DATA&"
    And I should see the service "&SVC02_01_SERVICE_DATA&" enabled on the Configure Services page
    When As a user Launch the "&URL&"
    And I enter "&ALEX_PATIENT_EMAIL&" and "&ALEX_PASSWORD&" For Beta
    And I click SignIn button
    And I should see user successfully logs in to the MMH portal
    And As a user I am on Patient HomePage
    And I navigate to the "Book Appointment" page
    And the patient books the service based ALEX appointment "&SVC02_01_BOOK_SERVICE_APPOINTMENT&" up to the Confirm step
    And the Confirm step shows the appointment details "&SVC02_01_APPOINTMENT_DETAILS&"
    And the patient accepts the Terms & Conditions and confirms the booking
    And the appointment is confirmed without a payment step
    And the booked appointment is listed under the future tab "&SVC02_01_APPOINTMENT_SUMMARY&"
    Then As a user I am on MMH login Page
    And I enter "&ALEX_PROVIDER_EMAIL&" and "&ALEX_PROVIDER_PASSWORD&" For Beta
    And the ALEX provider clicks Sign In and enters the verification code "&ALEX_PROVIDER_OTP&"
    And As a Provider I am on HomePage and navigate to My Appointment page
    And I should see the booked Alex appointment in My appointments grid "&SVC02_01_MY_APPOINTMENT_SEARCH&"

  @WEB @@CONFIGURE_SERVICES @PROVIDER_HAPPY_PATH @PP-SVC-02.02
  Scenario: PP-SVC-02.02 - Service booking end to end - Categorised service
    Given the SVC02 service names are unique for this run
    And I log out of the Provider portal
    And As a user I am on MMH login Page
    And I enter "&ALEX_PROVIDER_EMAIL&" and "&ALEX_PROVIDER_PASSWORD&" For Beta
    And the ALEX provider clicks Sign In and enters the verification code "&ALEX_PROVIDER_OTP&"
    And the provider Dashboard page is displayed
    And As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC02_02_CATEGORY_NAME&" and set it visible to patients
    And I create the service with the details "&SVC02_02_SERVICE_DATA&"
    And I enable the service "&SVC02_02_SERVICE_DATA&"
    And I should see the service "&SVC02_02_SERVICE_DATA&" enabled on the Configure Services page
    When As a user Launch the "&URL&"
    And I enter "&ALEX_PATIENT_EMAIL&" and "&ALEX_PASSWORD&" For Beta
    And I click SignIn button
    And I should see user successfully logs in to the MMH portal
    And As a user I am on Patient HomePage
    And I navigate to the "Book Appointment" page
    And the patient books the service based ALEX appointment "&SVC02_02_BOOK_SERVICE_APPOINTMENT&" up to the Confirm step
    And the Confirm step shows the appointment details "&SVC02_02_APPOINTMENT_DETAILS&"
    And the patient accepts the Terms & Conditions and confirms the booking
    And the appointment is confirmed without a payment step
    And the booked appointment is listed under the future tab "&SVC02_02_APPOINTMENT_SUMMARY&"
    Then As a user I am on MMH login Page
    And I enter "&ALEX_PROVIDER_EMAIL&" and "&ALEX_PROVIDER_PASSWORD&" For Beta
    And the ALEX provider clicks Sign In and enters the verification code "&ALEX_PROVIDER_OTP&"
    And As a Provider I am on HomePage and navigate to My Appointment page
    And I should see the booked Alex appointment in My appointments grid "&SVC02_02_MY_APPOINTMENT_SEARCH&"

  # KNOWN GAP (UAT 15/12/26): Configure Services has no add-service control outside a category card,
  # so a service without a category cannot be created. Commented out until the portal supports it.
#  @WEB @@CONFIGURE_SERVICES @KNOWN_GAP @PP-SVC-02.03
#  Scenario: PP-SVC-02.03 - Service booking end to end - Service without category
#    Given I log out of the Provider portal
#    And As a user I am on MMH login Page
#    And I enter "&ALEX_PROVIDER_EMAIL&" and "&ALEX_PROVIDER_PASSWORD&" For Beta
#    And the ALEX provider clicks Sign In and enters the verification code "&ALEX_PROVIDER_OTP&"
#    And the provider Dashboard page is displayed
#    And As a Provider I am on HomePage and navigate to Configure Services page
#    And I create the service without a category with the details "&SVC02_03_SERVICE_DATA&"
#    And I should see the service created with the details "&SVC02_03_SERVICE_DATA&" on the Configure Services page
#    And I enable the service "&SVC02_03_SERVICE_DATA&"
#    And I should see the service "&SVC02_03_SERVICE_DATA&" enabled on the Configure Services page
#    When As a user Launch the "&URL&"
#    And I enter "&ALEX_PATIENT_EMAIL&" and "&ALEX_PASSWORD&" For Beta
#    And I click SignIn button
#    And I should see user successfully logs in to the MMH portal
#    And As a user I am on Patient HomePage
#    And I navigate to the "Book Appointment" page
#    And the patient books the service based ALEX appointment "&SVC02_03_BOOK_SERVICE_APPOINTMENT&" up to the Confirm step
#    And the Confirm step shows the appointment details "&SVC02_03_APPOINTMENT_DETAILS&"
#    And the patient accepts the Terms & Conditions and confirms the booking
#    And the appointment is confirmed without a payment step
#    And the booked appointment is listed under the future tab "&SVC02_03_APPOINTMENT_SUMMARY&"
#    Then As a user I am on MMH login Page
#    And I enter "&ALEX_PROVIDER_EMAIL&" and "&ALEX_PROVIDER_PASSWORD&" For Beta
#    And the ALEX provider clicks Sign In and enters the verification code "&ALEX_PROVIDER_OTP&"
#    And As a Provider I am on HomePage and navigate to My Appointment page
#    And I should see View Appointments details in My appointments grid based on the search "&SVC02_03_MY_APPOINTMENT_SEARCH&"
