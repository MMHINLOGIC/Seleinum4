Feature: Referral Hub

  # Group SVC: PP-REF-01.01 / PP-REF-02.01 / PP-REF-03.01
  # The referral is submitted from the PMS (desktop), which cannot be automated in the web portal.
  # Precondition: a referral for the patient in the Examples was submitted from the PMS before the run.
  # These scenarios automate the Referral Hub admin part only.
  # MANUAL (25-Dec-2026, user decision): all Referral Hub scenarios (PP-REF-01.01, 02.01, 03.01) are run manually - commented out.

  # @WEB @PROVIDER_HAPPY_PATH @REFERRAL_HUB @PP-REF-01.01
  # Scenario Template:S1-Quitline Referral Hub admin sees and downloads the PMS submitted referral

    # Given the provider is on the MMH login page with a cleared browser session
    # When the provider enters "<Admin_Email>" and "<Admin_Password>" on the provider login page
    # Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    # When I open the Referral Hub New Referrals
    # Then I should see the PMS submitted referral "<Referral_Patient>" under Referral Hub New Referrals
    # And I download the Referral Hub referral "<Referral_Patient>" and the referral PDF is downloaded
    # And I log out of the Provider portal

    # Examples:
      # | Admin_Email                           | Admin_Password                           | Referral_Patient           |
      # | &QUITLINE_REFERRAL_HUB_ADMIN_EMAIL& | &QUITLINE_REFERRAL_HUB_ADMIN_PASSWORD& | &QUITLINE_REFERRAL_PATIENT& |

  # @WEB @PROVIDER_HAPPY_PATH @REFERRAL_HUB @PP-REF-02.01
  # Scenario Template:S2-Pacific Radiology Referral Hub admin sees and downloads the PMS submitted referral

    # Given the provider is on the MMH login page with a cleared browser session
    # When the provider enters "<Admin_Email>" and "<Admin_Password>" on the provider login page
    # Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    # When I open the Referral Hub New Referrals
    # Then I should see the PMS submitted referral "<Referral_Patient>" under Referral Hub New Referrals
    # And I download the Referral Hub referral "<Referral_Patient>" and the referral PDF is downloaded
    # And I log out of the Provider portal

    # Examples:
      # | Admin_Email                                     | Admin_Password                                     | Referral_Patient                     |
      # | &PACIFIC_RADIOLOGY_REFERRAL_HUB_ADMIN_EMAIL& | &PACIFIC_RADIOLOGY_REFERRAL_HUB_ADMIN_PASSWORD& | &PACIFIC_RADIOLOGY_REFERRAL_PATIENT& |

  # @WEB @PROVIDER_HAPPY_PATH @REFERRAL_HUB @PP-REF-03.01
  # Scenario Template:S3-Referral Hub admin acknowledges a referral and filters the Acknowledged Referrals

    # Given the provider is on the MMH login page with a cleared browser session
    # When the provider enters "<Admin_Email>" and "<Admin_Password>" on the provider login page
    # Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    # And I open the Referral Hub New Referrals
    # When I click Edit on the Referral Hub referral "<Referral_Patient>"
    # And I tick Acknowledge Referral and click Acknowledge then I see the Referral Hub success toaster
    # And I open the Referral Hub Acknowledged Referrals
    # And I filter the Referral Hub Acknowledged Referrals by "<Referral_Patient>" and click Search
    # Then I should see the Referral Hub Acknowledged Referrals matching "<Referral_Patient>" with the columns "<Columns>"
    # And I clear the Referral Hub Acknowledged Referrals filter and the results are reset
    # And I log out of the Provider portal

    # Examples:
      # | Admin_Email                           | Admin_Password                           | Referral_Patient           | Columns                                      |
      # | &QUITLINE_REFERRAL_HUB_ADMIN_EMAIL& | &QUITLINE_REFERRAL_HUB_ADMIN_PASSWORD& | &QUITLINE_REFERRAL_PATIENT& | Patient Name;NHI;Referred By;Referral Date |
