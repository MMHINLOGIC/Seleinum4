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

    @FindBy(how = How.XPATH, using = "//div[@role='listbox']//input | //mat-dialog-container//input")
    protected WebElement elmntAddNewInput;

    @FindBy(how = How.XPATH, using = "//div[@role='listbox']//span[contains(text(),'Add')] | //mat-dialog-container//span[contains(text(),'Add')] | //mat-dialog-container//span[contains(text(),'Save')]")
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
    public boolean navigateToPostNoticeBoard() {
        boolean blResult = false;
        try {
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
            blResult = blResult && addNewDropdownValue(drpDownContentHeader, strCreatedPostHeader);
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
    public boolean previewAndPublishCreatedPost() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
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
            waitForElement(btnConfirmDelete);
            return verifyElement(btnConfirmDelete);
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
            waitForElementClickable(btnConfirmDelete);
            jsClick(btnConfirmDelete);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtDeletedSuccessPopUp);
            blResult = verifyElement(txtDeletedSuccessPopUp);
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
            WebElement elmntCardTitle = waitForElement(By.xpath(
                    strPostCardTitle.replace("<<REPLACEMENT>>", strCreatedPostHeader)));
            takeScreenshot(driver);
            blResult = verifyElement(elmntCardTitle);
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
            String strCardXpath = strPostCard.replace("<<REPLACEMENT>>", strCreatedPostHeader);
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
            waitForElement(txtPatientNoticeBoard);
            jsScroll();
            WebElement elmntPostTitle = waitForElement(By.xpath(
                    strPatientPostTitle
                            .replace("<<MESSAGE>>", strCreatedPostMessage)
                            .replace("<<HEADER>>", strCreatedPostHeader)));
            takeScreenshot(driver);
            return verifyElement(elmntPostTitle);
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
            waitForElement(txtPatientNoticeBoard);
            jsScroll();
            WebElement elmntPostTitle = waitForElement(By.xpath(
                    strPatientPostTitle
                            .replace("<<MESSAGE>>", strEditedPostMessage)
                            .replace("<<HEADER>>", strEditedPostHeader)));
            takeScreenshot(driver);
            return verifyElement(elmntPostTitle);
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
     * Exact-match guard for the automation-owned post: returns the single
     * post card whose title contains the given unique header, or null when
     * the target is missing or ambiguous. Every edit and delete calls this
     * before acting, so a pre-existing post is never mutated.
     */
    protected WebElement findAutomationOwnedPostCard(String strUniqueHeader) {
        List<WebElement> lstCards = driver.findElements(By.xpath(
                strPostCard.replace("<<REPLACEMENT>>", strUniqueHeader)));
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
            System.out.println(new StringBuilder()
                    .append("Notice board post action [")
                    .append(strAction)
                    .append("] not found on the post card >>> :: "));
            return null;
        }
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
            WebElement elmntInput = waitForElement(elmntAddNewInput);
            enterValue(elmntInput, strValue);
            waitForElementClickable(elmntAddNewConfirm);
            jsClick(elmntAddNewConfirm);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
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
            waitForElement(elmntStartDate);
            enterValue(elmntStartDate, strStartDate);
            waitForElement(elmntEndDate);
            enterValue(elmntEndDate, strEndDate);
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
            driver.switchTo().frame(elmntMessageIframe);
            waitForElement(elmntMessageEditor);
            elmntMessageEditor.click();
            driver.switchTo().activeElement().sendKeys(strMessage);
            driver.switchTo().defaultContent();
            waitForElement(btnSave);
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to enter the notice board post message >>> :: ");
            e.printStackTrace();
            driver.switchTo().defaultContent();
        }
        return blResult;
    }

    protected boolean isNotBlank(String strValue) {
        return strValue != null && !strValue.trim().isEmpty();
    }
}
