package New_Happy_Path.pages;

import cap.common.BasePage;
import cap.utilities.DateUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;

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

    protected String strBookedSlotTime;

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
        clickByText(elmntServiceOrCategory, strCategory);
        clickByText(elmntServiceOrCategory, strService);
        return true;
    }

    /** Chooses how to find the appointment (e.g. My usual provider) and answers the pre-screening with No. */
    public boolean selectFindOption(String strFindOption) {
        clickByText(elmntFindOption, strFindOption);
        declinePreScreeningIfShown();
        return true;
    }

    /** Returns true when the Date & Time step shows the expected location. */
    public boolean verifyLocation(String strLocation) {
        return waitForElement(By.xpath(elmntSelectedLocation.replace("<<REPLACEMENT>>", strLocation))).isDisplayed();
    }

    /** Selects the available date for the given DateUtil token (e.g. AFTER_THREE_DAYS), moving to the next month if needed. */
    public boolean selectAvailableDate(String strDateToken) {
        String strDate = DateUtil.getDate(strDateToken, "dd/MM/yyyy");
        By dateLocator = By.xpath(elmntAvailableDate.replace("<<REPLACEMENT>>", strDate));
        // The calendar loads behind a page loader; give it time before deciding the date is in the next month.
        if (!waitForElementToAppear(driver, dateLocator)) {
            jsClick(waitForElement(btnNextMonth));
        }
        jsClick(waitForElement(dateLocator, 30));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return true;
    }

    /** Selects the appointment type (Video / Phone / In-person) and the first available time slot. */
    public boolean selectAppointmentTypeAndFirstSlot(String strAppointmentType) {
        jsClick(waitForElementClickable(By.xpath(elmntAppointmentType.replace("<<REPLACEMENT>>", strAppointmentType))));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        WebElement firstSlot = waitForElementClickable(By.xpath(elmntAvailableSlots));
        strBookedSlotTime = firstSlot.getText().trim();
        System.out.println(">>> Selected slot :: " + strBookedSlotTime);
        jsClick(firstSlot);
        clickVisibleContinue();
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return waitForElement(btnConfirmYourBookingNow).isDisplayed();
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
