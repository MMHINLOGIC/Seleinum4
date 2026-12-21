Feature: Block Appointments for Provider


  @WEB @PROVIDER_HAPPY_PATH @BLOCK_PROVIDER_APPOINTMENTS
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @BLOCK_PROVIDER_APPOINTMENTS
  Scenario Template: Prep- Canceling all the appointments

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" Future Appointments page
    And I canceling all the available appointments

    Examples:
      | Appointment           |
      | Upcoming Appointments |

  @WEB @PROVIDER_HAPPY_PATH @BLOCK_PROVIDER_APPOINTMENTS
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @BLOCK_PROVIDER_APPOINTMENTS @PP-APC-04.01 @PP-APC-04.03
  Scenario Template:S1-Provider blocks online appointments of a provider for a period

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    Then I block online appointments in APC Block Appointments for Provider "<Block_Details>" and see the setting saved message

    Examples:
      | Block_Details                                                                              |
      | Automation1_HC1;Automation1_Loc1;Bruce Wayne;10:00 AM;10:15 AM;AFTER_THREE_DAYS;AFTER_THREE_DAYS |

  @WEB @PROVIDER_HAPPY_PATH @BLOCK_PROVIDER_APPOINTMENTS
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @BLOCK_PROVIDER_APPOINTMENTS @PP-APC-04.01
  Scenario Template:S1-Blocked period - verify the provider slot inside the block is not offered on Book Appointment

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    When I fill the APC patient booking form up to the date "<Appointment_Details>"
    Then the APC patient booking slot "<Blocked_Slot_Time>" is not displayed

    Examples:
      | Appointment_Details                                                                          | Blocked_Slot_Time |
      | &APC_BLOCK_PROVIDER_VISIT_APPOINTMENT&                                                         | 10:00 AM          |

  @WEB @PROVIDER_HAPPY_PATH @BLOCK_PROVIDER_APPOINTMENTS @PP-APC-04.03
  Scenario Template:S1-Block end time - verify the provider slots after the block end time are offered

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    When I fill the APC patient booking form up to the date "<Appointment_Details>"
    Then the APC patient booking slot "<Slot_After_Block_End>" is displayed

    Examples:
      | Appointment_Details                                                                          | Slot_After_Block_End         |
      | &APC_BLOCK_PROVIDER_VISIT_APPOINTMENT&                                                         | &APC_SLOT_AFTER_BLOCK_END&   |

  @WEB @PROVIDER_HAPPY_PATH @BLOCK_PROVIDER_APPOINTMENTS
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @BLOCK_PROVIDER_APPOINTMENTS @PP-APC-04.02
  Scenario Template:S2-Provider unblocks the provider in the Blocked Appointments grid

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    Then I unblock the provider in the APC Blocked Appointments grid "<Unblock_Details>"

    Examples:
      | Unblock_Details                              |
      | Automation1_HC1;Bruce Wayne;AFTER_THREE_DAYS |

  @WEB @PROVIDER_HAPPY_PATH @BLOCK_PROVIDER_APPOINTMENTS
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @BLOCK_PROVIDER_APPOINTMENTS @PP-APC-04.02
  Scenario Template:S2-Unblocked - verify the provider slot is offered again on Book Appointment

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    When I fill the APC patient booking form up to the date "<Appointment_Details>"
    Then the APC patient booking slot "<Unblocked_Slot_Time>" is displayed

    Examples:
      | Appointment_Details                                                                          | Unblocked_Slot_Time |
      | &APC_BLOCK_PROVIDER_VISIT_APPOINTMENT&                                                         | 10:00 AM            |
