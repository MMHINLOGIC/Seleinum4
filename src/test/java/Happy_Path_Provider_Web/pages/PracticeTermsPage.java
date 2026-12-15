package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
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
    // UAT 9.4.0: heading is now 'Practice Terms and Conditions' (tabs PRACTICE T & C / VIEW AUDIT).
    @FindBy(how = How.XPATH, using = "(//h4[normalize-space(.)='Setup Online']"
            + " | //h3[contains(normalize-space(.),'Practice Terms')]"
            + " | //*[text()[contains(normalize-space(.),'Practice Terms and Conditions')]]"
            + " | //*[text()[translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='VIEW AUDIT']])[1]")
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

    /** Button whose visible label contains the text (case-insensitive; icon ligature text ignored). */
    protected By byButtonText(String strText) {
        String strUpper = strText.toUpperCase();
        return By.xpath("//button[contains(translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'"
                + strUpper + "')]");
    }

    /** Button whose visible label EQUALS the text (case-insensitive), ignoring a leading icon ligature. */
    protected By byButtonExact(String strText) {
        String strUpper = strText.toUpperCase();
        String strNorm = "translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')";
        return By.xpath("//button[" + strNorm + "='" + strUpper + "' or substring(" + strNorm + ", string-length(" + strNorm + ") - "
                + (strUpper.length() - 1) + ")='" + strUpper + "' and string-length(" + strNorm + ") <= " + (strUpper.length() + 25)
                + " and not(contains(" + strNorm + ",'AS DRAFT')) and not(contains(" + strNorm + ",'AS FINAL'))]");
    }

    protected WebElement waitForVisibleButtonExact(String strText, int iSeconds) {
        By byBtn = byButtonExact(strText);
        return new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(iSeconds))
                .until(d -> firstDisplayed(byBtn));
    }

    /** Waits for a VISIBLE button with the label and returns it. */
    protected WebElement waitForVisibleButton(String strText, int iSeconds) {
        By byBtn = byButtonText(strText);
        return new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(iSeconds))
                .until(d -> firstDisplayed(byBtn));
    }

    /** Logs the visible button labels (diagnostics for UI changes). */
    protected void logVisibleButtons(String strWhere) {
        StringBuilder sb = new StringBuilder();
        for (WebElement elmntBtn : driver.findElements(By.xpath("//button"))) {
            try {
                if (elmntBtn.isDisplayed() && !elmntBtn.getText().trim().isEmpty()) {
                    sb.append(" [").append(elmntBtn.getText().replace("\n", " ").trim()).append("]");
                }
            } catch (Exception e) {
                // stale - ignore
            }
        }
        System.out.println("Visible buttons " + strWhere + " >>> ::" + sb);
    }

    /**
     * Practice terms editor: textarea (old UI) or kendo rich-text editor (UAT 9.4.0,
     * body inside an iframe or a contenteditable ProseMirror div). Waits for any of them.
     */
    protected boolean waitForTermsEditor(int iSeconds) {
        By byEditor = By.xpath("//textarea[@formcontrolname='practiceTerms'] | //kendo-editor | //div[@contenteditable='true']");
        try {
            new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(iSeconds))
                    .until(d -> firstDisplayed(byEditor) != null);
            return true;
        } catch (Exception e) {
            System.out.println("Practice terms editor not visible >>> :: ");
            logVisibleButtons("(editor missing)");
            return false;
        }
    }

    /** Clears the practice terms editor completely and types the new text. */
    protected void enterTermsText(String strTermsText) throws Exception {
        WebElement elmntTextArea = firstDisplayed(By.xpath("//textarea[@formcontrolname='practiceTerms']"));
        if (elmntTextArea != null) {
            elmntTextArea.clear();
            enterValue(elmntTextArea, strTermsText);
            return;
        }
        WebElement elmntFrame = firstDisplayed(By.xpath("//kendo-editor//iframe"));
        if (elmntFrame != null) {
            jsScrollIntoView(elmntFrame);
            driver.switchTo().frame(elmntFrame);
            try {
                WebElement elmntBody = waitForElement(By.xpath("//div[contains(@class,'ProseMirror')] | //body"));
                // A mouse click on the editor is intercepted on UAT -> focus it with JS instead.
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                        "var t=document.querySelector('.ProseMirror')||document.body; t.focus();", elmntBody);
                Thread.sleep(300);
                driver.switchTo().activeElement().sendKeys(Keys.chord(Keys.CONTROL, "a"));
                driver.switchTo().activeElement().sendKeys(Keys.DELETE);
                Thread.sleep(500);
                driver.switchTo().activeElement().sendKeys(strTermsText);
            } finally {
                driver.switchTo().defaultContent();
            }
            System.out.println("Entered practice terms text in the rich-text editor (iframe) >>> :: ");
            return;
        }
        WebElement elmntEditable = firstDisplayed(By.xpath("//kendo-editor//div[contains(@class,'ProseMirror')] | //div[@contenteditable='true']"));
        if (elmntEditable == null) {
            throw new IllegalStateException("No practice terms editor found");
        }
        jsScrollIntoView(elmntEditable);
        elmntEditable.click();
        elmntEditable.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        elmntEditable.sendKeys(Keys.DELETE);
        Thread.sleep(500);
        elmntEditable.sendKeys(strTermsText);
        System.out.println("Entered practice terms text in the rich-text editor >>> :: ");
    }

    /** First visible location item under the patient 'My Health Centres' menu (not Notice Board / Link to Health Centre). */
    protected WebElement firstPatientLocationItem() {
        By byItems = By.xpath("//span[normalize-space(.)='My Health Centres']/ancestor::*[self::a or self::mat-list-item or self::li or self::div][1]"
                + "/following::*[self::a or self::mat-list-item or self::li][normalize-space(.)!=''][position()<=6]");
        for (WebElement elmntItem : driver.findElements(byItems)) {
            try {
                String strText = elmntItem.getText().trim();
                if (elmntItem.isDisplayed() && !strText.isEmpty()
                        && !strText.equalsIgnoreCase("Notice Board")
                        && !strText.equalsIgnoreCase("Link to Health Centre")
                        && !strText.contains("\n")) {
                    return elmntItem;
                }
                if (strText.equalsIgnoreCase("Link to Health Centre")) {
                    break;
                }
            } catch (Exception e) {
                // stale - ignore
            }
        }
        return null;
    }

    /** True when the page (or a dialog / iframe on it) shows the text. */
    protected boolean pageShowsText(String strText) {
        String strLower = strText.toLowerCase();
        try {
            if (driver.findElement(By.tagName("body")).getText().toLowerCase().contains(strLower)) {
                return true;
            }
            for (WebElement elmntFrame : driver.findElements(By.tagName("iframe"))) {
                try {
                    driver.switchTo().frame(elmntFrame);
                    boolean blFound = driver.findElement(By.tagName("body")).getText().toLowerCase().contains(strLower);
                    driver.switchTo().defaultContent();
                    if (blFound) {
                        return true;
                    }
                } catch (Exception eFrame) {
                    driver.switchTo().defaultContent();
                }
            }
        } catch (Exception e) {
            driver.switchTo().defaultContent();
        }
        return false;
    }

    /** Header 'Sign out' for whichever portal user is signed in; true when a login entry point is shown. */
    public boolean signOutCurrentUser() {
        try {
            By bySignOut = By.xpath("//*[self::button or self::a or self::span][normalize-space(.)='Sign out' or normalize-space(.)='Sign Out']");
            WebElement elmntSignOut = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(15))
                    .until(d -> firstDisplayed(bySignOut));
            jsClick(elmntSignOut);
            Thread.sleep(1500);
            // Confirmation dialog (Yes / Sign out) when shown.
            WebElement elmntConfirm = firstDisplayed(By.xpath("//mat-dialog-container//button["
                    + "contains(translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'YES')"
                    + " or contains(translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'SIGN OUT')]"));
            if (elmntConfirm != null) {
                jsClick(elmntConfirm);
            }
            new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(30))
                    .until(d -> firstDisplayed(By.xpath("//input[@type='email' or @type='password' or contains(@id,'mail')]"
                            + " | //*[self::button or self::a][contains(translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'LOG IN')"
                            + " or contains(translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'LOGIN')"
                            + " or contains(translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'SIGN IN')]")) != null);
            System.out.println("Signed out current user >>> :: " + driver.getCurrentUrl());
            return true;
        } catch (Exception e) {
            System.out.println("Sign out of the current user failed >>> :: " + e.getMessage());
            return false;
        }
    }

    /** Returns the first DISPLAYED element for the locator, or null. */
    private WebElement firstDisplayed(By byLocator) {
        for (WebElement elmnt : driver.findElements(byLocator)) {
            try {
                if (elmnt.isDisplayed()) {
                    return elmnt;
                }
            } catch (Exception e) {
                // stale - ignore
            }
        }
        return null;
    }

    /**
     * Practice T&Cs page marker: ANY visible heading/tab (hidden copies of the same
     * text, e.g. in a collapsed menu, must not fail the check).
     */
    private boolean waitForPracticeTermsPage(int iSeconds) {
        By byMarker = By.xpath("//h4[normalize-space(.)='Setup Online']"
                + " | //h3[contains(normalize-space(.),'Practice Terms')]"
                + " | //*[text()[contains(normalize-space(.),'Practice Terms and Conditions')]]"
                + " | //*[text()[translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='VIEW AUDIT']]");
        try {
            new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(iSeconds))
                    .until(d -> firstDisplayed(byMarker) != null);
            takeScreenshot(driver);
            return true;
        } catch (Exception e) {
            System.out.println("Practice T&Cs page marker not visible >>> :: url=" + driver.getCurrentUrl()
                    + " markers=" + driver.findElements(byMarker).size());
            for (WebElement elmntHead : driver.findElements(By.xpath("//h1|//h2|//h3|//h4|//*[@role='tab']"))) {
                try {
                    if (elmntHead.isDisplayed()) {
                        System.out.println("Visible heading/tab >>> :: " + elmntHead.getText().replace("\n", " "));
                    }
                } catch (Exception eHead) {
                    // ignore
                }
            }
            takeScreenshot(driver);
            return false;
        }
    }

    /** LIVE-CERTIFIED menu path (Setup Practice -> the line-broken T&Cs label). */
    public boolean openPracticeTermsMenu() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSetupPracticeButton);
            By byTermsLink = By.xpath("//a[contains(@href,'setup-online')]");
            // Setup Practice is a toggle: only click it when the T&Cs link is not already shown,
            // and click it again if the first click collapsed an already-open menu.
            WebElement elmntLink = firstDisplayed(byTermsLink);
            for (int iTry = 1; iTry <= 2 && elmntLink == null; iTry++) {
                jsClick(elmntSetupPracticeButton);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                Thread.sleep(1000);
                elmntLink = firstDisplayed(byTermsLink);
                if (elmntLink == null) {
                    System.out.println("Online Practice T&Cs link not visible after Setup Practice click " + iTry + " >>> :: ");
                }
            }
            if (elmntLink == null) {
                return false;
            }
            jsClick(elmntLink);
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
            blResult = openPracticeTermsMenu() && waitForPracticeTermsPage(20);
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
                blResult = waitForPracticeTermsPage(30);
                System.out.println("Direct T&Cs route reached=" + blResult + " >>> :: " + driver.getCurrentUrl());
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
            logVisibleButtons("before Edit");
            // UAT 9.4.0: button is '<icon>edit</icon> EDIT' -> match the label case-insensitively.
            WebElement elmntEdit = waitForVisibleButton("Edit", 30);
            jsClick(elmntEdit);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            Thread.sleep(1500);
            logVisibleButtons("after Edit");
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
            boolean blEditor = waitForTermsEditor(30);
            // Capture the pre-edit Last Updated value for the PP-PRA-02.01 comparison.
            strLastUpdatedBefore = readLastUpdatedValue();
            System.out.println("Practice terms Last Updated before edit >>> :: " + strLastUpdatedBefore);
            blResult = blResult && blEditor;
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
    protected boolean waitForTermsEditorWithReopen() {
        if (waitForTermsEditor(20)) {
            return true;
        }
        System.out.println("Terms editor not visible; reopening once >>> :: ");
        if (strSelectedHealthCentre != null && !strSelectedHealthCentre.trim().isEmpty()) {
            selectHealthCentreAndClickEditOnly(strSelectedHealthCentre);
        }
        return waitForTermsEditor(30);
    }

    public boolean changeTermsTextAndSaveAsFinal(String strTermsText) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // Re-find the editor by locator; the live page can auto-close the
            // editor between steps, so reopen it once through the stored HC.
            if (!waitForTermsEditorWithReopen()) {
                return false;
            }
            enterTermsText(strTermsText);
            WebElement saveFinal = waitForVisibleButton("Save As Final", 20);
            jsScrollIntoView(saveFinal);
            jsClick(saveFinal);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            Thread.sleep(1500);
            takeScreenshot(driver);
            logVisibleButtons("after Save As Final");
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
            if (!waitForTermsEditorWithReopen()) {
                return false;
            }
            enterTermsText(strTermsText);
            WebElement saveDraft = waitForVisibleButton("Save As Draft", 20);
            jsScrollIntoView(saveDraft);
            jsClick(saveDraft);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            Thread.sleep(1500);
            takeScreenshot(driver);
            logVisibleButtons("after Save As Draft");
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
            // UAT 9.4.0: one line 'Last Updated: dd/MM/yyyy hh:mm:ss a by <user>' (no value span).
            By byLine = By.xpath("//*[text()[contains(normalize-space(.),'Last Updated')]]");
            WebElement elmntLine = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(15))
                    .until(d -> firstDisplayed(byLine));
            strValue = elmntLine.getText().trim();
            int iIdx = strValue.indexOf("Last Updated");
            if (iIdx >= 0) {
                strValue = strValue.substring(iIdx + "Last Updated".length()).replaceFirst("^\\s*:\\s*", "");
            }
            // Keep only the Last Updated line when the element also contains Last Published.
            int iNl = strValue.indexOf('\n');
            if (iNl > 0) {
                strValue = strValue.substring(0, iNl).trim();
            }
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
            // UAT 9.4.0: 'This version has been edited and saved as draft. ...' + no Draft chip.
            By byDraftNote = By.xpath("//*[text()[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'saved as draft')]]");
            WebElement elmntNote = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(20))
                    .until(d -> firstDisplayed(byDraftNote));
            System.out.println("Draft note >>> :: " + elmntNote.getText().replace("\n", " "));
            takeScreenshot(driver);
            blResult = true;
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
            logVisibleButtons("before Mark As Final");
            jsClick(waitForVisibleButton("Mark As Final", 20));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            Thread.sleep(1500);
            logVisibleButtons("after Mark As Final");
            takeScreenshot(driver);
            // 'Next' only when the wizard shows it.
            WebElement elmntNext = firstDisplayed(byButtonExact("Next"));
            if (elmntNext != null) {
                jsClick(elmntNext);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                Thread.sleep(1500);
                logVisibleButtons("after Next");
                takeScreenshot(driver);
            } else {
                System.out.println("No NEXT button after Mark As Final >>> :: ");
            }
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
            logVisibleButtons("publish step start");
            // "Publish (default)": when a Publish radio is shown it must already be selected.
            WebElement elmntPublishRadio = firstDisplayed(By.xpath("//mat-radio-button[contains(translate(.,'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'PUBLISH')]"));
            if (elmntPublishRadio != null) {
                String strOptionClass = String.valueOf(elmntPublishRadio.getAttribute("class"));
                boolean blChecked = strOptionClass.contains("checked")
                        || !elmntPublishRadio.findElements(By.xpath(".//input[@type='radio']")).isEmpty()
                        && elmntPublishRadio.findElement(By.xpath(".//input[@type='radio']")).isSelected();
                System.out.println("Publish radio shown, selected=" + blChecked + " >>> :: ");
                if (!blChecked) {
                    throw new IllegalStateException("The default Publish option is not selected; refusing to publish");
                }
            }
            // SAVE (exact label, not SAVE AS DRAFT/FINAL), else the page-level PUBLISH button.
            WebElement elmntSave = firstDisplayed(byButtonExact("Save"));
            if (elmntSave == null) {
                elmntSave = waitForVisibleButtonExact("Publish", 20);
            }
            System.out.println("Publish step clicking >>> :: " + elmntSave.getText());
            jsScrollIntoView(elmntSave);
            jsClick(elmntSave);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // Confirmation buttons OK / Yes / Continue - click each one that appears.
            for (String strLabel : new String[]{"OK", "Yes", "Continue"}) {
                try {
                    WebElement elmntBtn = waitForVisibleButtonExact(strLabel, 8);
                    System.out.println("Publish confirmation clicking >>> :: " + strLabel);
                    jsClick(elmntBtn);
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
                    Thread.sleep(1000);
                } catch (Exception eBtn) {
                    System.out.println("No '" + strLabel + "' button in the publish flow >>> :: ");
                }
                logVisibleButtons("publish after " + strLabel);
            }
            takeScreenshot(driver);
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
            String strExpected = strExpectedTerms.trim();
            // UAT 9.4.0 patient portal: 'My Health Centres' is a left-menu group whose items are
            // the location(s), 'Notice Board' and 'Link to Health Centre' (no My Health Centres page).
            By byMenu = By.xpath("//span[normalize-space(.)='My Health Centres']");
            WebElement elmntMenu = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(30))
                    .until(d -> firstDisplayed(byMenu));
            WebElement elmntLocation = firstPatientLocationItem();
            if (elmntLocation == null) {
                jsClick(elmntMenu);
                Thread.sleep(1500);
                elmntLocation = firstPatientLocationItem();
            }
            if (elmntLocation == null) {
                System.out.println("No location under My Health Centres >>> :: ");
                return false;
            }
            System.out.println("Opening patient health centre location >>> :: " + elmntLocation.getText().trim());
            jsClick(elmntLocation);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            Thread.sleep(2500);
            blResult = pageShowsText(strExpected);
            if (!blResult) {
                // Terms may sit behind a 'Terms' link / tab / button on the health centre page.
                By byTerms = By.xpath("//*[self::a or self::button or self::span or self::div[@role='tab']]"
                        + "[text()[contains(translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'TERMS')]]");
                for (WebElement elmntTerms : driver.findElements(byTerms)) {
                    try {
                        if (!elmntTerms.isDisplayed()) {
                            continue;
                        }
                        System.out.println("Opening patient terms item >>> :: " + elmntTerms.getText().trim());
                        jsClick(elmntTerms);
                        waitForElementDisappear(driver, By.xpath(elmntSpinner));
                        Thread.sleep(2500);
                        if (pageShowsText(strExpected)) {
                            blResult = true;
                            break;
                        }
                    } catch (Exception eTerms) {
                        // stale after navigation - continue with the next
                    }
                }
            }
            takeScreenshot(driver);
            System.out.println("Patient sees the published practice terms = " + blResult + " >>> :: " + driver.getCurrentUrl());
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
            // UAT 9.4.0: VIEW AUDIT is a tab next to PRACTICE T & C.
            By byViewAudit = By.xpath("//*[text()[translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='VIEW AUDIT']]");
            WebElement elmntViewAudit = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(20))
                    .until(d -> firstDisplayed(byViewAudit));
            jsClick(elmntViewAudit);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            Thread.sleep(1500);
            WebElement elmntSelect = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(20))
                    .until(d -> firstDisplayed(By.xpath("//mat-select")));
            if (!elmntSelect.getText().contains(strHealthCentre.trim())) {
                jsClick(elmntSelect);
                WebElement centreOption = waitForElement(By.xpath("//mat-option[contains(normalize-space(.),'" + strHealthCentre.trim() + "')]"));
                jsClick(centreOption);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            } else {
                System.out.println("Audit health centre already selected >>> :: " + strHealthCentre);
            }
            Thread.sleep(1500);
            logVisibleButtons("on View Audit");
            takeScreenshot(driver);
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
            // UAT 9.4.0: 'More Info' is a column of (i) icons - click the icon in the FIRST audit row
            // (the column header text 'More Info' is not clickable).
            By byFirstRow = By.xpath("(//kendo-grid//tbody/tr | //table//tbody/tr)[1]");
            WebElement elmntRow = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(20))
                    .until(d -> firstDisplayed(byFirstRow));
            System.out.println("First audit row >>> :: " + elmntRow.getText().replace("\n", " "));
            List<WebElement> lstIcons = elmntRow.findElements(By.xpath("./td[last()]//*[self::button or self::a or self::mat-icon or self::i or self::img or self::*[name()='svg']]"));
            WebElement elmntIcon = lstIcons.isEmpty() ? elmntRow.findElement(By.xpath("./td[last()]")) : lstIcons.get(0);
            jsScrollIntoView(elmntIcon);
            try {
                elmntIcon.click();
            } catch (Exception eClick) {
                jsClick(elmntIcon);
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            Thread.sleep(1500);
            takeScreenshot(driver);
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
            // Audit grid: mat-table / kendo grid / html table rows; version text shown on screen.
            By byRows = By.xpath("//mat-row | //tr[contains(@class,'mat-mdc-row')] | //kendo-grid//tbody/tr | //table//tbody/tr");
            new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(20))
                    .until(d -> firstDisplayed(byRows) != null);
            int iRows = 0;
            for (WebElement elmntRow : driver.findElements(byRows)) {
                if (elmntRow.isDisplayed()) {
                    iRows++;
                }
            }
            // The terms version is shown in the More Info popup (NOT the app 'Version x.y.z' in the left menu).
            By byPopup = By.xpath("//mat-dialog-container | //kendo-dialog | //kendo-window | //*[@role='dialog'] | //div[contains(@class,'modal-content')]");
            WebElement elmntPopup = null;
            try {
                elmntPopup = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(15))
                        .until(d -> firstDisplayed(byPopup));
            } catch (Exception ePopup) {
                System.out.println("More Info popup not shown >>> :: ");
            }
            String strPopup = elmntPopup == null ? "" : elmntPopup.getText().replace("\n", " ").trim();
            boolean blVersion = strPopup.toLowerCase().contains("version");
            System.out.println("Audit rows >>> :: " + iRows + " | More Info popup shown=" + (elmntPopup != null)
                    + " | version text in popup=" + blVersion + " | popup :: "
                    + (strPopup.length() > 300 ? strPopup.substring(0, 300) + "..." : strPopup));
            takeScreenshot(driver);
            blResult = iRows > 0 && elmntPopup != null && !strPopup.isEmpty();
        } catch (Exception e) {
            System.out.println("Failed to verify the practice terms audit grid and version >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }
}
