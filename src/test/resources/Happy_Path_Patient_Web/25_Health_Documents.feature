Feature: My Health Documents

  @WEB @HEALTH_DOCUMENTS @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH Portal - Health Documents Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |


  # Precondition (Excel): documents added by the provider and by the patient, including an inactive (expired) document.
  @WEB @HEALTH_DOCUMENTS @New_Happy_Path
  Scenario Template: <Test Case ID> - View health documents with the filter <Filter> and download one - Health Documents Module

    Given As a Existing user I am on HomePage and navigate to My Health Documents
    When the patient filters Health Documents by "<Filter>"
    Then the patient can download the first document

    @HP-DOC-01.01
    Examples: All
      | Test Case ID | Filter |
      | HP-DOC-01.01 | All    |

    @HP-DOC-01.02
    Examples: Health facility docs
      | Test Case ID | Filter               |
      | HP-DOC-01.02 | Health facility docs |

    @HP-DOC-01.03
    Examples: My docs
      | Test Case ID | Filter  |
      | HP-DOC-01.03 | My docs |

    @HP-DOC-01.04
    Examples: Inactive docs
      | Test Case ID | Filter        |
      | HP-DOC-01.04 | Inactive docs |
