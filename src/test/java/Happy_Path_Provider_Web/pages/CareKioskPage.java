package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

/**
 * Page object for the provider "Care Kiosk" module (Setup Modules menu).
 *
 * Owns PP-SSR-06.01 "Enable Care Kiosk" and PP-SSR-06.02 "Disable Care
 * Kiosk": Setup Modules -> Care Kiosk -> open; verify the proper Kiosk
 * Facility ID and Health Centre are mapped; Enable/Disable the Kiosk
 * toggle -> Save; then verify the patient-portal effect (Care Kiosk menu
 * displayed with a generated QR code after Enable; menu not displayed
 * after Disable).
 *
 * LIVE BOUNDARY: the toggle save is a live Care Kiosk settings mutation
 * of the logged-in provider's facility. Enable (06.01) and Disable
 * (06.02) are the source-verified variants and are self-cancelling when
 * the pair runs in order; no extra cleanup is performed.
 *
 * NAVIGATION NOTE: the "Setup Modules" entry and the Angular Material
 * form conventions below follow the verified pattern already used by
 * {@code OnlinePaymentSettingsPage}, {@code SMSSettingsPage},
 * {@code RecallSettingPage} (Setup Modules navigation, Save span,
 * "Changes saved successfully" popup) and {@code ConfigureServicesPage}
 * (mat-slide-toggle conventions). The specific "Care Kiosk" submenu,
 * facility-ID / health-centre mapping display, Kiosk toggle and the
 * patient-portal Care Kiosk menu / QR-code locators have NOT been
 * certified against the live DOM: live discovery was blocked by the
 * two-step-verification login and the LIVE BOUNDARY that prohibits
 * saving live settings during authoring. They remain execution-pending
 * and must be certified before a live run.
 *
 * PATIENT-VIEW NOTE: the patient-portal verification methods follow the
 * established precedent of the patient-view section of
 * {@code PracticeDirectoryPage} (batch pra01-rest, PP-PRA-01.10): they
 * run in the patient-portal window opened by the existing patient login
 * binding, using the shared driver. No patient page is modified.
 */
public class CareKioskPage extends BasePage {

    public CareKioskPage(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    // ------------------------------------------------------------------
    // Setup Modules -> Care Kiosk navigation.
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Setup Modules')]")
    protected WebElement elmntSetupModules;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Care Kiosk')]")
    protected WebElement elmntCareKioskMenu;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Care Kiosk')]")
    protected WebElement elmntCareKioskHeader;

    // ------------------------------------------------------------------
    // Kiosk Facility ID & Health Centre mapping verification.
    // Angular Material conventions; unverified.
    // ------------------------------------------------------------------

    @FindAll({
            @FindBy(how = How.XPATH, using = "//input[@formcontrolname='facilityId']"),
            @FindBy(how = How.XPATH, using = "//input[@formcontrolname='kioskFacilityId']"),
            @FindBy(how = How.XPATH, using = "//input[@id='facilityId']")
    })
    protected WebElement elmntFacilityId;

    // Mapped health-centre display: mat-select selected value, or a
    // p/span output cell (PracticeDirectoryPage value-text convention).
    // Double-quoted replacement keeps values containing an apostrophe valid.
    protected String strMappedHealthCentreText = new StringBuilder()
            .append("//mat-select[@formcontrolname='healthCenter']//span[contains(normalize-space(),\"")
            .append("<<VALUE>>")
            .append("\")] | //p[contains(normalize-space(),'")
            .append("<<VALUE>>")
            .append("')] | //span[contains(normalize-space(),'")
            .append("<<VALUE>>")
            .append("')]").toString();

    // ------------------------------------------------------------------
    // Kiosk toggle and Save. mat-slide-toggle conventions mirror
    // ConfigureServicesPage; the state is asserted through the
    // aria-checked attribute of the toggle host.
    // ------------------------------------------------------------------

    @FindAll({
            @FindBy(how = How.XPATH, using = "//mat-slide-toggle[@formcontrolname='enableKiosk']"),
            @FindBy(how = How.XPATH, using = "//mat-slide-toggle[@formcontrolname='kioskEnabled']"),
            @FindBy(how = How.XPATH, using = "//mat-slide-toggle[@formcontrolname='Enabled']")
    })
    protected WebElement elmntKioskToggle;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Save')]")
    protected WebElement elmntSaveButton;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Changes saved successfully')]")
    protected WebElement txtChangesSavedSuccessfully;

    /**
     * Opens Setup Modules -> Care Kiosk and verifies the setup page opens
     * (source steps 1 and expected result 1 of both cases).
     */
    /** Finds the Care Kiosk menu entry: Setup Modules, then Setup Practice, then the Navigation Search box. */
    private WebElement findCareKioskMenuEntry() throws InterruptedException {
        String strXpath = "//*[self::span or self::a][contains(normalize-space(.),'Care Kiosk')][string-length(normalize-space(.)) < 30]";
        for (int inPass = 0; inPass < 3; inPass++) {
            for (WebElement e : driver.findElements(By.xpath(strXpath))) {
                try { if (e.isDisplayed()) { System.out.println(">>> Care Kiosk menu found :: pass " + inPass); jsScrollIntoView(e); return e; } } catch (Exception ignore) { }
            }
            if (inPass == 0) {
                // Setup Modules may have been collapsed by the toggle click; open it again, then try Setup Practice.
                for (String strMenu : new String[] {"Setup Modules", "Setup Practice"}) {
                    try { jsClick(driver.findElement(By.xpath("(//span[normalize-space(text())='" + strMenu + "'])[1]"))); Thread.sleep(1500); } catch (Exception ignore) { }
                    for (WebElement e : driver.findElements(By.xpath(strXpath))) {
                        try { if (e.isDisplayed()) { System.out.println(">>> Care Kiosk menu found under " + strMenu); jsScrollIntoView(e); return e; } } catch (Exception ignore) { }
                    }
                }
            } else if (inPass == 1) {
                try {
                    WebElement search = driver.findElement(By.xpath("(//input[contains(@placeholder,'Navigation Search')] | //*[normalize-space(text())='Navigation Search']/ancestor::*[.//input][1]//input)[1]"));
                    jsClick(search);
                    search.clear();
                    search.sendKeys("Care Kiosk");
                    Thread.sleep(2000);
                } catch (Exception e) { System.out.println(">>> Navigation Search not usable :: " + e.getMessage()); }
            }
        }
        StringBuilder sb = new StringBuilder();
        for (WebElement e : driver.findElements(By.xpath("//mat-sidenav//span | //nav//span"))) {
            try { if (e.isDisplayed() && !e.getText().trim().isEmpty()) sb.append(e.getText().trim()).append(" | "); } catch (Exception ignore) { }
        }
        System.out.println(">>> Care Kiosk menu NOT found; visible menu items :: " + sb);
        takeScreenshot(driver);
        throw new RuntimeException("Care Kiosk menu not found");
    }

    public boolean navigateToCareKioskSetup() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntSetupModules);
            waitForElement(elmntSetupModules);
            jsClick(elmntSetupModules);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsClick(findCareKioskMenuEntry());
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntCareKioskHeader);
            takeScreenshot(driver);
            blResult = verifyElement(elmntCareKioskHeader);
        } catch (Exception e) {
            System.out.println("Failed to navigate to the Care Kiosk setup page >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies the proper Kiosk Facility ID and Health Centre are mapped
     * (source step 2 of both cases): the facility ID must display a
     * non-empty value, and when an expected facility ID is supplied it
     * must match exactly; the mapped health centre must display the
     * expected health centre value.
     */
    public boolean verifyFacilityIdAndHealthCentreMapping(String strFacilityId, String strHealthCentre) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntFacilityId);
            String strActualFacilityId = elmntFacilityId.getAttribute("value");
            blResult = strActualFacilityId != null && !strActualFacilityId.trim().isEmpty();
            if (blResult && strFacilityId != null && !strFacilityId.trim().isEmpty()) {
                blResult = strActualFacilityId.trim().equalsIgnoreCase(strFacilityId.trim());
            }
            if (blResult) {
                WebElement mappedHealthCentre = waitForElement(By.xpath(
                        strMappedHealthCentreText.replace("<<VALUE>>", strHealthCentre.trim())));
                blResult = verifyElement(mappedHealthCentre);
            }
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the Kiosk Facility ID and Health Centre mapping >>> :: ");
            e.printStackTrace();
            blResult = false;
        }
        return blResult;
    }

    /**
     * Enables the Kiosk toggle and clicks Save (source step 3 of
     * PP-SSR-06.01): the toggle is clicked only when it is not already
     * enabled, the save-success popup is verified, and the persisted
     * enabled state is re-asserted after the save.
     */
    public boolean enableKioskToggleAndSave() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntKioskToggle);
            waitForElement(elmntKioskToggle);
            if (!"true".equalsIgnoreCase(elmntKioskToggle.getAttribute("aria-checked"))) {
                jsClick(elmntKioskToggle);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
            blResult = "true".equalsIgnoreCase(elmntKioskToggle.getAttribute("aria-checked"));
            blResult = blResult && saveAndVerifyPersistedState("true");
        } catch (Exception e) {
            System.out.println("Failed to enable the Care Kiosk toggle and save >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Disables the Kiosk toggle and clicks Save (source step 3 of
     * PP-SSR-06.02): the toggle is clicked only when it is currently
     * enabled, the save-success popup is verified, and the persisted
     * disabled state is re-asserted after the save.
     */
    public boolean disableKioskToggleAndSave() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntKioskToggle);
            waitForElement(elmntKioskToggle);
            if ("true".equalsIgnoreCase(elmntKioskToggle.getAttribute("aria-checked"))) {
                jsClick(elmntKioskToggle);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
            blResult = "false".equalsIgnoreCase(elmntKioskToggle.getAttribute("aria-checked"));
            blResult = blResult && saveAndVerifyPersistedState("false");
        } catch (Exception e) {
            System.out.println("Failed to disable the Care Kiosk toggle and save >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Clicks Save, verifies the success popup and the persisted toggle state. */
    protected boolean saveAndVerifyPersistedState(String strExpectedCheckedState) {
        boolean blResult = false;
        try {
            jsScrollIntoView(elmntSaveButton);
            waitForElement(elmntSaveButton);
            jsClick(elmntSaveButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtChangesSavedSuccessfully);
            blResult = verifyElement(txtChangesSavedSuccessfully);
            blResult = blResult && strExpectedCheckedState.equalsIgnoreCase(
                    elmntKioskToggle.getAttribute("aria-checked"));
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to save the Care Kiosk setting and verify the persisted state >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // Patient-portal effect verification (PP-SSR-06.01 / PP-SSR-06.02
    // expected result 2). Runs in the patient-portal window opened by
    // the existing patient login binding, per the PracticeDirectoryPage
    // patient-view precedent. Convention-based Angular Material
    // locators; execution-pending live-DOM certification.
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Care Kiosk')]")
    protected WebElement elmntPatientCareKioskMenu;

    // QR-code display: img/canvas with a qr name in src, alt or class
    // (both spellings covered). Compound convention locator; unverified.
    protected String elmntQRCodeImage = new StringBuilder()
            .append("//img[contains(@src,'qr') or contains(@src,'QR') or contains(@alt,'QR')")
            .append(" or contains(@class,'qr') or contains(@class,'QR')]")
            .append(" | //canvas[contains(@class,'qr') or contains(@class,'QR')]").toString();

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Care Kiosk')] | //h2[contains(text(),'Care Kiosk')]")
    protected WebElement elmntPatientCareKioskPageHeader;

    /**
     * Verifies the patient-portal Care Kiosk menu is displayed and opens
     * it to confirm the QR code is generated (PP-SSR-06.01 expected
     * result 2: "Patient portal -> Care Kiosk Menu should display ->
     * QR code should generated").
     */
    public boolean verifyPatientCareKioskMenuWithQRCode() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntPatientCareKioskMenu);
            waitForElement(elmntPatientCareKioskMenu);
            blResult = verifyElement(elmntPatientCareKioskMenu);
            jsClick(elmntPatientCareKioskMenu);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement qrCodeImage = waitForElement(By.xpath(elmntQRCodeImage));
            blResult = blResult && verifyElement(qrCodeImage);
            blResult = blResult && verifyElement(elmntPatientCareKioskPageHeader);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the patient Care Kiosk menu with the QR code >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies the patient-portal Care Kiosk menu is not displayed
     * (PP-SSR-06.02 expected result 2: "Patient portal -> Care Kiosk
     * Menu should not display").
     */
    public boolean verifyPatientCareKioskMenuNotDisplayed() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // invisibilityOfElementLocated treats a never-present element
            // as invisible, so a missing menu resolves to true.
            blResult = waitForElementDisappear(driver, By.xpath(
                    "//span[contains(text(),'Care Kiosk')]"));
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the patient Care Kiosk menu is not displayed >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }
}
