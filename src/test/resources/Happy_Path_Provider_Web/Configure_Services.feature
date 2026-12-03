@WEB @CONFIGURE_SERVICES
Feature: Configure Services - Service Based Appointments
  # Source: MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx, sheet
  # "Happy Path Checklist", rows 150-162, testcase IDs PP-SVC-01.01 to
  # PP-SVC-01.13. Stage: 8. Service-Based Appointments. Module: Configure
  # Services. Batch: svc01a (docs/migration/batches/svc01a/assignment.json).
  # Preconditions: Admin provider signed in to the automation ALEX
  # service-based practice.
  # Integration: ALEX, PMS, Patient Portal. Patient link: HP-APT-06 - the
  # patient-side "Book Appointment -> Services tab" verification of every
  # configured option is the linked HP-APT-06 flow owned by batch svc02
  # (Service_Booking_E2E); these scenarios assert the provider-side
  # persisted configuration on the Configure Services page.
  # Live boundary: the toggle, category, service and save steps below
  # mutate live practice configuration. Authored only; execute solely
  # against the automation practice in an authorized run.
  # Locators: convention-based (Angular Material), pending live
  # certification (see docs/migration/batches/svc01a/REPORT.md).

  Background: Provider login
    Given As a user Iam on Provider login and I enter "&EMAIL&" and "&PASSWORD&" for Provider

  @PP_SVC_01_01
  Scenario: PP-SVC-01.01 - Enable Service Based Appointments toggle
    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    When I enable the Service Based Appointments toggle and click Save
    Then I click Configure Services and the Configure Services page should be displayed

  @PP_SVC_01_02
  Scenario: PP-SVC-01.02 - Add service category
    Given As a Provider I am on HomePage and navigate to Configure Services page
    When I add the service category "&SVC01_02_CATEGORY_NAME&"
    Then I should see the service category "&SVC01_02_CATEGORY_NAME&" saved on the Configure Services page

  @PP_SVC_01_03
  Scenario: PP-SVC-01.03 - Set category visible to patients
    Given As a Provider I am on HomePage and navigate to Configure Services page
    When I add the service category "&SVC01_03_CATEGORY_NAME&" and set it visible to patients
    Then I should see the service category "&SVC01_03_CATEGORY_NAME&" saved as visible to patients on the Configure Services page

  @PP_SVC_01_04
  Scenario: PP-SVC-01.04 - Create service with name, subtitle, description, icon and duration
    Given As a Provider I am on HomePage and navigate to Configure Services page
    When I create the service with the details "&SVC01_04_CREATE_SERVICE_DATA&"
    Then I should see the service created with the details "&SVC01_04_CREATE_SERVICE_DATA&" on the Configure Services page

  Scenario Outline: PP-SVC-01.05 to PP-SVC-01.08 - Configure service consultation mode
    Given As a Provider I am on HomePage and navigate to Configure Services page
    When I create the service with the consultation mode "<Consultation_Mode_Data>"
    Then I should see the consultation mode saved for the service "<Consultation_Mode_Data>"

    # PP-SVC-01.05 - Consultation mode: Visit (expected: Visit offered for the service).
    @PP_SVC_01_05
    Examples: PP-SVC-01.05 Visit
      | Consultation_Mode_Data             |
      | &SVC01_05_CONSULTATION_MODE_VISIT& |

    # PP-SVC-01.06 - Consultation mode: Phone (expected: Phone offered).
    @PP_SVC_01_06
    Examples: PP-SVC-01.06 Phone
      | Consultation_Mode_Data              |
      | &SVC01_06_CONSULTATION_MODE_PHONE& |

    # PP-SVC-01.07 - Consultation mode: Video (expected: Video offered).
    @PP_SVC_01_07
    Examples: PP-SVC-01.07 Video
      | Consultation_Mode_Data               |
      | &SVC01_07_CONSULTATION_MODE_VIDEO& |

    # PP-SVC-01.08 - Consultation mode: All - Visit, Video and Phone
    # (expected: patient sees Visit, Video and Phone for the service).
    @PP_SVC_01_08
    Examples: PP-SVC-01.08 All
      | Consultation_Mode_Data            |
      | &SVC01_08_CONSULTATION_MODE_ALL& |

  Scenario Outline: PP-SVC-01.09 to PP-SVC-01.13 - Configure service booking route
    Given As a Provider I am on HomePage and navigate to Configure Services page
    When I create the service with the booking route "<Booking_Route_Data>"
    Then I should see the booking route saved for the service "<Booking_Route_Data>"

    # PP-SVC-01.09 - Booking route: My Usual Provider (expected: route offered to patient).
    @PP_SVC_01_09
    Examples: PP-SVC-01.09 My Usual Provider
      | Booking_Route_Data                       |
      | &SVC01_09_BOOKING_ROUTE_MY_USUAL_PROVIDER& |

    # PP-SVC-01.10 - Booking route: By Provider (expected: route offered).
    @PP_SVC_01_10
    Examples: PP-SVC-01.10 By Provider
      | Booking_Route_Data                 |
      | &SVC01_10_BOOKING_ROUTE_BY_PROVIDER& |

    # PP-SVC-01.11 - Booking route: Earliest Available (expected: route offered).
    @PP_SVC_01_11
    Examples: PP-SVC-01.11 Earliest Available
      | Booking_Route_Data                         |
      | &SVC01_11_BOOKING_ROUTE_EARLIEST_AVAILABLE& |

    # PP-SVC-01.12 - Booking route: By Location (expected: route offered).
    @PP_SVC_01_12
    Examples: PP-SVC-01.12 By Location
      | Booking_Route_Data                   |
      | &SVC01_12_BOOKING_ROUTE_BY_LOCATION& |

    # PP-SVC-01.13 - Booking route: Usual Location (expected: usual-location option offered).
    @PP_SVC_01_13
    Examples: PP-SVC-01.13 Usual Location
      | Booking_Route_Data                    |
      | &SVC01_13_BOOKING_ROUTE_USUAL_LOCATION& |
