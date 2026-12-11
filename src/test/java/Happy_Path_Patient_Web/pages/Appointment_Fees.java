package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import cap.utilities.DateUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Appointment fee rules on the ALEX V3 service-based booking wizard
 * (Details - Service - Find - Date & Time - Confirm) and My Payments.
 * Covers checklist cases HP-APT-04.01 to HP-APT-04.10 with the zero-fee service.
 * Button labels are matched case-insensitively because the UI upper-cases them with CSS.
 */
public class Appointment_Fees extends BasePage {

    public Appointment_Fees(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    /* ---------- Details ---------- */
    @FindBy(how = How.XPATH, using = "(//h1[contains(text(),'Book New Appointment')])[1]")
    protected WebElement txtBookNewAppointment;

    protected String elmntAppointmentIsFor = "//span[contains(text(),'<<REPLACEMENT>>')]";

    @FindBy(how = How.XPATH, using = "//input[@class='p-autocomplete-input']")
    protected WebElement txtReasonForAppointment;

    protected String elmntReasonSuggestionPanel = "//div[contains(@class,'p-autocomplete-panel')]";

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='additionalRequirements']")
    protected WebElement txtAdditionalRequirements;

    /* The wizard renders more than one CONTINUE button; only one is visible. */
    protected String elmntContinueButtons =
            "//button[contains(@class,'continue-btn')][contains(translate(normalize-space(),'continue','CONTINUE'),'CONTINUE')]";

    /* ---------- Service / Find ---------- */
    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='searchText'][@placeholder='Search Services']")
    protected WebElement txtSearchServices;

    protected String elmntServiceOrCategory = "//div[normalize-space(text())='<<REPLACEMENT>>']";

    protected String elmntFindOption = "//*[normalize-space(text())='<<REPLACEMENT>>']";

    /* Right-hand panel of the Find step: provider list (By provider), location list (By location)
       or location checkboxes (By earliest available). The last match skips the "My usual provider" subtitle. */
    protected String elmntFindPanelItem = "(//*[normalize-space(text())='<<REPLACEMENT>>'])[last()]";

    /* Appointment pre-screening dialog. */
    protected String elmntPreScreeningNoButton = "//button[contains(@class,'cancel-btn')][normalize-space()='No']";

    /* ---------- Date & Time ---------- */
    protected String elmntSelectedLocation =
            "//div[contains(@class,'calendar-loc-secondary')][normalize-space()='<<REPLACEMENT>>']";

    protected String elmntAvailableDate =
            "//button[contains(@class,'mat-calendar-body-cell')][contains(@class,'green-date')]"
                    + "[not(contains(@class,'mat-calendar-body-disabled'))][@aria-label='<<REPLACEMENT>>']";

    @FindBy(how = How.XPATH, using = "//button[normalize-space()='chevron_right' or .//*[normalize-space()='chevron_right']]")
    protected WebElement btnNextMonth;

    protected String elmntAppointmentType = "//*[self::button or self::div or self::span][normalize-space()='<<REPLACEMENT>>']";

    protected String elmntAvailableSlots = "//div[@class='slot-item']//mat-chip[contains(@class,'time-slot-pill')]";

    /* By location: the Date & Time step filters the calendar by provider. */
    @FindBy(how = How.XPATH, using = "//mat-select-trigger[contains(text(),'All healthcare providers')]")
    protected WebElement drpLocationProviders;

    protected String elmntLocationProviderOption = "//mat-option[contains(normalize-space(),'<<REPLACEMENT>>')]";

    /* By earliest available: one card per slot, each with its own type toggle, contact number and Book button. */
    protected String elmntEarliestCardByProvider =
            "(//*[normalize-space(text())='<<REPLACEMENT>>']/ancestor::*[.//button[contains(normalize-space(),'Book')]][1])[1]";

    protected String elmntEarliestFirstCard =
            "(//button[contains(normalize-space(),'Book')])[1]/ancestor::*[.//*[contains(text(),'Today') or contains(text(),'202')]][1]";

    protected String elmntCardAppointmentType = ".//*[normalize-space(text())='<<REPLACEMENT>>']";

    protected String elmntCardContactNumber = ".//input";

    protected String elmntCardBookButton = ".//button[contains(normalize-space(),'Book')]";

    protected String elmntDailyLimitDialog = "//*[contains(text(),'exceeded the maximum number of appointments')]";

    protected String elmntDialogOkButton = "//mat-dialog-container//button[normalize-space()='OK']";

    private static final DateTimeFormatter CALENDAR_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    /* ---------- Confirm ---------- */
    protected String elmntConfirmStepSummary = "//div[contains(@class,'mat-horizontal-stepper-content-current')]";

    protected String elmntConfirmStepText = elmntConfirmStepSummary + "//*[normalize-space(text())='<<REPLACEMENT>>']";

    protected String elmntConfirmStepAmount = elmntConfirmStepSummary + "//*[contains(text(),'$')]";

    /* Any payment control on the Confirm step means a fee is being charged. */
    protected String elmntPaymentControls =
            "//button[contains(translate(normalize-space(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'PAY NOW')"
                    + " or contains(translate(normalize-space(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'PAY AT HEALTH CENTRE')]";

    @FindBy(how = How.XPATH, using = "//a[contains(text(),'Terms & Conditions')]")
    protected WebElement lnkTermsAndConditions;

    @FindBy(how = How.XPATH, using = "//button[contains(translate(normalize-space(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'I AGREE')]")
    protected WebElement btnIAgree;

    @FindBy(how = How.XPATH, using = "//button[contains(translate(normalize-space(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'CONFIRM YOUR BOOKING NOW')]")
    protected WebElement btnConfirmYourBookingNow;

    @FindBy(how = How.XPATH, using = "//b[contains(text(),'Appointment Confirmed')]")
    protected WebElement txtAppointmentConfirmed;

    @FindBy(how = How.XPATH, using = "//button[contains(translate(normalize-space(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'GO TO APPOINTMENTS')]")
    protected WebElement btnGoToAppointments;

    /* ---------- My Payments ---------- */
    protected String strMyPaymentsPath = "/payment/my-payment";

    @FindBy(how = How.XPATH, using = "//*[contains(normalize-space(text()),'Records of')]")
    protected WebElement txtPaymentRecordSummary;

    @FindBy(how = How.XPATH, using = "//*[normalize-space(text())='No records available.']")
    protected WebElement txtNoPaymentRecords;

    protected String elmntLeftMenuDashboard = "//span[contains(text(),'Dashboard')]";

    protected static String strBookedSlotTime;

    /* Static: S5 (payment) checks the booking made in S4, and page objects are created per scenario. */
    protected static String strBookedDate;

    /** Fills the Details step and continues to the Service step. */
    public boolean enterAppointmentDetails(String strAppointmentFor, String strReason, String strAdditionalRequirement) {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElement(txtBookNewAppointment);
        waitForElementClickable(By.xpath(elmntAppointmentIsFor.replace("<<REPLACEMENT>>", strAppointmentFor))).click();
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElementClickable(txtReasonForAppointment).click();
        txtReasonForAppointment.sendKeys(strReason);
        txtReasonForAppointment.sendKeys(Keys.ENTER);
        // Close the reason suggestion panel; it covers the rest of the form.
        txtReasonForAppointment.sendKeys(Keys.ESCAPE);
        waitForElementDisappear(driver, By.xpath(elmntReasonSuggestionPanel));
        jsClick(waitForElement(txtAdditionalRequirements));
        txtAdditionalRequirements.sendKeys(strAdditionalRequirement);
        clickVisibleContinue();
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return waitForElement(txtSearchServices).isDisplayed();
    }

    /** Selects the service category and then the service on the Service step. */
    public boolean selectService(String strCategory, String strService) {
        // Service without category (HP-APT-06.07): category given as blank or NONE, only the service is clicked.
        if (!strCategory.trim().isEmpty() && !strCategory.trim().equalsIgnoreCase("NONE")) {
            clickByText(elmntServiceOrCategory, strCategory);
        }
        clickByText(elmntServiceOrCategory, strService);
        return true;
    }

    /* ---------- HP-APT-06.06 / 06.08 checks on the Find and Date & Time steps ---------- */

    /* Stepper header of the Find step (clickable to go back) and a visible Back button, used to change the choice. */
    protected String elmntFindStepHeader = "//mat-step-header[contains(normalize-space(),'Find')]";
    protected String elmntBackButton = "//button[normalize-space()='Back' or normalize-space()='arrow_back' or .//*[normalize-space()='arrow_back']]";

    /**
     * By provider: for each pair (provider;location) selects the provider and checks the location shown above the
     * calendar is that provider's mapped location, going back to the Find step before the next provider.
     */
    public boolean verifyLocationFollowsProvider(List<String> lstProviderLocation) {
        clickByText(elmntFindOption, "By provider");
        boolean blAll = true;
        for (int i = 0; i + 1 < lstProviderLocation.size(); i += 2) {
            String strProvider = lstProviderLocation.get(i).trim();
            String strLocation = lstProviderLocation.get(i + 1).trim();
            if (i > 0) {
                returnToFindStep(strProvider);
            }
            clickByText(elmntFindPanelItem, strProvider);
            declinePreScreeningIfShown();
            boolean blShown = waitForElementToAppear(driver, By.xpath(elmntSelectedLocation.replace("<<REPLACEMENT>>", strLocation)), 30);
            System.out.println(">>> By provider :: " + strProvider + " -> location " + strLocation + " shown = " + blShown);
            blAll &= blShown;
        }
        return blAll;
    }

    /**
     * By location: for each pair (location;provider|provider...) selects the location and checks the Date & Time
     * provider list holds exactly those providers, each once, going back to the Find step before the next location.
     */
    public boolean verifyProvidersListedForLocations(List<String> lstLocationProviders) {
        clickByText(elmntFindOption, "By location");
        boolean blAll = true;
        for (int i = 0; i + 1 < lstLocationProviders.size(); i += 2) {
            String strLocation = lstLocationProviders.get(i).trim();
            List<String> lstExpected = new java.util.ArrayList<>();
            for (String strName : lstLocationProviders.get(i + 1).split("\\|")) {
                if (!strName.trim().isEmpty()) {
                    lstExpected.add(strName.trim());
                }
            }
            if (i > 0) {
                returnToFindStep(strLocation);
            }
            clickByText(elmntFindPanelItem, strLocation);
            declinePreScreeningIfShown();
            jsClick(waitForElementClickable(drpLocationProviders));
            waitForElementToAppear(driver, By.xpath("//mat-option"), 15);
            List<String> lstListed = new java.util.ArrayList<>();
            for (WebElement option : driver.findElements(By.xpath("//mat-option"))) {
                String strText = option.getText().trim();
                if (!strText.isEmpty() && !strText.toLowerCase().contains("all healthcare providers")) {
                    lstListed.add(strText);
                }
            }
            new org.openqa.selenium.interactions.Actions(driver).sendKeys(Keys.ESCAPE).perform();
            boolean blNoDuplicates = lstListed.size() == new java.util.HashSet<>(lstListed).size();
            boolean blSame = lstListed.size() == lstExpected.size()
                    && lstExpected.stream().allMatch(e -> lstListed.stream().anyMatch(l -> l.contains(e)));
            System.out.println(">>> By location :: " + strLocation + " providers listed " + lstListed + " expected " + lstExpected
                    + " match = " + blSame + " no duplicates = " + blNoDuplicates);
            blAll &= blSame && blNoDuplicates;
        }
        return blAll;
    }

    /* Goes back from Date & Time to the Find step until the given panel item is visible again. */
    private void returnToFindStep(String strPanelItem) {
        By byItem = By.xpath(elmntFindPanelItem.replace("<<REPLACEMENT>>", strPanelItem));
        for (int inTry = 0; inTry < 2 && !waitForElementToAppear(driver, byItem, 3); inTry++) {
            List<WebElement> lstHeader = driver.findElements(By.xpath(elmntFindStepHeader));
            List<WebElement> lstBack = driver.findElements(By.xpath(elmntBackButton));
            if (!lstHeader.isEmpty()) {
                jsClick(lstHeader.get(0));
            } else if (!lstBack.isEmpty()) {
                jsClick(lstBack.get(0));
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
    }

    /**
     * Chooses how to find the appointment and completes that option's panel, then answers the pre-screening with No.
     * My usual provider: no panel. By provider: picks the provider. By location: picks the location.
     * By earliest available: ticks the location and continues.
     */
    public boolean selectFindOption(String strFindOption, String strLocation, String strProvider) {
        clickByText(elmntFindOption, strFindOption);
        switch (strFindOption.trim().toLowerCase()) {
            case "by provider":
                clickByText(elmntFindPanelItem, strProvider);
                break;
            case "by location":
                clickByText(elmntFindPanelItem, strLocation);
                break;
            case "by earliest available":
                clickByText(elmntFindPanelItem, strLocation);
                clickVisibleContinue();
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                break;
            default:
                break;
        }
        declinePreScreeningIfShown();
        return true;
    }

    /** By location: filters the Date & Time calendar to the given provider. */
    public boolean selectProviderForLocation(String strProvider) {
        jsClick(waitForElementClickable(drpLocationProviders));
        jsClick(waitForElementClickable(By.xpath(elmntLocationProviderOption.replace("<<REPLACEMENT>>", strProvider))));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return true;
    }

    /**
     * By earliest available: on the provider's earliest slot card (or the first card if that provider has none listed)
     * selects the appointment type, fills the contact number when it is empty, and books to reach Confirm.
     */
    public boolean selectEarliestAppointment(String strAppointmentType, String strProvider, String strContactNumber) {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElement(By.xpath(elmntEarliestFirstCard));
        List<WebElement> lstProviderCards = driver.findElements(By.xpath(elmntEarliestCardByProvider.replace("<<REPLACEMENT>>", strProvider)));
        WebElement card = lstProviderCards.isEmpty() ? driver.findElement(By.xpath(elmntEarliestFirstCard)) : lstProviderCards.get(0);
        System.out.println(">>> Earliest slot card :: " + card.getText().replaceAll("\\s+", " "));
        jsClick(card.findElement(By.xpath(elmntCardAppointmentType.replace("<<REPLACEMENT>>", strAppointmentType))));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        List<WebElement> lstContact = card.findElements(By.xpath(elmntCardContactNumber));
        if (!lstContact.isEmpty() && lstContact.get(0).isDisplayed() && lstContact.get(0).getAttribute("value").isBlank()
                && strContactNumber != null) {
            lstContact.get(0).sendKeys(strContactNumber);
        }
        recordEarliestCardSlot(card.getText());
        jsClick(card.findElement(By.xpath(elmntCardBookButton)));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        // Booking from the earliest list raises the appointment pre-screening here instead of on the Find step.
        declinePreScreeningIfShown();
        if (waitForElementToAppear(driver, By.xpath(elmntDailyLimitDialog), 3)) {
            System.out.println(">>> Health centre daily appointment limit reached for this patient; cancel existing bookings first");
            return false;
        }
        boolean blConfirmShown = isConfirmStepShown();
        if (blConfirmShown) {
            recordSlotFromConfirmStep();
        }
        return blConfirmShown;
    }

    /* The Confirm step shows the slot being booked, e.g. "12:20 AM, Thursday 10 December 2026"; that is what is kept as the booking. */
    private void recordSlotFromConfirmStep() {
        try {
            String strText = driver.findElement(By.xpath(elmntConfirmStepSummary)).getText().replaceAll("\\s+", " ");
            Matcher matcher = Pattern.compile("(\\d{1,2}:\\d{2} ?[AaPp][Mm]),?\\s*[A-Za-z]+,?\\s+(\\d{1,2} [A-Za-z]+ \\d{4})").matcher(strText);
            if (!matcher.find()) {
                System.out.println(">>> Booked slot not found in the Confirm step text :: " + strText);
                return;
            }
            String strTime = matcher.group(1).toUpperCase().trim();
            String strDate = LocalDate.parse(matcher.group(2), DateTimeFormatter.ofPattern("d MMMM yyyy", java.util.Locale.ENGLISH)).format(CALENDAR_DATE);
            if (!strDate.equals(strBookedDate) || !strTime.equalsIgnoreCase(String.valueOf(strBookedSlotTime).trim())) {
                System.out.println(">>> Confirm step slot differs from the selected slot :: selected " + strBookedDate + " " + strBookedSlotTime
                        + ", Confirm step " + strDate + " " + strTime);
            }
            strBookedDate = strDate;
            strBookedSlotTime = strTime;
            System.out.println(">>> Confirm step slot :: " + strDate + " " + strTime);
        } catch (Exception e) {
            System.out.println(">>> Could not read the slot from the Confirm step :: " + e.getMessage());
        }
    }

    /** On the payment gateway 'Transaction Approved' page, clicks Next and returns to the portal page. */
    public boolean continueAfterApprovedPayment() {
        By byApproved = By.xpath("//*[contains(normalize-space(text()),'Transaction Approved')]");
        By byNext = By.xpath("//*[(self::button or self::a or self::input) and (normalize-space(.)='Next' or @value='Next')]");
        if (!waitForElementToAppear(driver, byApproved, 30)) {
            driver.switchTo().defaultContent();
            for (WebElement frame : driver.findElements(By.tagName("iframe"))) {
                driver.switchTo().frame(frame);
                if (waitForElementToAppear(driver, byApproved, 5)) {
                    break;
                }
                driver.switchTo().defaultContent();
            }
        }
        List<WebElement> lstNext = driver.findElements(byNext);
        if (lstNext.isEmpty()) {
            System.out.println(">>> Transaction Approved page / Next button not found");
            driver.switchTo().defaultContent();
            return false;
        }
        System.out.println(">>> Transaction Approved, clicking Next");
        jsClick(lstNext.get(0));
        driver.switchTo().defaultContent();
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return true;
    }

    /* Earliest card text, e.g. "03:00 AM, Today Saturday, 05 December 2026 Rainbow Medical Centre Loc1 ...". */
    private void recordEarliestCardSlot(String strCardText) {
        Matcher matcher = Pattern.compile("(\\d{1,2}:\\d{2} ?[AaPp][Mm]).*?(\\d{1,2} [A-Za-z]+ \\d{4})").matcher(strCardText.replaceAll("\\s+", " "));
        if (matcher.find()) {
            strBookedSlotTime = matcher.group(1).trim();
            strBookedDate = LocalDate.parse(matcher.group(2), DateTimeFormatter.ofPattern("d MMMM yyyy", java.util.Locale.ENGLISH)).format(CALENDAR_DATE);
            System.out.println(">>> Selected earliest slot :: " + strBookedDate + " " + strBookedSlotTime);
        }
    }

    /* The Confirm step ends with CONFIRM YOUR BOOKING NOW (no fee) or PAY AT HEALTH CENTRE / PAY NOW (fee). */
    private boolean isConfirmStepShown() {
        try {
            new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(30)).until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOf(btnConfirmYourBookingNow),
                    ExpectedConditions.visibilityOfElementLocated(By.xpath(elmntPaymentControls))));
            return true;
        } catch (org.openqa.selenium.TimeoutException e) {
            System.out.println(">>> Confirm step not shown");
            return false;
        }
    }

    /** Returns true when the Date & Time step shows the expected location. */
    public boolean verifyLocation(String strLocation) {
        return waitForElement(By.xpath(elmntSelectedLocation.replace("<<REPLACEMENT>>", strLocation))).isDisplayed();
    }

    /**
     * Books on the date of the DateUtil token (e.g. PLUS04) with the given appointment type and the first free slot.
     * The health centre allows 4 bookings per patient per day and UAT cannot cancel them, so when the
     * daily-limit dialog appears the dialog is closed and the next day is tried, up to inMaxDays days.
     */
    public boolean selectDateTypeAndSlotUnderDailyLimit(String strDateToken, String strAppointmentType, int inMaxDays) {
        LocalDate startDate = LocalDate.parse(DateUtil.getDate(strDateToken, "dd/MM/yyyy"), CALENDAR_DATE);
        for (int inDay = 0; inDay < inMaxDays; inDay++) {
            String strDate = startDate.plusDays(inDay).format(CALENDAR_DATE);
            selectAvailableDateOn(strDate);
            boolean blDailyLimit = false;
            // The Date & Time panel can re-render after the date loads and drop the type/slot choice; pick again if so.
            for (int inAttempt = 0; inAttempt < 2 && !blDailyLimit && !isContinueEnabled(); inAttempt++) {
                jsClick(waitForElementClickable(By.xpath(elmntAppointmentType.replace("<<REPLACEMENT>>", strAppointmentType))));
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                WebElement firstSlot = waitForElementClickable(By.xpath(elmntAvailableSlots));
                strBookedSlotTime = firstSlot.getText().trim();
                jsClick(firstSlot);
                // The limit check can be slow on the first booking of a session; a short wait missed it and the booking was not stored.
                blDailyLimit = waitForElementToAppear(driver, By.xpath(elmntDailyLimitDialog), 8);
            }
            if (blDailyLimit) {
                System.out.println(">>> Daily booking limit reached on " + strDate + ", trying the next day");
                jsClick(waitForElementClickable(By.xpath(elmntDialogOkButton)));
                waitForElementDisappear(driver, By.xpath(elmntDailyLimitDialog));
                continue;
            }
            strBookedDate = strDate;
            System.out.println(">>> Selected slot :: " + strDate + " " + strBookedSlotTime);
            clickVisibleContinue();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            boolean blConfirmShown = isConfirmStepShown();
            if (blConfirmShown) {
                recordSlotFromConfirmStep();
            }
            return blConfirmShown;
        }
        System.out.println(">>> Daily booking limit reached on every day from " + startDate.format(CALENDAR_DATE) + " for " + inMaxDays + " days");
        return false;
    }

    /* Clicks the given dd/MM/yyyy date in the calendar, moving to the next month if needed. */
    private void selectAvailableDateOn(String strDate) {
        By dateLocator = By.xpath(elmntAvailableDate.replace("<<REPLACEMENT>>", strDate));
        // The calendar loads behind a page loader; give it time before deciding the date is in the next month.
        if (!waitForElementToAppear(driver, dateLocator)) {
            jsClick(waitForElement(btnNextMonth));
        }
        jsClick(waitForElement(dateLocator, 30));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
    }

    /** Returns true when the Confirm step shows the service and location with no amount and no payment option. */
    public boolean verifyConfirmStepHasNoFee(String strService, String strLocation) {
        boolean blServiceShown = waitForElement(By.xpath(elmntConfirmStepText.replace("<<REPLACEMENT>>", strService))).isDisplayed();
        boolean blLocationShown = waitForElement(By.xpath(elmntConfirmStepText.replace("<<REPLACEMENT>>", strLocation))).isDisplayed();
        boolean blNoPaymentOption = driver.findElements(By.xpath(elmntPaymentControls)).isEmpty();
        List<WebElement> lstAmounts = driver.findElements(By.xpath(elmntConfirmStepAmount));
        boolean blNoChargeShown = lstAmounts.stream().allMatch(e -> e.getText().replaceAll("[^0-9.]", "").matches("0*\\.?0*"));
        System.out.println(">>> Confirm step - payment option shown :: " + !blNoPaymentOption + ", amounts :: " + lstAmounts.size());
        return blServiceShown && blLocationShown && blNoPaymentOption && blNoChargeShown;
    }

    /** Returns true when every value is shown on the Confirm step (letter case ignored). Logs each value. */
    public boolean verifyConfirmStepShows(List<String> lstValues) {
        if (!isConfirmStepShown()) {
            return false;
        }
        String strConfirmText = driver.findElement(By.xpath(elmntConfirmStepSummary)).getText().replaceAll("\\s+", " ").toLowerCase();
        boolean blAllShown = true;
        for (String strValue : lstValues) {
            String strText = strValue.trim().replaceAll("\\s+", " ").toLowerCase();
            if (strText.isEmpty()) {
                continue;
            }
            boolean blShown = strConfirmText.contains(strText);
            System.out.println(">>> Confirm step shows '" + strValue.trim() + "' = " + blShown);
            blAllShown = blAllShown && blShown;
        }
        if (!blAllShown) {
            System.out.println(">>> Confirm step text :: " + strConfirmText);
        }
        return blAllShown;
    }

    /** Prints the future-tab cards on the dd/MM/yyyy date, to show why an expected card was not matched. */
    public void printFutureTabCardsOn(String strDate) {
        try {
            String strCardDate = LocalDate.parse(strDate, CALENDAR_DATE)
                    .format(DateTimeFormatter.ofPattern("dd MMM yyyy", java.util.Locale.ENGLISH));
            List<WebElement> lstCards = driver.findElements(By.xpath("//mat-card[.//mat-card-title[contains(text(),'" + strCardDate + "')]]"));
            System.out.println(">>> Future tab cards on " + strCardDate + " :: " + lstCards.size());
            for (WebElement card : lstCards) {
                System.out.println(">>>   " + card.getText().replaceAll("\\s+", " "));
            }
        } catch (Exception e) {
            System.out.println(">>> Could not read future tab cards :: " + e.getMessage());
        }
    }

    /**
     * On the future appointments tab, finds the card of the last booking (date + slot time, status, provider) and clicks its Cancel button.
     * The time is tried as booked (12:20 AM) and with a leading zero (04:40 AM) since the card shows two-digit hours.
     */
    public boolean clickCancelOnBookedAppointment(String strStatus, String strProvider) {
        String strCardDate = LocalDate.parse(strBookedDate, CALENDAR_DATE).format(DateTimeFormatter.ofPattern("dd MMM yyyy", java.util.Locale.ENGLISH));
        String strTime = strBookedSlotTime.trim();
        List<String> lstDateTimes = new java.util.ArrayList<>(List.of(strCardDate + " " + strTime));
        if (strTime.indexOf(':') == 1) {
            lstDateTimes.add(strCardDate + " 0" + strTime);
        }
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        for (String strDateTime : lstDateTimes) {
            String strCard = "//mat-card[.//mat-card-title[contains(text(),'" + strDateTime + "')]]"
                    + "[.//p[contains(text(),'" + strStatus + "')]][contains(normalize-space(.),'" + strProvider + "')]";
            if (!waitForElementToAppear(driver, By.xpath(strCard), 15)) {
                continue;
            }
            WebElement card = driver.findElement(By.xpath(strCard));
            jsScrollIntoView(card);
            System.out.println(">>> Booked appointment card :: " + card.getText().replaceAll("\\s+", " "));
            List<WebElement> lstCancel = card.findElements(By.xpath(".//button[contains(translate(normalize-space(.),'CANEL','canel'),'cancel')]"));
            if (lstCancel.isEmpty()) {
                lstCancel = card.findElements(By.xpath("./mat-card-content/div/button"));
            }
            if (lstCancel.isEmpty()) {
                System.out.println(">>> No Cancel button on the booked appointment card");
                return false;
            }
            jsClick(lstCancel.get(0));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            return true;
        }
        System.out.println(">>> Booked appointment card not found :: " + lstDateTimes + " " + strStatus + " " + strProvider);
        printFutureTabCardsOn(strBookedDate);
        return false;
    }

    /** After PAY NOW the wizard shows a 'Payment' dialog (who collects the payment); clicks its OK button. */
    public boolean acceptPaymentDialog() {
        String strDialog = "(//mat-dialog-container | //*[@role='dialog'])[.//*[normalize-space(text())='Payment']]";
        if (!waitForElementToAppear(driver, By.xpath(strDialog), 30)) {
            System.out.println(">>> Payment dialog not shown after PAY NOW");
            return false;
        }
        WebElement dialog = driver.findElement(By.xpath(strDialog));
        System.out.println(">>> Payment dialog :: " + dialog.getText().replaceAll("\\s+", " "));
        jsClick(dialog.findElement(By.xpath(".//button[translate(normalize-space(.),'ok','OK')='OK']")));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return true;
    }

    /** Slot time of the booking (e.g. 02:40 AM). */
    public String getBookedSlotTime() {
        return strBookedSlotTime;
    }

    /** Date of the booking as dd/MM/yyyy. */
    public String getBookedDate() {
        return strBookedDate;
    }

    /** Accepts the Terms & Conditions and confirms the booking. */
    public boolean acceptTermsAndConfirmBooking() {
        jsClick(waitForElementClickable(lnkTermsAndConditions));
        jsClick(waitForElementClickable(btnIAgree));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        jsClick(waitForElementClickable(btnConfirmYourBookingNow));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return true;
    }

    /** Returns true when the booking confirmation is shown without a payment step, then opens Appointments. */
    public boolean verifyBookingConfirmedWithoutPayment() {
        boolean blConfirmed = waitForElement(txtAppointmentConfirmed, 30).isDisplayed();
        boolean blNoPaymentPage = !driver.getCurrentUrl().contains("payment");
        jsClick(waitForElementClickable(btnGoToAppointments));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return blConfirmed && blNoPaymentPage;
    }

    /** Opens My Payments and returns the total number of payment records shown. */
    public int getPaymentRecordCount() {
        String strOrigin = driver.getCurrentUrl().replaceAll("^(https?://[^/]+).*$", "$1");
        driver.get(strOrigin + strMyPaymentsPath);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOf(txtNoPaymentRecords),
                ExpectedConditions.visibilityOf(txtPaymentRecordSummary)));
        Matcher matcher = Pattern.compile("of\\s+(\\d+)\\s+Records").matcher(txtPaymentRecordSummary.getText());
        int inCount = matcher.find() ? Integer.parseInt(matcher.group(1)) : 0;
        System.out.println(">>> My Payments records :: " + inCount);
        waitForLeftMenu();
        return inCount;
    }

    /* After a full page load the left menu is sometimes not rendered; later steps navigate through it. */
    private void waitForLeftMenu() {
        By menuDashboard = By.xpath(elmntLeftMenuDashboard);
        for (int inAttempt = 0; inAttempt < 2; inAttempt++) {
            try {
                new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(20))
                        .until(ExpectedConditions.visibilityOfElementLocated(menuDashboard));
                return;
            } catch (org.openqa.selenium.TimeoutException e) {
                System.out.println(">>> Left menu not rendered, refreshing the page");
                driver.navigate().refresh();
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
        }
    }

    private WebElement waitForElement(WebElement element, int inSeconds) {
        return new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(inSeconds))
                .until(ExpectedConditions.visibilityOf(element));
    }

    /* True when a visible CONTINUE button becomes enabled within a few seconds (i.e. type and slot are selected). */
    private boolean isContinueEnabled() {
        try {
            new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(4))
                    .until(d -> d.findElements(By.xpath(elmntContinueButtons)).stream().anyMatch(e -> e.isDisplayed() && e.isEnabled()));
            return true;
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    private void clickVisibleContinue() {
        WebElement visibleContinue = wait.until(driver -> driver.findElements(By.xpath(elmntContinueButtons)).stream()
                .filter(e -> e.isDisplayed() && e.isEnabled()).findFirst().orElse(null));
        jsClick(visibleContinue);
    }

    private void clickByText(String strTemplate, String strText) {
        WebElement element = waitForElement(By.xpath(strTemplate.replace("<<REPLACEMENT>>", strText)));
        jsClick(element);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
    }

    private void declinePreScreeningIfShown() {
        if (waitForElementToAppear(driver, By.xpath(elmntPreScreeningNoButton))) {
            jsClick(driver.findElement(By.xpath(elmntPreScreeningNoButton)));
            waitForElementDisappear(driver, By.xpath(elmntPreScreeningNoButton));
        }
    }
}
