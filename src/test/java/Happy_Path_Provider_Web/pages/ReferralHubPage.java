package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import cap.helpers.Constants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.util.List;

/**
 * MMH Referral Hub admin pages (Quitline / Pacific Radiology Referral Hub admin
 * users) for PP-REF-01.01, PP-REF-02.01 and PP-REF-03.01:
 * New Referrals list + Download (PDF), Edit -> Acknowledge Referral, and the
 * Acknowledged Referrals tab Filter / Search / Clear.
 *
 * GAP: the referral itself is submitted from the PMS (Connected Care ->
 * Referrals); that half is outside the MMH web portal and is a precondition
 * of these scenarios (the submitted patient is passed in as data).
 *
 * LOCATOR NOTE: authored without a live DOM session; text based,
 * case-insensitive XPath. Pending live certification.
 */
public class ReferralHubPage extends BasePage {

    public ReferralHubPage(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";

    /** Menu item / tab whose own text contains the value (case-insensitive). */
    protected String elmntMenuOrTab = "(//*[self::span or self::a or self::div or self::button][contains(translate(normalize-space(text()),'"
            + UPPER + "','" + LOWER + "'),'<<REPLACEMENT>>')][not(ancestor::table)])[1]";

    /** Grid row (table / mat-table) that contains the value. */
    protected String rowByText = "(//*[self::tr or self::mat-row][.//*[contains(translate(normalize-space(text()),'" + UPPER + "','" + LOWER
            + "'),'<<REPLACEMENT>>')]])[1]";

    protected String allGridRows = "//tbody/tr[td] | //mat-row";

    protected String gridHeaders = "//thead//th | //mat-header-cell";

    protected String chkAcknowledge = "(//mat-checkbox[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER
            + "'),'acknowledge')]//input | //label[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER
            + "'),'acknowledge referral')]/preceding::input[@type='checkbox'][1])[1]";

    protected String btnAcknowledge = "(//button[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'acknowledge')])[last()]";

    protected String txtSuccessToaster = "//*[contains(translate(normalize-space(text()),'" + UPPER + "','" + LOWER + "'),'success')]";

    protected String txtFilterInput = "(//input[contains(translate(@placeholder,'" + UPPER + "','" + LOWER + "'),'search')"
            + " or contains(translate(@formcontrolname,'" + UPPER + "','" + LOWER + "'),'search')"
            + " or contains(translate(@placeholder,'" + UPPER + "','" + LOWER + "'),'name')])[1]";

    protected String btnByText = "(//button[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'<<REPLACEMENT>>')])[1]";

    protected String strDownloadFolder = new StringBuilder().append(System.getProperty("user.dir")).append(File.separator)
            .append(Constants.DOWNLOAD_PATH).toString();

    private String lower(String strValue) {
        return strValue == null ? "" : strValue.trim().toLowerCase();
    }

    private boolean clickByText(String strTemplate, String strText) {
        WebElement elmnt = waitForElement(By.xpath(strTemplate.replace("<<REPLACEMENT>>", lower(strText))), 30);
        jsScrollIntoView(elmnt);
        jsClick(elmnt);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return true;
    }

    /** Opens the New Referrals menu / tab and checks the grid is displayed. */
    public boolean openNewReferrals() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            clickByText(elmntMenuOrTab, "new referrals");
            blResult = waitForElementToAppear(driver, By.xpath(allGridRows), 30);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to open Referral Hub New Referrals >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** The submitted referral (patient name / NHI) is listed in the current grid. */
    public boolean verifyReferralListed(String strReferral) {
        boolean blResult = false;
        try {
            blResult = waitForElementToAppear(driver, By.xpath(rowByText.replace("<<REPLACEMENT>>", lower(strReferral))), 30);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Referral not listed >>> :: " + strReferral);
            e.printStackTrace();
        }
        return blResult;
    }

    /** Clicks Download on the referral row and waits for a new PDF in the download folder. */
    public boolean downloadReferralPdf(String strReferral) {
        boolean blResult = false;
        try {
            long lnStart = System.currentTimeMillis();
            WebElement elmntRow = waitForElement(By.xpath(rowByText.replace("<<REPLACEMENT>>", lower(strReferral))), 30);
            WebElement elmntDownload = elmntRow.findElement(By.xpath(".//*[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER
                    + "'),'download') or contains(translate(@mattooltip,'" + UPPER + "','" + LOWER + "'),'download')"
                    + " or contains(translate(@title,'" + UPPER + "','" + LOWER + "'),'download') or normalize-space(text())='download'][last()]"));
            jsScrollIntoView(elmntDownload);
            jsClick(elmntDownload);
            blResult = waitForNewDownloadedFile(lnStart, ".pdf", 45);
        } catch (Exception e) {
            System.out.println("Failed to download the referral PDF >>> :: " + strReferral);
            e.printStackTrace();
        }
        return blResult;
    }

    /** Clicks Edit on the referral row (New Referrals). */
    public boolean editReferral(String strReferral) {
        boolean blResult = false;
        try {
            WebElement elmntRow = waitForElement(By.xpath(rowByText.replace("<<REPLACEMENT>>", lower(strReferral))), 30);
            WebElement elmntEdit = elmntRow.findElement(By.xpath(".//*[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER
                    + "'),'edit') or contains(translate(@mattooltip,'" + UPPER + "','" + LOWER + "'),'edit')"
                    + " or contains(translate(@title,'" + UPPER + "','" + LOWER + "'),'edit')][last()]"));
            jsScrollIntoView(elmntEdit);
            jsClick(elmntEdit);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = waitForElementToAppear(driver, By.xpath(chkAcknowledge), 30);
        } catch (Exception e) {
            System.out.println("Failed to open the referral for edit >>> :: " + strReferral);
            e.printStackTrace();
        }
        return blResult;
    }

    /** Ticks Acknowledge Referral, clicks Acknowledge and verifies the success toaster. */
    public boolean acknowledgeReferral() {
        boolean blResult = false;
        try {
            WebElement elmntCheckbox = driver.findElement(By.xpath(chkAcknowledge));
            jsScrollIntoView(elmntCheckbox);
            if (!elmntCheckbox.isSelected()) {
                jsClick(elmntCheckbox);
            }
            WebElement elmntButton = waitForElement(By.xpath(btnAcknowledge), 20);
            jsClick(elmntButton);
            blResult = waitForElementToAppear(driver, By.xpath(txtSuccessToaster), 30);
            takeScreenshot(driver);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        } catch (Exception e) {
            System.out.println("Failed to acknowledge the referral >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Opens the Acknowledged Referrals tab and checks the page opened. */
    public boolean openAcknowledgedReferrals() {
        boolean blResult = false;
        try {
            clickByText(elmntMenuOrTab, "acknowledge");
            blResult = waitForElementToAppear(driver, By.xpath(gridHeaders), 30);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to open Acknowledged Referrals >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Enters the filter text and clicks Search (opens the Filter panel first when present). */
    public boolean filterAndSearch(String strFilterText) {
        boolean blResult = false;
        try {
            List<WebElement> lstFilter = driver.findElements(By.xpath(btnByText.replace("<<REPLACEMENT>>", "filter")));
            if (!lstFilter.isEmpty() && lstFilter.get(0).isDisplayed()) {
                jsClick(lstFilter.get(0));
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
            WebElement elmntInput = waitForElement(By.xpath(txtFilterInput), 20);
            elmntInput.clear();
            elmntInput.sendKeys(strFilterText);
            clickByText(btnByText, "search");
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to filter the Acknowledged Referrals >>> :: " + strFilterText);
            e.printStackTrace();
        }
        return blResult;
    }

    /** Every expected column header is shown and every grid row matches the filter text. */
    public boolean verifyFilteredResults(List<String> lstColumns, String strFilterText) {
        boolean blResult = false;
        try {
            List<WebElement> lstHeaders = driver.findElements(By.xpath(gridHeaders));
            StringBuilder sbHeaders = new StringBuilder();
            for (WebElement elmntHeader : lstHeaders) {
                sbHeaders.append(elmntHeader.getText().toLowerCase()).append("|");
            }
            boolean blColumns = true;
            for (String strColumn : lstColumns) {
                if (!strColumn.trim().isEmpty() && !sbHeaders.toString().contains(strColumn.trim().toLowerCase())) {
                    System.out.println("Missing Acknowledged Referrals column >>> " + strColumn);
                    blColumns = false;
                }
            }
            List<WebElement> lstRows = driver.findElements(By.xpath(allGridRows));
            boolean blRows = !lstRows.isEmpty();
            for (WebElement elmntRow : lstRows) {
                if (!elmntRow.getText().toLowerCase().contains(lower(strFilterText))) {
                    System.out.println("Row does not match the filter >>> " + elmntRow.getText());
                    blRows = false;
                }
            }
            blResult = blColumns && blRows;
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the Acknowledged Referrals results >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Clicks Clear and verifies the filter input is empty and the grid is reloaded. */
    public boolean clearFilterAndVerifyReset() {
        boolean blResult = false;
        try {
            clickByText(btnByText, "clear");
            WebElement elmntInput = waitForElement(By.xpath(txtFilterInput), 20);
            String strValue = elmntInput.getAttribute("value");
            blResult = (strValue == null || strValue.trim().isEmpty())
                    && waitForElementToAppear(driver, By.xpath(gridHeaders), 20);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to clear the Acknowledged Referrals filter >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    private boolean waitForNewDownloadedFile(long lnStart, String strExtension, int inSeconds) {
        File folder = new File(strDownloadFolder);
        for (int i = 0; i < inSeconds; i++) {
            File[] files = folder.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.lastModified() >= lnStart && file.length() > 0
                            && file.getName().toLowerCase().endsWith(strExtension)) {
                        System.out.println("Downloaded referral >>> " + file.getAbsolutePath());
                        return true;
                    }
                }
            }
            waitForSeconds(1);
        }
        return false;
    }
}
