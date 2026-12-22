package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import cap.utilities.DateUtil;
import cap.utilities.RandomGeneratorUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.List;

/**
 * Page object for the provider "Post to Notice Board" module (Communications
 * menu).
 *
 * Owns PP-COM-01.01 "New post with existing content type and header"
 * (New Post -> health centre, existing content type, existing content header,
 * start and end dates, formatted text -> Preview -> Publish -> post shown to
 * patient with format), PP-COM-01.02 "New post with new content type and
 * header" (add content type, add header -> dates, text -> Publish -> post
 * saved and visible), PP-COM-01.03 "Edit post" (select post -> edit type,
 * header, dates, message -> Save -> changes shown) and PP-COM-01.04 "Delete
 * post" (delete icon on post -> post removed).
 *
 * LIVE BOUNDARY: notice board posts are live content. Every edit and delete
 * in this page only ever targets the automation-owned post created by the
 * same scenario, identified by the unique header stored in
 * {@code strCreatedPostHeader}. {@link #findAutomationOwnedPostCard(String)}
 * is an exact-match guard that returns null (and the calling method fails)
 * when the target post is missing or ambiguous, so a pre-existing post is
 * never edited or deleted.
 *
 * LOCATOR NOTE: no live DOM session was available during authoring. The form
 * locators mirror the verified Angular Material conventions of the existing
 * pages, in particular the sibling patient-portal page
 * {@code Sanity_Patient_Web.pages.MyHealthCentresPage}, which already
 * automates this same provider form (Communications menu, Post to Notice
 * Board, New Post, {@code mat-select} health centre / contentType /
 * contentHeader dropdowns, startDate / endDate inputs, the rich-text editor
 * iframe with a {@code ProseMirror} body, and the "Created successfully" /
 * "Deleted successfully" success popups). They are convention-based and
 * remain execution-pending until certified against the live DOM.
 */
public class NoticeBoardPage extends BasePage {

    public NoticeBoardPage(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    // ------------------------------------------------------------------
    // Navigation. Mirrors the verified Communications -> Post to Notice
    // Board -> New Post pattern of MyHealthCentresPage; unverified.
    // ------------------------------------------------------------------
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Communications')]")
    protected WebElement elmntCommunicationsMenu;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Post to Notice Board')]")
    protected WebElement elmntPostToNoticeBoard;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'New Post')]//i")
    protected WebElement elmntNewPost;

    // Covers the observed 'ADD Post' header and the conventional Add/Edit
    // Post dialog titles; unverified for the edit variant.
    @FindBy(how = How.XPATH, using = "//h5[contains(text(),'ADD Post') or contains(text(),'Add Post') or contains(text(),'EDIT Post') or contains(text(),'Edit Post')]")
    protected WebElement txtAddPostHeader;

    // ------------------------------------------------------------------
    // New Post form. Mirrors MyHealthCentresPage; unverified.
    // ------------------------------------------------------------------
    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='healthCenter']")
    protected WebElement drpDownHealthCentre;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='contentType']")
    protected WebElement drpDownContentType;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='contentHeader']")
    protected WebElement drpDownContentHeader;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='startDate']")
    protected WebElement elmntStartDate;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='endDate']")
    protected WebElement elmntEndDate;

    // Rich-text editor body, inside an iframe (MyHealthCentresPage pattern).
    @FindBy(how = How.XPATH, using = "//iframe")
    protected WebElement elmntMessageIframe;

    @FindBy(how = How.XPATH, using = "//div[contains(@class,'ProseMirror')]")
    protected WebElement elmntMessageEditor;

    // ------------------------------------------------------------------
    // Add-new affordances for a new content type / content header
    // (PP-COM-01.02 "add content type, add header"). Angular Material
    // convention: an add-new option inside the opened listbox panel, then an
    // input and a confirm action. These are the highest-risk locators of
    // this page and must be certified first; see the com01 batch report.
    // ------------------------------------------------------------------
    @FindBy(how = How.XPATH, using = "//div[@role='listbox']//span[contains(text(),'Add New') or contains(text(),'Add new') or contains(text(),'Create New') or contains(text(),'Add Type') or contains(text(),'Add Header')]")
    protected WebElement elmntAddNewOption;

    // LIVE-OBSERVED (20-Dec-2026, feature 33 re3): the 'Add Content Type' popup is not a mat-dialog-container; it has a
    // 'Type' input and an 'ADD TO LIST' button below its 'Add Content ...' heading.
    @FindBy(how = How.XPATH, using = "//div[@role='listbox']//input | //mat-dialog-container//input"
            + " | (//*[starts-with(normalize-space(text()),'Add Content')]/following::input[not(@type='hidden')][1])")
    protected WebElement elmntAddNewInput;

    @FindBy(how = How.XPATH, using = "//div[@role='listbox']//span[contains(text(),'Add')] | //mat-dialog-container//span[contains(text(),'Add')] | //mat-dialog-container//span[contains(text(),'Save')]"
            + " | (//*[starts-with(normalize-space(text()),'Add Content')]/following::button[translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')='add to list'][1])")
    protected WebElement elmntAddNewConfirm;

    // ------------------------------------------------------------------
    // Preview / Publish / Save actions and success popups.
    // ------------------------------------------------------------------
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Preview')]")
    protected WebElement elmntPreviewButton;

    @FindBy(how = How.XPATH, using = "//mat-dialog-container")
    protected WebElement elmntPreviewDialog;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Publish')]")
    protected WebElement elmntPublishButton;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Save')]")
    protected WebElement btnSave;

    // Success popups mirror the MyHealthCentresPage pattern
    // ("Success!" heading preceding the message paragraph).
    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Created successfully')]/preceding::h4[contains(text(),'Success!')]")
    protected WebElement txtCreatedSuccessPopUp;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Updated successfully') or contains(text(),'Saved successfully')]/preceding::h4[contains(text(),'Success!')]")
    protected WebElement txtUpdatedSuccessPopUp;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Deleted successfully')]/preceding::h4[contains(text(),'Success!')]")
    protected WebElement txtDeletedSuccessPopUp;

    // Delete confirmation dialog button (Angular Material convention).
    @FindBy(how = How.XPATH, using = "//mat-dialog-container//span[contains(text(),'Delete') or contains(text(),'Confirm') or contains(text(),'Yes')]")
    protected WebElement btnConfirmDelete;

    // 22-Dec-2026 (9.3.7): confirm button in a Material, Kendo or SweetAlert dialog.
    protected String strConfirmDeleteAny = "(//mat-dialog-container | //*[@role='dialog'] | //*[contains(@class,'k-dialog')] | //*[contains(@class,'swal2-popup')])"
            + "//*[self::button or self::span][translate(normalize-space(.),'DELETCONFIRMYSOK','deletconfirmysok')='delete'"
            + " or translate(normalize-space(.),'DELETCONFIRMYSOK','deletconfirmysok')='yes'"
            + " or translate(normalize-space(.),'DELETCONFIRMYSOK','deletconfirmysok')='confirm'"
            + " or translate(normalize-space(.),'DELETCONFIRMYSOK','deletconfirmysok')='ok'"
            + " or translate(normalize-space(.),'DELETCONFIRMYSOK','deletconfirmysok')='yes, delete']";

    // ------------------------------------------------------------------
    // Patient-side Notice Board verification (the patient portal renders
    // each post as a mat-card whose title is the post's content header and
    // whose paragraph body is the post message; mirrors the verified
    // MyHealthCentresPage notice board locators).
    // ------------------------------------------------------------------
    @FindBy(how = How.XPATH, using = "//h5[contains(text(),'Notice Board')]")
    protected WebElement txtPatientNoticeBoard;

    // ------------------------------------------------------------------
    // Dynamic locators. Double-quoted replacement keeps values containing
    // an apostrophe valid. The automation-owned unique values generated by
    // this page are alphanumeric, so they are safe in these expressions.
    // ------------------------------------------------------------------
    protected String strPostCardTitle = "//mat-card-title[contains(text(),\"<<REPLACEMENT>>\")]";

    protected String strPostCard = "//mat-card[.//mat-card-title[contains(text(),\"<<REPLACEMENT>>\")]]";

    protected String strDropdownOption = "//div[@role='listbox']//span[contains(text(),\"<<REPLACEMENT>>\")]";

    protected String strPatientPostTitle = "//mat-card[.//p[contains(text(),\"<<MESSAGE>>\")]]//mat-card-title[contains(text(),\"<<HEADER>>\")]";

    // ------------------------------------------------------------------
    // Scenario state: the unique suffix is generated once per created post
    // and the resolved values are carried through edit, delete and patient
    // verification of the same scenario (guidelines 5.4). A new suffix is
    // generated once for the edited values of PP-COM-01.03.
    // ------------------------------------------------------------------
    protected String strUniqueSuffix = null;
    protected String strCreatedPostHeader = null;
    protected String strCreatedPostMessage = null;
    protected String strEditedPostHeader = null;
    protected String strEditedPostMessage = null;

    /**
     * Opens Communications -> Post to Notice Board and verifies the New Post
     * action is available (source row 357 step 1: "Communication -> Post to
     * Notice Board -> health centre").
     */
    /** Closes the header Navigation Search drawer if it is open (it hides the side menu). */
    private void closeNavigationSearch() {
        try {
            for (WebElement e : driver.findElements(By.xpath("//input[contains(@placeholder,'Navigation Search')]/following::*[self::mat-icon or self::button][normalize-space(.)='close' or @aria-label='close' or @aria-label='Close'][1]"))) {
                if (e.isDisplayed()) { jsClick(e); System.out.println(">>> Closed the Navigation Search drawer"); waitForSeconds(1); }
            }
            new org.openqa.selenium.interactions.Actions(driver).sendKeys(org.openqa.selenium.Keys.ESCAPE).perform();
        } catch (Exception ignore) { }
    }

    public boolean navigateToPostNoticeBoard() {
        boolean blResult = false;
        try {
            closeNavigationSearch();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntCommunicationsMenu);
            jsClick(elmntCommunicationsMenu);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntPostToNoticeBoard);
            jsClick(elmntPostToNoticeBoard);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntNewPost);
            blResult = verifyElement(elmntNewPost);
        } catch (Exception e) {
            System.out.println("Failed to navigate to Post to Notice Board >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-COM-01.01: New Post with an existing content type and existing
     * content header. The message is made unique with the scenario suffix so
     * the patient-side verification distinguishes this post from any
     * pre-existing post that shares the existing header value.
     */
    public boolean createPostWithExistingTypeAndHeader(String strHealthCentre, String strContentType,
                                                       String strContentHeader, String strMessage) {
        boolean blResult = false;
        try {
            if (!isNotBlank(strHealthCentre) || !isNotBlank(strContentType)
                    || !isNotBlank(strContentHeader) || !isNotBlank(strMessage)) {
                System.out.println("Post to Notice Board: required post value is blank; "
                        + "existing content type / header data rows must be filled before execution >>> :: ");
                return false;
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = clickNewPost();
            blResult = blResult && selectDropdownValue(drpDownHealthCentre, strHealthCentre.trim());
            blResult = blResult && selectDropdownValue(drpDownContentType, strContentType.trim());
            blResult = blResult && selectDropdownValue(drpDownContentHeader, strContentHeader.trim());
            blResult = blResult && enterPostDates(-1, 5);
            strUniqueSuffix = RandomGeneratorUtil.getRandomString();
            strCreatedPostHeader = strContentHeader.trim();
            strCreatedPostMessage = new StringBuilder()
                    .append(strMessage.trim())
                    .append(strUniqueSuffix).toString();
            blResult = blResult && enterBodyMessage(strCreatedPostMessage);
        } catch (Exception e) {
            System.out.println("Failed to create the notice board post with existing type and header >>> :: ");
            e.printStackTrace();
            return false;
        }
        return blResult;
    }

    /**
     * PP-COM-01.02 and the in-scenario preparation of PP-COM-01.03/.04:
     * New Post with a new content type and new content header. The type,
     * header and message all receive the same once-per-scenario unique
     * suffix, so the created post is unambiguously automation-owned.
     */
    public boolean createPostWithNewTypeAndHeader(String strHealthCentre, String strContentType,
                                                  String strContentHeader, String strMessage) {
        boolean blResult = false;
        try {
            if (!isNotBlank(strHealthCentre) || !isNotBlank(strContentType)
                    || !isNotBlank(strContentHeader) || !isNotBlank(strMessage)) {
                System.out.println("Post to Notice Board: required post value is blank >>> :: ");
                return false;
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            strUniqueSuffix = RandomGeneratorUtil.getRandomString();
            String strNewContentType = new StringBuilder()
                    .append(strContentType.trim())
                    .append(strUniqueSuffix).toString();
            strCreatedPostHeader = new StringBuilder()
                    .append(strContentHeader.trim())
                    .append(strUniqueSuffix).toString();
            strCreatedPostMessage = new StringBuilder()
                    .append(strMessage.trim())
                    .append(strUniqueSuffix).toString();
            blResult = clickNewPost();
            blResult = blResult && selectDropdownValue(drpDownHealthCentre, strHealthCentre.trim());
            blResult = blResult && addNewDropdownValue(drpDownContentType, strNewContentType);
            // LIVE-OBSERVED (21-Dec-2026, feature 33 re7): ADD TO LIST in 'Add Content Header' gives an 'Error!' toast
            // right after a new content type is added - the header is saved against the selected content type.
            // Make sure the new content type is the selected one before adding the header.
            if (blResult) {
                String strTypeShown = drpDownContentType.getText().trim();
                System.out.println(">>> Content type shown after add :: '" + strTypeShown + "'");
                if (!strTypeShown.contains(strNewContentType)) {
                    boolean blSel = selectDropdownValue(drpDownContentType, strNewContentType);
                    waitForSeconds(2);
                    System.out.println(">>> New content type selected :: " + blSel + " ; shown now :: '" + drpDownContentType.getText().trim() + "'");
                } else {
                    // Re-pick it so the form registers the new type (and loads its header list) before adding a header.
                    selectDropdownValue(drpDownContentType, strNewContentType);
                    waitForSeconds(2);
                }
            }
            blResult = blResult && addNewDropdownValue(drpDownContentHeader, strCreatedPostHeader);
            // LIVE-OBSERVED (22-Dec-2026, feature 33 fx1): after ADD the header dropdown is not left on the new header,
            // so SAVE does not store the post. Select the new header the same way as the new content type.
            if (blResult) {
                String strHeaderShown = drpDownContentHeader.getText().trim();
                System.out.println(">>> Content header shown after add :: '" + strHeaderShown + "'");
                boolean blSel = selectDropdownValue(drpDownContentHeader, strCreatedPostHeader);
                waitForSeconds(2);
                System.out.println(">>> New content header selected :: " + blSel + " ; shown now :: '" + drpDownContentHeader.getText().trim() + "'");
            }
            blResult = blResult && enterPostDates(-1, 5);
            blResult = blResult && enterBodyMessage(strCreatedPostMessage);
        } catch (Exception e) {
            System.out.println("Failed to create the notice board post with new type and header >>> :: ");
            e.printStackTrace();
            return false;
        }
        return blResult;
    }

    /**
     * PP-COM-01.01: Preview the created post and verify the preview shows
     * its header, then Publish it and verify the created-success popup.
     */
    /**
     * 9.3.7 post form: no Preview/Publish buttons. Preview is the magnifier icon under the editor
     * and the post is published with SAVE.
     */
    private boolean previewWithIconAndSave() throws InterruptedException {
        closeNavigationSearch();
        WebElement preview = null;
        String strEditorArea = "(//kendo-editor | //*[contains(@class,'k-editor')] | //iframe[contains(@class,'k-iframe')])[last()]";
        for (WebElement e : driver.findElements(By.xpath(strEditorArea + "/following::button[.//mat-icon[normalize-space(.)='search' or normalize-space(.)='zoom_in' or normalize-space(.)='preview'] or @title='Preview' or @aria-label='Preview']"))) {
            try { if (e.isDisplayed()) { preview = e; break; } } catch (Exception ignore) { }
        }
        if (preview == null) {
            for (WebElement e : driver.findElements(By.xpath("(//button[not(ancestor::header) and not(ancestor::mat-toolbar) and not(ancestor::*[contains(@class,'header')])][.//mat-icon[normalize-space(.)='search' or normalize-space(.)='zoom_in' or normalize-space(.)='preview'] or @title='Preview' or @aria-label='Preview'])[last()]"))) {
                try { if (e.isDisplayed()) { preview = e; break; } } catch (Exception ignore) { }
            }
        }
        // LIVE-OBSERVED (20/12/26, feature 33 second run): neither locator above matched. Widen to tooltips/titles with
        // 'preview', visibility/pageview icons and Kendo preview/zoom tool icons.
        if (preview == null) {
            String strLow = "translate(concat(@mattooltip,' ',@title,' ',@aria-label,' ',@ng-reflect-message),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";
            for (WebElement e : driver.findElements(By.xpath("//*[contains(" + strLow + ",'preview')] | //mat-icon[normalize-space(.)='visibility' or normalize-space(.)='pageview' or normalize-space(.)='remove_red_eye'] | //*[contains(@class,'k-i-preview') or contains(@class,'k-i-zoom') or contains(@class,'k-i-eye') or contains(@class,'k-svg-i-zoom') or contains(@class,'k-svg-i-preview')]"))) {
                try { if (e.isDisplayed()) { preview = e; System.out.println(">>> Notice board preview control (wide match) :: " + e.getTagName() + " " + e.getAttribute("class")); break; } } catch (Exception ignore) { }
            }
        }
        boolean blPreviewShown;
        if (preview == null) {
            StringBuilder sb = new StringBuilder();
            for (WebElement e : driver.findElements(By.xpath("//mat-icon | //button[@title or @mattooltip or @aria-label] | //*[contains(@class,'k-icon') or contains(@class,'k-svg-icon')]"))) {
                try { if (e.isDisplayed()) sb.append(e.getTagName()).append("[").append(e.getText().trim()).append("|").append(e.getAttribute("title")).append("|").append(e.getAttribute("mattooltip")).append("|").append(e.getAttribute("class")).append("] "); } catch (Exception ignore) { }
            }
            System.out.println(">>> Notice board preview control NOT found; visible icons :: " + sb);
            takeScreenshot(driver);
            blPreviewShown = false;
        } else {
            jsScrollIntoView(preview);
            jsClick(preview);
            Thread.sleep(2000);
            closeNavigationSearch();
            takeScreenshot(driver);
            String strBody = driver.findElement(By.tagName("body")).getText();
            blPreviewShown = strCreatedPostHeader == null || strCreatedPostHeader.isEmpty() || strBody.contains(strCreatedPostHeader);
        }
        System.out.println(">>> Notice board icon preview shows the header :: " + blPreviewShown);
        // Back to the editor (pencil icon) if the preview replaced it, then SAVE.
        java.util.List<WebElement> lstEdit = driver.findElements(By.xpath("(//button[.//mat-icon[normalize-space(.)='edit' or normalize-space(.)='create']])[last()]"));
        if (preview != null && !lstEdit.isEmpty()) { try { jsClick(lstEdit.get(0)); } catch (Exception ignore) { } }
        WebElement save = driver.findElement(By.xpath("(//button[translate(normalize-space(.),'SAVE','save')='save'] | //span[normalize-space(text())='SAVE' or normalize-space(text())='Save'])[last()]"));
        jsScrollIntoView(save);
        jsClick(save);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        boolean blSaved = isElementDisplayed(txtCreatedSuccessPopUp, 15)
                || !driver.findElements(By.xpath("//*[contains(translate(normalize-space(.),'SUCESFLY','sucesfly'),'successfully')][not(self::script)][string-length(normalize-space(.)) < 80]")).isEmpty();
        // LIVE-OBSERVED (20-Dec-2026, feature 33 re3): the post was saved (list row 'Post Header | 25 Dec 2026' shown)
        // but the success toast was already gone. Accept the post listed in the grid with the header as saved.
        if (!blSaved && strCreatedPostHeader != null && !strCreatedPostHeader.isEmpty()) {
            for (int inTry = 0; inTry < 10 && !blSaved; inTry++) {
                for (WebElement e : driver.findElements(By.xpath("//tr[.//td[normalize-space(.)='" + strCreatedPostHeader + "']] | //*[@role='row'][.//*[normalize-space(text())='" + strCreatedPostHeader + "']]"))) {
                    try { if (e.isDisplayed()) { blSaved = true; System.out.println(">>> Notice board post listed :: " + e.getText().replace('\n', ' ')); break; } } catch (Exception ignore) { }
                }
                if (!blSaved) Thread.sleep(1000);
            }
        }
        takeScreenshot(driver);
        System.out.println(">>> Notice board post saved :: " + blSaved);
        if (!blSaved) {
            StringBuilder sbErr = new StringBuilder();
            for (WebElement e : driver.findElements(By.xpath("//mat-error | //*[contains(@class,'error') or contains(@class,'invalid')][string-length(normalize-space(.)) > 0 and string-length(normalize-space(.)) < 120] | //*[contains(@class,'toast')]"))) {
                try { if (e.isDisplayed()) sbErr.append("[").append(e.getText().trim().replace('\n', ' ')).append("] "); } catch (Exception ignore) { }
            }
            System.out.println(">>> Notice board form messages after SAVE :: " + sbErr + " :: URL = " + driver.getCurrentUrl());
        }
        return blPreviewShown && blSaved;
    }

    public boolean previewAndPublishCreatedPost() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (!isElementDisplayed(elmntPreviewButton, 5)) {
                return previewWithIconAndSave();
            }
            jsScrollIntoView(elmntPreviewButton);
            waitForElementClickable(elmntPreviewButton);
            jsClick(elmntPreviewButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntPreviewDialog);
            boolean blPreviewShown = elmntPreviewDialog.getText().contains(strCreatedPostHeader);
            if (!blPreviewShown) {
                System.out.println("Notice board post preview does not show the created header >>> :: ");
                return false;
            }
            takeScreenshot(driver);
            jsClick(elmntPublishButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtCreatedSuccessPopUp);
            blResult = verifyElement(txtCreatedSuccessPopUp);
        } catch (Exception e) {
            System.out.println("Failed to preview and publish the notice board post >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-COM-01.02/.03/.04: Publish the created post and verify the
     * created-success popup (the source rows 358-360 end the creation step
     * at Publish).
     */
    public boolean publishCreatedPost() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            takeScreenshot(driver);
            // LIVE-OBSERVED (21-Dec-2026, feature 33 re8 PP-COM-01.02): no 'Publish' button on the 9.3.7 post form - the
            // post is published with SAVE (the same path PP-COM-01.01 uses).
            if (!isElementDisplayed(elmntPublishButton, 5)) {
                System.out.println(">>> No Publish button on the post form; publishing with SAVE");
                return previewWithIconAndSave();
            }
            jsScrollIntoView(elmntPublishButton);
            waitForElementClickable(elmntPublishButton);
            jsClick(elmntPublishButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtCreatedSuccessPopUp);
            blResult = verifyElement(txtCreatedSuccessPopUp);
        } catch (Exception e) {
            System.out.println("Failed to publish the notice board post >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-COM-01.03: selects the automation-owned post (exact-match guard)
     * and edits its content type (when a value is provided), content header,
     * dates and message. Saving is a separate step; nothing is persisted
     * before it.
     */
    public boolean editAutomationOwnedPost(String strContentType, String strContentHeader, String strMessage) {
        try {
            if (!isNotBlank(strContentHeader) || !isNotBlank(strMessage)) {
                System.out.println("Post to Notice Board: edited header and message values are required >>> :: ");
                return false;
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntCard = findAutomationOwnedPostCard(strCreatedPostHeader);
            if (elmntCard == null) {
                return false;
            }
            WebElement elmntEditIcon = findPostActionIcon(elmntCard, "edit");
            if (elmntEditIcon == null) {
                System.out.println("Edit action not found on the automation-owned notice board post >>> :: ");
                return false;
            }
            jsScrollIntoView(elmntCard);
            waitForElementClickable(elmntEditIcon);
            jsClick(elmntEditIcon);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtAddPostHeader);
            String strEditSuffix = RandomGeneratorUtil.getRandomString();
            strEditedPostHeader = new StringBuilder()
                    .append(strContentHeader.trim())
                    .append(strEditSuffix).toString();
            strEditedPostMessage = new StringBuilder()
                    .append(strMessage.trim())
                    .append(strEditSuffix).toString();
            if (isNotBlank(strContentType)) {
                if (!selectDropdownValue(drpDownContentType, strContentType.trim())) {
                    return false;
                }
            } else {
                System.out.println("Edited content type is blank; the post content type is left "
                        + "unchanged and the header, dates and message are edited (data row is "
                        + "NOT_VERIFIED) >>> :: ");
            }
            if (!addNewDropdownValue(drpDownContentHeader, strEditedPostHeader)) {
                return false;
            }
            // LIVE-OBSERVED (22-Dec-2026, fx5): after adding the header the dropdown still showed "Add New Header"
            // (Required) on the edit form, so select the newly added header explicitly (same as the create flow).
            boolean blEditSel = selectDropdownValue(drpDownContentHeader, strEditedPostHeader);
            waitForSeconds(2);
            System.out.println(">>> Edited content header selected :: " + blEditSel + " ; shown now :: '"
                    + drpDownContentHeader.getText().trim() + "'");
            if (!enterPostDates(-1, 7)) {
                return false;
            }
            return enterBodyMessage(strEditedPostMessage);
        } catch (Exception e) {
            System.out.println("Failed to edit the automation-owned notice board post >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /**
     * PP-COM-01.03: saves the edited post and verifies the update-success
     * popup.
     */
    public boolean saveEditedPost() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(btnSave);
            waitForElementClickable(btnSave);
            jsClick(btnSave);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtUpdatedSuccessPopUp);
            blResult = verifyElement(txtUpdatedSuccessPopUp);
        } catch (Exception e) {
            System.out.println("Failed to save the edited notice board post >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-COM-01.04: clicks the delete icon on the automation-owned post.
     * The exact-match guard runs before the click; a missing or ambiguous
     * target fails here and the deletion is never confirmed against a
     * pre-existing post.
     */
    public boolean deleteAutomationOwnedPost() {
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntCard = findAutomationOwnedPostCard(strCreatedPostHeader);
            if (elmntCard == null) {
                return false;
            }
            WebElement elmntDeleteIcon = findPostActionIcon(elmntCard, "delete");
            if (elmntDeleteIcon == null) {
                System.out.println("Delete action not found on the automation-owned notice board post >>> :: ");
                return false;
            }
            jsScrollIntoView(elmntCard);
            waitForElementClickable(elmntDeleteIcon);
            jsClick(elmntDeleteIcon);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // LIVE-OBSERVED (22-Dec-2026, feature 33 fx3 PP-COM-01.04): no mat-dialog confirmation on 9.3.7 (Kendo dialogs
            // are used on this page). Accept a confirm button in any dialog.
            boolean blConfirm = waitForElementToAppear(driver, By.xpath(strConfirmDeleteAny), 15);
            if (!blConfirm) {
                StringBuilder sb = new StringBuilder();
                for (WebElement e : driver.findElements(By.xpath("//*[@role='dialog'] | //mat-dialog-container | //*[contains(@class,'k-dialog')] | //*[contains(@class,'swal')]"))) {
                    try { if (e.isDisplayed()) sb.append("[").append(e.getText().replaceAll("\\s+", " ")).append("] "); } catch (Exception ignore) { }
                }
                System.out.println(">>> Notice board delete confirmation not found; dialogs shown :: " + sb);
            }
            return blConfirm;
        } catch (Exception e) {
            System.out.println("Failed to open the delete confirmation for the automation-owned post >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /**
     * PP-COM-01.04: confirms the deletion and verifies the deleted-success
     * popup.
     */
    public boolean confirmPostDeletion() {
        boolean blResult = false;
        try {
            WebElement confirm = null;
            for (WebElement e : driver.findElements(By.xpath(strConfirmDeleteAny))) {
                try { if (e.isDisplayed()) { confirm = e; break; } } catch (Exception ignore) { }
            }
            if (confirm == null) confirm = btnConfirmDelete;
            System.out.println(">>> Notice board delete confirm clicking :: '" + confirm.getText().trim() + "'");
            jsClick(confirm);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // 22-Dec-2026: 9.3.7 toast wording may differ - accept any visible 'deleted successfully' text, or the
            // automation-owned row gone from the grid.
            String strDeleted = "//*[contains(translate(normalize-space(text()),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'deleted successfully')"
                    + " or contains(translate(normalize-space(text()),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'removed successfully')]";
            blResult = waitForElementToAppear(driver, By.xpath(strDeleted), 15);
            if (!blResult && strCreatedPostHeader != null) {
                blResult = waitForElementDisappear(driver, By.xpath(postRowXpath(strCreatedPostHeader)))
                        && driver.findElements(By.xpath(postRowXpath(strCreatedPostHeader))).isEmpty();
                System.out.println(">>> Notice board no delete toast; automation-owned row gone = " + blResult);
            }
        } catch (Exception e) {
            System.out.println("Failed to confirm the notice board post deletion >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-COM-01.01/.02 expected results: the created post is saved and
     * visible on the provider Notice Board. Asserted as: the publish
     * created-success popup (verified by the publish step) plus a post card
     * showing the created content header. For PP-COM-01.01 the source row
     * requires an existing header value, so this provider-side check is a
     * contains-match; the unique patient-side check in
     * {@link #verifyPatientPostDisplayed()} is the distinguishing assertion.
     */
    public boolean verifyPostCreatedOnNoticeBoard() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntNewPost);
            // LIVE-OBSERVED (21-Dec-2026, feature 33 re4): 9.3.7 lists the posts in a grid (no mat-card-title).
            // Accept the card title or a grid row whose cell shows the created header.
            By byPost = By.xpath(strPostCardTitle.replace("<<REPLACEMENT>>", strCreatedPostHeader)
                    + " | //tr[.//td[normalize-space(.)=\"" + strCreatedPostHeader + "\"]]"
                    + " | //*[@role='row'][.//*[@role='cell' or @role='gridcell'][normalize-space(.)=\"" + strCreatedPostHeader + "\"]]");
            for (int inTry = 0; inTry < 15 && !blResult; inTry++) {
                for (WebElement e : driver.findElements(byPost)) {
                    try {
                        if (e.isDisplayed()) {
                            blResult = true;
                            System.out.println(">>> Notice board post shown :: " + e.getText().replaceAll("\\s+", " "));
                            break;
                        }
                    } catch (Exception ignore) { }
                }
                if (!blResult) waitForSeconds(1);
            }
            // LIVE-OBSERVED (22-Dec-2026, feature 33 fx5 PP-COM-01.02): the saved post was not on grid page 1 once many
            // automation posts existed - use the same paged lookup as Edit/Delete.
            if (!blResult) {
                WebElement row = findAutomationOwnedPostCard(strCreatedPostHeader);
                blResult = row != null;
                System.out.println(">>> Notice board post found by paging the grid = " + blResult);
            }
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the created notice board post >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-COM-01.03 expected result "Changes shown" on the provider side:
     * exactly one post card shows the edited unique content header.
     */
    public boolean verifyPostEditedOnNoticeBoard() {
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntNewPost);
            WebElement elmntCard = findAutomationOwnedPostCard(strEditedPostHeader);
            if (elmntCard == null) {
                return false;
            }
            takeScreenshot(driver);
            return verifyElement(elmntCard);
        } catch (Exception e) {
            System.out.println("Failed to verify the edited notice board post >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /**
     * PP-COM-01.04 expected result "Post removed": the deleted post's card
     * is gone from the provider Notice Board.
     */
    public boolean verifyPostRemovedFromNoticeBoard() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntNewPost);
            // 22-Dec-2026: 9.3.7 grid rows as well as the old cards.
            String strCardXpath = postRowXpath(strCreatedPostHeader);
            boolean blCardGone = waitForElementDisappear(driver, By.xpath(strCardXpath));
            takeScreenshot(driver);
            blResult = blCardGone && notVerifyElement(By.xpath(strCardXpath));
        } catch (Exception e) {
            System.out.println("Failed to verify the removed notice board post >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Patient-side assertion for PP-COM-01.01/.02: after the patient opens
     * the Notice Board under My Health Centre (existing reused
     * MyHealthCentresPage.clickNoticeBoard step), the post is shown to the
     * patient with its format: a post card whose title contains the created
     * content header and whose body paragraph contains the unique created
     * message.
     */
    public boolean verifyPatientPostDisplayed() {
        try {
            return isPatientPostShown(strCreatedPostHeader, strCreatedPostMessage);
        } catch (Exception e) {
            System.out.println("Failed to verify the notice board post displayed to the patient >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Patient-side assertion for PP-COM-01.03: the patient Notice Board
     * shows the edited post (edited unique header and edited message).
     */
    public boolean verifyPatientPostEditedDisplayed() {
        try {
            return isPatientPostShown(strEditedPostHeader, strEditedPostMessage);
        } catch (Exception e) {
            System.out.println("Failed to verify the edited notice board post displayed to the patient >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    // ------------------------------------------------------------------
    // Helpers
    // ------------------------------------------------------------------

    /**
     * LIVE-OBSERVED (21-Dec-2026, feature 33 re5): the 9.3.7 patient Notice Board opens with an empty
     * 'Health Centre' select and no posts. Choose each health centre option in turn until the post with the
     * header and message is shown (card layout or any element holding both texts).
     */
    protected boolean isPatientPostShown(String strHeader, String strMessage) {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        By byPost = By.xpath(strPatientPostTitle.replace("<<MESSAGE>>", strMessage).replace("<<HEADER>>", strHeader)
                + " | //*[contains(normalize-space(.),\"" + strHeader + "\") and contains(normalize-space(.),\"" + strMessage + "\")][not(*[contains(normalize-space(.),\"" + strHeader + "\") and contains(normalize-space(.),\"" + strMessage + "\")])]");
        java.util.function.BooleanSupplier shown = () -> driver.findElements(byPost).stream().anyMatch(e -> { try { return e.isDisplayed(); } catch (Exception x) { return false; } });
        boolean blShown = false;
        for (int inWait = 0; inWait < 5 && !blShown; inWait++) {
            blShown = shown.getAsBoolean();
            if (!blShown) waitForSeconds(1);
        }
        List<WebElement> lstSelect = driver.findElements(By.xpath("//mat-select | //*[@role='combobox']"));
        WebElement select = null;
        for (WebElement s : lstSelect) {
            try { if (s.isDisplayed()) { select = s; break; } } catch (Exception ignore) { }
        }
        for (int inOpt = 0; !blShown && select != null && inOpt < 6; inOpt++) {
            jsClick(select);
            waitForSeconds(1);
            List<WebElement> lstOpt = new java.util.ArrayList<>();
            for (WebElement o : driver.findElements(By.xpath("//mat-option"))) {
                try { if (o.isDisplayed()) lstOpt.add(o); } catch (Exception ignore) { }
            }
            if (inOpt >= lstOpt.size()) {
                new org.openqa.selenium.interactions.Actions(driver).sendKeys(org.openqa.selenium.Keys.ESCAPE).perform();
                break;
            }
            String strOpt = lstOpt.get(inOpt).getText();
            jsClick(lstOpt.get(inOpt));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            for (int inWait = 0; inWait < 8 && !blShown; inWait++) {
                blShown = shown.getAsBoolean();
                if (!blShown) waitForSeconds(1);
            }
            System.out.println(">>> Patient Notice Board health centre '" + strOpt + "' shows the post '" + strHeader + "' :: " + blShown);
        }
        takeScreenshot(driver);
        System.out.println(">>> Patient Notice Board post '" + strHeader + "' shown :: " + blShown);
        return blShown;
    }

    /**
     * Exact-match guard for the automation-owned post: returns the single
     * post card whose title contains the given unique header, or null when
     * the target is missing or ambiguous. Every edit and delete calls this
     * before acting, so a pre-existing post is never mutated.
     */
    protected WebElement findAutomationOwnedPostCard(String strUniqueHeader) {
        List<WebElement> lstCards = driver.findElements(By.xpath(
                strPostCard.replace("<<REPLACEMENT>>", strUniqueHeader)));
        // LIVE-OBSERVED (22-Dec-2026, feature 33 fx2): 9.3.7 lists the posts in a grid (no mat-card), so the card
        // lookup found 0. Fall back to the visible grid row whose cell is exactly the unique header (waits up to 15s).
        if (lstCards == null || lstCards.isEmpty()) {
            By byRow = By.xpath(postRowXpath(strUniqueHeader));
            for (int inTry = 0; inTry < 15; inTry++) {
                lstCards = new java.util.ArrayList<>();
                for (WebElement e : driver.findElements(byRow)) {
                    try { if (e.isDisplayed()) lstCards.add(e); } catch (Exception ignore) { }
                }
                if (!lstCards.isEmpty()) break;
                waitForSeconds(1);
            }
            // LIVE-OBSERVED (22-Dec-2026, feature 33 fx4): the saved post was not on the first grid page once many
            // automation posts existed. Page through the grid (next-page button) up to 15 pages.
            By byNext = By.xpath("//button[contains(@class,'k-pager-nav') and (contains(@title,'next') or contains(@title,'Next') or contains(@aria-label,'next') or contains(@aria-label,'Next'))][not(@disabled)][not(contains(@class,'k-disabled'))]"
                    + " | //button[contains(@class,'mat-mdc-paginator-navigation-next')][not(@disabled)]"
                    + " | //a[contains(@class,'k-pager-nav') and contains(@title,'next')][not(contains(@class,'k-state-disabled'))]");
            for (int inPage = 0; inPage < 15 && lstCards.isEmpty(); inPage++) {
                List<WebElement> lstNext = driver.findElements(byNext);
                WebElement next = null;
                for (WebElement e : lstNext) { try { if (e.isDisplayed()) { next = e; break; } } catch (Exception ignore) { } }
                if (next == null) {
                    if (inPage == 0) {
                        StringBuilder sbPager = new StringBuilder();
                        for (WebElement e : driver.findElements(By.xpath("//*[contains(@class,'pager') or contains(@class,'paginator')]"))) {
                            try { if (e.isDisplayed()) sbPager.append("[").append(e.getText().replaceAll("\\s+", " ")).append("] "); } catch (Exception ignore) { }
                        }
                        System.out.println(">>> Notice board post not on this page; no next-page button; rows shown = "
                                + driver.findElements(By.xpath("//tr[td] | //*[@role='row'][*[@role='gridcell']]")).size() + " ; pager :: " + sbPager);
                    }
                    break;
                }
                jsClick(next);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(2);
                for (WebElement e : driver.findElements(byRow)) {
                    try { if (e.isDisplayed()) lstCards.add(e); } catch (Exception ignore) { }
                }
                System.out.println(">>> Notice board grid page " + (inPage + 2) + " checked; post found = " + !lstCards.isEmpty());
            }
            if (lstCards.size() == 1) {
                System.out.println(">>> Notice board post row found :: " + lstCards.get(0).getText().replaceAll("\\s+", " "));
            }
        }
        int inCardCount = lstCards == null ? 0 : lstCards.size();
        if (inCardCount != 1) {
            System.out.println(new StringBuilder()
                    .append("Automation-owned notice board post guard failed: expected exactly 1 ")
                    .append("card for header [")
                    .append(strUniqueHeader)
                    .append("], found ")
                    .append(inCardCount)
                    .append(" >>> :: "));
            return null;
        }
        return lstCards.get(0);
    }

    /**
     * Finds the edit or delete action icon inside the given post card.
     * Returns null when the action is not present; callers fail on null.
     */
    protected WebElement findPostActionIcon(WebElement elmntCard, String strAction) {
        try {
            return elmntCard.findElement(By.xpath(new StringBuilder()
                    .append(".//mat-icon[contains(.,'")
                    .append(strAction)
                    .append("')] | .//i[contains(@class,'")
                    .append(strAction)
                    .append("')] | .//button[contains(@aria-label,'")
                    .append(strAction)
                    .append("')]").toString()));
        } catch (Exception e) {
            // 22-Dec-2026 (9.3.7 grid row): match the action case-insensitively on tooltip/title/aria-label/class/icon
            // text (edit = pencil, delete = trash/bin).
            String strLow = "translate(concat(@mattooltip,' ',@title,' ',@aria-label,' ',@class,' ',@ng-reflect-message,' ',normalize-space(.)),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";
            String strAlt = "edit".equals(strAction) ? "pencil" : "trash";
            String strAlt2 = "edit".equals(strAction) ? "create" : "bin";
            for (WebElement el : elmntCard.findElements(By.xpath(".//*[self::button or self::a or self::mat-icon or self::span or self::i or self::*[name()='svg']]"
                    + "[contains(" + strLow + ",'" + strAction + "') or contains(" + strLow + ",'" + strAlt + "') or contains(" + strLow + ",'" + strAlt2 + "')]"))) {
                try {
                    if (el.isDisplayed()) {
                        List<WebElement> lstBtn = el.findElements(By.xpath("ancestor-or-self::*[self::button or self::a][1]"));
                        return lstBtn.isEmpty() ? el : lstBtn.get(0);
                    }
                } catch (Exception ignore) { }
            }
            String strHtml = String.valueOf(elmntCard.getAttribute("outerHTML")).replaceAll("\\s+", " ");
            System.out.println(new StringBuilder()
                    .append("Notice board post action [")
                    .append(strAction)
                    .append("] not found on the post card >>> :: ")
                    .append(strHtml.substring(0, Math.min(1500, strHtml.length()))));
            return null;
        }
    }

    /** Grid row (9.3.7) or card whose cell / title is exactly the given header. */
    private String postRowXpath(String strHeader) {
        return "//tr[.//td[normalize-space(.)=\"" + strHeader + "\"]]"
                + " | //*[@role='row'][.//*[@role='cell' or @role='gridcell'][normalize-space(.)=\"" + strHeader + "\"]]"
                + " | " + strPostCard.replace("<<REPLACEMENT>>", strHeader);
    }

    /**
     * Opens the New Post form (source row 357/358 step 2).
     */
    protected boolean clickNewPost() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntNewPost);
            waitForElementClickable(elmntNewPost);
            jsClick(elmntNewPost);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtAddPostHeader);
            blResult = verifyElement(txtAddPostHeader);
        } catch (Exception e) {
            System.out.println("Failed to open the New Post form >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Selects an existing value in an Angular Material mat-select. The
     * opened option panel is addressed through the standard listbox role.
     */
    protected boolean selectDropdownValue(WebElement elmntSelect, String strValue) {
        boolean blResult = false;
        try {
            jsScrollIntoView(elmntSelect);
            waitForElement(elmntSelect);
            jsClick(elmntSelect);
            WebElement elmntOption = waitForElement(By.xpath(
                    strDropdownOption.replace("<<REPLACEMENT>>", strValue)));
            jsClick(elmntOption);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to select the notice board dropdown value >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Adds a new value through the add-new affordance of an opened
     * mat-select panel (used for the new content type and new content header
     * of PP-COM-01.02 and for the edited header of PP-COM-01.03). This is
     * the highest-risk locator group of the page: the add-new option, its
     * input and its confirm action are convention-based and pending live
     * certification (see the com01 batch report).
     */
    protected boolean addNewDropdownValue(WebElement elmntSelect, String strValue) {
        boolean blResult = false;
        try {
            jsScrollIntoView(elmntSelect);
            waitForElement(elmntSelect);
            jsClick(elmntSelect);
            waitForElement(elmntAddNewOption);
            jsClick(elmntAddNewOption);
            // LIVE-OBSERVED (21-Dec-2026, feature 33 re5): the second ('Add Content Header') dialog stayed open even after
            // ADD TO LIST - the @FindBy input matched the earlier dialog's input. Type into the visible dialog's own input.
            WebElement dlgInput = null;
            WebElement dlgAdd = null;
            for (int inTry = 0; inTry < 10 && dlgInput == null; inTry++) {
                for (WebElement dlg : driver.findElements(By.xpath("//kendo-dialog | //*[contains(@class,'k-dialog') or contains(@class,'k-window')][not(ancestor::kendo-dialog)]"))) {
                    try {
                        if (!dlg.isDisplayed()) continue;
                        for (WebElement in : dlg.findElements(By.xpath(".//input[not(@type='hidden')] | .//textarea"))) {
                            if (in.isDisplayed()) { dlgInput = in; break; }
                        }
                        for (WebElement b : dlg.findElements(By.xpath(".//button[contains(translate(normalize-space(.),'ADTOLIS','adtolis'),'add')]"))) {
                            if (b.isDisplayed()) { dlgAdd = b; break; }
                        }
                        if (dlgInput != null) break;
                    } catch (Exception ignore) { }
                }
                if (dlgInput == null) waitForSeconds(1);
            }
            if (dlgInput != null && dlgAdd != null) {
                dlgInput.click();
                dlgInput.clear();
                dlgInput.sendKeys(strValue);
                System.out.println(">>> Notice board dialog input typed :: '" + dlgInput.getAttribute("value") + "' maxlength=" + dlgInput.getAttribute("maxlength")
                        + " ; ADD disabled=" + dlgAdd.getAttribute("disabled") + " class=" + dlgAdd.getAttribute("class"));
                new org.openqa.selenium.interactions.Actions(driver).moveToElement(dlgAdd).click().perform();
                waitForSeconds(2);
                // LIVE-OBSERVED (21-Dec-2026, feature 33 re6): the 'Add Content Header' dialog stayed open with the value typed.
                // Log any validation text inside the open dialog.
                for (WebElement dlg : driver.findElements(By.xpath("//kendo-dialog | //*[contains(@class,'k-dialog')]"))) {
                    try {
                        if (!dlg.isDisplayed()) continue;
                        for (WebElement err : dlg.findElements(By.xpath(".//*[contains(@class,'error') or contains(@class,'invalid') or self::mat-error or contains(@class,'k-form-error')]"))) {
                            if (err.isDisplayed() && !err.getText().trim().isEmpty()) System.out.println(">>> Notice board dialog validation :: " + err.getText().trim());
                        }
                        String strHtml = String.valueOf(dlg.getAttribute("innerHTML")).replaceAll("<!---->", "");
                        System.out.println(">>> Notice board dialog html :: " + strHtml.substring(0, Math.min(1200, strHtml.length())));
                        break;
                    } catch (Exception ignore) { }
                }
            } else {
                System.out.println(">>> Notice board dialog input not found in a visible dialog - using the page locators");
                WebElement elmntInput = waitForElement(elmntAddNewInput);
                enterValue(elmntInput, strValue);
                waitForElementClickable(elmntAddNewConfirm);
                jsClick(elmntAddNewConfirm);
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // LIVE-OBSERVED (21-Dec-2026, feature 33 re4 PP-COM-01.02): the Kendo 'Add Content' dialog stayed open
            // (k-overlay intercepted the next date click). Wait for it to close; retry the confirm natively and log.
            By byOverlay = By.xpath("//div[contains(@class,'k-overlay')] | //kendo-dialog | //*[contains(@class,'k-dialog-wrapper')]");
            boolean blOpen = true;
            for (int inTry = 0; inTry < 12 && blOpen; inTry++) {
                blOpen = driver.findElements(byOverlay).stream().anyMatch(e -> { try { return e.isDisplayed(); } catch (Exception x) { return false; } });
                if (!blOpen) break;
                if (inTry == 3 || inTry == 7) {
                    for (WebElement dlg : driver.findElements(By.xpath("//kendo-dialog | //*[contains(@class,'k-dialog') or contains(@class,'k-window')]"))) {
                        try { if (dlg.isDisplayed()) System.out.println(">>> Notice board add dialog still open :: " + dlg.getText().replaceAll("\\s+", " ")); } catch (Exception ignore) { }
                    }
                    for (WebElement btn : driver.findElements(By.xpath("//*[contains(@class,'k-dialog') or contains(@class,'k-window') or self::kendo-dialog]//button"
                            + "[contains(translate(normalize-space(.),'ADTOLIS','adtolis'),'add') or contains(translate(normalize-space(.),'SAVE','save'),'save') or contains(translate(normalize-space(.),'OK','ok'),'ok')]"))) {
                        try {
                            if (btn.isDisplayed()) {
                                new org.openqa.selenium.interactions.Actions(driver).moveToElement(btn).click().perform();
                                System.out.println(">>> Notice board add dialog button clicked natively :: " + btn.getText());
                                break;
                            }
                        } catch (Exception ignore) { }
                    }
                    takeScreenshot(driver);
                }
                waitForSeconds(1);
            }
            System.out.println(">>> Notice board new value '" + strValue + "' added; dialog closed = " + !blOpen);
            blResult = !blOpen;
        } catch (Exception e) {
            System.out.println("Failed to add the new notice board dropdown value >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Enters the post start and end dates as day offsets from today
     * (start in the past, end in the future, so the post is live for the
     * patient-side visibility checks).
     */
    protected boolean enterPostDates(int intStartOffsetDays, int intEndOffsetDays) {
        boolean blResult = false;
        try {
            String strStartDate = DateUtil.getDate(intStartOffsetDays, "dd/MM/yyyy");
            String strEndDate = DateUtil.getDate(intEndOffsetDays, "dd/MM/yyyy");
            // LIVE-OBSERVED (22-Dec-2026, fx5 edit form): the prefilled To Date was appended to
            // ("27/12/202629/12/2026"), so select-all + delete before typing each date.
            waitForElement(elmntStartDate);
            clearDateInput(elmntStartDate);
            enterValue(elmntStartDate, strStartDate);
            waitForElement(elmntEndDate);
            clearDateInput(elmntEndDate);
            enterValue(elmntEndDate, strEndDate);
            System.out.println(">>> Notice board dates shown :: start='" + elmntStartDate.getAttribute("value")
                    + "' end='" + elmntEndDate.getAttribute("value") + "'");
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to enter the notice board post dates >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Enters the post message into the rich-text editor iframe. Mirrors the
     * verified MyHealthCentresPage.enterBodyMessage pattern (iframe +
     * ProseMirror body + active element sendKeys). Toolbar formatting (for
     * example bold) is not certified without a live session; the entered
     * message text is what the patient-side check asserts.
     */
    protected boolean enterBodyMessage(String strMessage) {
        boolean blResult = false;
        try {
            waitForElement(btnSave);
            // LIVE-OBSERVED (22-Dec-2026, feature 33 fx3 PP-COM-01.03): the edit form had no //iframe when the message
            // was typed. Wait up to 15s for the editor iframe; without one, type into the inline (contenteditable) editor.
            // LIVE-OBSERVED (22-Dec-2026, fx5 PP-COM-01.03): the edit form showed the message box but neither an
            // //iframe (15s) nor a top-level contenteditable was found. Poll up to 40s checking BOTH every iframe's
            // body/ProseMirror and top-level contenteditable; on the edit form replace the old text (select-all).
            String strEditableXpath = "//*[contains(@class,'ProseMirror')] | //*[@contenteditable='true'] | //body[@contenteditable='true']";
            boolean blTyped = false;
            for (int i = 0; i < 40 && !blTyped; i++) {
                driver.switchTo().defaultContent();
                WebElement editable = firstDisplayed(driver.findElements(By.xpath(strEditableXpath)));
                if (editable != null) {
                    System.out.println(">>> Notice board message editor found inline (attempt " + i + ")");
                    typeIntoEditor(editable, strMessage);
                    blTyped = true;
                    break;
                }
                List<WebElement> frames = driver.findElements(By.xpath("//iframe"));
                for (int f = 0; f < frames.size() && !blTyped; f++) {
                    try {
                        if (!frames.get(f).isDisplayed()) {
                            continue;
                        }
                        driver.switchTo().frame(frames.get(f));
                        WebElement inFrame = firstDisplayed(driver.findElements(By.xpath(strEditableXpath + " | //body")));
                        if (inFrame != null) {
                            System.out.println(">>> Notice board message editor found in iframe " + f + " (attempt " + i + ")");
                            typeIntoEditor(inFrame, strMessage);
                            blTyped = true;
                        }
                    } catch (Exception ignore) {
                        // try the next frame
                    } finally {
                        driver.switchTo().defaultContent();
                    }
                }
                if (!blTyped) {
                    waitForSeconds(1);
                }
            }
            if (!blTyped) {
                System.out.println(">>> Notice board message editor not found after 40s; iframes on page :: "
                        + driver.findElements(By.xpath("//iframe")).size());
                return false;
            }
            waitForElement(btnSave);
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to enter the notice board post message >>> :: ");
            e.printStackTrace();
            driver.switchTo().defaultContent();
        }
        return blResult;
    }

    private WebElement firstDisplayed(List<WebElement> elements) {
        for (WebElement e : elements) {
            try {
                if (e.isDisplayed()) {
                    return e;
                }
            } catch (Exception ignore) {
                // stale - skip
            }
        }
        return null;
    }

    /** Scrolls the editor into view (user: the editor and SAVE sit lower in the drawer), replaces its text. */
    private void typeIntoEditor(WebElement editable, String strMessage) {
        try {
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({block:'center'});", editable);
        } catch (Exception ignore) {
            // scroll is best effort
        }
        new org.openqa.selenium.interactions.Actions(driver).moveToElement(editable).click().perform();
        editable.sendKeys(org.openqa.selenium.Keys.chord(org.openqa.selenium.Keys.CONTROL, "a"));
        editable.sendKeys(org.openqa.selenium.Keys.DELETE);
        editable.sendKeys(strMessage);
    }

    private void clearDateInput(WebElement dateInput) {
        try {
            dateInput.click();
            dateInput.sendKeys(org.openqa.selenium.Keys.chord(org.openqa.selenium.Keys.CONTROL, "a"));
            dateInput.sendKeys(org.openqa.selenium.Keys.DELETE);
        } catch (Exception e) {
            System.out.println(">>> Could not clear the date input :: " + e.getMessage());
        }
    }

    protected boolean isNotBlank(String strValue) {
        return strValue != null && !strValue.trim().isEmpty();
    }
}
