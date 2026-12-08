package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.List;

/**
 * Page object for the provider "Online Practice T&Cs" module.
 *
 * Owns PP-PRA-02.01-.04 "Edit, publish and audit practice terms": select the
 * health centre, edit the practice terms text, Save as Final / Save as Draft,
 * the Mark as Final -> Next -> Publish (default) -> Save -> OK -> Continue
 * publish flow, the View Audit -> More Info audit view, and the patient-side
 * "My Health Centre" display of the published terms for PP-PRA-02.03.
 *
 * LIVE BOUNDARY: the publish flow (PP-PRA-02.03) is a live mutation that makes
 * the practice terms visible to patients. It is authored only here and must
 * run solely against the automation practice health centre in an authorized
 * execution.
 *
 * NAVIGATION AND LOCATOR NOTE: the "Setup Practice" entry and the Angular
 * Material form conventions below follow the verified patterns already used
 * by {@code ManageProvidersPage} / {@code PracticeDirectoryPage} (Setup
 * Practice navigation, spinner waits) and the settings pages
 * ({@code //mat-select[@formcontrolname='healthCenter']} used by seven sibling
 * pages, exact-text span buttons, mat-radio-button publish options,
 * {@code //mat-progress-spinner[@role='progressbar']} spinner waits). The
 * specific "Online Practice T&Cs" submenu, terms editor, publish wizard,
 * audit grid and patient-side terms locators have NOT been certified against
 * the live DOM: live discovery was not available during authoring. They are
 * convention-based, remain execution-pending and must be certified before a
 * live run.
 */
public class PracticeTermsPage extends BasePage {

    public PracticeTermsPage(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    // ----- Navigation (convention mirrors ManageProvidersPage / PracticeDirectoryPage) -----

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Setup Practice')]")
    protected WebElement elmntSetupPracticeButton;

    // LIVE-CERTIFIED: the menu item is a router-link anchor
    // <a class="test-anchor" href="/settings/setup-online"> containing the
    // line-broken label span; clicking the ANCHOR (not the inner span) navigates.
    @FindBy(how = How.XPATH, using = "//a[contains(@href,'setup-online')]")
    protected WebElement elmntOnlinePracticeTermsButton;

    // LIVE-CERTIFIED (diag-practice-terms3.html): the page renders no H1 — its
    // headings are h4 'Setup Online' (page title) and h3 'Practice Terms &
    // Conditions' (the & entity breaks a contains(text(),'T&Cs') match). Accept
    // either heading as the page-load marker.
    @FindBy(how = How.XPATH, using = "//h4[normalize-space(.)='Setup Online']"
            + " | //h3[contains(normalize-space(.),'Practice Terms')]")
    protected WebElement txtPracticeTermsHeader;

    // ----- Health centre selection and Edit (healthCenter form control convention) -----

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='healthCenter']")
    protected WebElement elmntHealthCentreSelect;

    protected String strDropdownOption = new StringBuilder()
            .append("//span[contains(text(),'")
            .append("<<NAME>>")
            .append("')]").toString();

    @FindBy(how = How.XPATH, using = "//button[normalize-space()='Edit']")
    protected WebElement elmntEditButton;

    // ----- Terms editor -----

    @FindBy(how = How.XPATH, using = "//textarea[@formcontrolname='practiceTerms']")
    protected WebElement elmntTermsEditor;

    @FindBy(how = How.XPATH, using = "//button[contains(normalize-space(.),'Save As Final')] | //span[normalize-space()='Save As Final']")
    protected WebElement elmntSaveAsFinalButton;

    @FindBy(how = How.XPATH, using = "//button[contains(normalize-space(.),'Save As Draft')] | //span[normalize-space()='Save As Draft']")
    protected WebElement elmntSaveAsDraftButton;

    protected String strLastUpdatedValue = new StringBuilder()
            .append("//span[contains(text(),'Last Updated')]")
            .append("/following-sibling::span").toString();

    /** Last Updated value captured before the terms edit; drives the PP-PRA-02.01 comparison. */
    private String strLastUpdatedBefore;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Saved as draft')]")
    protected WebElement txtSavedAsDraftMessage;

    @FindBy(how = How.XPATH, using = "//mat-chip[contains(text(),'Draft')]")
    protected WebElement txtDraftStatusChip;

    // ----- Publish flow (PP-PRA-02.03) -----

    @FindBy(how = How.XPATH, using = "//button[contains(normalize-space(.),'Mark As Final')] | //span[normalize-space()='Mark as Final']")
    protected WebElement elmntMarkAsFinalButton;

    @FindBy(how = How.XPATH, using = "//span[normalize-space()='Next']")
    protected WebElement elmntNextButton;

    @FindBy(how = How.XPATH, using = "//mat-radio-button[contains(.,'Publish')]")
    protected WebElement elmntPublishRadioOption;

    @FindBy(how = How.XPATH, using = "//span[normalize-space()='Save']")
    protected WebElement elmntPublishSaveButton;

    @FindBy(how = How.XPATH, using = "//span[normalize-space()='OK']")
    protected WebElement elmntOkButton;

    @FindBy(how = How.XPATH, using = "//span[normalize-space()='Continue']")
    protected WebElement elmntContinueButton;

    // ----- Audit view (PP-PRA-02.04) -----

    @FindBy(how = How.XPATH, using = "//span[normalize-space()='View Audit']")
    protected WebElement elmntViewAuditButton;

    @FindBy(how = How.XPATH, using = "//span[normalize-space()='More Info']")
    protected WebElement elmntMoreInfoButton;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Audit')]")
    protected WebElement txtAuditHeader;

    @FindBy(how = How.XPATH, using = "//mat-table//mat-row//span[contains(text(),'Version')]/following-sibling::span")
    protected WebElement txtAuditTermsVersion;

    // ----- Patient side (PP-PRA-02.03 step 2, "My Health Centre") -----
    // Runs after the reused patient portal login binding has navigated the
    // same driver to the patient portal. Menu locator convention mirrors the
    // verified patient pages ("My Health Centres" spans).

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'My Health Centres')])[1]")
    protected WebElement elmntPatientMyHealthCentresMenu;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'My Health Centres')]")
    protected WebElement txtPatientMyHealthCentresHeader;

    protected String strPatientPublishedTerms = new StringBuilder()
            .append("//h1[contains(text(),'My Health Centres')]")
            .append("/following::div[contains(.,'")
            .append("<<NAME>>")
            .append("')]").toString();

    // ------------------------------------------------------------------
    // Navigation
    // ------------------------------------------------------------------

    /** LIVE-CERTIFIED menu path (Setup Practice -> the line-broken T&Cs label). */
    public boolean openPracticeTermsMenu() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSetupPracticeButton);
            jsClick(elmntSetupPracticeButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntOnlinePracticeTermsButton);
            jsClick(elmntOnlinePracticeTermsButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to open the Online Practice T&Cs menu >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean navigateToPracticeTerms() {
        boolean blResult = false;
        try {
            blResult = openPracticeTermsMenu();
            waitForElement(txtPracticeTermsHeader);
            blResult = blResult && verifyElement(txtPracticeTermsHeader);
        } catch (Exception e) {
            System.out.println("Failed to navigate to Online Practice T&Cs >>> :: ");
            e.printStackTrace();
            blResult = false;
        }
        // LIVE-OBSERVED: the SPA menu click flakes under parallel load even on
        // retry. The T&Cs route is live-certified (href=/settings/setup-online),
        // so fall back to navigating directly to that route on the same host.
        if (!blResult) {
            try {
                System.out.println("Falling back to the direct T&Cs route >>> :: ");
                String currentUrl = driver.getCurrentUrl();
                java.net.URI uri = java.net.URI.create(currentUrl);
                String scheme = uri.getScheme() == null ? "https" : uri.getScheme();
                int port = uri.getPort();
                String directUrl = scheme + "://" + uri.getHost()
                        + (port > 0 ? ":" + port : "") + "/settings/setup-online";
                driver.get(directUrl);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(By.xpath("//h4[normalize-space(.)='Setup Online']"
                        + " | //h3[contains(normalize-space(.),'Practice Terms')]"), 30);
                blResult = verifyElement(txtPracticeTermsHeader);
            } catch (Exception e) {
                System.out.println("Direct T&Cs route navigation failed >>> :: ");
                e.printStackTrace();
            }
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-PRA-02.01 / PP-PRA-02.02 / PP-PRA-02.03 - select centre and edit
    // ------------------------------------------------------------------

    /** Selects the health centre and clicks Edit WITHOUT waiting for the editor control (diagnostic-friendly). */
    /** The health centre last selected in the editor flow; drives the editor reopen. */
    protected String strSelectedHealthCentre;

    public boolean selectHealthCentreAndClickEditOnly(String strHealthCentre) {
        boolean blResult = false;
        try {
            if (strHealthCentre == null || strHealthCentre.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Missing health centre data key value; refusing to open the practice terms editor");
            }
            strSelectedHealthCentre = strHealthCentre.trim();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntHealthCentreSelect);
            jsClick(elmntHealthCentreSelect);
            // Wait for the option by LOCATOR so the overlay has time to render
            // (live-observed flake when the element is located before the overlay).
            WebElement centreOption = waitForElement(
                    By.xpath(strDropdownOption.replace("<<NAME>>", strHealthCentre.trim())));
            jsClick(centreOption);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // Wait for the Edit button by LOCATOR with a load-tolerant window
            // (the SPA renders page actions slowly under parallel browsers).
            waitForElement(By.xpath("//button[normalize-space()='Edit']"), 30);
            jsClick(elmntEditButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to select health centre and click Edit (no editor wait) >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectHealthCentreAndEdit(String strHealthCentre) {
        boolean blResult = false;
        try {
            blResult = selectHealthCentreAndClickEditOnly(strHealthCentre);
            // LIVE-CERTIFIED (diag-terms-after-edit-click.html): the editor is a
            // textarea[@formcontrolname='practiceTerms'] with Save As Final/Draft
            // buttons; allow 30s for the slow UAT render.
            waitForElement(By.xpath("//textarea[@formcontrolname='practiceTerms']"), 30);
            // Capture the pre-edit Last Updated value for the PP-PRA-02.01 comparison.
            strLastUpdatedBefore = readLastUpdatedValue();
            blResult = blResult && verifyElement(elmntTermsEditor);
        } catch (Exception e) {
            System.out.println("Failed to select health centre and open the practice terms editor >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * LIVE-CERTIFIED resilience: the editor can auto-close between steps (live
     * observed); waits for the practiceTerms editor and reopens it once through
     * the stored health centre if it is not visible.
     */
    protected WebElement waitForTermsEditorWithReopen() {
        try {
            return waitForElement(By.xpath("//textarea[@formcontrolname='practiceTerms']"), 30);
        } catch (Exception e) {
            System.out.println("Terms editor not visible; reopening once >>> :: ");
            if (strSelectedHealthCentre != null && !strSelectedHealthCentre.trim().isEmpty()) {
                selectHealthCentreAndClickEditOnly(strSelectedHealthCentre);
            }
            return waitForElement(By.xpath("//textarea[@formcontrolname='practiceTerms']"), 30);
        }
    }

    public boolean changeTermsTextAndSaveAsFinal(String strTermsText) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // Re-find the editor by locator; the live page can auto-close the
            // editor between steps, so reopen it once through the stored HC.
            WebElement editor = waitForTermsEditorWithReopen();
            editor.clear();
            enterValue(editor, strTermsText);
            WebElement saveFinal = waitForElement(By.xpath(
                    "//button[contains(normalize-space(.),'Save As Final')]"
                            + " | //span[normalize-space()='Save As Final']"), 20);
            jsScrollIntoView(saveFinal);
            jsClick(saveFinal);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to change the practice terms text and Save as Final >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean changeTermsTextAndSaveAsDraft(String strTermsText) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // Re-find the editor by locator; reopen once if the page auto-closed it.
            WebElement editor = waitForTermsEditorWithReopen();
            editor.clear();
            enterValue(editor, strTermsText);
            WebElement saveDraft = waitForElement(By.xpath(
                    "//button[contains(normalize-space(.),'Save As Draft')]"
                            + " | //span[normalize-space()='Save As Draft']"), 20);
            jsScrollIntoView(saveDraft);
            jsClick(saveDraft);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to change the practice terms text and Save as Draft >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Reads the editor screen's Last Updated value; convention-based sibling span. */
    public String readLastUpdatedValue() {
        String strValue = "";
        try {
            WebElement lastUpdated = waitForElementFewSeconds(By.xpath(strLastUpdatedValue));
            strValue = lastUpdated.getText().trim();
        } catch (Exception e) {
            System.out.println("Failed to read the practice terms Last Updated value >>> :: ");
            e.printStackTrace();
        }
        return strValue;
    }

    /** PP-PRA-02.01 expected result: the Last Updated date/time changed after Save as Final. */
    public boolean verifyLastUpdatedChanged() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String strLastUpdatedAfter = readLastUpdatedValue();
            blResult = strLastUpdatedAfter != null
                    && !strLastUpdatedAfter.isEmpty()
                    && strLastUpdatedBefore != null
                    && !strLastUpdatedBefore.isEmpty()
                    && !strLastUpdatedAfter.equalsIgnoreCase(strLastUpdatedBefore);
            System.out.println("Practice terms Last Updated before :: " + strLastUpdatedBefore
                    + " >>> after :: " + strLastUpdatedAfter);
        } catch (Exception e) {
            System.out.println("Failed to verify the practice terms Last Updated change >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-PRA-02.02 expected result: saved as draft only; not published. The
     * draft-saved confirmation and the Draft status chip are the persisted
     * state evidence; the Draft chip locator intentionally does not match the
     * "Save as Draft" button because it is scoped to mat-chip elements.
     */
    public boolean verifyTermsSavedAsDraft() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtSavedAsDraftMessage);
            blResult = verifyElement(txtSavedAsDraftMessage) && verifyElement(txtDraftStatusChip);
        } catch (Exception e) {
            System.out.println("Failed to verify the practice terms are saved as draft >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-PRA-02.03 - Mark as Final -> Next -> Publish (default) -> Save -> OK -> Continue
    // LIVE BOUNDARY: publishing makes the terms visible to patients.
    // ------------------------------------------------------------------

    public boolean clickMarkAsFinalAndNext() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntMarkAsFinalButton);
            jsClick(elmntMarkAsFinalButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntNextButton);
            jsClick(elmntNextButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to click Mark as Final and Next in the practice terms setup >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean publishDefaultSaveAndContinue() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // "Publish (default)": the Publish radio option must be present and selected.
            waitForElement(elmntPublishRadioOption);
            String strOptionClass = elmntPublishRadioOption.getAttribute("class");
            if (strOptionClass == null || !strOptionClass.contains("mat-radio-checked")) {
                throw new IllegalStateException(
                        "The default Publish option is not selected; refusing to publish");
            }
            jsScrollIntoView(elmntPublishSaveButton);
            jsClick(elmntPublishSaveButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntOkButton);
            jsClick(elmntOkButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntContinueButton);
            jsClick(elmntContinueButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to publish the practice terms >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-PRA-02.03 step 2 patient-side check: the published terms text is
     * displayed in the patient's My Health Centre terms. Runs after the
     * reused patient login binding has navigated the same driver to the
     * patient portal. The "Activate Account" half of the manual step is
     * recorded as blocked in the batch report (needs a not-yet-activated
     * patient fixture) and is not asserted here.
     */
    public boolean verifyPatientMyHealthCentreTerms(String strExpectedTerms) {
        boolean blResult = false;
        try {
            if (strExpectedTerms == null || strExpectedTerms.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Missing published practice terms data key value; refusing to verify");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntPatientMyHealthCentresMenu);
            jsClick(elmntPatientMyHealthCentresMenu);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtPatientMyHealthCentresHeader);
            WebElement publishedTerms = waitForElementFewSeconds(
                    By.xpath(strPatientPublishedTerms.replace("<<NAME>>", strExpectedTerms.trim())));
            waitForElement(publishedTerms);
            blResult = verifyElement(publishedTerms);
        } catch (Exception e) {
            System.out.println("Failed to verify the published practice terms in the patient My Health Centre >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-PRA-02.04 - View Audit -> select health centre -> More Info
    // ------------------------------------------------------------------

    public boolean clickViewAuditAndSelectHealthCentre(String strHealthCentre) {
        boolean blResult = false;
        try {
            if (strHealthCentre == null || strHealthCentre.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Missing health centre data key value; refusing to open the practice terms audit");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntViewAuditButton);
            jsClick(elmntViewAuditButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntHealthCentreSelect);
            jsClick(elmntHealthCentreSelect);
            WebElement centreOption = driver.findElement(
                    By.xpath(strDropdownOption.replace("<<NAME>>", strHealthCentre.trim())));
            waitForElement(centreOption);
            jsClick(centreOption);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to open the practice terms View Audit and select the health centre >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickMoreInfoForAuditRecord() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntMoreInfoButton);
            jsScrollIntoView(elmntMoreInfoButton);
            jsClick(elmntMoreInfoButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to click More Info for the practice terms audit record >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-PRA-02.04 expected result: audit grid and terms version shown. */
    public boolean verifyAuditGridAndVersion() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtAuditHeader);
            List<WebElement> rows = numberOfElementsToBeMoreThan(
                    By.xpath("//mat-table//mat-row"), 0);
            blResult = rows != null
                    && !rows.isEmpty()
                    && verifyElement(txtAuditHeader)
                    && verifyElement(txtAuditTermsVersion);
        } catch (Exception e) {
            System.out.println("Failed to verify the practice terms audit grid and version >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }
}
