package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class VideoConsultationsPage extends BasePage {
    public VideoConsultationsPage(WebDriver driver) {
        super(driver);
    }
    @FindAll({
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome,')]//span[contains(text(),' Timprefer!')]"), //Desktop View
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Barry')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Gp2White')]")
    })
    protected WebElement txtWelcome;

    @FindBy(xpath = "//a[@class='navbar-brand']")
    protected WebElement elmtMMHLogo;

    @FindBy(how = How.XPATH, using = "//span[text()='My Appointments']")
    protected WebElement clickMyAppointmentButton;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'My Appointments')]")
    protected WebElement clickheaderMyAppointmentPage;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'My Appointments')] ")
    protected WebElement verifyheaderMyAppointmentPage;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Video Consultations')]")
    protected WebElement clickVideoConsultationsButton;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Video Consultations')]")
    protected WebElement verifyheaderVideoConsutationsPage;



    public boolean  navigateToProviderHomepage() {
        boolean blResult = false;
        try{

            if (isElementDisplayed(txtWelcome)) {
                verifyElement(txtWelcome);
                waitForSeconds(3);
                waitForElement(elmtMMHLogo);
                waitForElementClickable(elmtMMHLogo);
                jsClick(elmtMMHLogo);
                waitForSeconds(3);
                blResult = verifyElement(txtWelcome);
            }
            if (!isElementDisplayed(txtWelcome)){
                focusWindow(1);
                System.out.println("Successfully switch to doctor portal");
                waitForElement(elmtMMHLogo);
                waitForElementClickable(elmtMMHLogo);
                jsClick(elmtMMHLogo);
                System.out.println("Successfully click Logo");
                waitForSeconds(3);
                blResult=verifyElement(txtWelcome);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickAppointmentButton() {
        boolean blresult = false;
        try {
            waitForElement(clickMyAppointmentButton);
            jsClick(clickMyAppointmentButton);
            waitForElement(clickheaderMyAppointmentPage);
            click(clickheaderMyAppointmentPage);
            waitForElement(verifyheaderMyAppointmentPage);
            blresult =verifyElement(verifyheaderMyAppointmentPage);
        } catch (Exception e) {

        }
        return blresult;
    }
    public boolean clickVideoConsultationsButton() {
        boolean blresult = false;
        try {
            waitForElement(clickVideoConsultationsButton);
            jsClick(clickVideoConsultationsButton);
            waitForElement(verifyheaderVideoConsutationsPage);
            blresult =verifyElement(verifyheaderVideoConsutationsPage);
        } catch (Exception e) {

        }
        return blresult;
    }

    // ==================================================================
    // Group SVC addition: PP-VCS-03.03 "Join from My Appointments".
    // Precondition: a video appointment for today (MMH booking or PMS invite).
    // LOCATOR NOTE: authored without a live DOM session; pending certification.
    // ==================================================================

    protected String elmntVcSpinner = "//mat-progress-spinner[@role='progressbar']";

    /** Join control inside the My Appointments / Video Consultations row of the patient. */
    protected String elmntJoinForPatient = "(//*[self::tr or self::mat-row or self::mat-card][.//*[contains(translate(normalize-space(text()),"
            + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'<<REPLACEMENT>>')]]"
            + "//*[self::button or self::a or self::span or self::mat-icon][contains(translate(normalize-space(.),'JOIN','join'),'join')"
            + " or contains(translate(@mattooltip,'JOIN','join'),'join') or normalize-space(text())='videocam'])[1]";

    /** Video call screen markers (video element, call controls or the waiting room text). */
    protected String elmntVideoCallScreen = "//video | //iframe[contains(@src,'video') or contains(@src,'vc') or contains(@src,'meet')]"
            + " | //*[contains(translate(normalize-space(text()),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'end call')"
            + " or contains(translate(normalize-space(text()),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'leave')"
            + " or contains(translate(normalize-space(text()),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'waiting for')]";

    protected static int inVcWindowsBeforeJoin = 1;

    /** Clicks Join on today's video appointment of the patient. */
    public boolean clickJoinForPatientVideoAppointment(String strPatientName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, org.openqa.selenium.By.xpath(elmntVcSpinner));
            inVcWindowsBeforeJoin = driver.getWindowHandles().size();
            WebElement elmntJoin = waitForElement(org.openqa.selenium.By.xpath(elmntJoinForPatient
                    .replace("<<REPLACEMENT>>", strPatientName.trim().toLowerCase())));
            jsScrollIntoView(elmntJoin);
            jsClick(elmntJoin);
            blResult = true;
        } catch (Exception e) {
            System.out.println("Join not available for the patient video appointment >>> :: " + strPatientName);
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * User rule (24/12/26, feature 23 S5): don't open the call - only verify that the Join button is displayed on the
     * patient's video appointment in My Appointments.
     */
    public boolean verifyJoinButtonDisplayedForPatient(String strPatientName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, org.openqa.selenium.By.xpath(elmntVcSpinner));
            WebElement elmntJoin = waitForElement(org.openqa.selenium.By.xpath(elmntJoinForPatient
                    .replace("<<REPLACEMENT>>", strPatientName.trim().toLowerCase())));
            jsScrollIntoView(elmntJoin);
            blResult = elmntJoin.isDisplayed();
            System.out.println(">>> Join button displayed for '" + strPatientName + "' = " + blResult + " :: " + elmntJoin.getText().trim());
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println(">>> Join button not displayed for the patient video appointment :: " + strPatientName);
            takeScreenshot(driver);
        }
        return blResult;
    }

    /** The provider video call opened (new window/tab or in-page call screen). */
    public boolean verifyProviderVideoCallOpened() {
        boolean blResult = false;
        try {
            waitForSeconds(5);
            int inWindows = driver.getWindowHandles().size();
            if (inWindows > inVcWindowsBeforeJoin) {
                focusWindow(inWindows);
            }
            blResult = waitForElementToAppear(driver, org.openqa.selenium.By.xpath(elmntVideoCallScreen), 60)
                    || driver.getCurrentUrl().toLowerCase().contains("video");
            System.out.println("Provider video call url >>> " + driver.getCurrentUrl());
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Provider video call did not open >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Closes the call window (when a new one opened) and returns to the provider portal window. */
    public boolean closeVideoCallAndReturnToProviderPortal() {
        boolean blResult = false;
        try {
            int inWindows = driver.getWindowHandles().size();
            if (inWindows > inVcWindowsBeforeJoin) {
                closeWindow(inWindows);
            }
            focusWindow(1);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }
}
