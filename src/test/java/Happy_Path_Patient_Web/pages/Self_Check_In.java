package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;

/**
 * Self Check-in kiosk page (/er/<practice>/self): emergency notice, Referral question, Your Details lookup,
 * new / returning / registered patient flows, Casual Patient form, ACC Injury Claim and Check-in Complete.
 * Covers the agreed Self Check-in scenario flows (Scenario 1 to 18).
 *
 * The page is a stepper: every step is in the page at once and only the current one is on screen,
 * so elements are located with {@link #waitForOnScreen(String, int)}. Some ids repeat between steps
 * (e.g. suburb, city, postalCode on the Casual form and on ACC Injury Claim page 2), so always use it.
 *
 * LIVE-OBSERVED (UAT, 10 Dec 2026):
 * - The kiosk keeps its progress in localStorage (selfArrivalComponentState<practice>); a reload resumes
 *   the previous patient's form, so the storage is cleared when the page is opened.
 * - The Your Details lookup ('Looking for your details in our system...') takes 20 to 40 seconds.
 * - Button labels are upper-cased by CSS only (DOM text is e.g. 'Yes', 'No'), so buttons match case-insensitively.
 */
public class Self_Check_In extends BasePage {

    public Self_Check_In(WebDriver driver) {
        super(driver);
    }

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";

    protected String elmntPracticeTitle = "//h1[contains(@class,'qr-title')][normalize-space()='<<REPLACEMENT>>']";

    protected String elmntEmergencyItem = "//li[contains(@class,'qr-li')][normalize-space()='Chest pain']";

    /* Case-insensitive: the replacement is upper-cased by clickStepButton. */
    protected String btnStep = "//button[translate(normalize-space(.),'" + LOWER + "','" + UPPER + "')='<<REPLACEMENT>>']";

    protected String elmntStepTitle = "//h1[contains(@class,'qr-title')][normalize-space()='<<REPLACEMENT>>']";

    protected String elmntReferralQuestion = "//p[contains(@class,'ref')][contains(normalize-space(),'letter of referral')]";

    protected String elmntReceptionMessage = "//li[normalize-space()='<<REPLACEMENT>>']";

    protected String elmntCheckInAssistance = "//p[normalize-space()='Check-In Assistance']";

    protected String txtDetailsField = "//input[@formcontrolname='<<REPLACEMENT>>']";

    protected String txtEmail = "//h1[normalize-space()='Your Details']/following::input[@type='email'][1]";

    protected String chkConfirmCheckingIn = "//mat-checkbox[contains(@class,'k-mat-check')]//input";

    protected String elmntLookingForDetails = "//p[contains(normalize-space(),'Looking for your details')]";

    protected String elmntNotFoundTitle = "//h1[contains(normalize-space(),'couldn') and contains(normalize-space(),'find your details')]";

    protected String elmntFoundTitle = "//h1[contains(normalize-space(),'found your details')]";

    protected String elmntDetailsSummary = "//p[contains(normalize-space(),'<<LABEL>>')][contains(normalize-space(),'<<VALUE>>')]";

    protected String btnAccidentAnswer = "//p[contains(normalize-space(),'Have you had an accident/injury?')]/following::button[translate(normalize-space(.),'" + LOWER + "','" + UPPER + "')='<<REPLACEMENT>>']";

    protected String btnPreviouslyTreatedAnswer = "//p[contains(normalize-space(),'previously received')]/following::button[translate(normalize-space(.),'" + LOWER + "','" + UPPER + "')='<<REPLACEMENT>>']";

    protected String drpMatSelect = "//mat-select[@id='<<REPLACEMENT>>']";

    protected String elmntMatOption = "//mat-option[normalize-space()='<<REPLACEMENT>>']";

    protected String txtInputById = "//input[@id='<<REPLACEMENT>>']";

    protected String txtTextAreaById = "//textarea[@id='<<REPLACEMENT>>']";

    protected String txtKendoInput = "//input[@placeholder='<<REPLACEMENT>>']";

    protected String elmntKendoOption = "//kendo-popup//li[normalize-space()='<<REPLACEMENT>>']";

    protected String rdoQuestionAnswer = "//mat-label[contains(normalize-space(),\"<<QUESTION>>\")]/following::mat-radio-button[.//label[normalize-space()='<<ANSWER>>']]";

    protected String chkByLabel = "//mat-checkbox[.//*[contains(normalize-space(),\"<<REPLACEMENT>>\")]]";

    protected String txtDateOfInjury = "//mat-label[normalize-space()='Date of Injury*']/following::input[@placeholder='dd/mm/yyyy']";

    protected String elmntSignaturePad = "//canvas";

    protected String elmntCheckInFormComplete = "//h1[normalize-space()='Check-in Form Complete']";

    protected String elmntCheckInComplete = "//*[normalize-space()='Check-In Complete']";

    protected String elmntPopupMessage = "//h3[normalize-space()='<<REPLACEMENT>>']";

    /* Names of the patient entered on Your Details, used for the found / not found checks. */
    private String strEnteredLastName = "";

    /** Opens the Self Check-in page and returns true when the practice name and the emergency notice are shown. */
    public boolean openSelfCheckIn(String strUrl, String strPractice) {
        driver.get(strUrl);
        // The kiosk resumes the previous patient's form from localStorage: clear it and reload for a fresh check-in.
        try {
            ((JavascriptExecutor) driver).executeScript("window.localStorage.clear(); window.sessionStorage.clear();");
        } catch (Exception e) {
            System.out.println("Self Check-in storage could not be cleared >>> :: " + e.getMessage());
        }
        driver.navigate().refresh();
        boolean blPractice = waitForOnScreen(elmntPracticeTitle.replace("<<REPLACEMENT>>", strPractice), 120).isDisplayed();
        boolean blNotice = waitForOnScreen(elmntEmergencyItem, 30).isDisplayed();
        System.out.println(">>> Self Check-in opened :: " + strPractice + " | emergency notice=" + blNotice);
        return blPractice && blNotice;
    }

    /** Clicks a step button that is on screen, e.g. Next, Yes, No, GO BACK, CONTINUE, SEE RECEPTION, Cancel this form. */
    public boolean clickStepButton(String strButton) {
        String strButtonXpath = btnStep.replace("<<REPLACEMENT>>", strButton.trim().toUpperCase());
        if (strButton.trim().equalsIgnoreCase("No")) {
            // LIVE-OBSERVED (UAT, 12 Dec 2026): the practice kiosk can skip the Referral step and go from the
            // emergency notice straight to Your Details. "No" is only the Referral answer, so when Your Details is
            // already on screen there is nothing to answer (Scenarios 1 and 2 still check the Referral step itself).
            String strYourDetails = elmntStepTitle.replace("<<REPLACEMENT>>", "Your Details");
            WebElement elmnt = waitForOnScreen(strButtonXpath + " | " + strYourDetails, 60);
            if (!"button".equalsIgnoreCase(elmnt.getTagName())) {
                System.out.println(">>> Self Check-in Referral step not shown; already on Your Details - 'No' skipped");
                return true;
            }
            jsClick(elmnt);
            waitForSeconds(2);
            System.out.println(">>> Self Check-in clicked :: " + strButton);
            return true;
        }
        jsClick(waitForOnScreen(strButtonXpath, 60));
        waitForSeconds(2);
        System.out.println(">>> Self Check-in clicked :: " + strButton);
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

    /**
     * Fills Your Details (first name, last name, dob dd/mm/yyyy, mobile), ticks the confirmation, clicks NEXT and
     * waits for the lookup to finish. A last name of RANDOM is replaced by a random name (new patient).
     */
    public boolean enterYourDetails(String strFirstName, String strLastName, String strDob, String strMobile) {
        strEnteredLastName = strLastName.equalsIgnoreCase("RANDOM") ? "Auto" + randomLetters(6) : strLastName;
        typeOnScreen(txtDetailsField.replace("<<REPLACEMENT>>", "firstname"), strFirstName);
        typeOnScreen(txtDetailsField.replace("<<REPLACEMENT>>", "lastname"), strEnteredLastName);
        typeOnScreen(txtDetailsField.replace("<<REPLACEMENT>>", "dob"), strDob);
        typeOnScreen(txtDetailsField.replace("<<REPLACEMENT>>", "mobile"), strMobile);
        WebElement chkConfirm = driver.findElement(By.xpath(chkConfirmCheckingIn));
        if (!chkConfirm.isSelected()) {
            jsClick(chkConfirm);
        }
        System.out.println(">>> Your Details :: " + strFirstName + " " + strEnteredLastName + " | " + strDob + " | " + strMobile);
        clickStepButton("NEXT");
        return waitForLookupToFinish();
    }

    /** Returns true when the lookup shows "We couldn't find your details" for the entered last name. */
    public boolean verifyDetailsNotFound() {
        boolean blTitle = waitForOnScreen(elmntNotFoundTitle, 60).isDisplayed();
        boolean blName = waitForOnScreen(elmntDetailsSummary.replace("<<LABEL>>", "Last Name").replace("<<VALUE>>", strEnteredLastName), 30).isDisplayed();
        System.out.println(">>> We couldn't find your details :: " + strEnteredLastName + " = " + blName);
        return blTitle && blName;
    }

    /** Returns true when the lookup shows "We've found your details" for the entered last name. */
    public boolean verifyDetailsFound() {
        boolean blTitle = waitForOnScreen(elmntFoundTitle, 60).isDisplayed();
        boolean blName = waitForOnScreen(elmntDetailsSummary.replace("<<LABEL>>", "Last Name").replace("<<VALUE>>", strEnteredLastName), 30).isDisplayed();
        System.out.println(">>> We've found your details :: " + strEnteredLastName + " = " + blName);
        return blTitle && blName;
    }

    /** Accepts the practice terms page (I ACCEPT) when the practice shows one; returns true either way. */
    public boolean acceptPracticeTerms() {
        try {
            WebElement btnAccept = waitForOnScreen(btnStep.replace("<<REPLACEMENT>>", "I ACCEPT"), 20);
            jsClick(btnAccept);
            waitForSeconds(2);
            System.out.println(">>> Practice terms accepted");
        } catch (Exception e) {
            System.out.println(">>> No practice terms page shown");
        }
        return true;
    }

    /** Answers "Have you had an accident/injury?" with Yes or No. */
    public boolean answerAccidentOrInjury(String strAnswer) {
        waitForOnScreen(elmntStepTitle.replace("<<REPLACEMENT>>", "Accident or Injury"), 60);
        jsClick(waitForOnScreen(btnAccidentAnswer.replace("<<REPLACEMENT>>", strAnswer.trim().toUpperCase()), 30));
        waitForSeconds(2);
        System.out.println(">>> Accident or injury :: " + strAnswer);
        return true;
    }

    /** Answers "Have you previously received treatment for this accident/injury?" with Yes or No. */
    public boolean answerPreviouslyTreated(String strAnswer) {
        jsClick(waitForOnScreen(btnPreviouslyTreatedAnswer.replace("<<REPLACEMENT>>", strAnswer.trim().toUpperCase()), 30));
        waitForSeconds(2);
        System.out.println(">>> Previously treated for this injury :: " + strAnswer);
        return true;
    }

    /** Returns true when the step with this title is on screen, e.g. Casual Patient Details or ACC Injury Claim. */
    public boolean verifyStepPage(String strTitle) {
        boolean blShown = waitForOnScreen(elmntStepTitle.replace("<<REPLACEMENT>>", strTitle), 90).isDisplayed();
        System.out.println(">>> Self Check-in page :: " + strTitle + " = " + blShown);
        return blShown;
    }

    /**
     * Fills Casual Patient Details and clicks NEXT. Data: title;assigned sex;gender;country of birth;town/city of birth;
     * primary ethnicity;street;suburb;city;country;postal code. Name and date of birth come from Your Details.
     */
    public boolean fillCasualPatientDetails(List<String> lstDetails) {
        verifyStepPage("Casual Patient Details");
        selectMatOption("selecttitle", lstDetails.get(0));
        selectMatOption("sex", lstDetails.get(1));
        selectMatOption("gender", lstDetails.get(2));
        clickRadio("resident of New Zealand", "Yes");
        selectKendoOption("Country of Birth*", lstDetails.get(3));
        typeOnScreen(txtInputById.replace("<<REPLACEMENT>>", "placeOfBirth"), lstDetails.get(4));
        selectMatOption("ethnicity", lstDetails.get(5));
        WebElement txtStreet = typeOnScreen(txtInputById.replace("<<REPLACEMENT>>", "streetNumber"), lstDetails.get(6));
        waitForSeconds(1);
        txtStreet.sendKeys(Keys.ESCAPE); // close the address suggestions
        typeOnScreen(txtInputById.replace("<<REPLACEMENT>>", "suburb"), lstDetails.get(7));
        typeOnScreen(txtInputById.replace("<<REPLACEMENT>>", "city"), lstDetails.get(8));
        selectKendoOption("Country*", lstDetails.get(9));
        typeOnScreen(txtInputById.replace("<<REPLACEMENT>>", "postalCode"), lstDetails.get(10));
        // Ticked by default: keeps the Postal Address section hidden.
        setCheckbox("My residential and postal address are the same", true);
        clickStepButton("NEXT");
        return verifyStepPage("Contact Details");
    }

    /**
     * Fills Contact Details and clicks NEXT. Data: email (RANDOM = <last name>@mmh-demo.com);emergency contact first name;
     * emergency contact last name;relationship;contact phone. The mobile number comes from Your Details (read only).
     */
    public boolean fillContactDetails(List<String> lstDetails) {
        String strEmail = lstDetails.get(0).equalsIgnoreCase("RANDOM") ? strEnteredLastName.toLowerCase() + "@mmh-demo.com" : lstDetails.get(0);
        typeOnScreen(txtInputById.replace("<<REPLACEMENT>>", "email"), strEmail);
        typeOnScreen(txtInputById.replace("<<REPLACEMENT>>", "Emergencycontactfirstname"), lstDetails.get(1));
        typeOnScreen(txtInputById.replace("<<REPLACEMENT>>", "Emergencycontactlastname"), lstDetails.get(2));
        typeOnScreen(txtInputById.replace("<<REPLACEMENT>>", "relation"), lstDetails.get(3));
        typeOnScreen(txtInputById.replace("<<REPLACEMENT>>", "mobileNumberEmergency"), lstDetails.get(4));
        clickStepButton("NEXT");
        return verifyStepPage("Authority");
    }

    /** Authority page: no Community Services Card, no GP (hides the current doctor fields), signs and clicks SUBMIT. */
    public boolean completeAuthorityAndSubmit() {
        verifyStepPage("Authority");
        clickRadio("Community Services Card", "No");
        clickRadio("Do you have a GP", "No");
        signOnPad();
        clickStepButton("SUBMIT");
        return true;
    }

    /**
     * ACC Injury Claim page 1 and NEXT. Data: scene of injury;location of injury;injured body part;what were you doing;
     * how was the injury caused. Date of injury is today, time unknown, in New Zealand, not at work, no motor vehicle.
     * The body diagram is optional and is left empty.
     */
    public boolean completeAccInjuryClaimFirstPage(List<String> lstDetails) {
        verifyStepPage("ACC Injury Claim");
        typeOnScreen(txtDateOfInjury, LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        setCheckbox("Time unknown", true);
        selectMatOption("injuryscene", lstDetails.get(0));
        selectMatOption("injurylocation", lstDetails.get(1));
        typeOnScreen(txtTextAreaById.replace("<<REPLACEMENT>>", "incidentpart"), lstDetails.get(2));
        typeOnScreen(txtTextAreaById.replace("<<REPLACEMENT>>", "incidentplace"), lstDetails.get(3));
        typeOnScreen(txtTextAreaById.replace("<<REPLACEMENT>>", "incidenthappened"), lstDetails.get(4));
        clickRadio("occur in New Zealand", "Yes");
        clickRadio("happen at work", "No");
        clickRadio("moving motor vehicle", "No");
        clickStepButton("NEXT");
        // Page 2 has the same title: wait for its first question.
        return waitForOnScreen(rdoQuestionAnswer.replace("<<QUESTION>>", "Are you employed?").replace("<<ANSWER>>", "No"), 60).isDisplayed();
    }

    /** ACC Injury Claim page 2: not employed (hides the employer fields), ticks the declarations, signs and clicks SUBMIT. */
    public boolean completeAccInjuryClaimSecondPageAndSubmit() {
        clickRadio("Are you employed?", "No");
        setCheckbox("I authorise - ACC to collect", true);
        setCheckbox("I declare that the information", true);
        setCheckbox("I agree to pay all charges", true);
        signOnPad();
        clickStepButton("SUBMIT");
        return true;
    }

    /** Returns true when Check-in Form Complete / Check-In Complete is shown. */
    public boolean verifyCheckInComplete() {
        boolean blTitle = waitForOnScreen(elmntCheckInFormComplete, 120).isDisplayed();
        boolean blComplete = waitForOnScreen(elmntCheckInComplete, 30).isDisplayed();
        System.out.println(">>> Check-in Form Complete = " + blTitle + " | Check-In Complete = " + blComplete);
        return blTitle && blComplete;
    }

    /** Returns true when the popup shows the message (e.g. after SEE RECEPTION), then closes it. */
    public boolean verifyPopupMessage(String strMessage) {
        boolean blShown = waitForOnScreen(elmntPopupMessage.replace("<<REPLACEMENT>>", strMessage), 60).isDisplayed();
        System.out.println(">>> Self Check-in popup :: " + strMessage + " = " + blShown);
        clickStepButton("CLOSE");
        return blShown;
    }

    /**
     * Returns true when any on-screen heading, paragraph or list item contains the message (curly and straight
     * apostrophes are treated the same). Used for the appointment messages, e.g. You're already checked in.
     */
    public boolean verifyMessageShown(String strMessage) {
        String strScript = "var m=arguments[0].replace(/[\\u2018\\u2019]/g,\"'\").replace(/\\s+/g,' ').trim().toLowerCase();"
                + "return [...document.querySelectorAll('h1,h2,h3,h4,p,li,span,div')].some(function(e){var r=e.getBoundingClientRect();"
                + "if(r.width<=0||r.x<0||r.x>=window.innerWidth||e.children.length>3)return false;"
                + "return (e.innerText||'').replace(/[\\u2018\\u2019]/g,\"'\").replace(/\\s+/g,' ').trim().toLowerCase().indexOf(m)>=0;});";
        boolean blShown;
        try {
            blShown = new WebDriverWait(driver, Duration.ofSeconds(90))
                    .until(d -> (Boolean) ((JavascriptExecutor) d).executeScript(strScript, strMessage));
        } catch (Exception e) {
            blShown = false;
        }
        System.out.println(">>> Self Check-in message :: " + strMessage + " = " + blShown);
        return blShown;
    }

    /* ----------------------------------- helpers ----------------------------------- */

    /* Waits up to 2 minutes for 'Looking for your details in our system...' to go (UAT lookups take 20 to 40 s). */
    private boolean waitForLookupToFinish() {
        waitForSeconds(3);
        try {
            new WebDriverWait(driver, Duration.ofSeconds(120)).until(d -> {
                for (WebElement e : d.findElements(By.xpath(elmntLookingForDetails))) {
                    if (e.isDisplayed()) {
                        return false;
                    }
                }
                return true;
            });
            waitForSeconds(2);
            return true;
        } catch (Exception e) {
            System.out.println(">>> Your Details lookup did not finish within 2 minutes");
            return false;
        }
    }

    private WebElement typeOnScreen(String strXpath, String strValue) {
        WebElement element = waitForOnScreen(strXpath, 30);
        element.clear();
        element.sendKeys(strValue);
        return element;
    }

    private void selectMatOption(String strSelectId, String strOption) {
        WebElement drpSelect = waitForOnScreen(drpMatSelect.replace("<<REPLACEMENT>>", strSelectId), 30);
        jsScrollIntoView(drpSelect);
        drpSelect.click();
        waitForSeconds(1);
        waitForOnScreen(elmntMatOption.replace("<<REPLACEMENT>>", strOption), 30).click();
        waitForSeconds(1);
    }

    private void selectKendoOption(String strPlaceholder, String strOption) {
        typeOnScreen(txtKendoInput.replace("<<REPLACEMENT>>", strPlaceholder), strOption);
        waitForSeconds(2);
        waitForOnScreen(elmntKendoOption.replace("<<REPLACEMENT>>", strOption), 30).click();
        waitForSeconds(1);
    }

    private void clickRadio(String strQuestion, String strAnswer) {
        WebElement rdoAnswer = waitForOnScreen(rdoQuestionAnswer.replace("<<QUESTION>>", strQuestion).replace("<<ANSWER>>", strAnswer), 30);
        jsScrollIntoView(rdoAnswer);
        jsClick(rdoAnswer.findElement(By.xpath(".//input")));
        waitForSeconds(1);
    }

    private void setCheckbox(String strLabel, boolean blChecked) {
        WebElement chkBox = waitForOnScreen(chkByLabel.replace("<<REPLACEMENT>>", strLabel), 30);
        WebElement chkInput = chkBox.findElement(By.xpath(".//input"));
        if (chkInput.isSelected() != blChecked) {
            jsScrollIntoView(chkBox);
            jsClick(chkInput);
            waitForSeconds(1);
        }
    }

    /* Draws a short stroke on the signature pad of the current step. */
    private void signOnPad() {
        WebElement canvas = waitForOnScreen(elmntSignaturePad, 30);
        jsScrollIntoView(canvas);
        new Actions(driver).moveToElement(canvas, -150, 0).clickAndHold()
                .moveByOffset(60, 25).moveByOffset(60, -40).moveByOffset(60, 30).moveByOffset(60, -20)
                .release().perform();
        waitForSeconds(1);
        System.out.println(">>> Signature drawn");
    }

    private String randomLetters(int inLength) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < inLength; i++) {
            sb.append((char) ('a' + random.nextInt(26)));
        }
        return sb.toString();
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
