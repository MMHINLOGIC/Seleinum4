package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import static cap.utilities.SharedDriver.strExecutionID;

public class AppointmentReasonPage extends BasePage {
    public AppointmentReasonPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "(//mat-select[@role='combobox'])[1]")
    protected WebElement elmtAppointmentReasonHealthcentre;

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    protected String elmntAppointmentReasonHealthCentreDrop = new StringBuilder().append("(//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')])[3]").toString();

    @FindBy(xpath = "(//img[@mattooltip='Edit'])[1]")
    protected WebElement verifyEditButton;

    @FindBy(xpath = "(//img[@mattooltip='Delete'])[1]")
    protected WebElement verifyDeleteButton;

    @FindBy(xpath = " //span[contains(text(),'CANCEL')]")
    protected WebElement verifycancelButton;

    @FindBy(xpath = "//span[contains(text(),'Save')]")
    protected WebElement verifysaveButton;

    @FindBy(xpath = "//input[@formcontrolname='AppointmentReason']")
    protected WebElement elmtAppointmentReason;

    protected String verifyAppointmentReason = new StringBuilder().append("//p[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();

    protected String clickAppointmentReasonEditIcon = new StringBuilder().append("(//p[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]//following::img)[1]").toString();

    protected String DeleteAppointmentReason = new StringBuilder().append("(//p[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]//following::img)[2]").toString();


    @FindBy(xpath = "//h1[contains(text(),'Appointment Reasons')] ")
    protected WebElement elmtAppointmentReasonHeader;

    @FindBy(xpath = "//p[contains(text(),'New reason added successfully')]")
    protected WebElement elmtSavedPopup;


    @FindBy(xpath = "//span[contains(text(),'Save')]")
    protected WebElement elmtsaveButton;

    @FindBy(xpath = "(//span[contains(text(),'Update')])[2]")
    protected WebElement elmtUpdateButton;

    @FindBy(xpath = "//p[contains(text(),'Changes Saved Successfully')]")
    protected WebElement elmtUpdatePopup;

    @FindBy(xpath = "//span[contains(text(),'Information')]")
    protected WebElement verifyPopupInformation;

    @FindBy(xpath = "//p[contains(text(),'Do you want to delete Appointment reason?')]")
    protected WebElement verifyPopupContent;

    @FindBy(xpath = "//span[contains(text(),'Yes')]")
    protected WebElement clickYesButton;

    public boolean clickAppointmentReasonHealthCenterLocation(String Strdata) {
        boolean blresult = false;
        try {
            waitForElement(elmtAppointmentReasonHealthcentre);
            jsClick(elmtAppointmentReasonHealthcentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // Prefer the option inside the open dropdown panel; the positional [3] span only matches
            // when the centre name appears exactly that many times on the page (Automation1_HC1).
            By byOption = By.xpath("//mat-option[contains(normalize-space(),'" + Strdata + "')]");
            WebElement elmntEntriesFromHealthCentre;
            if (waitForElementToAppear(driver, byOption, 10)) {
                elmntEntriesFromHealthCentre = driver.findElement(byOption);
            } else {
                elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntAppointmentReasonHealthCentreDrop.replace("<<REPLACEMENT>>", Strdata)));
            }
            System.out.printf("elmntEntriesFromHealthCentre" + elmntEntriesFromHealthCentre);
            jsClick(elmntEntriesFromHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            closeOpenOverlays();
            blresult = verifyElement(elmtAppointmentReasonHealthcentre);
        } catch (Exception e) {
            System.out.println("Failed to click Health Center Location >>> :: ");
            e.printStackTrace();

        }
        return blresult;
    }


    public boolean verifyAllElements() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(verifyEditButton);
            verifyElement(verifyEditButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            waitForElement(verifyDeleteButton);
            blResult = verifyElement(verifyDeleteButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            waitForElement(verifycancelButton);
            blResult = verifyElement(verifycancelButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            waitForElement(verifysaveButton);
            blResult = verifyElement(verifysaveButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        } catch (Exception e) {
            System.out.println("Failed to click Secure Messages >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Types into the reason box. A native click can be intercepted by the overlay above the box,
     * so it is centred in the viewport first and focused through JS when the click is blocked.
     */
    /**
     * LIVE-OBSERVED: selecting the health centre through a JS click can leave the mat-select's
     * transparent cdk-overlay-backdrop open, which intercepts clicks on the reason box and Save.
     * Presses Escape until no backdrop is left.
     */
    private void closeOpenOverlays() {
        By backdrop = By.xpath("//div[contains(@class,'cdk-overlay-backdrop')]");
        for (int attempt = 0; attempt < 3 && !driver.findElements(backdrop).isEmpty(); attempt++) {
            new Actions(driver).sendKeys(Keys.ESCAPE).perform();
            waitForSeconds(1);
        }
        if (!driver.findElements(backdrop).isEmpty()) {
            System.out.println("An overlay backdrop is still open after Escape >>> :: ");
        }
    }

    /** Clicks a form button after closing any open overlay; falls back to a JS click when still intercepted. */
    private void clickFormButton(WebElement button) {
        closeOpenOverlays();
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", button);
        try {
            button.click();
        } catch (ElementClickInterceptedException intercepted) {
            jsClick(button);
        }
    }

    private void typeAppointmentReason(String strValue) {
        closeOpenOverlays();
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", elmtAppointmentReason);
        try {
            elmtAppointmentReason.click();
        } catch (ElementClickInterceptedException intercepted) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].focus();", elmtAppointmentReason);
        }
        elmtAppointmentReason.clear();
        waitForSeconds(1);
        elmtAppointmentReason.sendKeys(strValue);
    }

    public boolean EnterAppointmentReason(String Strdata) {
        boolean blresult = false;
        try {
            String Data = Strdata.concat(strExecutionID);
            waitForElement(elmtAppointmentReason);
            jsClick(elmtAppointmentReason);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            typeAppointmentReason(Data);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = verifyElement(elmtAppointmentReason);
        } catch (Exception e) {
            e.printStackTrace();

        }
        return blresult;
    }

    public boolean UpdateAppointmentReason(String Strdata) {
        boolean blresult = false;
        try {
            String Data = Strdata.concat(strExecutionID);
            waitForElement(elmtAppointmentReason);
            jsClick(elmtAppointmentReason);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            typeAppointmentReason(Data);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = verifyElement(elmtAppointmentReason);
        } catch (Exception e) {
            e.printStackTrace();

        }
        return blresult;
    }

    public boolean clickAppointmentReasonEditIcon(String Strdata) {
        boolean blresult = false;
        try {
            WebElement elmntAppointmentReason = waitForElement(By.xpath(clickAppointmentReasonEditIcon.replace("<<REPLACEMENT>>", Strdata)));
            System.out.println("elmntAppointmentReason" + elmntAppointmentReason);
            waitForElement(elmntAppointmentReason);
            jsClick(elmntAppointmentReason);
            blresult = verifyElement(elmtUpdateButton);
        } catch (Exception e) {
            e.printStackTrace();

        }
        return blresult;
    }


    public boolean clickSaveButton() {
        boolean blresult = false;
        try {
            waitForElement(elmtsaveButton);
            verifyElement(elmtsaveButton);
            clickFormButton(elmtsaveButton);
            waitForElement(elmtSavedPopup);
            blresult = verifyElement(elmtSavedPopup);
        } catch (Exception e) {
            e.printStackTrace();

        }
        return blresult;
    }


    public boolean clickUpdateButton() {
        boolean blresult = false;
        try {
            waitForElement(elmtUpdateButton);
            verifyElement(elmtUpdateButton);
            clickFormButton(elmtUpdateButton);
            waitForElement(elmtUpdatePopup);
            blresult = verifyElement(elmtUpdatePopup);
        } catch (Exception e) {
            e.printStackTrace();

        }
        return blresult;
    }

    public boolean verifyAppointmentReason(String Strdata) {
        boolean blresult = false;
        try {
            WebElement elmntAppointmentReason = waitForElement(By.xpath(verifyAppointmentReason.replace("<<REPLACEMENT>>", Strdata.concat(strExecutionID))));
            System.out.println("elmntAppointmentReason" + elmntAppointmentReason);
            waitForElement(elmntAppointmentReason);
            blresult = verifyElement(elmntAppointmentReason);

        } catch (Exception e) {
            e.printStackTrace();

        }
        return blresult;
    }

    public boolean DeleteAppointmentReason(String Strdata) {
        boolean blresult = false;
        try {

            WebElement elmntAppointmentReason = waitForElement(By.xpath(DeleteAppointmentReason.replace("<<REPLACEMENT>>", Strdata.concat(strExecutionID))));
            System.out.println("elmntAppointmentReason" + elmntAppointmentReason);
            waitForElement(elmntAppointmentReason);
            jsClick(elmntAppointmentReason);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(verifyPopupInformation);
            verifyElement(verifyPopupInformation);
            waitForElement(verifyPopupContent);
            verifyElement(verifyPopupContent);
            waitForElement(clickYesButton);
            click(clickYesButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = verifyElement(elmtAppointmentReason);
        } catch (Exception e) {
            e.printStackTrace();

        }
        return blresult;
    }

    /**
     * Patient Book New Appointment page for a patient registered at a single health centre:
     * the Health Centre is a fixed field (no dropdown). Passes when that field shows the expected centre.
     * LIVE-OBSERVED (18-Dec-2026): ALEX patient (Jenny) sees only "Rainbow Medical Centre" here.
     */
    public boolean verifyPatientBookingFixedHealthCentre(String strHealthCentre) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // The fixed field can be a read-only input (name held in .value) or plain text, so check both through JS.
            String js = "var want=arguments[0].trim().toLowerCase();"
                    + "var els=document.querySelectorAll('input,textarea,mat-select,span,div,p');"
                    + "for(var i=0;i<els.length;i++){var e=els[i];var r=e.getBoundingClientRect();"
                    + "if(r.width===0||r.height===0)continue;"
                    + "var v=(e.value!==undefined&&e.tagName!=='DIV'&&e.tagName!=='SPAN'&&e.tagName!=='P')?String(e.value):"
                    + "(e.children.length===0?e.textContent:'');"
                    + "if(v&&v.trim().toLowerCase()===want)return true;}return false;";
            for (int i = 0; i < 30 && !blResult; i++) {
                Object found = ((JavascriptExecutor) driver).executeScript(js, strHealthCentre);
                blResult = Boolean.TRUE.equals(found);
                if (!blResult) waitForSeconds(1);
            }
            System.out.println(">>> Patient booking fixed health centre '" + strHealthCentre + "' shown=" + blResult);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

}
