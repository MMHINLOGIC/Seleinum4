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
    Given As a user I am on MMH login Page
    And I enter "&ALEX_PROVIDER_EMAIL&" and "&ALEX_PROVIDER_PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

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

  @PP_SVC_01_14
  Scenario: PP-SVC-01.14 - Configure service fees for registered, casual, weekend and after hours
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC01_14_CATEGORY_NAME&"
    And I create the service with the details "&SVC01_14_SERVICE_DATA&"
    When I configure the service fees "&SVC01_14_SERVICE_DATA&"
    Then I should see the service fees saved as "&SVC01_14_SERVICE_DATA&" on the Configure Services page

  @PP_SVC_01_15
  Scenario: PP-SVC-01.15 - Enable Favourite Service for a service
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC01_15_CATEGORY_NAME&"
    And I create the service with the details "&SVC01_15_SERVICE_DATA&"
    When I enable the Favourite Service toggle for the service "&SVC01_15_SERVICE_DATA&"
    Then I should see the Favourite Service enabled for the service "&SVC01_15_SERVICE_DATA&"

  @PP_SVC_01_16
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

  @PP_SVC_01_17
  Scenario: PP-SVC-01.17 - Clone a service
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC01_17_CATEGORY_NAME&"
    And I create the service with the details "&SVC01_17_SERVICE_DATA&"
    When I clone the service "&SVC01_17_SERVICE_DATA&"
    Then I should see the cloned service displayed as per the existing service "&SVC01_17_SERVICE_DATA&"

  @PP_SVC_01_18
  Scenario: PP-SVC-01.18 - Edit service and service category
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC01_18_CATEGORY_NAME&"
    And I create the service with the details "&SVC01_18_CREATE_SERVICE_DATA&"
    When I edit the service "&SVC01_18_CREATE_SERVICE_DATA&" with the updated details "&SVC01_18_EDIT_SERVICE_DATA&"
    And I edit the service category "&SVC01_18_CATEGORY_NAME&" to "&SVC01_18_CATEGORY_NEW_NAME&"
    Then I should see the service "&SVC01_18_EDIT_SERVICE_DATA&" updated on the Configure Services page
    And I should see the service category "&SVC01_18_CATEGORY_NEW_NAME&" saved on the Configure Services page

  @PP_SVC_01_19
  Scenario: PP-SVC-01.19 - Delete service
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC01_19_CATEGORY_NAME&"
    And I create the service with the details "&SVC01_19_SERVICE_DATA&"
    When I delete the service "&SVC01_19_SERVICE_DATA&"
    Then the service "&SVC01_19_SERVICE_DATA&" should not be displayed on the Configure Services page

  @PP_SVC_01_20
  Scenario: PP-SVC-01.20 - Delete category
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC01_20_CATEGORY_NAME&"
    When I delete the service category "&SVC01_20_CATEGORY_NAME&"
    Then the service category "&SVC01_20_CATEGORY_NAME&" should not be displayed on the Configure Services page

  @PP_SVC_01_21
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
  Scenario Outline: PP-SVC-01.22 to PP-SVC-01.23 - Configure service duration as slot or minutes based
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "<Category_Name>"
    And I create the service with the details "<Service_Data>"
    When I configure the service duration type "<Service_Data>"
    Then I should see the duration type saved for the service "<Service_Data>"

    # PP-SVC-01.22 - Slot based duration (expected: the booking flow for
    # the service follows the slot based configuration).
    @PP_SVC_01_22
    Examples: PP-SVC-01.22 Slot
      | Category_Name | Service_Data |
      | &SVC01_22_CATEGORY_NAME& | &SVC01_22_SERVICE_DATA& |

    # PP-SVC-01.23 - Minutes based duration (expected: the booking flow
    # for the service follows the minutes based configuration).
    @PP_SVC_01_23
    Examples: PP-SVC-01.23 Minutes
      | Category_Name | Service_Data |
      | &SVC01_23_CATEGORY_NAME& | &SVC01_23_SERVICE_DATA& |

  @PP_SVC_01_24
  Scenario: PP-SVC-01.24 - Select service providers for the service location
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC01_24_CATEGORY_NAME&"
    And I create the service with the details "&SVC01_24_SERVICE_DATA&"
    When I select the providers for the service "&SVC01_24_SERVICE_DATA&"
    Then I should see the service providers saved for the service "&SVC01_24_SERVICE_DATA&"

  @PP_SVC_01_25
  Scenario: PP-SVC-01.25 - Select service locations
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC01_25_CATEGORY_NAME&"
    And I create the service with the details "&SVC01_25_SERVICE_DATA&"
    When I select the locations for the service "&SVC01_25_SERVICE_DATA&"
    Then I should see the service locations saved for the service "&SVC01_25_SERVICE_DATA&"

  @PP_SVC_01_26
  Scenario: PP-SVC-01.26 - Enable service
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC01_26_CATEGORY_NAME&"
    And I create the service with the details "&SVC01_26_SERVICE_DATA&"
    When I enable the service "&SVC01_26_SERVICE_DATA&"
    Then I should see the service "&SVC01_26_SERVICE_DATA&" enabled on the Configure Services page
