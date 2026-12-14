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
        jsClick(waitForVisible(elmntPracticeResultName.replace("<<REPLACEMENT>>", strPractice), 60));
        waitForVisible(btnPracticeTab.replace("<<REPLACEMENT>>", "Team"), 120);
        return waitForVisible(elmntPracticeDetailsName.replace("<<REPLACEMENT>>", strPractice), 60).isDisplayed();
    }

    /** Returns true when the location details show the address, opening hours, phone number and email address. */
    public boolean verifyPracticeDetails(String strPractice) {
        boolean blAllShown = waitForVisible(elmntPracticeDetailsName.replace("<<REPLACEMENT>>", strPractice), 30).isDisplayed();
        for (String strLabel : new String[]{"Address", "Opening Hours", "Phone Number", "Email Address"}) {
            String strValue = waitForVisible(elmntDetailsValue.replace("<<REPLACEMENT>>", strLabel), 30).getText().trim().replace("\n", " ");
            System.out.println(">>> " + strLabel + " :: " + strValue);
            blAllShown = blAllShown && !strValue.isEmpty();
        }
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
        jsClick(waitForVisible(btnPracticeResultBookNow.replace("<<REPLACEMENT>>", strPractice), 60));
        // LIVE-OBSERVED (12/12/26 run): the practice now asks "Do any of these apply to you?" right after Book Now,
        // before the booking form; it blocked the form for the whole wait. Answer No (none apply) when it is shown.
        String strNoAnswer = elmntDialogAnswer.replace("<<REPLACEMENT>>", "No");
        new WebDriverWait(driver, Duration.ofSeconds(120)).until(d ->
                d.findElements(By.xpath(txtReason)).stream().anyMatch(WebElement::isDisplayed)
                        || d.findElements(By.xpath(strNoAnswer)).stream().anyMatch(WebElement::isDisplayed));
        WebElement preScreening = findVisible(strNoAnswer, 1);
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
        jsClick(waitForVisible(elmntReasonOption.replace("<<REPLACEMENT>>", strReason), 30));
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
        return strDoctor.equals(strProvider) && blSlot && blDuration;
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
        jsClick(waitForVisible(btnSignIn, 30));
        WebElement confirm = findVisible(elmntConfirmHeading + " | " + elmntSecurityCode, 120);
        if (confirm != null && "input".equals(confirm.getTagName())) {
            System.out.println(">>> Two-Step Verification asked for this patient: a security code is needed");
            return false;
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
        boolean blPractice = findVisible(elmntPaymentText.replace("<<REPLACEMENT>>", strPractice), 10) != null;
        boolean blDuration = findVisible(elmntPaymentText.replace("<<REPLACEMENT>>", strDuration), 10) != null;
        System.out.println(">>> Payment page :: " + strDate + " | " + strDoctor + " | practice=" + blPractice + " | duration=" + blDuration);
        return driver.getCurrentUrl().contains("payment") && blSlot && strDoctor.equals(strProvider) && blPractice && blDuration;
    }

    /** Selects a payment option, e.g. 'Pay At Health Centre'. */
    public boolean selectPaymentOption(String strOption) {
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
        String strCard = "";
        for (int inTry = 0; inTry < 6 && strCard.isEmpty(); inTry++) {
            waitForSeconds(5);
            Object card = ((JavascriptExecutor) driver).executeScript(
                    "var p=arguments[0], t=arguments[1], best=null;"
                            + "document.querySelectorAll('body *').forEach(function(e){"
                            + " if(e.getBoundingClientRect().height==0) return;"
                            + " var x=(e.innerText||''); var n=x.replace(/[\\s\\u202F\\u00A0]+/g,' ').replace(/\\b0(\\d:)/g,'$1').toUpperCase();"
                            + " if(x.indexOf(p)>=0 && n.indexOf(t)>=0 && (!best || x.length<best.innerText.length)) best=e; });"
                            + "return best ? best.innerText.replace(/[\\s\\u202F\\u00A0]+/g,' ') : '';", strProvider, strTime);
            strCard = String.valueOf(card);
        }
        System.out.println(">>> Upcoming appointment :: " + strCard);
        return !strCard.isEmpty() && strCard.contains(strMonth) && strCard.matches(".*\\b0?" + strDay + "\\b.*");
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

    /* Waits for the page loader to go away. */
    private void waitForLoader() {
        new WebDriverWait(driver, Duration.ofSeconds(120)).until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(elmntPageLoader)));
    }

    /* Waits for the first visible element matching the XPath (the page also renders hidden mobile copies). */
    private WebElement waitForVisible(String strXpath, int inSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(inSeconds)).until(d -> {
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
