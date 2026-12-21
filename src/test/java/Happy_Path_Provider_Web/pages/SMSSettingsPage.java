package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class SMSSettingsPage extends BasePage {

    public SMSSettingsPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Dashboard')]")
    protected WebElement elmntDashboard;

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    @FindBy(how = How.XPATH, using = "//span[text()='SMS']")
    protected WebElement elmntSMS;

    @FindBy(xpath = "//span[contains(text(),'Setup Modules')]")
    protected WebElement elmtSecureMessaging;

    @FindBy(how = How.XPATH, using = "(//*[self::h1 or self::h2 or self::h3][contains(normalize-space(.),'SMS')])[1]")
    protected WebElement elmntSMSHeader;

    @FindBy(how = How.XPATH, using = "//button[contains(text(),'EDIT')]")
    protected WebElement elmntEditButton;

    protected String clickHealthCentre = new StringBuilder().append("(//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')])[2]").toString();

    @FindBy(how = How.XPATH, using = "//mat-select[@name='PracticeManageId']")
    protected WebElement SelectHealthCentre;

    @FindBy(how = How.XPATH, using = "//mat-select[@name='SMSModuleID']")
    protected WebElement SelectModule;

    @FindBy(how = How.XPATH, using = "(//button[contains(translate(normalize-space(.),'save','SAVE'),'SAVE')])[last()]")
    protected WebElement SelectSaveButton;

    @FindBy(how = How.XPATH, using = "(//mat-radio-group[@name='IsSMSEnabled']//label)[1]")
    protected WebElement SelectGroupMessageYesButton;

    @FindBy(how = How.XPATH, using = "(//mat-radio-group[@name='IsSMSEnabled']//label)[2]")
    protected WebElement SelectGroupMessageNoButton;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'SMS Settings Updated Successfully.')]")
    protected WebElement VerifySavedSuccessfullyPopup;


    public boolean clickSMS() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntDashboard);
            waitForElement(elmntDashboard);
            click(elmntDashboard);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmtSecureMessaging);
            waitForElement(elmtSecureMessaging);
            click(elmtSecureMessaging);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntSMS);
            waitForElement(elmntSMS);
            click(elmntSMS);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (!isElementDisplayed(elmntSMSHeader, 20)) {
                System.out.println(">>> SMS page heading not shown, clicking SMS menu again");
                jsClick(driver.findElement(By.xpath("(//span[normalize-space(text())='SMS'])[1]")));
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(elmntSMSHeader);
            }
            jsScrollIntoView(elmntSMSHeader);
            blResult = verifyElement(elmntSMSHeader);
        } catch (Exception e) {
            System.out.println("Failed to click Secure Messages >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectHealthCentre(String Strdata) {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(SelectHealthCentre);
            jsClick(SelectHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntHealthCentre = waitForElement(By.xpath(clickHealthCentre.replace("<<REPLACEMENT>>", Strdata)));
            waitForElement(elmntHealthCentre);
            jsClick(elmntHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(SelectSaveButton);
            blresult = verifyElement(SelectSaveButton);
        } catch (Exception e) {
            e.printStackTrace();

        }
        return blresult;
    }

    public boolean selectModule(String Strdata) {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(SelectModule);
            jsClick(SelectModule);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntHealthCentre = waitForElement(By.xpath(clickHealthCentre.replace("<<REPLACEMENT>>", Strdata)));
            waitForElement(elmntHealthCentre);
            jsClick(elmntHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(SelectSaveButton);
            blresult = verifyElement(SelectSaveButton);
        } catch (Exception e) {
            e.printStackTrace();

        }
        return blresult;
    }

    public boolean EnableGroupMessaging() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(SelectGroupMessageYesButton);
            click(SelectGroupMessageYesButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(SelectSaveButton);
            blresult = verifyElement(SelectSaveButton);
        } catch (Exception e) {
            e.printStackTrace();

        }
        return blresult;
    }

    public boolean DisableGroupMessaging() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(SelectGroupMessageNoButton);
            click(SelectGroupMessageNoButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(SelectSaveButton);
            blresult = verifyElement(SelectSaveButton);
        } catch (Exception e) {
            e.printStackTrace();

        }
        return blresult;
    }

    public boolean selectEditButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement editButton = null;
            for (int inTry = 0; inTry < 20 && editButton == null; inTry++) {
                for (WebElement e : driver.findElements(By.xpath("//button[contains(translate(normalize-space(.),'edit','EDIT'),'EDIT')] | //a[translate(normalize-space(.),'edit','EDIT')='EDIT'] | //mat-icon[normalize-space()='edit']"))) {
                    try { if (e.isDisplayed()) { editButton = e; break; } } catch (Exception ignore) { }
                }
                if (editButton == null) {
                    for (WebElement e : driver.findElements(By.xpath("//button[contains(translate(normalize-space(.),'save','SAVE'),'SAVE')]"))) {
                        try { if (e.isDisplayed() && e.isEnabled()) { System.out.println(">>> SMS Settings form is already editable (no Edit button)"); return true; } } catch (Exception ignore) { }
                    }
                    waitForSeconds(1);
                }
            }
            if (editButton == null) {
                System.out.println(">>> SMS Settings visible buttons :: " + driver.findElements(By.xpath("//button")).stream().filter(b -> { try { return b.isDisplayed(); } catch (Exception x) { return false; } }).map(b -> b.getText().trim()).reduce("", (a, b) -> a + " | " + b) + " :: url " + driver.getCurrentUrl());
                takeScreenshot(driver);
                throw new RuntimeException("SMS Settings Edit button not found");
            }
            // LIVE-OBSERVED (20/12/26, feature 22 S1 second run): after the Edit JS click no Save button appeared within 10 s.
            // Retry with a native click on the Edit element and then on its ancestor button; Save is matched case-insensitively.
            By bySave = By.xpath("//button[contains(translate(normalize-space(.),'save','SAVE'),'SAVE')]");
            for (int inTry = 0; inTry < 3 && !blresult; inTry++) {
                try {
                    if (inTry == 0) jsClick(editButton);
                    else if (inTry == 1) editButton.click();
                    else jsClick(editButton.findElement(By.xpath("./ancestor-or-self::button[1]")));
                } catch (Exception ignore) { }
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                for (int inWait = 0; inWait < 8 && !blresult; inWait++) {
                    for (WebElement e : driver.findElements(bySave)) {
                        try { if (e.isDisplayed()) { blresult = true; break; } } catch (Exception ignore) { }
                    }
                    if (!blresult) waitForSeconds(1);
                }
                System.out.println(">>> SMS Settings Edit click try " + (inTry + 1) + " :: Save shown = " + blresult);
            }
            if (!blresult) {
                System.out.println(">>> SMS Settings visible buttons after Edit :: " + driver.findElements(By.xpath("//button")).stream().filter(b -> { try { return b.isDisplayed(); } catch (Exception x) { return false; } }).map(b -> b.getText().trim()).reduce("", (a, b) -> a + " | " + b));
                takeScreenshot(driver);
            }
        } catch (Exception e) {
            e.printStackTrace();

        }
        return blresult;
    }

    public boolean SelectSaveButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(SelectSaveButton);
            jsClick(SelectSaveButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(VerifySavedSuccessfullyPopup);
            blresult = verifyElement(VerifySavedSuccessfullyPopup);
        } catch (Exception e) {
            e.printStackTrace();

        }
        return blresult;
    }

}

