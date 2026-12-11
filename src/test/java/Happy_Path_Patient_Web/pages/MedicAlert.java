package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

/**
 * MedicAlert page (left menu) and the Enrol Now link to the MedicAlert website.
 * Covers checklist case HP-CS-04.01 up to the MedicAlert enrolment site; the enrolment form on the
 * third-party site is not submitted by automation.
 */
public class MedicAlert extends BasePage {

    public MedicAlert(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    @FindBy(how = How.XPATH, using = "//a[contains(@class,'menu-header')][@routerlink='/myhealth/medic-alert']")
    protected WebElement lnkMedicAlertMenu;

    protected String strMedicAlertPath = "myhealth/medic-alert";

    protected String elmntPageText = "//*[normalize-space(text())='<<REPLACEMENT>>']";

    @FindBy(how = How.XPATH, using = "//a[.//img[@alt='Enrol Now']]")
    protected WebElement lnkEnrolNow;

    @FindBy(how = How.XPATH, using = "//a[normalize-space()='Click Here']")
    protected WebElement lnkMemberProfile;

    protected String strPortalWindow;

    /** Opens MedicAlert from the left menu. */
    public boolean openMedicAlertFromLeftMenu() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElementClickable(lnkMedicAlertMenu);
        jsClick(lnkMedicAlertMenu);
        boolean blOnPage = verifyURLContains(strMedicAlertPath);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return blOnPage;
    }

    /** Returns true when the MedicAlert page shows its information, the Enrol Now link and the member profile link. */
    public boolean verifyMedicAlertPage(String strHeading) {
        boolean blHeading = waitForElement(By.xpath(elmntPageText.replace("<<REPLACEMENT>>", strHeading)), 30).isDisplayed();
        boolean blEnrolNow = waitForElement(lnkEnrolNow).isDisplayed();
        boolean blMemberProfile = lnkMemberProfile.isDisplayed();
        System.out.println(">>> MedicAlert page :: heading=" + blHeading + " enrolNow=" + blEnrolNow + " memberProfile=" + blMemberProfile);
        return blHeading && blEnrolNow && blMemberProfile;
    }

    /** Clicks Enrol Now and returns true when the MedicAlert website opens in a new window. */
    public boolean openEnrolNow(String strSiteUrlPart) {
        strPortalWindow = driver.getWindowHandle();
        int inWindows = driver.getWindowHandles().size();
        jsClick(lnkEnrolNow);
        new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(30))
                .until(ExpectedConditions.numberOfWindowsToBe(inWindows + 1));
        List<String> lstWindows = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(lstWindows.get(lstWindows.size() - 1));
        boolean blOpened = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(60))
                .until(ExpectedConditions.urlContains(strSiteUrlPart));
        System.out.println(">>> MedicAlert enrolment site :: " + driver.getCurrentUrl() + " | " + driver.getTitle());
        return blOpened;
    }

    /** Closes the MedicAlert website window and returns to the patient portal. */
    public boolean closeSiteWindow() {
        if (strPortalWindow != null && !driver.getWindowHandle().equals(strPortalWindow)) {
            driver.close();
            driver.switchTo().window(strPortalWindow);
        }
        return true;
    }
}
