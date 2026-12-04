package New_Happy_Path.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Self Check-in kiosk page (/er/<practice>/self): emergency notice, Referral question and Your Details.
 * Covers Self Check-in Scenario 1 (referral Yes) and Scenario 2 (referral No) of the agreed scenario flows.
 *
 * The page is a stepper: every step is in the page at once and only the current one is on screen,
 * so elements are located with {@link #waitForOnScreen(String, int)}.
 */
public class Self_Check_In extends BasePage {

    public Self_Check_In(WebDriver driver) {
        super(driver);
    }

    protected String elmntPracticeTitle = "//h1[contains(@class,'qr-title')][normalize-space()='<<REPLACEMENT>>']";

    protected String elmntEmergencyItem = "//li[contains(@class,'qr-li')][normalize-space()='Chest pain']";

    protected String btnStep = "//button[normalize-space()='<<REPLACEMENT>>' or .//span[normalize-space()='<<REPLACEMENT>>']]";

    protected String elmntStepTitle = "//h1[contains(@class,'qr-title')][normalize-space()='<<REPLACEMENT>>']";

    protected String elmntReferralQuestion = "//p[contains(@class,'ref')][contains(normalize-space(),'letter of referral')]";

    protected String elmntReceptionMessage = "//li[normalize-space()='<<REPLACEMENT>>']";

    protected String elmntCheckInAssistance = "//p[normalize-space()='Check-In Assistance']";

    protected String txtDetailsField = "//input[@formcontrolname='<<REPLACEMENT>>']";

    protected String txtEmail = "//h1[normalize-space()='Your Details']/following::input[@type='email'][1]";

    protected String chkConfirmCheckingIn = "//mat-checkbox[contains(@class,'k-mat-check')]//input";

    /** Opens the Self Check-in page and returns true when the practice name and the emergency notice are shown. */
    public boolean openSelfCheckIn(String strUrl, String strPractice) {
        driver.get(strUrl);
        boolean blPractice = waitForOnScreen(elmntPracticeTitle.replace("<<REPLACEMENT>>", strPractice), 120).isDisplayed();
        boolean blNotice = waitForOnScreen(elmntEmergencyItem, 30).isDisplayed();
        System.out.println(">>> Self Check-in opened :: " + strPractice + " | emergency notice=" + blNotice);
        return blPractice && blNotice;
    }

    /** Clicks a step button that is on screen, e.g. Next, Yes, No or GO BACK. */
    public boolean clickStepButton(String strButton) {
        jsClick(waitForOnScreen(btnStep.replace("<<REPLACEMENT>>", strButton), 60));
        waitForSeconds(2);
        return true;
    }

    /** Returns true when the Referral question is on screen. */
    public boolean verifyReferralQuestion() {
        boolean blTitle = waitForOnScreen(elmntStepTitle.replace("<<REPLACEMENT>>", "Referral"), 60).isDisplayed();
        return blTitle && waitForOnScreen(elmntReferralQuestion, 30).isDisplayed();
    }

    /** Returns true when Check-In Assistance shows the reception message. */
    public boolean verifyReceptionMessage(String strMessage) {
        boolean blAssistance = waitForOnScreen(elmntCheckInAssistance, 60).isDisplayed();
        boolean blMessage = waitForOnScreen(elmntReceptionMessage.replace("<<REPLACEMENT>>", strMessage), 30).isDisplayed();
        System.out.println(">>> Check-In Assistance :: " + strMessage + " = " + blMessage);
        return blAssistance && blMessage;
    }

    /** Returns true when the Your Details step shows its fields, the confirmation checkbox and NEXT. */
    public boolean verifyYourDetailsPage() {
        boolean blShown = waitForOnScreen(elmntStepTitle.replace("<<REPLACEMENT>>", "Your Details"), 60).isDisplayed();
        for (String strField : new String[]{"firstname", "lastname", "dob", "mobile"}) {
            blShown = blShown && waitForOnScreen(txtDetailsField.replace("<<REPLACEMENT>>", strField), 30).isDisplayed();
        }
        blShown = blShown && waitForOnScreen(txtEmail, 30).isDisplayed();
        blShown = blShown && waitForOnScreen(btnStep.replace("<<REPLACEMENT>>", "NEXT"), 30).isDisplayed();
        return blShown && !driver.findElements(By.xpath(chkConfirmCheckingIn)).isEmpty();
    }

    /* Waits for the first matching element that is displayed and inside the window (other stepper steps sit off screen). */
    private WebElement waitForOnScreen(String strXpath, int inSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(inSeconds)).until(d -> {
            long lnWidth = (Long) ((JavascriptExecutor) d).executeScript("return window.innerWidth;");
            for (WebElement e : d.findElements(By.xpath(strXpath))) {
                if (e.isDisplayed() && e.getRect().getX() >= 0 && e.getRect().getX() < lnWidth) {
                    return e;
                }
            }
            return null;
        });
    }
}
