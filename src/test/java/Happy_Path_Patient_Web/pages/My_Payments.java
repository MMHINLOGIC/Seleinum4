package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.io.File;
import java.time.Duration;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Profile > My Payments: payment history search and the payment receipt (PDF download).
 * Covers checklist cases HP-PAY-01.01 and HP-PAY-01.02.
 */
public class My_Payments extends BasePage {

    public My_Payments(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    /* Header Profile menu > Profile sub-menu > My Payments. */
    @FindBy(how = How.XPATH, using = "//button[@mattooltip='Profile']")
    protected WebElement btnProfileMenu;

    protected String elmntProfileSubMenu =
            "//div[contains(@class,'cdk-overlay-pane')]//button[@role='menuitem'][contains(@class,'submenu-trigger')][contains(normalize-space(),'Profile')]";

    protected String elmntMyPaymentsMenuItem =
            "//div[contains(@class,'cdk-overlay-pane')]//button[@role='menuitem'][normalize-space()='My Payments']";

    protected String strMyPaymentsPath = "payment/my-payment";

    /* Search filters. */
    protected String elmntFilterSelect = "//mat-select[@formcontrolname='<<REPLACEMENT>>']";

    protected String elmntSelectOption = "//mat-option[normalize-space()='<<REPLACEMENT>>']";

    protected String elmntDatePickerToggle =
            "//input[@formcontrolname='<<REPLACEMENT>>']/ancestor::mat-form-field[1]//mat-datepicker-toggle//button";

    protected String elmntDateInput = "//input[@formcontrolname='<<REPLACEMENT>>']";

    protected String elmntCalendarPeriodButton = "//mat-calendar//button[contains(@class,'mat-calendar-period-button')]";

    protected String elmntCalendarCell = "//mat-calendar//button[contains(@class,'mat-calendar-body-cell')][normalize-space()='<<REPLACEMENT>>']";

    /* The UI upper-cases month names with CSS, so compare month cells in upper case. */
    protected String elmntCalendarMonthCell =
            "//mat-calendar//button[contains(@class,'mat-calendar-body-cell')]"
                    + "[translate(normalize-space(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='<<REPLACEMENT>>']";

    protected String elmntSearchButton =
            "//button[contains(@class,'btn-primary-pill')][contains(translate(normalize-space(),'search','SEARCH'),'SEARCH')]";

    /* Result grid: Transaction Time | Service Name | Amount(NZD) | MMH Trans Ref | Payment status | Card Type | Receipt. */
    protected String elmntRecordSummary = "//*[contains(normalize-space(text()),'Records of')]";

    protected String elmntPaymentRows = "//kendo-grid//tbody/tr[not(contains(@class,'k-grid-norecords'))]";

    protected String elmntPaymentRowByStatus = "(//kendo-grid//tbody/tr[./td[5][normalize-space()='<<REPLACEMENT>>']])[1]";

    protected String strDownloadFolder = System.getProperty("user.dir") + File.separator + "config" + File.separator + "Downloads";

    protected String strReceiptAmount;
    protected String strReceiptReference;

    /** Opens My Payments from the header Profile menu. */
    public boolean openMyPaymentsFromProfileMenu() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElementClickable(btnProfileMenu);
        jsClick(btnProfileMenu);
        WebElement elmntProfile = waitForElement(By.xpath(elmntProfileSubMenu), 30);
        new Actions(driver).moveToElement(elmntProfile).click().perform();
        jsClick(waitForElement(By.xpath(elmntMyPaymentsMenuItem), 30));
        boolean blOnMyPayments = verifyURLContains(strMyPaymentsPath);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElement(By.xpath(elmntSearchButton), 30);
        return blOnMyPayments;
    }

    /** Selects the health centre, location and date range (dd/MM/yyyy, either may be empty) and clicks Search. */
    public boolean searchPayments(String strHealthCentre, String strLocation, String strFromDate, String strToDate) {
        selectFilter("healthCenter", strHealthCentre);
        selectFilter("location", strLocation);
        pickDate("fromDate", strFromDate);
        pickDate("toDate", strToDate);
        jsClick(waitForElementClickable(By.xpath(elmntSearchButton)));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        try {
            new org.openqa.selenium.support.ui.WebDriverWait(driver, Duration.ofSeconds(30))
                    .until(d -> !d.findElements(By.xpath(elmntPaymentRows)).isEmpty());
        } catch (org.openqa.selenium.TimeoutException e) {
            System.out.println(">>> No payments found for the search");
        }
        String strSummary = waitForElement(By.xpath(elmntRecordSummary), 30).getText();
        System.out.println(">>> My Payments search " + strHealthCentre + " / " + strLocation + " "
                + strFromDate + " - " + strToDate + " :: " + strSummary);
        return true;
    }

    /**
     * Returns true when the page lists at least one payment and every row shows an amount, a 16-digit
     * MMH Trans Ref, a payment status and a card type, with no reference listed twice.
     */
    public boolean verifyPaymentsListedOnceWithDetails() {
        new org.openqa.selenium.support.ui.WebDriverWait(driver, Duration.ofSeconds(30))
                .until(d -> !d.findElements(By.xpath(elmntPaymentRows)).isEmpty());
        List<WebElement> lstRows = driver.findElements(By.xpath(elmntPaymentRows));
        Set<String> setReferences = new HashSet<>();
        boolean blAllValid = true;
        for (WebElement row : lstRows) {
            List<WebElement> lstCells = row.findElements(By.xpath("./td"));
            String strAmount = lstCells.get(2).getText().trim();
            String strReference = lstCells.get(3).getText().trim();
            String strStatus = lstCells.get(4).getText().trim();
            String strCardType = lstCells.get(5).getText().trim();
            boolean blRowValid = strAmount.matches("\\$[\\d,]+\\.\\d{2}") && strReference.matches("\\d{16}")
                    && !strStatus.isEmpty() && !strCardType.isEmpty() && setReferences.add(strReference);
            System.out.println(">>> Payment " + strReference + " | " + strAmount + " | " + strStatus + " | " + strCardType
                    + (blRowValid ? "" : "  <-- missing detail or duplicate reference"));
            blAllValid = blAllValid && blRowValid;
        }
        System.out.println(">>> Payments on page :: " + lstRows.size());
        return blAllValid;
    }

    /** Downloads the receipt of the first payment with the given status and remembers its amount and reference. */
    public boolean downloadReceiptForPayment(String strPaymentStatus) {
        WebElement row = waitForElement(By.xpath(elmntPaymentRowByStatus.replace("<<REPLACEMENT>>", strPaymentStatus)), 30);
        List<WebElement> lstCells = row.findElements(By.xpath("./td"));
        strReceiptAmount = lstCells.get(2).getText().trim();
        strReceiptReference = lstCells.get(3).getText().trim();
        System.out.println(">>> Receipt for " + strReceiptReference + " | " + strReceiptAmount);
        File folder = new File(strDownloadFolder);
        folder.mkdirs();
        /* The portal builds the receipt as a blob and clicks a hidden link (download="Receipt_<ref>.pdf").
           Chrome on the test machines leaves that download as a .tmp file, so the page keeps a copy of the
           blob and the PDF is saved from it: the same file the patient downloads. */
        ((JavascriptExecutor) driver).executeScript(strCaptureReceiptScript);
        WebElement icon = lstCells.get(6).findElement(By.xpath(".//i"));
        jsScrollIntoView(icon);
        new Actions(driver).moveToElement(icon).click().perform();
        File receipt = saveCapturedReceipt(folder, 60);
        return receipt != null;
    }

    protected String strCaptureReceiptScript =
            "window.__mmhReceipt = null; window.__mmhReceiptName = null;"
                    + "if (!window.__mmhReceiptHooked) {"
                    + "  window.__mmhReceiptHooked = true;"
                    + "  var create = URL.createObjectURL;"
                    + "  URL.createObjectURL = function (blob) { window.__mmhReceipt = blob; return create.apply(this, arguments); };"
                    + "  var click = HTMLAnchorElement.prototype.click;"
                    + "  HTMLAnchorElement.prototype.click = function () { if (this.download) { window.__mmhReceiptName = this.download; } return click.apply(this, arguments); };"
                    + "}";

    protected String strReadReceiptScript =
            "var done = arguments[arguments.length - 1];"
                    + "if (!window.__mmhReceipt || !window.__mmhReceiptName) { done(null); return; }"
                    + "var reader = new FileReader();"
                    + "reader.onload = function () { done([window.__mmhReceiptName, reader.result.split(',')[1]]); };"
                    + "reader.readAsDataURL(window.__mmhReceipt);";

    /** Waits for the receipt blob the portal created and saves it as a PDF in the download folder. */
    private File saveCapturedReceipt(File folder, int inSeconds) {
        long lnEnd = System.currentTimeMillis() + inSeconds * 1000L;
        while (System.currentTimeMillis() < lnEnd) {
            Object result = ((JavascriptExecutor) driver).executeAsyncScript(strReadReceiptScript);
            if (result instanceof List && ((List<?>) result).size() == 2) {
                List<?> lstReceipt = (List<?>) result;
                File receipt = new File(folder, String.valueOf(lstReceipt.get(0)));
                try {
                    java.nio.file.Files.write(receipt.toPath(), java.util.Base64.getDecoder().decode(String.valueOf(lstReceipt.get(1))));
                } catch (java.io.IOException e) {
                    System.out.println(">>> Could not save the receipt :: " + e.getMessage());
                    return null;
                }
                System.out.println(">>> Receipt downloaded :: " + receipt.getName() + " (" + receipt.length() + " bytes)");
                return receipt;
            }
            waitForSeconds(1);
        }
        System.out.println(">>> No receipt was created within " + inSeconds + " s");
        return null;
    }

    /** Returns true when the downloaded receipt PDF shows the same amount and transaction reference as the grid row. */
    public boolean verifyReceiptMatchesPayment() {
        File receipt = latestPdf(new File(strDownloadFolder));
        if (receipt == null) {
            return false;
        }
        String strText;
        try (PDDocument document = PDDocument.load(receipt)) {
            strText = new PDFTextStripper().getText(document);
        } catch (Exception e) {
            System.out.println(">>> Could not read the receipt " + receipt.getName() + " :: " + e.getMessage());
            return false;
        }
        String strTextNoDashes = strText.replace("-", "");
        boolean blTitle = strText.contains("Payment Receipt");
        boolean blReference = strTextNoDashes.contains(strReceiptReference);
        boolean blAmount = strText.contains("NZ" + strReceiptAmount);
        System.out.println(">>> Receipt " + receipt.getName() + " :: title=" + blTitle + " reference=" + blReference + " amount=" + blAmount);
        receipt.delete();
        return blTitle && blReference && blAmount;
    }

    private void selectFilter(String strFormControl, String strValue) {
        if (strValue == null || strValue.trim().isEmpty()) {
            return;
        }
        By bySelect = By.xpath(elmntFilterSelect.replace("<<REPLACEMENT>>", strFormControl));
        /* The filters load their default values after the page opens; wait for them before comparing. */
        new org.openqa.selenium.support.ui.WebDriverWait(driver, Duration.ofSeconds(30))
                .until(d -> !d.findElement(bySelect).getText().trim().isEmpty());
        WebElement select = waitForElementClickable(bySelect);
        if (select.getText().trim().equals(strValue)) {
            return;
        }
        jsClick(select);
        jsClick(waitForElement(By.xpath(elmntSelectOption.replace("<<REPLACEMENT>>", strValue)), 30));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
    }

    /* The date inputs are read-only: pick year, month and day from the calendar. */
    private void pickDate(String strFormControl, String strDate) {
        if (strDate == null || strDate.trim().isEmpty()) {
            return;
        }
        String[] arrDate = strDate.trim().split("/");
        String strDay = String.valueOf(Integer.parseInt(arrDate[0]));
        String strMonth = new java.text.DateFormatSymbols(java.util.Locale.ENGLISH).getShortMonths()[Integer.parseInt(arrDate[1]) - 1].toUpperCase();
        String strYear = arrDate[2];
        jsClick(waitForElement(By.xpath(elmntDatePickerToggle.replace("<<REPLACEMENT>>", strFormControl)), 30));
        waitForElementClickable(By.xpath(elmntCalendarPeriodButton)).click();
        waitForElementClickable(By.xpath(elmntCalendarCell.replace("<<REPLACEMENT>>", strYear))).click();
        waitForElementClickable(By.xpath(elmntCalendarMonthCell.replace("<<REPLACEMENT>>", strMonth))).click();
        waitForElementClickable(By.xpath(elmntCalendarCell.replace("<<REPLACEMENT>>", strDay))).click();
        wait.until(d -> strDate.trim().equals(d.findElement(By.xpath(elmntDateInput.replace("<<REPLACEMENT>>", strFormControl))).getAttribute("value")));
    }

    private File waitForNewPdf(File folder, Set<String> setBefore, int inSeconds) {
        long lnEnd = System.currentTimeMillis() + inSeconds * 1000L;
        while (System.currentTimeMillis() < lnEnd) {
            File[] files = folder.listFiles((dir, name) -> name.toLowerCase().endsWith(".pdf") && !setBefore.contains(name));
            if (files != null && files.length > 0) {
                System.out.println(">>> Receipt downloaded :: " + files[0].getName());
                return files[0];
            }
            waitForSeconds(1);
        }
        System.out.println(">>> No receipt PDF downloaded within " + inSeconds + " s");
        return null;
    }

    private File latestPdf(File folder) {
        File[] files = folder.listFiles((dir, name) -> name.toLowerCase().endsWith(".pdf"));
        if (files == null || files.length == 0) {
            return null;
        }
        return Arrays.stream(files).max((a, b) -> Long.compare(a.lastModified(), b.lastModified())).get();
    }
}
