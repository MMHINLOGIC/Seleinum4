Feature: Patient Profile

  @WEB  @PROFILE  @New_Happy_Path1
  Scenario Template: S1- User Successfully logs in to the beta v2 Portal See the Profile

    Given As a user I am on beta MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address       | Password               |
      | &EMAIL_FOR_PROFILE& | &PASSWORD_FOR_PROFILE& |

#    Note: {
#    388:Login as Existing patient & view/click on My Profile on right top
#    389:Navigate to profile & click on Change password - Enter current password, new password & confirm new password & click on change
#    These test Case Covered The Scenario NO: S1
#  }
  @WEB @PROFILE  @New_Happy_Path1 @HP-ACC-02.01
  Scenario Template: S1- Existing Patient change the password Profile Page

    Given As a Existing user I am on HomePage and I navigate to change password in the My Profile
    And I enter the "<Current Password>" and New "<Password>"
    When I click Update Button
    Then I should see the Password changed Success Popup
#    And I log out from Patient Portal

    Examples:
      | Current Password       | Password                   |
      | &PASSWORD_FOR_PROFILE& | &NEW_PASSWORD_FOR_PROFILE& |

  @WEB @PROFILE  @New_Happy_Path1 @HP-ACC-02.01
  Scenario Template: S1- Existing Patient Login with new password Profile Page

    Given As a user I am on beta MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address       | Password               |
      | &EMAIL_FOR_PROFILE& | &PASSWORD_FOR_PROFILE& |


  @WEB @PROFILE  @New_Happy_Path
  Scenario Template: S1- Patient User Successfully logs in to the beta v2 Portal See Profile Page

    Given As a user I am on beta MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |


#    Note: {
#    391:Navigate to profile & click on Change address - Enter New address details accordingly & click on update
#    These test Case Covered The Scenario NO: S2
#  }
  @WEB @PROFILE  @New_Happy_Path @HP-ACC-02.04
  Scenario Template: S2- Existing Patient change the Address - Profile Module

    Given As a Existing user I am on HomePage and I navigate to change address in the My Profile
    And I enter the New "<Address>"
    When I click Update Button
    Then I should see the Address changed Success Popup
    And I verify the New "<Address>"
    Examples:
      | Address               |
      | &ADDRESS_FOR_PROFILE& |


#    Note: {
#    392:Navigate to profile & click on Change phone number - Enter New phone number details accordingly & click on update#    These test Case Covered The Scenario NO: S3
#    394:Navigate to profile & click on View Profile - View profile tab is displayed
#    396:Navigate to profile & click on View Profile - & click on My Health Centre
#    398:Navigate to profile & click on View Profile - & click on My Subscription
#    400:Navigate to profile & click on View Profile - & click on Access Information
#    These test Case Covered The Scenario NO: S3
#  }
  @WEB @PROFILE  @New_Happy_Path @HP-ACC-02.05 @HP-ACC-03.01 @HP-ACC-03.03
  Scenario Template: S3- Existing Patient change the Phone Number - Profile Module

    Given As a Existing user I am on HomePage and I navigate to change Phone number in the My Profile
    And I enter the New Phone "<Number>"
    When I click Update Button
    Then I should see the Phone number changed Success Popup
    And I navigate to Profile and I see View Profile tab
    And I navigate to View Profile and I see My Health Centres
    And I navigate to View Profile and I see My Subscriptions
    And I navigate to View Profile and I see Access Information
    Examples:
      | Number                     |
      | &PHONE_NUMBER_FOR_PROFILE& |


#    Note: {
#  403:Navigate to profile & click on View Profile - & click on Emergency Contacts
#  404:Click on add new contact - enter name, phone number & address details & click on Add Contact
#  405:Contact must get added in the Emergency Contact grid
#  These test Case Covered The Scenario NO: S4
#  }

  @WEB @PROFILE  @New_Happy_Path
  Scenario Template: S4- Existing Patient Add the New Emergency Contacts - Profile Module

    Given As a Existing user I am on HomePage and I navigate to Emergency Contacts in the My Profile
    And I click Add New Contact Button
    And I enter the New Emergency Contact"<Details>"
    When I click Add Contact Button and verify the Success Popup
    Then I verify the Added Emergency Contact Details "<In Grid>" view
    And I verify the Added Emergency Contact details In "<In Grid>" And "<More Info>"

    Examples:
      | Details                         | In Grid                                        | More Info                                          |
      | &EMERGENCY_CONTACT_FOR_PROFILE& | &VERIFY_EMERGENCY_CONTACT_FOR_PROFILE_IN_GRID& | &VERIFY_EMERGENCY_CONTACT_FOR_PROFILE_IN_MOREINFO& |


#    Note: {
#  406:Navigate to profile & click on Calendar(Navigate to Calendar)
#  407Calendar view--Day/Week/Month
#  408:General Settings--Date & Time format/Default view/Week start on--Save& Cancel
#  409:Add Category in calendar settings- update Category /Cancel
#  These test Case Covered The Scenario NO: S5
#  }
  @WEB @PROFILE  @New_Happy_Path @HP-ACC-04
  Scenario Template: S5- Existing Patient view the Calendar and calendar setting - Profile Module

    Given As a Existing user I am on HomePage and I navigate to Calendar in the Profile module
    And I view the calendar in the Day,Week and Month view format
    And I navigate to Calendar settings
    And I modify the General calendar settings "<Details>"
    When I click the save button for General Calendar settings and Verify the Success Popup
    Then I navigate to General setting and verify the modified General calendar settings "<Details>"

    Examples:
      | Details                     |
      | &CALENDAR_GENERAL_SETTINGS& |

  @WEB @PROFILE  @New_Happy_Path @HP-ACC-04
  Scenario Template: S5- Existing Patient Add Category in calendar settings- update Category /Cancel - Profile Module

    Given As a Existing user I am on HomePage and I navigate to Calendar in the Profile module
    And I navigate to Calendar settings
    And I add the Categories "<Details>" in the calendar settings
    When I click the Update button for category Calendar settings and Verify the Success Popup
    Then I navigate to categories and verify the Added Category "<Details>"

    Examples:
      | Details                             |
      | &ADD_CATEGORY_FOR_CALENDAR_SETTING& |


#  Note: {
#  410:Add/Edit Event in Calendar
#  411:Delete Event in Calendar
#  These test Case Covered The Scenario NO: S6
#  }
  @WEB @PROFILE  @New_Happy_Path @HP-ACC-04
  Scenario Template: S6- Existing Patient Add Event in calendar and Delete the Event - Profile Module

    Given As a Existing user I am on HomePage and I navigate to Calendar in the Profile module
    And I open the event page in the calendar
    And I enter the Event "<Details>" in the calendar
    When I click the Event save button
    Then I verify the created event "<Details>" in the calendar
    And I Edit the created event "<Details>" in the calendar
    And I click the Event save button
    And I delete the create event "<Details>" in the calendar

    Examples:
      | Details                    |
      | &CREATE_EVENT_IN_CALENDAR& |



# 393:  Navigate to profile & click on My Payment - Enter Health centre, location, from date, to date, or text to search & click on search - All payments details must be displayed in grid
# 395: Click on update profile under view profile tab & update personal details, contact details, additional details & click on save
# 401: click on who accessed my records & grid is displayed





  @WEB @PROFILE  @New_Happy_Path
  Scenario Template: S10- Preparation for Patient Automatic Reply Settings, Login as a Provider user - Profile Module

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address      | Password              |
      | &URL&     | &EMAIL FOR DOCTOR& | &PASSWORD FOR DOCTOR& |

  @WEB @PROFILE  @New_Happy_Path @HP-ACC-03.02
  Scenario Template: S3- Preparation for Profile Access- Profile Module

    Given As a user I am on Doctor portal homepage and Navigate to Search Patient
    And As I enter the Search Patient "<Details>"
    When I Click the Search button and verify result
    Then I navigate to view goals
    And I log out from Doctor Portal
    Examples:
      | Details                      |
      | &PROFILE_ACCESS_INFORMATION& |


  @WEB @PROFILE  @New_Happy_Path
  Scenario Template: S1- User Successfully logs in to the beta v2 Portal - Profile Module

    Given As a user I am on beta MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |


  @WEB @PROFILE  @New_Happy_Path @HP-ACC-03.02 @HP-ACC-03.03
  Scenario Template: S3- Verify for Profile Access - Profile Module

    Given I navigate to View Profile and I see Access Information
    And I verify the provider Access Information of patient "<Details>"
    Examples:
      | Details                     |
      | &VERIFY_ACCESS_INFORMATION& |


  @WEB @PROFILE  @New_Happy_Path @HP-ACC-03.02

  Scenario Template: S3- Update profile and CSC/HUHC card details

    # The previous scenario leaves the patient signed in; log in as the provider first.
    Given As a user Launch the "&URL&"
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD FOR DOCTOR&"
    And I click login button
    And I should see user successfully logs in to the MMH portal
    And As a user I am on Doctor portal homepage and Navigate to Search Patient
    And As I enter the Search Patient "<Details>"
    When I Click the Search button and verify result
    Then I navigate to view goals
    And I log out from Doctor Portal
    Examples:
      | Details                      |
      | &PROFILE_ACCESS_INFORMATION& |

  @WEB @PROFILE @New_Happy_Path @HP-ACC-01
  Scenario Template: HP-ACC-01 - Update profile and check CSC/HUHC card details, changes shown after re-login - Profile Module

    Given As a user I am on Patient Portal login Page and I enter "<Email Address>" and "<Password>" For Beta I should see user successfully logs in to the MMH portal
    When the patient opens View Profile
    And the patient updates the Work Phone with prefix "<Work Phone Prefix>"
    Then the profile card "<Card>" shows the details "<Card Details>"
    When the patient signs out of the portal
    And As a user I am on Patient Portal login Page and I enter "<Email Address>" and "<Password>" For Beta I should see user successfully logs in to the MMH portal
    Then the updated Work Phone is shown on the profile
    Examples:
      | Email Address     | Password   | Work Phone Prefix | Card                    | Card Details                               |
      | &EMAIL_CSC_CARD&  | &PASSWORD& | 09                | Community Services Card | CSCCard;0000010756046008;10/12/26;12/12/27 |
      | &EMAIL_HUHC_CARD& | &PASSWORD& | 09                | High Use Health Card    | HUSCCard Holder;525454;10/12/26;12/12/27   |


  # Changes the email to CHANGE_EMAIL_NEW, logs in with it, then changes it back to CHANGE_EMAIL_USER so the account is reusable.
  # Fill CHANGE_EMAIL_USER / CHANGE_EMAIL_PASSWORD / CHANGE_EMAIL_NEW in testdata sheet 2; both addresses must reach the Email OTP mailbox.
  @WEB @PROFILE @New_Happy_Path @HP-ACC-02.02
  Scenario Template: HP-ACC-02.02 - Change Email Address and log in with the new email - Profile Module

    Given As a user I am on MMH login Page
    And Email OTP is configured
    And I enter "<Email Address>" and "<Password>" on the login page
    And I sign in, complete the verification code and choose "ASK FOR A CODE EVERY TIME"
    When the patient changes the email address to "<New Email Address>" using password "<Password>"
    And the patient signs out of the portal
    Then As a user I am on MMH login Page
    And I enter "<New Email Address>" and "<Password>" on the login page
    And I sign in, complete the verification code and choose "ASK FOR A CODE EVERY TIME"
    And the patient changes the email address to "<Email Address>" using password "<Password>"
    Examples:
      | Email Address       | Password                | New Email Address  |
      | &CHANGE_EMAIL_USER& | &CHANGE_EMAIL_PASSWORD& | &CHANGE_EMAIL_NEW& |




