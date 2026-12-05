Feature: Pre-Screening Settings


  @WEB @PROVIDER_HAPPY_PATH @PRE_SCREENING_SETTINGS
  Scenario Template:S1-Enable Pre-Screening Covid PopUp Settings in Provider
    Given As a Provider I am on HomePage and navigate to  Pre-Screening Settings
    And I click Systems Menu and I navigating to Pre-Screening Settings page
    And I click Edit button to select "<Health_Centre>" and "<Location>" and Enable Appointment Pre-Screening Popup
    When As a user I am on HomePage and navigate to Book Appointment Page in Appointments
    And I navigate to Appointments Menu and I click the Book Appointment
    Then I select "<Health_Centre>" and "<Location>" and verify the Covid Pre-Screening popup is Undisplayed


    Examples:
      | Health_Centre                 | Location        |
      | &PRE_SCREENING_HEALTH_CENTRE& | &PRE_SCREENING& |

  @WEB @PROVIDER_HAPPY_PATH @PRE_SCREENING_SETTINGS
  Scenario Template:S2-Disable Pre-Screening Covid PopUp Settings in Provider

    Given As a Provider I am on HomePage and navigate to  Pre-Screening Settings
    And I click Systems Menu and I navigating to Pre-Screening Settings page
    And I click Edit button to select "<Health_Centre>" and "<Location>" and Disable Appointment Pre-Screening Popup
    When As a user I am on HomePage and navigate to Book Appointment Page in Appointments
    And I navigate to Appointments Menu and I click the Book Appointment
    Then I select "<Health_Centre>" and "<Location>" and verify the Covid Pre-Screening popup is Undisplayed

    Examples:
      | Health_Centre                 | Location        |
      | &PRE_SCREENING_HEALTH_CENTRE& | &PRE_SCREENING& |


