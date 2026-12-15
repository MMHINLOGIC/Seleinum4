package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class MyAppointmentPage extends BasePage {
    public MyAppointmentPage(WebDriver driver) {
        super(driver);

    }
    @FindBy(how = How.XPATH, using = "//span[text()='My Appointments']")
    protected WebElement clickMyAppointmentButton;
    @FindAll({
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome,')]//span[contains(text(),' Timprefer!')]"), //Desktop View
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome,')]//span[contains(text(),'Steve!')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Gp2White')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Barry')]"),
            // LIVE-OBSERVED (UAT 15/12/26): the ALEX provider dashboard heading is "Welcome Dr. Gp1"
            @FindBy(how = How.XPATH, using = "//h1[contains(normalize-space(.),'Welcome Dr. Gp1')]")
    })
    protected WebElement txtWelcome;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Your session is about to expire!')]")
    protected WebElement elmntLogoutPopup;

    @FindBy(how = How.XPATH, using = "//button[contains(text(),'Yes, Keep Working')]")
    protected WebElement elmntLogoutPopupButton;
    @FindBy(xpath = "//a[@class='navbar-brand']")
    protected WebElement elmtMMHLogo;
    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'My Appointments')] ")
    protected WebElement verifyheaderMyAppointmentPage;
    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'My Appointments')])[2]")
    protected WebElement clickheaderMyAppointmentPage;

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    public boolean clickAppointmentButton() {
        boolean blresult = false;
        try {
            waitForElement(clickMyAppointmentButton);
            jsClick(clickMyAppointmentButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // LIVE-OBSERVED (UAT 15/12/26, ALEX provider): the side-menu item opens My Appointments
            // directly and there is no second "My Appointments" entry; click it only when present.
            if (!waitForElementToAppear(driver, By.xpath("//h1[contains(text(),'My Appointments')]"), 10)) {
                waitForElement(clickheaderMyAppointmentPage);
                click(clickheaderMyAppointmentPage);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
            waitForElement(verifyheaderMyAppointmentPage);
            blresult =verifyElement(verifyheaderMyAppointmentPage);
        } catch (Exception e) {
            System.out.println("Failed to click Appointment Button >>> :: ");
        }
        return blresult;
    }

    public boolean  navigateToProviderHomepage() {
        boolean blResult = false;
        try{

            if (isElementDisplayed(txtWelcome)) {
                verifyElement(txtWelcome);
                waitForSeconds(3);
                waitForElement(elmtMMHLogo);
                waitForElementClickable(elmtMMHLogo);
                jsClick(elmtMMHLogo);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(3);
                blResult = verifyElement(txtWelcome);
            }
            if (!isElementDisplayed(txtWelcome)){
                focusWindow(1);
                if (verifyElement(elmntLogoutPopup)){
                    click(elmntLogoutPopupButton);
                }
                System.out.println("Successfully switch to doctor portal");
                waitForElement(elmtMMHLogo);
                waitForElementClickable(elmtMMHLogo);
                jsClick(elmtMMHLogo);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                System.out.println("Successfully click Logo");
                waitForSeconds(3);
                blResult=verifyElement(txtWelcome);
            }
        } catch (Exception e) {
            System.out.println("Failed to Navigate To Provider Homepage >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-SVC-02.x (LIVE-OBSERVED UAT 15/12/26, ALEX provider): My Appointments defaults to Health
     * centre "Rainbow Medical Centre", Location "All Locations" and To Date = today, so the
     * future booking is only listed after To Date is moved to the booked date. Search by the
     * patient name and check a grid row holds the booked date, patient, provider and reason.
     * The booked date comes from the patient booking step of the same scenario.
     */
    public boolean verifyBookedAlexAppointmentInGrid(String strHealthCentre, String strPatientName, String strProvider, String strReason) {
        try {
            // Select the health centre first (the grid only shows the expected booking after it is picked).
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsClick(waitForElement(By.xpath(
                    "//mat-form-field[.//mat-label[contains(normalize-space(.),'Health centre')]]//mat-select")));
            jsClick(waitForElement(By.xpath(
                    "//mat-option[contains(normalize-space(.),'" + strHealthCentre.trim() + "')]")));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            System.out.println("My Appointments: selected health centre '" + strHealthCentre + "'");
            String strBookedDate = new Happy_Path_Patient_Web.pages.Appointment_Fees(driver).getBookedDate(); // dd/MM/yyyy
            if (strBookedDate == null || strBookedDate.trim().isEmpty()) {
                System.out.println("No booked date from the patient booking step");
                return false;
            }
            java.time.LocalDate dtBooked = java.time.LocalDate.parse(strBookedDate.trim(),
                    java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            String strGridDate = dtBooked.format(java.time.format.DateTimeFormatter.ofPattern("dd MMM yyyy", java.util.Locale.ENGLISH));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

            WebElement toDate = waitForElement(By.xpath(
                    "//mat-form-field[.//mat-label[contains(normalize-space(.),'To Date')]]//input"));
            toDate.click();
            toDate.sendKeys(org.openqa.selenium.Keys.chord(org.openqa.selenium.Keys.CONTROL, "a"));
            toDate.sendKeys(org.openqa.selenium.Keys.DELETE);
            toDate.sendKeys(strBookedDate.trim());
            toDate.sendKeys(org.openqa.selenium.Keys.TAB);
            waitForSeconds(1);

            WebElement searchName = waitForElement(By.xpath(
                    "//input[contains(@placeholder,'Search By Name')] | //mat-form-field[.//mat-label[contains(normalize-space(.),'Search By Name')]]//input"));
            searchName.click();
            searchName.sendKeys(org.openqa.selenium.Keys.chord(org.openqa.selenium.Keys.CONTROL, "a"));
            searchName.sendKeys(strPatientName);

            jsClick(waitForElement(By.xpath("//button[normalize-space(.)='SEARCH' or normalize-space(.)='Search']")));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);

            String strUpperName = strPatientName.trim().toUpperCase(java.util.Locale.ROOT);
            String strRowXPath = "//tr[contains(normalize-space(.),'" + strGridDate + "')]"
                    + "[contains(translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'" + strUpperName + "')]"
                    + "[contains(normalize-space(.),'" + strProvider.trim() + "')]"
                    + "[contains(normalize-space(.),'" + strReason.trim() + "')]";
            boolean blFound = waitForElementToAppear(driver, By.xpath(strRowXPath), 20);
            System.out.println("My Appointments grid row for " + strUpperName + " / " + strProvider + " / " + strGridDate
                    + " / '" + strReason + "' found = " + blFound);
            if (!blFound) {
                for (WebElement row : driver.findElements(By.xpath("//tr[td]"))) {
                    System.out.println("  grid row :: " + row.getText().replace('\n', ' '));
                }
            }
            return blFound;
        } catch (Exception e) {
            System.out.println("Failed to verify the booked ALEX appointment in My Appointments >>> :: " + e);
            return false;
        }
    }
}
