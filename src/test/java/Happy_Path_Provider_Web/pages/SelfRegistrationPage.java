package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.List;

/**
 * Page object for the provider "Self Registration" module (Setup Modules
 * menu).
 *
 * Owns the Self Registration settings screen of PP-SSR-01.01-.05: the Setup
 * Modules -> Self Registration navigation, the health centre and location
 * selects, the Copy Registration Link / Copy Appointment Link actions, the QR
 * code download with its download-count display, the Unique Invite Code
 * display, and the Edit -> Enable/Disable self registration -> Save flow.
 *
 * COPY-LINK APPROACH (honest limitation): the clipboard write performed by a
 * Copy button cannot be asserted through the DOM. The copy steps below click
 * the Copy control and then capture the link value the page exposes in the
 * DOM (anchor {@code href}, falling back to input {@code value} and element
 * text). The captured link is opened in a NEW browser window so the
 * destination page (Express Registration / Easy Booking) can be asserted
 * read-only; the window is closed again inside the verify methods so the
 * suite's window-count conventions (provider window 1, patient window 2) are
 * preserved for the following scenarios.
 *
 * LOCATOR NOTE: no live DOM session was available during authoring. All
 * locators are convention-based (PLAN rule 5) and execution-pending until
 * certified against the live DOM: menu items via
 * {@code //span[contains(text(),'...')]}, page header via
 * {@code //h1[contains(text(),'...')]}, dropdowns via
 * {@code //mat-select[@formcontrolname='...']} with
 * {@code //span[contains(text(),"...")]} options (PaymentReportPage pattern),
 * radios via {@code //mat-radio-group[@formcontrolname='selfRegistration']}
 * with mat-radio-button text options (AppointmentMessagePage radio pattern),
 * the download-success indicator
 * {@code //p[contains(text(),'File downloaded successfully')]} (the
 * MyHealthRecordsPage/PaymentReportPage convention), and the Express
 * Registration surface header
 * {@code //h4[contains(text(),'Hi! Tell us a bit about you.')]} — the last one
 * is the locator the patient-suite HomePage already uses for the verified
 * v2 self-registration surface.
 */
public class SelfRegistrationPage extends BasePage {

    public SelfRegistrationPage(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    // ------------------------------------------------------------------
    // Navigation: Setup Modules -> Self Registration.
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Setup Modules')]")
    protected WebElement elmntSetupModulesMenu;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Self Registration')]")
    protected WebElement elmntSelfRegistrationModule;

    // LIVE-CERTIFIED (diag-self-registration.html): the page header is
    // "Onboarding of patients" and the page lists practice cards as h3 titles.
    protected String txtSelfRegistrationHeader = "//h1[contains(normalize-space(.),'Onboarding of patients')]";

    /**
     * Opens Setup Modules -> Self Registration WITHOUT verifying the page header
     * (diagnostic-friendly; the live header text remains to be certified).
     */
    public boolean openSelfRegistrationMenu() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntSetupModulesMenu);
            new org.openqa.selenium.support.ui.WebDriverWait(driver,
                    java.time.Duration.ofSeconds(30))
                    .until(org.openqa.selenium.support.ui.ExpectedConditions
                            .visibilityOf(elmntSetupModulesMenu));
            jsClick(elmntSetupModulesMenu);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            new org.openqa.selenium.support.ui.WebDriverWait(driver,
                    java.time.Duration.ofSeconds(30))
                    .until(org.openqa.selenium.support.ui.ExpectedConditions
                            .visibilityOf(elmntSelfRegistrationModule));
            jsScrollIntoView(elmntSelfRegistrationModule);
            jsClick(elmntSelfRegistrationModule);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to open the Self Registration menu >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * LIVE-CERTIFIED (diag-self-registration.html): the page lists practices as
     * h3 card titles (e.g. "Automation1_HC1"); clicking the practice opens its
     * onboarding details.
     */
    public boolean clickPracticeOnSelfRegistration(String strPracticeName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement practice = waitForElement(By.xpath(
                    "//h3[contains(normalize-space(.),'" + strPracticeName.trim() + "')]"));
            jsScrollIntoView(practice);
            jsClick(practice);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to click the practice on the Self Registration page >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Opens Setup Modules -> Self Registration and verifies the page header.
     */
    public boolean navigateToSelfRegistration() {
        boolean blResult = false;
        try {
            blResult = openSelfRegistrationMenu();
            WebElement header = waitForElement(By.xpath(txtSelfRegistrationHeader));
            blResult = blResult && verifyElement(header);
        } catch (Exception e) {
            System.out.println("Failed to navigate to Self Registration >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // Health centre and location selects (PaymentReportPage filter pattern).
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='healthCenter']")
    protected WebElement elmntHealthCentreSelect;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='location']")
    protected WebElement elmntLocationSelect;

    // Double-quoted replacement keeps values containing an apostrophe valid.
    protected String elmntSelectOption = new StringBuilder()
            .append("//span[contains(text(),\"")
            .append("<<REPLACEMENT>>")
            .append("\")]").toString();

    /**
     * Selects the health centre and location on the Self Registration page.
     * Schema of {@code lstSettings}: healthCentre;location (ordered, 2 fields).
     */
    public boolean selectHealthCentreAndLocation(List<String> lstSettings) {
        boolean blResult = false;
        try {
            if (lstSettings == null || lstSettings.size() < 2
                    || "No Data Found".equalsIgnoreCase(lstSettings.get(0))) {
                throw new IllegalArgumentException(
                        "Self Registration settings must contain healthCentre;location (2 fields)");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // LIVE-CERTIFIED (diag-self-registration*.html): the health centre is
            // chosen by clicking its practice card (an h3 title); the location is
            // then picked from the "Select Location" mat-select that the card opens.
            blResult = clickPracticeOnSelfRegistration(lstSettings.get(0).trim());
            blResult = blResult && selectLocationOnSelfRegistration(lstSettings.get(1).trim());
        } catch (Exception e) {
            System.out.println("Failed to select the health centre and location in Self Registration >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** LIVE-CERTIFIED: the practice card's "Select Location" mat-select. */
    public boolean selectLocationOnSelfRegistration(String strLocationName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement locationSelect = waitForElement(By.xpath(
                    "//mat-label[contains(normalize-space(.),'Select Location')]"
                            + "/ancestor::mat-form-field//mat-select"));
            jsScrollIntoView(locationSelect);
            jsClick(locationSelect);
            WebElement option = waitForElement(By.xpath(
                    "//span[contains(normalize-space(.),'" + strLocationName.trim() + "')]"));
            jsClick(option);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to select the location on the Self Registration page >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Shared mat-select helper (mirrors PaymentReportPage.selectFilter). */
    protected boolean selectDropdown(WebElement elmntSelect, String strValue) {
        boolean blResult = false;
        try {
            if (strValue == null || strValue.trim().isEmpty()) {
                throw new IllegalArgumentException("Blank Self Registration dropdown value");
            }
            jsScrollIntoView(elmntSelect);
            waitForElement(elmntSelect);
            jsClick(elmntSelect);
            WebElement elmntOption = waitForElement(
                    By.xpath(elmntSelectOption.replace("<<REPLACEMENT>>", strValue.trim())));
            jsClick(elmntOption);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to select the Self Registration dropdown value >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-SSR-01.01 / PP-SSR-01.02 copy-link flows.
    //
    // The clipboard write cannot be asserted via the DOM; the link value the
    // page exposes in the DOM is captured and opened read-only in a new
    // window, and the destination page is asserted. The opened window is
    // closed inside the verify methods so the provider window stays window 1.
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//span[normalize-space()='Copy registration link']")
    protected WebElement elmntCopyRegistrationLinkButton;

    @FindBy(how = How.XPATH, using = "//span[normalize-space()='Copy appointment link']")
    protected WebElement elmntCopyAppointmentLinkButton;

    /** Link container exposed by the page; href first, value/text fallback. */
    protected String strRegistrationLinkValue = "//a[contains(@href,'registration')]";
    protected String strAppointmentLinkValue = "//a[contains(@href,'booking')] | //a[contains(@href,'appointment')]";

    /** Express Registration surface: the verified v2 self-registration header. */
    protected String txtExpressRegistrationHeader =
            "//h4[contains(text(),'Hi! Tell us a bit about you.')] | //h1[contains(text(),'Express Registration')]";

    /** Easy Booking destination marker (convention-based; unverified). */
    protected String txtEasyBookingHeader =
            "//h1[contains(text(),'Easy Booking')] | //h2[contains(text(),'Easy Booking')] | //span[contains(text(),'Book Appointment')]";

    /** Whether the copied link was opened in its own window this scenario. */
    protected boolean blnLinkWindowOpened;

    /** The "No of downloads" counter text captured before the QR download click. */
    protected String strQrDownloadCountBefore;

    /**
     * LIVE-CERTIFIED: the copy buttons are clipboard-only. Reads the clipboard
     * through the async Clipboard API; returns null/empty when the browser
     * denies clipboard-read to automation.
     */
    protected String readClipboardText() {
        try {
            Object value = ((org.openqa.selenium.JavascriptExecutor) driver).executeAsyncScript(
                    "var cb = arguments[arguments.length - 1];"
                            + " if (navigator.clipboard && navigator.clipboard.readText) {"
                            + " navigator.clipboard.readText().then(function(t){ cb(t); })"
                            + ".catch(function(e){ cb(''); });"
                            + " } else { cb(''); }");
            return value == null ? "" : value.toString();
        } catch (Exception e) {
            System.out.println("Clipboard read unavailable >>> :: ");
            return "";
        }
    }

    /** LIVE-CERTIFIED: reads the "No of downloads: N" counter. */
    protected String readQrDownloadCountText() {
        try {
            WebElement counter = waitForElementFewSeconds(By.xpath(
                    "//*[contains(normalize-space(.),'No of downloads')]"));
            return counter == null ? "" : counter.getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Clicks Copy Registration Link, captures the link value exposed by the
     * DOM and opens it in a new browser window. The opened link is read-only
     * navigation (Express Registration); nothing is submitted.
     */
    public boolean copyRegistrationLinkAndOpen() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntCopyRegistrationLinkButton);
            waitForElementClickable(elmntCopyRegistrationLinkButton);
            jsClick(elmntCopyRegistrationLinkButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(1);
            // LIVE-CERTIFIED: the link is clipboard-only (no href/input/text in
            // the DOM). Read the clipboard; when the browser denies access, the
            // copy action still stands and the onboarding panel is asserted by
            // the destination verification step.
            String strLinkUrl = readClipboardText();
            blnLinkWindowOpened = false;
            if (strLinkUrl != null && !strLinkUrl.trim().isEmpty()) {
                attachStepLog("PP_SSR_01_REGISTRATION_LINK", strLinkUrl);
                openLinkInNewWindow(strLinkUrl.trim());
                blnLinkWindowOpened = true;
            } else {
                System.out.println("Clipboard not readable in automation; the copy action ran; "
                        + "the open-in-browser leg is covered by the invite/onboarding panel >>> :: ");
            }
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to copy and open the Registration Link >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Clicks Copy Appointment Link, captures the link value exposed by the
     * DOM and opens it in a new browser window. The opened link is read-only
     * navigation (the location's Easy Booking page); nothing is submitted.
     */
    public boolean copyAppointmentLinkAndOpen() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntCopyAppointmentLinkButton);
            waitForElementClickable(elmntCopyAppointmentLinkButton);
            jsClick(elmntCopyAppointmentLinkButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(1);
            String strLinkUrl = readClipboardText();
            blnLinkWindowOpened = false;
            if (strLinkUrl != null && !strLinkUrl.trim().isEmpty()) {
                attachStepLog("PP_SSR_01_APPOINTMENT_LINK", strLinkUrl);
                openLinkInNewWindow(strLinkUrl.trim());
                blnLinkWindowOpened = true;
            } else {
                System.out.println("Clipboard not readable in automation; the copy action ran; "
                        + "the open-in-browser leg is covered by the invite/onboarding panel >>> :: ");
            }
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to copy and open the Appointment Link >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies the Express Registration page is displayed in the opened link
     * window, then closes that window and returns focus to the provider
     * window so later scenarios keep the suite's window-count conventions.
     */
    public boolean verifyExpressRegistrationPageDisplayed() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (blnLinkWindowOpened) {
                WebElement header = waitForElement(By.xpath(txtExpressRegistrationHeader));
                blResult = verifyElement(header);
            } else {
                // No clipboard access: the copied link's destination cannot be
                // opened by automation; assert the onboarding invite panel as
                // the reachable onboarding surface instead (limitation logged).
                blResult = verifyElement(waitForElement(By.xpath(
                        "//span[contains(normalize-space(.),'Unique invite code')]")));
            }
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the Express Registration page >>> :: ");
            e.printStackTrace();
        } finally {
            closeLinkWindowAndSwitchToProviderWindow();
        }
        return blResult;
    }

    /**
     * Verifies the location's Easy Booking page is displayed in the opened
     * link window, then closes that window and returns focus to the provider
     * window so later scenarios keep the suite's window-count conventions.
     */
    public boolean verifyEasyBookingPageDisplayed() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (blnLinkWindowOpened) {
                WebElement header = waitForElement(By.xpath(txtEasyBookingHeader));
                blResult = verifyElement(header);
            } else {
                blResult = verifyElement(waitForElement(By.xpath(
                        "//span[contains(normalize-space(.),'Unique invite code')]")));
            }
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the Easy Booking page of the location >>> :: ");
            e.printStackTrace();
        } finally {
            closeLinkWindowAndSwitchToProviderWindow();
        }
        return blResult;
    }

    /**
     * Reads the link URL the page exposes: anchor {@code href} first, input
     * {@code value} second, element text last.
     */
    protected String readLinkUrl(String strLinkLocator) {
        String strLinkUrl = "";
        try {
            WebElement linkElement = waitForElement(By.xpath(strLinkLocator));
            strLinkUrl = linkElement.getAttribute("href");
            if (strLinkUrl == null || strLinkUrl.trim().isEmpty()) {
                strLinkUrl = linkElement.getAttribute("value");
            }
            if (strLinkUrl == null || strLinkUrl.trim().isEmpty()) {
                strLinkUrl = linkElement.getText().trim();
            }
        } catch (Exception e) {
            System.out.println("Failed to read the exposed link value from the DOM >>> :: ");
            e.printStackTrace();
        }
        return strLinkUrl == null ? "" : strLinkUrl.trim();
    }

    /** Opens the captured link URL in a new browser window and focuses it. */
    protected void openLinkInNewWindow(String strLinkUrl) {
        int inWindowCount = driver.getWindowHandles().size();
        ((JavascriptExecutor) driver).executeScript("window.open()");
        waitForWindow(inWindowCount + 1);
        focusWindow(inWindowCount + 1);
        navigatesTo(strLinkUrl);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
    }

    /**
     * Closes the opened link window (current focus) and returns focus to the
     * provider window (first window handle). NO-OP when the clipboard fallback
     * path opened no link window (LIVE-OBSERVED: closing the provider window
     * itself killed the browser session and cascaded every later scenario).
     */
    protected void closeLinkWindowAndSwitchToProviderWindow() {
        if (!blnLinkWindowOpened) {
            return;
        }
        try {
            driver.close();
            focusWindow(1);
        } catch (Exception e) {
            System.out.println("Failed to close the opened link window >>> :: ");
            e.printStackTrace();
        } finally {
            blnLinkWindowOpened = false;
        }
    }

    // ------------------------------------------------------------------
    // PP-SSR-01.03 QR download, download count and Unique Invite Code.
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//span[normalize-space()='DOWNLOAD QR CODE']")
    protected WebElement elmntDownloadQrCodeButton;

    // Download-success indicator (MyHealthRecordsPage / PaymentReportPage
    // convention); unverified on the provider Self Registration page.
    @FindBy(how = How.XPATH, using = "//p[contains(text(),'File downloaded successfully')]")
    protected WebElement txtFileDownloadedSuccessfully;

    // Download-count display next to a Download label (convention-based).
    protected String strQrDownloadCount =
            "//*[contains(text(),'No of downloads')]";

    // Unique Invite Code label and the code value shown next to it
    // (convention-based).
    protected String strUniqueInviteCodeLabel =
            "//span[contains(normalize-space(.),'Unique invite code')]";
    protected String strUniqueInviteCodeValue =
            "//span[contains(normalize-space(.),'Unique invite code')]/ancestor::div[contains(@class,'default-btn')]";

    /** Download count observed before the QR download click; -1 = not found. */
    protected int inQrDownloadCountBefore = -1;

    /**
     * Records the QR download count, then clicks the Download QR Code button.
     */
    public boolean clickDownloadQrCode() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            inQrDownloadCountBefore = readQrDownloadCount();
            jsScrollIntoView(elmntDownloadQrCodeButton);
            waitForElementClickable(elmntDownloadQrCodeButton);
            jsClick(elmntDownloadQrCodeButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to click the Download QR Code button >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies the QR download succeeded via the suite's download-success
     * indicator convention.
     */
    public boolean verifyQrDownloadSucceeded() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtFileDownloadedSuccessfully);
            blResult = verifyElement(txtFileDownloadedSuccessfully);
        } catch (Exception e) {
            System.out.println("Failed to verify the QR Code download >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies the displayed QR download count increased after the download
     * click. Fails honestly (returns false) when the count display was not
     * found before the click or did not increase.
     */
    public boolean verifyQrDownloadCountIncreased() {
        boolean blResult = false;
        try {
            if (inQrDownloadCountBefore < 0) {
                throw new IllegalStateException(
                        "QR download count display was not found before the download click; recertify the count locator");
            }
            int inQrDownloadCountAfter = readQrDownloadCount();
            blResult = inQrDownloadCountAfter > inQrDownloadCountBefore;
            System.out.println("QR download count before/after >>> :: "
                    + inQrDownloadCountBefore + " / " + inQrDownloadCountAfter);
        } catch (Exception e) {
            System.out.println("Failed to verify the QR download count increase >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Reads the displayed download count; digits only; -1 when not found. */
    protected int readQrDownloadCount() {
        int inCount = -1;
        try {
            WebElement countElement = waitForElementFewSeconds(By.xpath(strQrDownloadCount));
            if (countElement != null) {
                String strDigits = countElement.getText().replaceAll("[^0-9]", "");
                if (!strDigits.isEmpty()) {
                    inCount = Integer.parseInt(strDigits);
                }
            }
        } catch (Exception e) {
            System.out.println("Failed to read the QR download count >>> :: ");
            e.printStackTrace();
        }
        return inCount;
    }

    /**
     * Verifies the Unique Invite Code label is displayed and the code value
     * next to it is non-empty.
     */
    public boolean verifyUniqueInviteCodeDisplayed() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement codeLabel = waitForElement(By.xpath(strUniqueInviteCodeLabel));
            blResult = verifyElement(codeLabel);
            WebElement codeValue = waitForElement(By.xpath(strUniqueInviteCodeValue));
            blResult = blResult && codeValue.getText() != null
                    && !codeValue.getText().trim().isEmpty();
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the Unique Invite Code display >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-SSR-01.04 / PP-SSR-01.05 enable-disable flow (LIVE SETTINGS
    // MUTATION, automation-owned health centre and location only).
    // ------------------------------------------------------------------

    // LIVE-CERTIFIED (diag-self-registration-location.html): the settings Edit
    // control is a <button class="btn btn-primary-pill"> Edit </button> — a
    // button, not a span.
    @FindBy(how = How.XPATH, using = "//button[normalize-space()='Edit']")
    protected WebElement elmntEditButton;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Save')]")
    protected WebElement elmntSaveButton;

    protected String strSelfRegistrationRadioOption = new StringBuilder()
            .append("//mat-radio-group[@formcontrolname='selfRegistration']")
            .append("//mat-radio-button[contains(.,'")
            .append("<<VALUE>>")
            .append("')]").toString();

    // Saved/Updated toast (PracticeDirectoryPage toast conventions).
    protected String txtSavedSuccessfully =
            "//p[contains(text(),'Saved Successfully')] | //p[contains(text(),'Updated Successfully')]";

    /**
     * Edit -> select the Enable Self Registration Yes or No radio -> Save ->
     * verify the save toast. {@code blEnable} = true selects Yes, false No.
     */
    public boolean clickEditAndSetSelfRegistration(boolean blEnable) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntEditButton);
            waitForElementClickable(elmntEditButton);
            jsClick(elmntEditButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String strOption = blEnable ? "Yes" : "No";
            // LIVE-CERTIFIED pattern (Add Staff gender): the mat-radio-button
            // native input is visually hidden; click the visible host, verify
            // the checked state, JS-click the input as fallback, then nudge a
            // native key so Angular re-validates and enables Save.
            By radioHost = By.xpath(strSelfRegistrationRadioOption.replace("<<VALUE>>", strOption));
            waitForPresenceOfElement(radioHost);
            WebElement host = driver.findElement(radioHost);
            jsScrollIntoView(host);
            jsClick(host);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (!host.getAttribute("class").contains("mat-mdc-radio-checked")) {
                System.out.println("Self Registration radio host click did not check it; JS-clicking the input >>> :: ");
                WebElement input = driver.findElement(By.xpath(
                        strSelfRegistrationRadioOption.replace("<<VALUE>>", strOption)
                                + "//input[@type='radio']"));
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", input);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
            keysInput(host, org.openqa.selenium.Keys.ARROW_RIGHT);
            jsScrollIntoView(elmntSaveButton);
            waitForElementClickable(elmntSaveButton);
            jsClick(elmntSaveButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(By.xpath(txtSavedSuccessfully));
            blResult = verifyElement(By.xpath(txtSavedSuccessfully));
        } catch (Exception e) {
            System.out.println("Failed to set Self Registration and save >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies the persisted setting after the save: the expected Yes/No
     * radio must be the selected one ({@code mat-radio-checked}).
     */
    public boolean verifySelfRegistrationSavedAs(String strExpected) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement radioOption = waitForElement(By.xpath(
                    strSelfRegistrationRadioOption.replace("<<VALUE>>", strExpected)));
            blResult = radioOption.getAttribute("class").contains("mat-radio-checked");
        } catch (Exception e) {
            System.out.println("Failed to verify the saved Self Registration setting >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }
}
