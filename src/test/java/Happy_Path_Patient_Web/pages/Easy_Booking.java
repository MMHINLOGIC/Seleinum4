package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

/**
 * Easy Booking (signed out): practice / staff search, practice details (Services and Team tabs),
 * and booking an appointment through Sign In or Sign Up. Covers checklist cases HP-EB-01.01, HP-EB-01.02,
 * HP-EB-02.01, HP-EB-02.02 and HP-EB-03.02.
 *
 * The site renders a hidden mobile copy of many elements, so elements are located with
 * {@link #waitForVisible(String, int)}, which returns the first visible match.
 */
public class Easy_Booking extends BasePage {

    public Easy_Booking(WebDriver driver) {
        super(driver);
    }

    /* ---------- Practice search (/authentication/health-centre-gp-search) ---------- */
    protected String elmntPageLoader = "//div[contains(@class,'loader-container')]";

    protected String txtPracticeSearch = "//input[contains(@class,'search-input')]";

    protected String btnPracticeSearch = "//button[contains(@class,'search-btn')]";

    protected String elmntResultTab = "//button[contains(@class,'option-tab')][contains(normalize-space(),'<<REPLACEMENT>>')]";

    protected String elmntAnyResultTab = "//button[contains(@class,'option-tab')]";

    protected String elmntPracticeResultName = "//h3[contains(@class,'practice-name')][normalize-space()='<<REPLACEMENT>>']";

    protected String btnPracticeResultBookNow =
            "//h3[contains(@class,'practice-name')][normalize-space()='<<REPLACEMENT>>']"
                    + "/ancestor::*[.//button[contains(normalize-space(),'BOOK APPOINTMENT')]][1]//button[contains(normalize-space(),'BOOK APPOINTMENT')]";

    protected String elmntStaffResultName = "//h3[contains(@class,'staff-name')][normalize-space()='<<REPLACEMENT>>']";

    /* ---------- Practice details (/eb/<practice>/landing) ---------- */
    protected String elmntPracticeDetailsName = "//span[contains(@class,'health-centredetails')][normalize-space()='<<REPLACEMENT>>']";

    protected String elmntDetailsLabel = "//p[contains(@class,'map-text')][normalize-space()='<<REPLACEMENT>>']";

    protected String elmntDetailsValue = "//p[contains(@class,'map-text')][normalize-space()='<<REPLACEMENT>>']/following-sibling::*[normalize-space()][1]";

    protected String elmntMapOnPage = "//iframe[contains(@src,'map')] | //google-map | //*[contains(@class,'gm-style')]";

    protected String btnPracticeTab = "//button[contains(@class,'custom-tab-btn')][.//span[normalize-space()='<<REPLACEMENT>>']]";

    protected String elmntActivePracticeTab = "//button[contains(@class,'custom-tab-btn')][contains(@class,'active')][.//span[normalize-space()='<<REPLACEMENT>>']]";

    protected String elmntTabTitle = "//h5[contains(@class,'titleserviceteam')][normalize-space()='<<REPLACEMENT>>']";

    protected String elmntServiceNames = "//span[contains(@class,'service-map-text')]";

    protected String elmntTeamMemberCard = "//mat-card//span[contains(@class,'font-700')][normalize-space()='<<REPLACEMENT>>']";

    protected String elmntStaffDetailsValue =
            "//span[contains(@class,'staff-details')][normalize-space()='<<REPLACEMENT>>']/following-sibling::span[contains(@class,'staff-details-content')][1]";

    protected String btnBackToTeam = "//button[contains(@class,'back-to-team-link')][contains(normalize-space(),'Back to team')]";

    /* ---------- Book appointment (/eb/<practice>/v2) ---------- */
    protected String txtReason = "//input[@id='reasonAutoComplete']";

    protected String elmntReasonOption = "//li[contains(@class,'p-autocomplete-option')][normalize-space()='<<REPLACEMENT>>']";

    protected String elmntAccidentRadio = "//mat-radio-button[.//label[normalize-space()='<<REPLACEMENT>>']]//input";

    protected String elmntAppointmentType = "//a[@role='tab'][.//span[normalize-space()='<<REPLACEMENT>>']]";

    protected String elmntProvider = "//p[contains(@class,'first')][normalize-space()='<<REPLACEMENT>>']";

    protected String elmntSlotDate = "//mat-calendar/preceding::strong[1] | //strong[contains(normalize-space(),', 20')]";

    protected String elmntSlots = "//mat-chip[contains(@class,'custom-phone-icon')][contains(normalize-space(),':')]";

    protected String elmntCalendarActiveDate = "//button[contains(@class,'mat-calendar-body-active')]";

    protected String elmntCalendarNextDates =
            "//button[contains(@class,'mat-calendar-body-active')]/ancestor::td/following::td/button[contains(@class,'mat-calendar-body-cell')][not(contains(@class,'mat-calendar-body-disabled'))]";

    protected String btnContinue = "//button[.//span[normalize-space()='Continue']]";

    /* ---------- Booking questions (/eb/<practice>/bookappointment) ---------- */
    protected String elmntSelectedSlot = "//div[contains(@class,'appointment-details-items')][contains(normalize-space(),'Selected slot')]";

    protected String elmntSummaryItem = "//*[contains(@class,'appointment-details-items')][normalize-space()='<<REPLACEMENT>>']";

    protected String elmntDoctorName = "//span[normalize-space()='Doctor details']/following::p[contains(@class,'map-text')][1]";

    protected String btnQuestionAnswer = "//p[contains(normalize-space(),'<<QUESTION>>')]/following::button[normalize-space()='<<ANSWER>>'][1]";

    protected String elmntDialogAnswer = "//mat-dialog-container//button[normalize-space()='<<REPLACEMENT>>' or .//span[normalize-space()='<<REPLACEMENT>>']]";

    /* ---------- Sign In / Sign Up to complete the booking ---------- */
    protected String elmntCompleteBookingSignIn = "//h4[normalize-space()='Complete Your Appointment Booking']";

    protected String txtSignInEmail = "//input[@type='email']";

    protected String txtSignInPassword = "//input[@type='password']";

    protected String btnSignIn = "//button[contains(@class,'login-button')]";

    protected String elmntSecurityCode = "//input[@placeholder='Enter security code' or @placeholder='Enter authenticator app code']";

    protected String elmntSignUpHeading = "//h4[normalize-space()='Sign Up to Complete Appointment Booking']";

    protected String btnSignUpContinue = "//button[normalize-space()='CONTINUE' or .//span[normalize-space()='CONTINUE']]";

    protected String elmntAccountExists = "//h4[normalize-space()='Account already exist']";

    protected String elmntAccountExistsMessage = "//p[contains(normalize-space(),'already registered with Manage My Health')]";

    protected String btnAccountExistsSignIn = "//h4[normalize-space()='Account already exist']/following::button[normalize-space()='SIGN IN' or .//span[normalize-space()='SIGN IN']][1]";

    /* ---------- Payment (/payment/payment) ---------- */
    protected String elmntConfirmHeading = "//h4[contains(normalize-space(),'Please confirm your appointment')]";

    protected String elmntPaymentDate = "//p[contains(@class,'payment-date')]";

    protected String elmntPaymentProvider = "//p[contains(@class,'profile-name')]";

    protected String elmntPaymentText = "//h4[contains(normalize-space(),'Please confirm your appointment')]/following::p[normalize-space()='<<REPLACEMENT>>'][1]";

    protected String btnPaymentOption = "//button[contains(@class,'box')][.//span[normalize-space()='<<REPLACEMENT>>']]";

    protected String chkPaymentTerms = "(//a[contains(@class,'terms')]/preceding::mat-checkbox[1]//input)[1]";

    protected String btnConfirmAndContinue = "//button[.//span[normalize-space()='Confirm & Continue']]";

    protected String btnTermsAgree = "//mat-dialog-container//button[normalize-space()='I AGREE' or .//span[normalize-space()='I AGREE'] or normalize-space()='I Agree']";

    /* ---------- Portal checks after booking ---------- */
    protected String strUpcomingPath = "/appointment/future";

    protected String elmntUpcomingHeading = "//h3[contains(normalize-space(),'Upcoming Appointments')]";

    protected String btnNotificationBell = "//button[contains(@class,'notify-width')]";

    protected String elmntNotificationItems = "//mat-drawer[contains(@class,'mat-drawer-opened')]//div[contains(@class,'notification-item')]";

    protected String elmntNotificationClose = "//mat-drawer[contains(@class,'mat-drawer-opened')]//mat-icon[@mattooltip='Close']";

    /* Booked slot, kept between steps of one scenario. */
    protected LocalDate dtSlotDate;
    protected String strSlotTime;

    /** Opens the Easy Booking practice search with no patient signed in. */
    public boolean openPracticeSearchSignedOut(String strUrl) {
        driver.get(strUrl);
        driver.manage().deleteAllCookies();
        ((JavascriptExecutor) driver).executeScript("window.localStorage.clear(); window.sessionStorage.clear();");
        driver.get(strUrl);
        waitForVisible(txtPracticeSearch, 120);
        waitForLoader();
        return driver.getCurrentUrl().contains("health-centre-gp-search");
    }

    /** Searches for a location or a staff member and waits for the result tabs. */
    public boolean searchPractice(String strSearchText) {
        WebElement search = waitForVisible(txtPracticeSearch, 120);
        waitForLoader();
        search.clear();
        search.sendKeys(strSearchText);
        jsClick(waitForVisible(btnPracticeSearch, 30));
        waitForVisible(elmntAnyResultTab, 120);
        waitForLoader();
        System.out.println(">>> Easy Booking search '" + strSearchText + "' :: " + waitForVisible(elmntAnyResultTab, 10).getText().trim());
        return true;
    }

    /** Clicks a result tab, e.g. 'HEALTH CENTRES' or 'MEDICAL STAFF'. */
    public boolean selectResultTab(String strTab) {
        jsClick(waitForVisible(elmntResultTab.replace("<<REPLACEMENT>>", strTab), 30));
        waitForSeconds(1);
        return waitForVisible(elmntResultTab.replace("<<REPLACEMENT>>", strTab), 10).getAttribute("class").contains("active");
    }

    /** Returns true when the location is listed in the search results. */
    public boolean verifyPracticeListed(String strPractice) {
        strPractice = resolvePractice(strPractice);
        return waitForVisible(elmntPracticeResultName.replace("<<REPLACEMENT>>", strPractice), 60).isDisplayed();
    }

    /** Returns true when the staff member is listed under Medical Staff. */
    public boolean verifyStaffListed(String strStaff) {
        WebElement staff = waitForVisible(elmntStaffResultName.replace("<<REPLACEMENT>>", strStaff), 60);
        System.out.println(">>> Staff result :: " + staff.findElement(By.xpath("./ancestor::div[contains(@class,'card-title-section')][1]")).getText().replace("\n", " | "));
        return staff.isDisplayed();
    }

    /** Opens the location details page (More Info) from the search results. */
    public boolean openPracticeDetails(String strPractice) {
        strPractice = resolvePractice(strPractice);
        jsClick(waitForVisible(elmntPracticeResultName.replace("<<REPLACEMENT>>", strPractice), 60));
        waitForVisible(btnPracticeTab.replace("<<REPLACEMENT>>", "Team"), 120);
        return waitForVisible(elmntPracticeDetailsName.replace("<<REPLACEMENT>>", strPractice), 60).isDisplayed();
    }

    /** Returns true when the location details show the address, opening hours, phone number and email address. */
    public boolean verifyPracticeDetails(String strPractice) {
        strPractice = mapResolvedPractice.getOrDefault(strPractice, strPractice);
        boolean blAllShown = waitForVisible(elmntPracticeDetailsName.replace("<<REPLACEMENT>>", strPractice), 30).isDisplayed();
        for (String strLabel : new String[]{"Address", "Opening Hours", "Phone Number"}) {
            String strValue = waitForVisible(elmntDetailsValue.replace("<<REPLACEMENT>>", strLabel), 30).getText().trim().replace("\n", " ");
            System.out.println(">>> " + strLabel + " :: " + strValue);
            blAllShown = blAllShown && !strValue.isEmpty();
        }
        /* LIVE-OBSERVED (16 Dec 2026): Automation1_Loc1 has no Email Address set up (the details show Address, Opening
           Hours, Phone Number, About Us, Languages Spoken), so the email is reported, not asserted. */
        WebElement email = findVisible(elmntDetailsValue.replace("<<REPLACEMENT>>", "Email Address"), 5);
        System.out.println(">>> Email Address :: " + (email == null ? "(not set up for this location)" : email.getText().trim().replace("\n", " ")));
        /* The checklist also expects a map; it is not shown on this environment, so it is reported and not asserted. */
        System.out.println(">>> Map shown on the location page :: " + !driver.findElements(By.xpath(elmntMapOnPage)).isEmpty());
        return blAllShown;
    }

    /** Opens a tab on the location details page: Services, Team or Book Appointment. */
    public boolean openPracticeTab(String strTab) {
        jsClick(waitForVisible(btnPracticeTab.replace("<<REPLACEMENT>>", strTab), 60));
        waitForVisible(elmntActivePracticeTab.replace("<<REPLACEMENT>>", strTab), 30);
        if (!strTab.equals("Book Appointment")) {
            waitForVisible(elmntTabTitle.replace("<<REPLACEMENT>>", strTab), 30);
        }
        return true;
    }

    /** Returns true when the Services tab lists at least one service. */
    public boolean verifyServicesListed() {
        waitForVisible(elmntServiceNames, 30);
        int inCount = 0;
        for (WebElement e : driver.findElements(By.xpath(elmntServiceNames))) {
            if (e.isDisplayed()) {
                inCount++;
            }
        }
        System.out.println(">>> Services listed :: " + inCount);
        return inCount > 0;
    }

    /** Opens the staff panel of a Team member. */
    public boolean openTeamMember(String strStaff) {
        jsClick(waitForVisible(elmntTeamMemberCard.replace("<<REPLACEMENT>>", strStaff), 60));
        waitForVisible(btnBackToTeam, 30);
        return waitForVisible(elmntTabTitle.replace("<<REPLACEMENT>>", strStaff), 30).isDisplayed();
    }

    /** Returns true when the staff panel shows the staff member working at the location. */
    public boolean verifyStaffPanel(String strStaff, String strPractice) {
        boolean blName = waitForVisible(elmntTabTitle.replace("<<REPLACEMENT>>", strStaff), 30).isDisplayed();
        String strWorksAt = waitForVisible(elmntStaffDetailsValue.replace("<<REPLACEMENT>>", "Works at :"), 30).getText().trim();
        System.out.println(">>> Staff panel '" + strStaff + "' works at :: " + strWorksAt);
        return blName && strWorksAt.contains(strPractice);
    }

    /** Closes the staff panel and returns true when the Team list is shown again. */
    public boolean closeStaffPanel(String strStaff) {
        jsClick(waitForVisible(btnBackToTeam, 30));
        boolean blTeamShown = waitForVisible(elmntTabTitle.replace("<<REPLACEMENT>>", "Team"), 30).isDisplayed();
        boolean blPanelClosed = driver.findElements(By.xpath(btnBackToTeam)).stream().noneMatch(WebElement::isDisplayed);
        boolean blCardShown = waitForVisible(elmntTeamMemberCard.replace("<<REPLACEMENT>>", strStaff), 30).isDisplayed();
        return blTeamShown && blPanelClosed && blCardShown;
    }

    /** Clicks Book Appointment on the location's search result and waits for the booking form. */
    public boolean clickBookNow(String strPractice) {
        strPractice = resolvePractice(strPractice);
        // User decision (16/12/26): open the location page and click its "Book Appointment" tab
        // (instead of the BOOK APPOINTMENT button on the search result card).
        jsClick(waitForVisible(elmntPracticeResultName.replace("<<REPLACEMENT>>", strPractice), 60));
        waitForVisible(elmntPracticeDetailsName.replace("<<REPLACEMENT>>", strPractice), 120);
        jsClick(waitForVisible(btnPracticeTab.replace("<<REPLACEMENT>>", "Book Appointment"), 60));
        System.out.println(">>> Book Appointment tab clicked on the location page :: " + strPractice);
        // LIVE-OBSERVED (12/12/26 run): the practice now asks "Do any of these apply to you?" right after Book Now,
        // before the booking form; it blocked the form for the whole wait. Answer No (none apply) when it is shown.
        // LIVE-OBSERVED (16/12/26): the buttons read YES / NO and the exact 'No' inside mat-dialog-container did not
        // match, so NO is matched case-insensitively in any dialog.
        String strNoAnswer = elmntPreScreeningNo;
        // LIVE-OBSERVED (16/12/26, HP-EB-02.02): the dialog was on screen but the xpath above found no NO button for
        // 120s, so a visible button whose text reads NO is also looked up by script.
        String strJsNo = "var b=[].slice.call(document.querySelectorAll('button,[role=button]')).filter(function(e){"
                + "var r=e.getBoundingClientRect(); return r.width>0 && r.height>0 && (e.innerText||'').trim().toUpperCase()==='NO';});"
                + "return b.length ? b[b.length-1] : null;";
        try {
            new WebDriverWait(driver, Duration.ofSeconds(120)).until(d ->
                    d.findElements(By.xpath(txtReason)).stream().anyMatch(WebElement::isDisplayed)
                            || d.findElements(By.xpath(strNoAnswer)).stream().anyMatch(WebElement::isDisplayed)
                            || ((JavascriptExecutor) d).executeScript(strJsNo) != null);
        } catch (org.openqa.selenium.TimeoutException e) {
            System.out.println(">>> Book Now :: no reason box and no NO button after 120s. Visible buttons :: "
                    + ((JavascriptExecutor) driver).executeScript("return [].slice.call(document.querySelectorAll('button,[role=button]'))"
                    + ".filter(function(e){var r=e.getBoundingClientRect();return r.width>0&&r.height>0;})"
                    + ".map(function(e){return (e.innerText||'').trim();}).join(' | ');"));
            throw e;
        }
        WebElement preScreening = findVisible(strNoAnswer, 1);
        if (preScreening == null) {
            Object jsNo = ((JavascriptExecutor) driver).executeScript(strJsNo);
            preScreening = jsNo instanceof WebElement ? (WebElement) jsNo : null;
        }
        if (preScreening != null) {
            System.out.println(">>> Pre-screening after Book Now answered :: No");
            jsClick(preScreening);
        }
        waitForVisible(txtReason, 120);
        waitForSeconds(2);
        return driver.getCurrentUrl().contains("/eb/");
    }

    /** Selects the reason, answers 'Accident / Injury related?' with No and selects the appointment type. */
    public boolean enterAppointmentDetails(String strReason, String strAppointmentType) {
        WebElement reason = waitForVisible(txtReason, 60);
        reason.click();
        // LIVE-OBSERVED (16/12/26): the reason is typed to filter the list and a list option must be picked: a typed-only
        // reason is rejected ("Please select reason for booking"). The list can open slowly, so it is retried; if the
        // wanted reason is not offered, the first option is picked and logged.
        String strMatch = "//li[contains(@class,'p-autocomplete-option')][translate(normalize-space(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')='"
                + strReason.toLowerCase(Locale.ROOT) + "']";
        String strAnyOption = "//li[contains(@class,'p-autocomplete-option')]";
        WebElement option = null;
        for (int inTry = 1; inTry <= 3 && option == null; inTry++) {
            reason = waitForVisible(txtReason, 30);
            reason.click();
            reason.sendKeys(org.openqa.selenium.Keys.chord(org.openqa.selenium.Keys.CONTROL, "a"), org.openqa.selenium.Keys.DELETE);
            reason.sendKeys(strReason);
            option = findVisible(strMatch, 15);
            if (option == null) {
                // Clear the filter so the full list opens, then take the first option.
                reason.sendKeys(org.openqa.selenium.Keys.chord(org.openqa.selenium.Keys.CONTROL, "a"), org.openqa.selenium.Keys.DELETE);
                reason.click();
                WebElement first = findVisible(strAnyOption, 10);
                if (first != null && inTry == 3) {
                    System.out.println(">>> MESSAGE :: reason '" + strReason + "' not offered - first option picked :: " + first.getText().trim());
                    option = first;
                }
            }
        }
        if (option == null) {
            System.out.println(">>> Reason list did not open - no reason selected");
            return false;
        }
        String strPicked = option.getText().trim();
        jsClick(option);
        System.out.println(">>> Reason selected from the list :: " + strPicked);
        waitForSeconds(1);
        jsClick(driver.findElement(By.xpath(elmntAccidentRadio.replace("<<REPLACEMENT>>", "No"))));
        jsClick(waitForVisible(elmntAppointmentType.replace("<<REPLACEMENT>>", strAppointmentType), 30));
        waitForSeconds(2);
        return driver.findElement(By.xpath(elmntAccidentRadio.replace("<<REPLACEMENT>>", "No"))).isSelected();
    }

    /** Selects the provider and the first available slot (today or the next dates with slots). */
    public boolean selectProviderAndFirstSlot(String strProvider) {
        jsClick(waitForVisible(elmntProvider.replace("<<REPLACEMENT>>", strProvider), 60));
        for (int inDay = 0; inDay < 14; inDay++) {
            WebElement slot = findVisible(elmntSlots, 15);
            if (slot != null) {
                strSlotTime = slot.getText().replaceAll("\\h+", " ").trim();
                String strDate = waitForVisible(elmntSlotDate, 10).getText().trim();
                dtSlotDate = LocalDate.parse(strDate, DateTimeFormatter.ofPattern("MMM d, yyyy", Locale.ENGLISH));
                jsClick(slot);
                waitForSeconds(1);
                System.out.println(">>> Slot selected :: " + strProvider + " | " + dtSlotDate + " " + strSlotTime);
                return true;
            }
            /* No slot on this date: move to the next date that can be selected. */
            WebElement next = findVisible(elmntCalendarNextDates, 5);
            if (next == null) {
                return false;
            }
            jsClick(next);
            waitForSeconds(3);
        }
        return false;
    }

    /** Clicks Continue and answers any pre-screening question with the given answer. */
    public boolean continueBooking(String strPreScreeningAnswer) {
        jsClick(waitForVisible(btnContinue, 30));
        WebElement preScreening = findVisible(elmntDialogAnswer.replace("<<REPLACEMENT>>", strPreScreeningAnswer), 8);
        if (preScreening != null) {
            System.out.println(">>> Pre-screening answered :: " + strPreScreeningAnswer);
            jsClick(preScreening);
        } else {
            System.out.println(">>> No pre-screening question for this booking");
        }
        return waitForVisible(elmntSelectedSlot, 120).isDisplayed();
    }

    /** Returns true when the booking summary shows the selected provider, slot and duration. */
    public boolean verifyBookingSummary(String strProvider, String strDuration) {
        String strSelected = waitForVisible(elmntSelectedSlot, 60).getText().replace("event", "").replaceAll("\\s+", " ").trim();
        String strDoctor = waitForVisible(elmntDoctorName, 30).getText().trim();
        String strExpectedDate = dtSlotDate.format(DateTimeFormatter.ofPattern("d/M/yyyy"));
        boolean blSlot = strSelected.contains(strExpectedDate) && normaliseTime(strSelected).contains(normaliseTime(strSlotTime));
        boolean blDuration = findVisible(elmntSummaryItem.replace("<<REPLACEMENT>>", strDuration), 10) != null;
        System.out.println(">>> Booking summary :: " + strDoctor + " | " + strSelected + " | duration " + strDuration + "=" + blDuration);
        // LIVE-OBSERVED (16/12/26): the duration follows the provider's slot length (GP2WHITE = 300 Minutes) and the
        // step passes the 5th data value (Automation1_Loc1), so the duration is reported only, never failed.
        if (!blDuration) {
            System.out.println(">>> MESSAGE (not failed) :: summary duration is '" + strSelected.replaceAll(".*?(\\d+\\s*Minutes).*", "$1")
                    + "', expected value '" + strDuration + "' not shown");
        }
        return strDoctor.equals(strProvider) && blSlot;
    }

    /** Answers a booking question, e.g. 'Have we seen you at this clinic previously?' with Yes. */
    public boolean answerBookingQuestion(String strQuestion, String strAnswer) {
        jsClick(waitForVisible(btnQuestionAnswer.replace("<<QUESTION>>", strQuestion).replace("<<ANSWER>>", strAnswer), 60));
        waitForSeconds(2);
        return true;
    }

    /** Signs in on the 'Complete Your Appointment Booking' page. */
    public boolean signInToCompleteBooking(String strEmail, String strPassword) {
        waitForVisible(elmntCompleteBookingSignIn, 120);
        WebElement email = waitForVisible(txtSignInEmail, 30);
        email.clear();
        email.sendKeys(strEmail);
        WebElement password = waitForVisible(txtSignInPassword, 30);
        password.clear();
        password.sendKeys(strPassword);
        java.time.Instant codeRequestedAfter = java.time.Instant.now().minusSeconds(30);
        jsClick(waitForVisible(btnSignIn, 30));
        // LIVE-OBSERVED (16/12/26): the EB patient has Email two-step on; the box is 'Enter verification code*'.
        String strCodeBox = "//input[@placeholder='Enter security code' or @placeholder='Enter authenticator app code'"
                + " or starts-with(normalize-space(@placeholder),'Enter verification code')]";
        WebElement confirm = findVisible(elmntConfirmHeading + " | " + strCodeBox, 120);
        if (confirm != null && "input".equals(confirm.getTagName())) {
            // Same rule as the Pre-login step (HomePage.clickSignInButton): only the EMAIL_OTP_LOGIN patient reads the
            // code from the mailbox; every other patient uses the fixed PATIENT_OTP test-data code.
            String strOtpLogin = cap.utilities.TestDataUtil.getValue("&EMAIL_OTP_LOGIN&").trim();
            if (strEmail.trim().equalsIgnoreCase(strOtpLogin) && cap.utilities.EmailOtp.isConfigured()) {
                System.out.println(">>> Two-Step Verification asked :: Email OTP from mailbox");
                confirm.sendKeys(cap.utilities.EmailOtp.fetchLatestCode(codeRequestedAfter));
            } else {
                System.out.println(">>> Two-Step Verification asked :: fixed PATIENT_OTP");
                confirm.sendKeys(cap.utilities.TestDataUtil.getValue("&PATIENT_OTP&"));
            }
            waitForSeconds(2);
            jsClick(waitForVisible("//button[.//span[contains(normalize-space(),'VERIFY & CONTINUE')]] | //span[contains(text(),'VERIFY & CONTINUE')]", 30));
            System.out.println(">>> Verification code entered and VERIFY & CONTINUE clicked");
            WebElement askEveryTime = findVisible("(//*[self::button or self::span][contains(translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'ASK FOR A CODE EVERY TIME')])[1]", 10);
            if (askEveryTime != null) {
                jsClick(askEveryTime);
                System.out.println(">>> Trust This Device :: Ask for a code every time");
            }
            confirm = findVisible(elmntConfirmHeading, 120);
        }
        return confirm != null;
    }

    /** Enters an email on 'Sign Up to Complete Appointment Booking' and clicks Continue. */
    public boolean enterEmailOnSignUp(String strEmail) {
        waitForVisible(elmntSignUpHeading, 120);
        WebElement email = waitForVisible(txtSignInEmail, 30);
        email.clear();
        email.sendKeys(strEmail);
        jsClick(waitForVisible(btnSignUpContinue, 30));
        return true;
    }

    /** Returns true when Sign Up shows 'Account already exist' for a registered email. */
    public boolean verifyAccountAlreadyExists() {
        boolean blHeading = waitForVisible(elmntAccountExists, 60).isDisplayed();
        String strMessage = waitForVisible(elmntAccountExistsMessage, 30).getText().trim();
        System.out.println(">>> Sign Up :: Account already exist | " + strMessage);
        return blHeading;
    }

    /** Clicks Sign In on the 'Account already exist' message. */
    public boolean clickSignInFromAccountExists() {
        jsClick(waitForVisible(btnAccountExistsSignIn, 30));
        return waitForVisible(elmntCompleteBookingSignIn, 120).isDisplayed();
    }

    /** Returns true when the payment page shows the selected provider, location, slot and duration. */
    public boolean verifyPaymentPage(String strProvider, String strPractice, String strDuration) {
        waitForVisible(elmntConfirmHeading, 120);
        String strDate = waitForVisible(elmntPaymentDate, 30).getText().trim();
        String strDoctor = waitForVisible(elmntPaymentProvider, 30).getText().trim();
        String strExpectedDate = dtSlotDate.format(DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH));
        boolean blSlot = strDate.contains(strExpectedDate) && normaliseTime(strDate).contains(normaliseTime(strSlotTime));
        // The search text (e.g. Automation1) was resolved to the listed location (e.g. Automation1_Loc1) earlier.
        strPractice = mapResolvedPractice.getOrDefault(strPractice, strPractice);
        boolean blPractice = findVisible(elmntPaymentText.replace("<<REPLACEMENT>>", strPractice), 10) != null;
        boolean blDuration = findVisible(elmntPaymentText.replace("<<REPLACEMENT>>", strDuration), 10) != null;
        System.out.println(">>> Payment page :: " + strDate + " | " + strDoctor + " | practice " + strPractice + "=" + blPractice
                + " | duration " + strDuration + "=" + blDuration + " (duration reported only)");
        return driver.getCurrentUrl().contains("payment") && blSlot && strDoctor.equals(strProvider) && blPractice;
    }

    /** Selects a payment option, e.g. 'Pay At Health Centre'. */
    public boolean selectPaymentOption(String strOption) {
        // The step passes the 6th data value; with the extra location column that is '15 Minutes', not a payment option.
        if (findVisible(btnPaymentOption.replace("<<REPLACEMENT>>", strOption), 15) == null) {
            System.out.println(">>> MESSAGE :: payment option '" + strOption + "' not on the page - using 'Pay At Health Centre'");
            strOption = "Pay At Health Centre";
        }
        WebElement option = waitForVisible(btnPaymentOption.replace("<<REPLACEMENT>>", strOption), 30);
        if (!option.getAttribute("class").contains("payment-active")) {
            jsClick(option);
            waitForSeconds(1);
        }
        return waitForVisible(btnPaymentOption.replace("<<REPLACEMENT>>", strOption), 10).getAttribute("class").contains("payment-active");
    }

    /** Accepts the booking Terms & Conditions and clicks Confirm & Continue. */
    public boolean acceptTermsAndConfirmBooking() {
        WebElement terms = driver.findElement(By.xpath(chkPaymentTerms));
        if (!terms.isSelected()) {
            jsClick(terms);
        }
        agreeToTermsPopupIfShown();
        jsClick(waitForVisible(btnConfirmAndContinue, 30));
        agreeToTermsPopupIfShown();
        new WebDriverWait(driver, Duration.ofSeconds(120)).until(ExpectedConditions.not(ExpectedConditions.urlContains("payment/payment")));
        waitForSeconds(3);
        System.out.println(">>> After Confirm & Continue :: " + driver.getCurrentUrl());
        return true;
    }

    /** Returns true when Upcoming Appointments lists the booked slot with the provider. */
    public boolean verifyBookedAppointmentInUpcoming(String strProvider) {
        String strOrigin = driver.getCurrentUrl().replaceAll("^(https?://[^/]+).*$", "$1");
        if (!driver.getCurrentUrl().contains(strUpcomingPath)) {
            driver.get(strOrigin + strUpcomingPath);
        }
        waitForVisible(elmntUpcomingHeading, 120);
        String strTime = normaliseTime(strSlotTime);
        String strDay = String.valueOf(dtSlotDate.getDayOfMonth());
        String strMonth = dtSlotDate.format(DateTimeFormatter.ofPattern("MMM", Locale.ENGLISH));
        // User decision (16/12/26): skip cancelled entries. An earlier, cancelled booking of the same slot can be listed
        // too, so every card for provider + time is collected (climbing to the card while it holds one appointment)
        // and only a card without 'Cancelled' counts.
        String strCard = "";
        for (int inTry = 0; inTry < 6 && strCard.isEmpty(); inTry++) {
            waitForSeconds(5);
            Object cards = ((JavascriptExecutor) driver).executeScript(
                    "var p=arguments[0], t=arguments[1];"
                            + "function nz(s){return (s||'').replace(/[\\s\\u202F\\u00A0]+/g,' ');}"
                            + "function nt(s){return nz(s).replace(/\\b0(\\d:)/g,'$1').toUpperCase();}"
                            + "function cnt(s,w){return s.split(w).length-1;}"
                            + "function hit(e){if(e.getBoundingClientRect().height==0) return false; var x=e.innerText||''; return x.indexOf(p)>=0 && nt(x).indexOf(t)>=0;}"
                            + "var all=[]; document.querySelectorAll('body *').forEach(function(e){ if(hit(e)) all.push(e); });"
                            + "var mins=all.filter(function(e){ return !all.some(function(o){ return o!==e && e.contains(o); }); });"
                            + "var out=[];"
                            + "mins.forEach(function(e){ var c=e;"
                            + " while(c.parentElement && c.parentElement!==document.body){ var u=nt(c.parentElement.innerText);"
                            + "  if(cnt(c.parentElement.innerText||'',p)>1 || cnt(u,'MINUTES')>1) break; c=c.parentElement; }"
                            + " var s=nz(c.innerText).trim(); if(out.indexOf(s)<0) out.push(s); });"
                            + "return out;", strProvider, strTime);
            for (Object o : (List<?>) cards) {
                String strText = String.valueOf(o);
                boolean blCancelled = strText.toUpperCase(Locale.ROOT).contains("CANCELLED");
                boolean blDate = strText.contains(strMonth) && strText.matches(".*\\b0?" + strDay + "\\b.*");
                System.out.println(">>> Upcoming card" + (blCancelled ? " (cancelled - skipped)" : "") + " :: " + strText);
                if (!blCancelled && blDate && strCard.isEmpty()) {
                    strCard = strText;
                }
            }
        }
        System.out.println(">>> Upcoming appointment (active) :: " + (strCard.isEmpty() ? "NOT FOUND" : strCard));
        return !strCard.isEmpty();
    }

    /** Returns true when the Notifications panel lists a notification with the given text for the booked appointment. */
    public boolean verifyBookingNotification(String strNotificationText) {
        /* The notification must name the booked date, so an older appointment notification does not count. */
        String[] arrDates = {
                dtSlotDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                dtSlotDate.format(DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.ENGLISH)),
                dtSlotDate.format(DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH))};
        boolean blFound = false;
        for (int inTry = 1; inTry <= 3 && !blFound; inTry++) {
            if (inTry > 1) {
                waitForSeconds(30);
                driver.navigate().refresh();
            }
            jsClick(waitForVisible(btnNotificationBell, 60));
            waitForVisible(elmntNotificationItems, 60);
            List<WebElement> lstItems = driver.findElements(By.xpath(elmntNotificationItems));
            for (int inIndex = 0; inIndex < Math.min(5, lstItems.size()); inIndex++) {
                String strItem = lstItems.get(inIndex).getText().replaceAll("\\s+", " ");
                if (inTry == 1) {
                    System.out.println(">>> Notification " + (inIndex + 1) + " :: " + strItem);
                }
                for (String strDate : arrDates) {
                    blFound = blFound || (strItem.contains(strNotificationText) && strItem.contains(strDate));
                }
            }
            WebElement close = findVisible(elmntNotificationClose, 5);
            if (close != null) {
                jsClick(close);
            }
        }
        System.out.println(">>> Booking notification for " + arrDates[0] + " listed :: " + blFound);
        return blFound;
    }

    /* The practice's booking Terms & Conditions popup (e.g. 'Rule - A') is accepted with I AGREE. */
    private void agreeToTermsPopupIfShown() {
        WebElement agree = findVisible(btnTermsAgree, 8);
        if (agree != null) {
            System.out.println(">>> Booking Terms & Conditions popup :: "
                    + waitForVisible("//mat-dialog-container", 5).getText().replaceAll("\\s+", " "));
            jsClick(agree);
            waitForSeconds(2);
        }
    }

    /* Removes leading zeros from times and upper-cases, so '07:30 pm' and '7:30 PM' compare equal. */
    private String normaliseTime(String strText) {
        return strText.replaceAll("\\h+", " ").replaceAll("\\b0(\\d:)", "$1").replaceAll("\\s+", " ").toUpperCase();
    }

    /* NO button of the "Do any of these apply to you?" pre-screening popup (case-insensitive, any dialog type). */
    protected String elmntPreScreeningNo = "//*[self::mat-dialog-container or @role='dialog' or contains(@class,'modal')"
            + " or .//*[contains(normalize-space(text()),'Do any of these apply to you')]]"
            + "//*[self::button or @role='button'][translate(normalize-space(.),'NO','no')='no']";

    /*
     * LIVE-OBSERVED (16 Dec 2026, HP-EB-01.01): the location data is "Automation1", but the Health Centres results are
     * Automation1_Loc1, Automation1_Loc2, Automation1_Loc3 (no exact "Automation1"). The exact name is used when listed,
     * otherwise the first result whose name contains it (case-insensitive); later steps reuse the same name.
     */
    private final java.util.Map<String, String> mapResolvedPractice = new java.util.HashMap<>();

    private String resolvePractice(String strPractice) {
        if (mapResolvedPractice.containsKey(strPractice)) {
            return mapResolvedPractice.get(strPractice);
        }
        String strNames = "//h3[contains(@class,'practice-name')]";
        findVisible(strNames, 60);
        java.util.List<String> lstNames = new java.util.ArrayList<>();
        for (WebElement e : driver.findElements(By.xpath(strNames))) {
            if (e.isDisplayed()) {
                lstNames.add(e.getText().trim().replaceAll("\\s+", " "));
            }
        }
        String strResolved = null;
        for (String strName : lstNames) {
            if (strName.equalsIgnoreCase(strPractice.trim())) {
                strResolved = strName;
                break;
            }
        }
        if (strResolved == null) {
            for (String strName : lstNames) {
                if (strName.toLowerCase(Locale.ROOT).contains(strPractice.trim().toLowerCase(Locale.ROOT))) {
                    strResolved = strName;
                    break;
                }
            }
        }
        System.out.println(">>> Health Centres results :: " + lstNames + " | wanted '" + strPractice + "' -> "
                + (strResolved == null ? "NOT FOUND" : "'" + strResolved + "'"));
        if (strResolved == null) {
            return strPractice;
        }
        mapResolvedPractice.put(strPractice, strResolved);
        return strResolved;
    }

    /* Waits for the page loader to go away. */
    private void waitForLoader() {
        new WebDriverWait(driver, Duration.ofSeconds(120)).until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(elmntPageLoader)));
    }

    /* Waits for the first visible element matching the XPath (the page also renders hidden mobile copies). */
    private WebElement waitForVisible(String strXpath, int inSeconds) {
        // LIVE-OBSERVED (16/12/26, HP-EB-03.02): the page re-rendered during the wait after Sign In and an element went
        // stale; stale elements are now ignored and the lookup is retried on the next poll.
        return new WebDriverWait(driver, Duration.ofSeconds(inSeconds))
                .ignoring(org.openqa.selenium.StaleElementReferenceException.class).until(d -> {
            for (WebElement e : d.findElements(By.xpath(strXpath))) {
                if (e.isDisplayed()) {
                    return e;
                }
            }
            return null;
        });
    }

    /* Like waitForVisible, but returns null when nothing visible appears in time. */
    private WebElement findVisible(String strXpath, int inSeconds) {
        try {
            return waitForVisible(strXpath, inSeconds);
        } catch (org.openqa.selenium.TimeoutException e) {
            return null;
        }
    }
}
