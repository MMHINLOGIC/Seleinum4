package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * ALEX Health Records (12_Alex_Health_Records.feature): opens each Health Records page from the side menu and checks
 * <p>
 * Pages: Prescriptions, Allergies, Immunisations, Conditions, Lab Results, Clinician Notes. A page name from the
 * feature may appear under another label in the menu (see {@link #getPageLabels(String)}).
 * <p>
 * All locators and actions for this feature are in this class; it does not use MyHealthRecordsPage.
 * Page methods return booleans; assertions are in the step layer (AlexAppointmentsSteps).
 */
public class AlexHealthRecords extends BasePage {

    public AlexHealthRecords(WebDriver driver) {
        super(driver);
    }

    // ---------- Locators ----------

    protected String elmntSpinner = "//mat-progress-spinner";

    /* Side menu group that expands to the Health Records pages. */
    protected String mnuHealthRecords = "//span[normalize-space(text())='Health Records' or normalize-space(text())='My Health Records']";

    /* A Health Records page link in the side menu, by its label. */
    protected String mnuHealthRecordsPage = "//*[self::span or self::a][normalize-space(text())='<<REPLACEMENT>>']";

    /* Page heading of the opened Health Records page. */
    protected String hdrHealthRecordsPage = "//*[self::h1 or self::h2 or self::h3 or self::h4 or self::h5]"
            + "[contains(normalize-space(.),'<<REPLACEMENT>>')]";

    /* Record-type tab on an open Health Records page, e.g. "Prescriptions" (tab, link, button or label). */
    protected String tabRecordType = "//*[@role='tab' or self::a or self::button or self::span or self::div or self::li]"
            + "[normalize-space(text())='<<REPLACEMENT>>' or normalize-space(.)='<<REPLACEMENT>>']";

    /** Health Records page opened first to reach a page that has no side-menu link of its own. */
    protected String strEntryPage = "Allergies";

    /* Data rows of the records table: HTML table, mat-table, or mobile-view expansion panels. */
    protected String tblRecordRows = "//table//tbody/tr[td] | //mat-table//mat-row | //*[@role='rowgroup']//*[@role='row'][*[@role='cell']]"
            + " | //mat-expansion-panel";

    /* Column headers of the records table. */
    protected String tblHeaders = "//table//thead//th | //mat-table//mat-header-cell";

    /* Empty-table message. */
    protected String txtNoRecords = "//*[not(self::script)][contains(translate(normalize-space(text()),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'no record')"
            + " or contains(translate(normalize-space(text()),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'no data')]";

    // ---------- Actions ----------

    /**
     * Opens the Health Records page from the side menu (expands the Health Records group when the link is not shown)
     * and checks the page heading or URL matches the page.
     */
    public boolean openHealthRecordsPage(String strPage) {
        if (isTabOnlyPage(strPage)) {
            return openHealthRecordsPageByTab(strPage);
        }
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            List<String> lstLabels = getPageLabels(strPage);
            WebElement elmntLink = findVisiblePageLink(lstLabels);
            for (int intAttempt = 1; elmntLink == null && intAttempt <= 3; intAttempt++) {
                WebElement elmntGroup = firstVisible(By.xpath(mnuHealthRecords));
                if (elmntGroup == null) {
                    waitForSeconds(2);
                    continue;
                }
                jsScrollIntoView(elmntGroup);
                jsClick(elmntGroup);
                waitForSeconds(2);
                elmntLink = findVisiblePageLink(lstLabels);
            }
            if (elmntLink == null) {
                System.out.println(">>> Health Records menu has no link for '" + strPage + "' (labels tried " + lstLabels + ")");
                takeScreenshot(driver);
                return false;
            }
            String strLabel = elmntLink.getText().trim();
            String strUrlBefore = driver.getCurrentUrl();
            jsScrollIntoView(elmntLink);
            jsClick(elmntLink);
            waitForElementToAppear(driver, By.xpath(elmntSpinner), 3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

            boolean blOpened = false;
            for (int i = 0; i < 30 && !blOpened; i++) {
                blOpened = isHeadingShown(lstLabels) || isUrlFor(lstLabels, strUrlBefore);
                if (!blOpened) {
                    waitForSeconds(1);
                }
            }
            takeScreenshot(driver);
            System.out.println(">>> Health Records page '" + strPage + "' opened via '" + strLabel + "' = " + blOpened
                    + " :: " + driver.getCurrentUrl());
            return blOpened;
        } catch (Exception e) {
            System.out.println(">>> Health Records page '" + strPage + "' not opened :: " + e.getMessage());
            takeScreenshot(driver);
        }
        return false;
    }

    /**
     * Prescriptions is not listed under Health Records in the side menu: opens Allergies from the side menu first,
     * then clicks the Prescriptions tab on that page.
     */
    public boolean openHealthRecordsPageByTab(String strPage) {
        try {
            System.out.println(">>> '" + strPage + "' has no Health Records side-menu link - opening '" + strEntryPage + "' first");
            if (!openHealthRecordsPage(strEntryPage)) {
                return false;
            }
            List<String> lstLabels = getPageLabels(strPage);
            WebElement elmntTab = null;
            for (int i = 0; i < 20 && elmntTab == null; i++) {
                elmntTab = findPageTab(lstLabels);
                if (elmntTab == null) {
                    waitForSeconds(1);
                }
            }
            if (elmntTab == null) {
                System.out.println(">>> '" + strPage + "' tab not shown on the '" + strEntryPage + "' page (labels tried " + lstLabels + ")");
                takeScreenshot(driver);
                return false;
            }
            String strLabel = elmntTab.getText().trim();
            jsScrollIntoView(elmntTab);
            jsClick(elmntTab);
            waitForElementToAppear(driver, By.xpath(elmntSpinner), 3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

            boolean blOpened = false;
            for (int i = 0; i < 30 && !blOpened; i++) {
                blOpened = isHeadingShown(lstLabels) || isTabSelected(lstLabels);
                if (!blOpened) {
                    waitForSeconds(1);
                }
            }
            takeScreenshot(driver);
            System.out.println(">>> Health Records page '" + strPage + "' opened via the '" + strLabel + "' tab = " + blOpened
                    + " :: " + driver.getCurrentUrl());
            return blOpened;
        } catch (Exception e) {
            System.out.println(">>> Health Records page '" + strPage + "' not opened via its tab :: " + e.getMessage());
            takeScreenshot(driver);
        }
        return false;
    }

    /**
     * Checks the open page's records table shows at least one record (polls 60 s for the data to load). Logs the
     * column headers, the row count and the first row.
     */
    public boolean verifyTableRecordsDisplayed(String strPage) {
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            List<WebElement> lstRows = new ArrayList<>();
            for (int i = 0; i < 60 && lstRows.isEmpty(); i++) {
                lstRows = visibleRowsWithText();
                if (lstRows.isEmpty()) {
                    waitForSeconds(1);
                }
            }
            if (lstRows.isEmpty()) {
                WebElement elmntEmpty = firstVisible(By.xpath(txtNoRecords));
                System.out.println(">>> Health Records '" + strPage + "' table has no records"
                        + (elmntEmpty == null ? "" : " :: '" + elmntEmpty.getText().trim() + "'"));
                takeScreenshot(driver);
                return false;
            }
            jsScrollIntoView(lstRows.get(0));
            takeScreenshot(driver);
            System.out.println(">>> Health Records '" + strPage + "' columns :: " + getHeaderText());
            System.out.println(">>> Health Records '" + strPage + "' records displayed = " + lstRows.size()
                    + " :: first row [" + lstRows.get(0).getText().trim().replaceAll("\\s+", " ") + "]");
            return true;
        } catch (Exception e) {
            System.out.println(">>> Health Records '" + strPage + "' table not verified :: " + e.getMessage());
            takeScreenshot(driver);
        }
        return false;
    }

    // ---------- Helpers ----------

    /** Menu labels a feature page name may appear under. */
    protected List<String> getPageLabels(String strPage) {
        String strName = strPage.trim();
        switch (strName.toLowerCase()) {
            case "prescriptions":
            case "prescription":
                return Arrays.asList("Prescriptions", "Prescription", "Medications");
            case "conditions":
            case "classification":
            case "classifications":
                return Arrays.asList("Conditions", "Classifications", "Classification");
            case "clinician notes":
            case "clinic notes":
            case "clinical notes":
                return Arrays.asList("Clinician Notes", "Clinic Notes", "Clinical Notes");
            case "immunisations":
            case "immunizations":
                return Arrays.asList("Immunisations", "Immunizations");
            default:
                return Arrays.asList(strName);
        }
    }

    /** Pages reached through a tab on another Health Records page (no link under Health Records in the side menu). */
    protected boolean isTabOnlyPage(String strPage) {
        String strName = strPage.trim().toLowerCase();
        return strName.equals("prescriptions") || strName.equals("prescription");
    }

    /**
     * Visible record-type tab for any of the labels. The side menu has its own "Prescriptions" group, so the match
     * furthest to the right (the page content, not the left menu) is used.
     */
    private WebElement findPageTab(List<String> lstLabels) {
        WebElement elmntBest = null;
        int intBestX = -1;
        for (String strLabel : lstLabels) {
            for (WebElement elmnt : driver.findElements(By.xpath(tabRecordType.replace("<<REPLACEMENT>>", strLabel)))) {
                try {
                    if (elmnt.isDisplayed() && elmnt.getLocation().getX() > intBestX) {
                        intBestX = elmnt.getLocation().getX();
                        elmntBest = elmnt;
                    }
                } catch (Exception ignored) {
                    // element re-rendered
                }
            }
        }
        // A match inside the left side menu (x below the menu width) is not a page tab.
        return intBestX > 250 ? elmntBest : null;
    }

    /** True when a record-type tab for the labels is marked selected/active. */
    private boolean isTabSelected(List<String> lstLabels) {
        for (String strLabel : lstLabels) {
            String strXpath = tabRecordType.replace("<<REPLACEMENT>>", strLabel);
            String strSelected = "(" + strXpath + ")[@aria-selected='true' or contains(@class,'active') or contains(@class,'selected')"
                    + " or ancestor::*[@aria-selected='true' or contains(@class,'active') or contains(@class,'selected')]]";
            if (firstVisible(By.xpath(strSelected)) != null) {
                return true;
            }
        }
        return false;
    }

    /** First visible side-menu link for any of the labels (the menu entry, not a Dashboard tile). */
    private WebElement findVisiblePageLink(List<String> lstLabels) {
        for (String strLabel : lstLabels) {
            WebElement elmnt = firstVisible(By.xpath(mnuHealthRecordsPage.replace("<<REPLACEMENT>>", strLabel)));
            if (elmnt != null) {
                return elmnt;
            }
        }
        return null;
    }

    private boolean isHeadingShown(List<String> lstLabels) {
        for (String strLabel : lstLabels) {
            if (firstVisible(By.xpath(hdrHealthRecordsPage.replace("<<REPLACEMENT>>", strLabel))) != null) {
                return true;
            }
        }
        return false;
    }

    private boolean isUrlFor(List<String> lstLabels, String strUrlBefore) {
        String strUrl = driver.getCurrentUrl().toLowerCase();
        if (strUrl.equals(strUrlBefore.toLowerCase())) {
            return false;
        }
        for (String strLabel : lstLabels) {
            String strKey = strLabel.toLowerCase().replaceAll("[^a-z]", "");
            if (strUrl.replaceAll("[^a-z]", "").contains(strKey.length() > 6 ? strKey.substring(0, 6) : strKey)) {
                return true;
            }
        }
        return false;
    }

    /** Visible table rows that hold some text (skips the empty-table message row). */
    private List<WebElement> visibleRowsWithText() {
        List<WebElement> lstRows = new ArrayList<>();
        for (WebElement elmnt : driver.findElements(By.xpath(tblRecordRows))) {
            try {
                String strText = elmnt.getText().trim().toLowerCase();
                if (elmnt.isDisplayed() && !strText.isEmpty() && !strText.contains("no record") && !strText.contains("no data")) {
                    lstRows.add(elmnt);
                }
            } catch (Exception ignored) {
                // row re-rendered; read again on the next poll
            }
        }
        return lstRows;
    }

    private String getHeaderText() {
        List<String> lstHeaders = new ArrayList<>();
        for (WebElement elmnt : driver.findElements(By.xpath(tblHeaders))) {
            try {
                String strText = elmnt.getText().trim();
                if (elmnt.isDisplayed() && !strText.isEmpty()) {
                    lstHeaders.add(strText);
                }
            } catch (Exception ignored) {
                // header re-rendered
            }
        }
        return lstHeaders.toString();
    }

    private WebElement firstVisible(By by) {
        for (WebElement elmnt : driver.findElements(by)) {
            try {
                if (elmnt.isDisplayed()) {
                    return elmnt;
                }
            } catch (Exception ignored) {
                // element re-rendered
            }
        }
        return null;
    }

    //    Test==================================
}
