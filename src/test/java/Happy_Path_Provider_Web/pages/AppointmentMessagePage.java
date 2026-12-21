package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import cap.utilities.TestDataUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import static cap.utilities.SharedDriver.strExecutionID;

public class AppointmentMessagePage extends BasePage {

    public AppointmentMessagePage(WebDriver driver) {
        super(driver);
    }


    @FindBy(how = How.XPATH, using = "//h1[text()=' Appointment Message ']")
    protected WebElement elmntAppointmentMssgHeading;

    @FindBy(how = How.XPATH, using = "(//mat-radio-group[@formcontrolname='easyBookingBanner']//following::label)[1]")
    protected WebElement elmntEnableBannerMssg;


    @FindBy(how = How.XPATH, using = "(//mat-radio-group[@formcontrolname='easyBookingBanner']//following::label)[2]")
    protected WebElement elmntDisableBannerMssg;


    @FindBy(how = How.XPATH, using = "(//mat-radio-group[@formcontrolname='easyBookingBanner']//following::label)[4]")
    protected WebElement elmntEnableWebBannerMessage;
    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='easyBookingHeading']")
    protected WebElement elmntBannerHeading;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='WebAppointmentBannerHeading']")
    protected WebElement elmntWebBannerHeading;

    @FindBy(how = How.XPATH, using = "(//mat-radio-group[@formcontrolname='easyBookingBanner']//following::label)[5]")
    protected WebElement elmntDisableWebBannerMessage;

    @FindBy(how = How.XPATH, using = "(//iframe[@class='k-iframe'])[1]")
    protected WebElement frameBannerMessage;

    @FindBy(how = How.XPATH, using = "(//iframe[@class='k-iframe'])[5]")
    protected WebElement frameWebBannerMessage;

    @FindBy(how = How.XPATH, using = "//kendo-editor[@formcontrolname='easyBookingBannerMessage']/descendant::div")
    protected WebElement elmntBannerMessage;

    @FindBy(how = How.XPATH, using = "//kendo-editor[@formcontrolname='webAppointmentBannerMessage']")
    protected WebElement elmntWebBannerMessage;


    @FindBy(how = How.XPATH, using = "(//div[@class='k-content ProseMirror']//p)[1]")
    protected WebElement elmntWriteBannerMessage;

    @FindBy(how = How.XPATH, using = "(//div[@class='k-content ProseMirror']//p)[1]")
    protected WebElement elmntWriteWebBannerMessage;

    //kendo-editor[@formcontrolname='webAppointmentBannerMessage']//div/iframe

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='mobileAppointmentBannerHeading']")
    protected WebElement elmntMobileAppsBannerHeading;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Edit')]")
    protected WebElement elmntEditbtn;

    @FindBy(how = How.XPATH, using = "(//div[text()='Sign out'])[1]")
    protected WebElement elmntSignOutBtn;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Provider Login')])[1]")
    protected WebElement elmntProviderLoginBtn;

    @FindBy(how = How.XPATH, using = "//label[@for='searchFilter1']/child::span")
    protected WebElement elmntAllRadioBtn;

    @FindBy(how = How.XPATH, using = "//label[text()='All']")
    protected WebElement elmntAll;

    @FindBy(how = How.XPATH, using = "//span[text()=' Close ']")
    protected WebElement elmntCloseSuccessLogin;

    @FindBy(how = How.XPATH, using = "//input[@placeholder='Enter search keyword here']")
    protected WebElement elmntSearchBox;

    @FindBy(how = How.XPATH, using = "//h2[.='Automation_Practice1_Loc1']")
    protected WebElement elmntLocation;

    @FindBy(how = How.XPATH, using = "//button[.='SEARCH']")
    protected WebElement btnSearch;

    @FindBy(how = How.XPATH, using = "//img[@class='header-logo']")
    protected WebElement MMHLogo;

    @FindBy(how = How.XPATH, using = "//div/a/img[@alt='ManageMyHealth']")
    protected WebElement MMHParentPageLogo;

    @FindBy(how = How.XPATH, using = "//span[normalize-space(text())='Close']")
    protected WebElement btnCloseAppointmentMssg;

    protected String elmntFindHealthCenterLocation = new StringBuilder()
            .append("(//h2[.='").append("<<REPLACEMENT>>").append("'])[1]").toString();


    protected String elmntBookNowOption = new StringBuilder()
            .append("//h2[.='").append("<<REPLACEMENT>>").append("']/parent::div/following-sibling::div/child::div/a[text()='Book now']").toString();


    protected String elmntVerifyBannerHeading = new StringBuilder()
            // LIVE-OBSERVED (19-Dec-2026, v9.3.7): the heading is plain bold text in the Appointment Booking Terms box
            // (no h4, no colon); match either layout.
            .append("//*[normalize-space(text())='").append("<<REPLACEMENT>>").append("' or normalize-space(text())='")
            .append("<<REPLACEMENT>>").append(":']").toString();

    protected String elmntVerifyWebBannerHeading = new StringBuilder()
            .append("//*[normalize-space(text())='").append("<<REPLACEMENT>>").append("' or normalize-space(text())='")
            .append("<<REPLACEMENT>>").append(":']").toString();

    protected String elmntVerifyWebBannerMessage = new StringBuilder()
            .append("//p[text()='").append("<<REPLACEMENT>>").append("']").toString();

    @FindBy(how = How.XPATH, using = "(//mat-radio-group[@formcontrolname='easyBookingBanner']//following::label)[7]")
    protected WebElement elmntEnableMobileAppsBannerMessage;
    protected String elmntVerifyBannerMessage = new StringBuilder()
            .append("//h4/p[text()='").append("<<REPLACEMENT>>").append("']").toString();

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='healthCenter']")
    protected WebElement elmntSelectHealthCentre;

    protected String strHealthCentreLocation = new StringBuilder()
            .append("//div[@role='listbox']//span[normalize-space(text())='").append("<<REPLACEMENT>>").append("']").toString();

    @FindBy(how = How.XPATH, using = "//span[normalize-space(text())='Save']")
    protected WebElement elmntUpdate;


    public boolean clickBannerMessageYesRadioButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntEnableBannerMssg);
            jsClick(elmntEnableBannerMssg);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = true;
        } catch (Exception e) {
            System.out.println("Failed to click BannerMessage Yes Radio Button >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }


    public boolean clickBannerMessageNoRadioBtn() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntDisableBannerMssg);
            jsClick(elmntDisableBannerMssg);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = true;
        } catch (Exception e) {
            System.out.println("Failed to click BannerMessage No Radio Button >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }


    public boolean enterBannerHeading(String strHeading) {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntBannerHeading);
            jsClick(elmntBannerHeading);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            elmntBannerHeading.clear();
            waitForSeconds(2);
            elmntBannerHeading.sendKeys(strHeading.concat(strExecutionID));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = true;
        } catch (Exception e) {
            System.out.println("Failed to Enter Banner Heading Text Box >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }


    public boolean enterBannerMessage(String strBannerMessage) {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            jsScrollIntoView(elmntBannerMessage);
            waitForElement(elmntBannerMessage);
            driver.switchTo().frame(frameBannerMessage);
            waitForSeconds(2);
            mouseClick(elmntWriteBannerMessage);
            waitForSeconds(2);
            driver.switchTo().activeElement().clear();
            waitForSeconds(2);
            elmntWriteBannerMessage.click();
            waitForSeconds(2);
            driver.switchTo().activeElement().sendKeys(strBannerMessage);
            waitForSeconds(2);
            driver.switchTo().defaultContent();
            blresult = true;
        } catch (Exception e) {
            System.out.println("Failed to Enter Banner Message Text Box >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }


    public boolean clickEditButton() {
        boolean blresult = false;
        try {
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            takeScreenshot(driver);
            jsScrollIntoView(elmntEditbtn);
            waitForSeconds(3);
//            waitForElement(elmntEditbtn);
            jsClick(elmntEditbtn);
//            takeScreenshot(driver);
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = true;
        } catch (Exception e) {
            System.out.println("Failed click Edit Button >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }


    public boolean closeSuccessPopUp() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // Evidence for the save result (19-Dec-2026: Web banner saved here was not shown on the patient page).
            takeScreenshot(driver);
            verifyElement(elmntAppointmentMssgHeading);
            jsScrollIntoView(elmntCloseSuccessLogin);
            click(elmntCloseSuccessLogin);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = true;
        } catch (Exception e) {
            System.out.println("Failed click close Success PopUp >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }


    public boolean clickSignOut() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSignOutBtn);
            jsClick(elmntSignOutBtn);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = true;
        } catch (Exception e) {
            System.out.println("Failed click close Sign Out >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }


    public boolean clickAllRadioButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // LIVE-OBSERVED (17/12/26 hotfix, feature 04 S7): sign-out now lands on the Sign In page, not the public
            // landing page with the 'Provider Login' tab and search box. Open the portal home URL in that case.
            boolean blLanding = !driver.findElements(By.xpath("(//span[contains(text(),'Provider Login')])[1]")).isEmpty();
            if (!blLanding) {
                String strHome = TestDataUtil.getValue("&URL&");
                System.out.println("[APM] 'Provider Login' not shown after sign out; opening the portal home page");
                driver.get(strHome);
                waitForSeconds(5);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
            new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(45))
                    .until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf(elmntProviderLoginBtn));
            jsClick(elmntProviderLoginBtn);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            boolean radioBtn = elmntAllRadioBtn.isSelected();
            if (radioBtn == true) {
                verifyElement(elmntAll);
            } else {
                click(elmntAllRadioBtn);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
            blresult = true;
        } catch (Exception e) {
            System.out.println("Failed click close All Radio Button >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }


    public boolean enterLocationInSearchBox(String strLocation) {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            enterValue(elmntSearchBox, strLocation);
            waitForElement(btnSearch);
            click(btnSearch);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = true;
        } catch (Exception e) {
            System.out.println("Failed To Enter Location In Search Box >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyHealthCenterLocation(String strLocation) {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            By bookedAppointment = By.xpath(elmntFindHealthCenterLocation.replaceAll("<<REPLACEMENT>>", TestDataUtil.getValue(strLocation)));
            System.out.println(">>>>>>>>>>>>bookedAppointment" + bookedAppointment);
            if (verifyElement(bookedAppointment)) {
                WebElement elmntLocation = waitForElement(By.xpath(elmntFindHealthCenterLocation.replaceAll("<<REPLACEMENT>>", TestDataUtil.getValue(strLocation))));
                System.out.println(">>>>>>>>>>>>bookedAppointment" + bookedAppointment);
                System.out.println(">>>>>>>>>>>>elmntLocation" + elmntLocation);
                verifyElement(elmntLocation);
            } else {
                refreshPage();
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                WebElement elmntLocation = waitForElement(By.xpath(elmntFindHealthCenterLocation.replaceAll("<<REPLACEMENT>>", TestDataUtil.getValue(strLocation))));
                System.out.println(">>>>>>>>>>>>elmntLocation" + elmntLocation);
                verifyElement(elmntLocation);
            }
            blresult = verifyElement(bookedAppointment);
        } catch (Exception e) {
            System.out.println("Failed To verify Health Center Location >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }


    public boolean clickBookNow(String strLocation) {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement btnBookNow = waitForElement(By.xpath(elmntBookNowOption.replaceAll("<<REPLACEMENT>>", TestDataUtil.getValue(strLocation))));
            System.out.println(">>>>>>>>>>>>>" + btnBookNow);
            jsClick(btnBookNow);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = true;
        } catch (Exception e) {
            System.out.println("Failed To click Book Now >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }


    public boolean verifyBannerHeading(String strHeading) {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntBannerHeading = waitForElement(By.xpath(elmntVerifyBannerHeading.replaceAll("<<REPLACEMENT>>", TestDataUtil.getValue(strHeading.concat(strExecutionID)))));
            blresult = verifyElement(elmntBannerHeading);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        } catch (Exception e) {
            System.out.println("Failed To  verify Banner Heading >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyBannerHeadingIsNotDisplayed(String strHeading) {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (verifyElement(By.xpath(elmntVerifyBannerHeading.replaceAll("<<REPLACEMENT>>", TestDataUtil.getValue(strHeading.concat(strExecutionID)))))) {
                System.out.println("Element is visible");
                blresult = false;
            } else {
                System.out.println("Element is present but not visible");
                blresult = true;
            }

//            WebElement elmntBannerHeading = driver.findElement(By.xpath(elmntVerifyBannerHeading.replaceAll("<<REPLACEMENT>>", TestDataUtil.getValue(strHeading.concat(strExecutionID)))));
//            if (elmntBannerHeading.isDisplayed()) {
//                System.out.println("Element is visible");
//                blresult=false;
//            } else {
//                System.out.println("Element is present but not visible");
//                blresult=true;
//            }

        } catch (Exception e) {
            System.out.println("Failed To  verify Banner Heading >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }


    public boolean verifyBannerMessage(String strMessage) {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));


            WebElement elmntBannerMessage = waitForElement(By.xpath(elmntVerifyBannerMessage.replaceAll("<<REPLACEMENT>>", TestDataUtil.getValue(strMessage))));
            blresult = verifyElement(elmntBannerMessage);


            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        } catch (Exception e) {
            System.out.println("Failed To  verify Banner Message >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyBannerMessageIsNotDisplayed(String strMessage) {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

            if (verifyElement(By.xpath(elmntVerifyBannerMessage.replaceAll("<<REPLACEMENT>>", TestDataUtil.getValue(strMessage))))) {
                System.out.println("Element is visible");
                blresult = false;
            } else {
                System.out.println("Element is present but not visible");
                blresult = true;
            }

//            WebElement elmntBannerMessage = waitForElement(By.xpath(elmntVerifyBannerMessage.replaceAll("<<REPLACEMENT>>", TestDataUtil.getValue(strMessage))));
//            blresult= !verifyElement(elmntBannerMessage);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        } catch (Exception e) {
            System.out.println("Failed To  verify Banner Message >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }


    /**
     * LIVE-OBSERVED (19-Dec-2026, v9.3.7): the Web banner radios were located as the 4th/5th label after the
     * Easy Booking banner group, but General Instructions fields now sit in between, so that label is no longer
     * the Web banner radio. Finds the radio in the group that follows the "Patient Portal(Web)" heading.
     */
    protected WebElement webBannerRadio(String strYesNo) {
        String strHeading = "(//*[contains(translate(normalize-space(text()),'ABCDEFGHIJKLMNOPQRSTUVWXYZ ','abcdefghijklmnopqrstuvwxyz'),'patientportal(web)')])[1]";
        WebElement radio = apcFindVisible(strHeading + "/following::mat-radio-group[1]//label[" + apcLc("normalize-space(.)") + "="
                + apcLiteral(strYesNo.trim().toLowerCase()) + "]", 15);
        System.out.println(">>> Patient Portal (Web) banner radio '" + strYesNo + "' found by heading :: " + (radio != null));
        if (radio == null) {
            radio = strYesNo.trim().equalsIgnoreCase("yes") ? elmntEnableWebBannerMessage : elmntDisableWebBannerMessage;
        }
        return radio;
    }

    public boolean clickPatientWebBannerMessageYesRadioBtn() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement radio = webBannerRadio("Yes");
            jsScrollIntoView(radio);
            jsClick(radio);
            takeScreenshot(driver);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = true;
        } catch (Exception e) {
            System.out.println("Failed To click Patient Web Banner Message Yes Radio Button >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean enterWebBannerHeading(String strHeading) {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntWebBannerHeading);
            waitForElement(elmntWebBannerHeading);
            jsClick(elmntWebBannerHeading);
            waitForElement(elmntWebBannerHeading);
            elmntWebBannerHeading.clear();
            elmntWebBannerHeading.sendKeys(strHeading.concat(strExecutionID));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = true;
        } catch (Exception e) {
            System.out.println("Failed To Enter Web Banner Heading Text Box >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean enterWebBannerMessage(String strBannerMssg) {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            jsScrollIntoView(elmntWebBannerMessage);
            waitForElement(elmntWebBannerMessage);
            driver.switchTo().frame(frameWebBannerMessage);
            waitForSeconds(4);
            click(elmntWriteWebBannerMessage);
            waitForSeconds(2);
            driver.switchTo().activeElement().clear();
            waitForSeconds(2);
            elmntWriteWebBannerMessage.click();
            waitForSeconds(2);
            driver.switchTo().activeElement().sendKeys(strBannerMssg.concat(strExecutionID));
            waitForSeconds(2);
            driver.switchTo().defaultContent();
            blresult = true;
        } catch (Exception e) {
            System.out.println("Failed To Enter Web Banner Heading Text Box >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean enterMobileAppsBannerMessage(String strBannerMssg) {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntMobileAppsBannerHeading);
            waitForElement(elmntMobileAppsBannerHeading);
            driver.switchTo().frame(frameWebBannerMessage);
            waitForSeconds(2);
            waitForElement(elmntWriteWebBannerMessage);
            mouseClick(elmntWriteWebBannerMessage);
            waitForSeconds(2);
            driver.switchTo().activeElement().clear();
            waitForSeconds(2);
            elmntWriteWebBannerMessage.click();
            waitForSeconds(2);
            driver.switchTo().activeElement().sendKeys(strBannerMssg.concat(strExecutionID));
            waitForSeconds(2);
            driver.switchTo().defaultContent();
            blresult = true;
        } catch (Exception e) {
            System.out.println("Failed To Enter Web Banner Heading Text Box >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean enterMobileAppsBannerHeading(String strHeading) {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntMobileAppsBannerHeading);
            waitForElement(elmntMobileAppsBannerHeading);
            jsClick(elmntMobileAppsBannerHeading);
            waitForSeconds(2);
//            waitForElement(elmntMobileAppsBannerHeading);
//            elmntMobileAppsBannerHeading.click();
//            waitForSeconds(2);
            driver.switchTo().activeElement().clear();
//            elmntMobileAppsBannerHeading.clear();
            waitForSeconds(2);
            waitForElement(elmntMobileAppsBannerHeading);
            jsClick(elmntMobileAppsBannerHeading);
            waitForSeconds(2);
            driver.switchTo().activeElement().sendKeys(strHeading.concat(strExecutionID));
//            elmntMobileAppsBannerHeading.sendKeys(strHeading.concat(strExecutionID));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = true;
        } catch (Exception e) {
            System.out.println("Failed To Enter Web Banner Heading Text Box >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyWebBannerHeading(String strHeading) {
        boolean blresult = false;
        try {
            String strdata = TestDataUtil.getValue(strHeading).concat(strExecutionID);
            System.out.println("strdata ::::: " + strdata);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntBannerHeading = waitForElement(By.xpath(elmntVerifyWebBannerHeading.replaceAll("<<REPLACEMENT>>", strdata)));
            blresult = verifyElement(elmntBannerHeading);
        } catch (Exception e) {
            System.out.println("Failed To verify Web Banner Heading >>> :: ");
            e.printStackTrace();
            // DIAGNOSTIC: report where (if anywhere) the heading text is rendered, to correct the locator.
            try {
                Object where = ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                        "var t=arguments[0];return location.href+' :: '+Array.from(document.querySelectorAll('*'))"
                                + ".filter(e=>e.children.length==0&&e.textContent.indexOf(t)>=0)"
                                + ".map(e=>e.tagName+'.'+e.className+' visible='+!!e.offsetParent).join(' || ');",
                        TestDataUtil.getValue(strHeading).concat(strExecutionID));
                System.out.println("WEB BANNER DIAG >>> " + where);
            } catch (Exception ignored) {
            }
        }
        return blresult;
    }

    public boolean verifyWebBannerMessage(String strHeading) {
        boolean blresult = false;
        try {
            String strdata = TestDataUtil.getValue(strHeading).concat(strExecutionID);
            System.out.println("strdata ::::: " + strdata);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntBannerHeading = waitForElement(By.xpath(elmntVerifyWebBannerMessage.replaceAll("<<REPLACEMENT>>", strdata)));
            blresult = verifyElement(elmntBannerHeading);
        } catch (Exception e) {
            System.out.println("Failed To verify Web Banner Heading >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyWebBannerMessageNotDisplayed(String strHeading) {
        boolean blresult = false;
        try {
            String strdata = TestDataUtil.getValue(strHeading).concat(strExecutionID);
            System.out.println("strdata ::::: " + strdata);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            WebElement elmntBannerHeading = waitForElement(By.xpath(elmntVerifyWebBannerMessage.replaceAll("<<REPLACEMENT>>", strdata)));
//            System.out.println(">>>>>>>>>elmntBannerHeading"+elmntBannerHeading);
            boolean data = verifyElement(By.xpath(elmntVerifyWebBannerMessage.replaceAll("<<REPLACEMENT>>", strdata)));
            if (data == true) {
                blresult = false;
            }
            if (data == false) {
                blresult = true;
            }
        } catch (Exception e) {
            System.out.println("Failed To verify Web Banner Heading >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyWebBannerMessageDisplayed(String strHeading) {
        boolean blresult = false;
        try {
            String strdata = TestDataUtil.getValue(strHeading).concat(strExecutionID);
            System.out.println("strdata ::::: " + strdata);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntBannerHeading = waitForElement(By.xpath(elmntVerifyWebBannerMessage.replaceAll("<<REPLACEMENT>>", strdata)));
            System.out.println(">>>>>>>>>elmntBannerHeading" + elmntBannerHeading);
            if (isElementDisplayed(elmntBannerHeading)) {
                blresult = true;
            } else {
                verifyElement(elmntBannerHeading);
                blresult = false;
            }
        } catch (Exception e) {
            System.out.println("Failed To verify Web Banner Heading >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean clickPatientMobileAppsBannerMessageYesRadioBtn() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntEnableMobileAppsBannerMessage);
            jsScrollUp();
            waitForElement(elmntEnableMobileAppsBannerMessage);
            waitForSeconds(3);
            jsClick(elmntEnableMobileAppsBannerMessage);
//            takeScreenshot(driver);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = true;
        } catch (Exception e) {
            System.out.println("Failed To click Patient Web Banner Message Yes Radio Button >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean clickPatientWebBannerMessageNoRadioBtn() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement radio = webBannerRadio("No");
            jsScrollIntoView(radio);
            jsClick(radio);
            takeScreenshot(driver);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = true;
        } catch (Exception e) {
            System.out.println("Failed To click Patient Web Banner Message Yes Radio Button >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyWebBannerHeadingNotDisplayed(String strHeading) {
        boolean blresult = false;
        try {
            String strdata = TestDataUtil.getValue(strHeading).concat(strExecutionID);
            System.out.println("strdata ::::: " + strdata);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            boolean data = verifyElement(By.xpath(elmntVerifyWebBannerHeading.replaceAll("<<REPLACEMENT>>", strdata)));
            if (data == true) {
                blresult = false;
            }
            if (data == false) {
                blresult = true;
            }

        } catch (Exception e) {
            System.out.println("Failed To verify Web Banner Heading >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean clickHealthCentreDropDown() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(elmntSelectHealthCentre);
            jsClick(elmntSelectHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = true;
        } catch (Exception e) {
            System.out.println("Failed select a Health centre Dropdown");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean selectHealthCentre(String strHealthCentre) {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntSelectHealthCentre);
            waitForSeconds(3);
            jsScrollIntoView(elmntSelectHealthCentre);
            waitForSeconds(2);
            waitForElementClickable(elmntSelectHealthCentre);
            String strCentre = TestDataUtil.getValue(strHealthCentre);
            // LIVE-OBSERVED (19-Dec-2026, feature 08 S5): the first click did not always open the dropdown, so the
            // option never appeared. Skip when already selected; otherwise open it up to 3 times.
            if (elmntSelectHealthCentre.getText().trim().equalsIgnoreCase(strCentre.trim())) {
                System.out.println(">>> Appointment Message health centre already selected :: " + strCentre);
                return true;
            }
            String strOptionXpath = "//mat-option[normalize-space(.)=" + apcLiteral(strCentre.trim()) + "] | "
                    + strHealthCentreLocation.replaceAll("<<REPLACEMENT>>", strCentre);
            By byOption = By.xpath(strOptionXpath);
            WebElement elmntHealthCentreLocation = null;
            for (int attempt = 1; attempt <= 3 && elmntHealthCentreLocation == null; attempt++) {
                if (attempt == 1) {
                    click(elmntSelectHealthCentre);
                } else {
                    jsClick(elmntSelectHealthCentre);
                }
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                elmntHealthCentreLocation = apcFindVisible(strOptionXpath, 8);
                System.out.println(">>> Appointment Message health centre option attempt " + attempt + " :: shown=" + (elmntHealthCentreLocation != null));
            }
            if (elmntHealthCentreLocation == null) {
                elmntHealthCentreLocation = waitForElement(byOption);
            }
            click(elmntHealthCentreLocation);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = true;
        } catch (Exception e) {
            System.out.println("Failed select a Health centre");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean clickUpdateButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntUpdate);
            waitForElementClickable(elmntUpdate);
            click(elmntUpdate);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = true;
        } catch (Exception e) {
            System.out.println("Failed to click Update Button >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }


    /* =====================================================================================
     * PP-APC-06.03 / 06.04 / 06.07 / 06.08 / 06.09 additions.
     * ===================================================================================== */

    protected static String apcLc(String strExpression) {
        return "translate(" + strExpression + ",'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";
    }

    protected static String apcLiteral(String strValue) {
        if (!strValue.contains("'")) {
            return "'" + strValue + "'";
        }
        return "concat('" + strValue.replace("'", "',\"'\",'") + "')";
    }

    protected WebElement apcFindVisible(String strXpath, int inSeconds) {
        long lnEnd = System.currentTimeMillis() + inSeconds * 1000L;
        do {
            try {
                for (WebElement element : driver.findElements(By.xpath(strXpath))) {
                    if (element.isDisplayed()) {
                        return element;
                    }
                }
            } catch (Exception e) {
                // stale element - retry
            }
            waitForSeconds(1);
        } while (System.currentTimeMillis() < lnEnd);
        return null;
    }

    /** Patient Portal (Mobile Apps) banner radio: Yes = 7th label after the easyBookingBanner group, No = 8th (Web uses 4th/5th). */
    protected WebElement apcMobileBannerRadio(String strYesNo) {
        int inIndex = strYesNo.trim().equalsIgnoreCase("yes") ? 7 : 8;
        WebElement byIndex = apcFindVisible("(//mat-radio-group[@formcontrolname='easyBookingBanner']//following::label)[" + inIndex + "]", 10);
        if (byIndex != null && byIndex.getText().trim().equalsIgnoreCase(strYesNo.trim())) {
            return byIndex;
        }
        /* Fallback: the radio group that follows the 'Mobile' banner heading text. */
        return apcFindVisible("(//*[contains(" + apcLc("normalize-space(text())") + ",'mobile')])[1]/following::mat-radio-group[1]//label["
                + apcLc("normalize-space(.)") + "=" + apcLiteral(strYesNo.trim().toLowerCase()) + "]", 10);
    }

    /** Selects the health centre and sets the Patient Portal (Mobile Apps) banner to Yes or No. */
    public boolean setMobileAppsBannerAPC(String strHealthCentre, String strYesNo) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (!selectHealthCentre(strHealthCentre)) {
                return false;
            }
            WebElement radio = apcMobileBannerRadio(strYesNo);
            jsScrollIntoView(radio);
            jsClick(radio);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to set the Mobile Apps banner >>> :: " + strYesNo);
            e.printStackTrace();
        }
        return blResult;
    }

    /** Saves the Appointment Message form and waits for the success message when one is shown. */
    public boolean saveAppointmentMessageAPC() {
        boolean blResult = clickUpdateButton();
        WebElement message = apcFindVisible("//*[contains(" + apcLc("normalize-space(.)") + ",'success')][not(*)]", 15);
        System.out.println(">>> APC appointment message saved, success message shown :: " + (message != null));
        return blResult;
    }

    /** Re-opens the health centre and checks the saved Mobile Apps banner state (and heading when Yes). */
    public boolean verifyMobileAppsBannerSavedAPC(String strHealthCentre, String strYesNo, String strHeading) {
        boolean blResult = false;
        try {
            refreshPage();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // LIVE-OBSERVED (19-Dec-2026, feature 08 S5): after the refresh the page is in view mode and the
            // health-centre select is only shown after Edit (as on first navigation).
            if (apcFindVisible("//mat-select[@formcontrolname='healthCenter']", 10) == null) {
                WebElement edit = apcFindVisible("//span[contains(text(),'Edit')]", 20);
                if (edit != null) {
                    jsScrollIntoView(edit);
                    jsClick(edit);
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
                    apcFindVisible("//mat-select[@formcontrolname='healthCenter']", 20);
                }
            }
            if (!selectHealthCentre(strHealthCentre)) {
                return false;
            }
            WebElement radio = apcMobileBannerRadio(strYesNo);
            if (radio == null) {
                // LIVE-OBSERVED (19-Dec-2026, run08d S5): health centre shown but the banner radios are not -
                // the page is still in view mode. Click Edit and look again.
                WebElement edit = apcFindVisible("//span[contains(text(),'Edit')]", 15);
                System.out.println(">>> Mobile Apps banner radios not shown, Edit button found :: " + (edit != null));
                if (edit != null) {
                    jsScrollIntoView(edit);
                    jsClick(edit);
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
                    selectHealthCentre(strHealthCentre);
                }
                radio = apcMobileBannerRadio(strYesNo);
            }
            if (radio == null) {
                takeScreenshot(driver);
                System.out.println(">>> Mobile Apps banner radio '" + strYesNo + "' not found");
                return false;
            }
            WebElement radioButton = radio.findElement(By.xpath("./ancestor::mat-radio-button[1]"));
            String strClass = String.valueOf(radioButton.getAttribute("class"));
            boolean blChecked = strClass.contains("checked");
            if (!blChecked) {
                for (WebElement input : radioButton.findElements(By.xpath(".//input"))) {
                    blChecked = input.isSelected();
                }
            }
            boolean blHeading = true;
            if (strYesNo.trim().equalsIgnoreCase("yes") && strHeading != null && !strHeading.trim().isEmpty()) {
                String strExpected = TestDataUtil.getValue(strHeading).concat(strExecutionID);
                blHeading = strExpected.equals(elmntMobileAppsBannerHeading.getAttribute("value"));
            }
            System.out.println(">>> APC mobile banner '" + strYesNo + "' saved :: " + blChecked + " | heading :: " + blHeading);
            blResult = blChecked && blHeading;
        } catch (Exception e) {
            System.out.println("Failed to verify the Mobile Apps banner >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Fills a field inside an Appointment Message section, e.g. section 'General Instructions for Appointment booking',
     * field 'Enrolment Question'. The value is saved with the execution id appended (as the other banner fields are).
     */
    public boolean setSectionFieldAPC(String strSection, String strField, String strValue) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String strSectionCondition = "contains(" + apcLc("normalize-space(.)") + "," + apcLiteral(strSection.toLowerCase().trim()) + ")";
            String strFieldCondition = "contains(" + apcLc("normalize-space(.)") + "," + apcLiteral(strField.toLowerCase().trim()) + ")";
            // LIVE-OBSERVED (19/12/26, feature 08 S7 runs re/re2): the first element holding the section name lies above
            // the Easy Booking sections, so every section 'Message' resolved to the web banner heading input
            // (WebAppointmentBannerHeading) and the section messages were never set. Use the last visible match.
            String strSectionLeaves = "//*[" + strSectionCondition + "][not(*[" + strSectionCondition + "])]";
            int inSectionIndex = 1;
            java.util.List<WebElement> lstSectionLeaves = driver.findElements(By.xpath(strSectionLeaves));
            for (int i = lstSectionLeaves.size() - 1; i >= 0; i--) {
                if (lstSectionLeaves.get(i).isDisplayed()) {
                    inSectionIndex = i + 1;
                    break;
                }
            }
            System.out.println(">>> APC section '" + strSection + "' matches :: " + lstSectionLeaves.size() + " | using match #" + inSectionIndex);
            String strSectionXpath = "(" + strSectionLeaves + ")[" + inSectionIndex + "]";
            String strFieldLabel = "(" + strSectionXpath + "/following::*[" + strFieldCondition + "][not(*[" + strFieldCondition + "])])[1]";
            String strFieldXpath = strFieldLabel + "/following::*[self::input[not(@type='radio') and not(@type='checkbox') and not(@type='hidden')]"
                    + " or self::textarea or @contenteditable='true' or self::iframe][1]";
            WebElement field = apcFindVisible(strFieldXpath, 20);
            if (field == null) {
                /* Section heading not found as a separate element - use the field label alone. */
                field = apcFindVisible("(//*[" + strFieldCondition + "][not(*[" + strFieldCondition + "])])[1]/following::*[self::input[not(@type='radio')"
                        + " and not(@type='checkbox') and not(@type='hidden')] or self::textarea or @contenteditable='true' or self::iframe][1]", 10);
            }
            String strFieldControl = String.valueOf(field.getAttribute("formcontrolname"));
            if (strFieldControl.contains("BannerHeading") && !strSection.toLowerCase().contains("banner")
                    && strField.toLowerCase().contains("message")) {
                // LIVE-OBSERVED (20/12/26, feature 08 S7 re3): the section message is a rich-text editor without a
                // 'Message' label, so the label search ran on to the web banner heading. Use the first editor after the section.
                WebElement editor = apcFindVisible("(" + strSectionXpath + "/following::*[self::textarea or @contenteditable='true' or self::iframe][1])", 10);
                if (editor != null && !String.valueOf(editor.getAttribute("formcontrolname")).contains("BannerHeading")) {
                    System.out.println(">>> APC field for '" + strSection + " / " + strField + "' re-resolved to the section editor <" + editor.getTagName() + ">");
                    field = editor;
                    strFieldControl = String.valueOf(field.getAttribute("formcontrolname"));
                }
            }
            if (strFieldControl.contains("BannerHeading") && !strSection.toLowerCase().contains("banner")) {
                // The banner heading is never part of an Easy Booking section: do not overwrite it.
                takeScreenshot(driver);
                System.out.println(">>> APC field for '" + strSection + " / " + strField + "' resolved to the banner heading ("
                        + strFieldControl + "); not typing into it");
                return false;
            }
            jsScrollIntoView(field);
            try {
                Object html = ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                        "var e=arguments[0],out=e.outerHTML.substring(0,300);for(var i=0;i<4&&e.parentElement;i++){e=e.parentElement;"
                                + "out+=' <<'+e.tagName+'.'+e.className+'['+(e.getAttribute('formcontrolname')||'')+']';}return out;", field);
                System.out.println(">>> APC field DOM '" + strSection + " / " + strField + "' :: " + html);
            } catch (Exception eDom) {
                System.out.println(">>> APC field DOM not read :: " + eDom.getMessage());
            }
            String strText = TestDataUtil.getValue(strValue).concat(strExecutionID);
            if (field.getTagName().equalsIgnoreCase("iframe")) {
                driver.switchTo().frame(field);
                try {
                    // LIVE-OBSERVED (20/12/26, feature 08 S7 re4): the union picked <body> (document order) and the typed
                    // section messages never reached the patient page. Type into the ProseMirror editable and read it back.
                    java.util.List<WebElement> lstEditable = driver.findElements(By.xpath("//*[@contenteditable='true']"));
                    WebElement body = lstEditable.isEmpty() ? waitForElement(By.xpath("//body")) : lstEditable.get(0);
                    ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].focus();", body);
                    try {
                        body.click();
                    } catch (Exception eClick) {
                        System.out.println(">>> APC editor click not possible, focused through JS :: " + eClick.getMessage());
                    }
                    body.sendKeys(org.openqa.selenium.Keys.chord(org.openqa.selenium.Keys.CONTROL, "a"), org.openqa.selenium.Keys.DELETE);
                    body.sendKeys(strText);
                    waitForSeconds(1);
                    String strTyped = String.valueOf(((org.openqa.selenium.JavascriptExecutor) driver).executeScript("return arguments[0].innerText;", body));
                    if (!strTyped.contains(strText)) {
                        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                                "var e=arguments[0];e.focus();document.execCommand('selectAll',false,null);document.execCommand('insertText',false,arguments[1]);",
                                body, strText);
                        waitForSeconds(1);
                        strTyped = String.valueOf(((org.openqa.selenium.JavascriptExecutor) driver).executeScript("return arguments[0].innerText;", body));
                    }
                    System.out.println(">>> APC editor <" + body.getTagName() + " contenteditable=" + !lstEditable.isEmpty() + "> now holds :: " + strTyped.trim());
                } finally {
                    driver.switchTo().defaultContent();
                }
            } else {
                // LIVE-OBSERVED (19-Dec-2026, feature 08 S7): scrollIntoView put the input under the sticky header
                // (click at y=14 intercepted). Centre it; focus it through JS if the click is still intercepted.
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", field);
                waitForSeconds(1);
                try {
                    field.click();
                } catch (org.openqa.selenium.ElementClickInterceptedException eIntercepted) {
                    ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].focus();", field);
                }
                field.sendKeys(org.openqa.selenium.Keys.chord(org.openqa.selenium.Keys.CONTROL, "a"), org.openqa.selenium.Keys.DELETE);
                field.sendKeys(strText);
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            System.out.println(">>> APC appointment message '" + strSection + " / " + strField + "' set to :: " + strText + " (field <" + field.getTagName() + ">)");
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to set the appointment message field >>> :: " + strSection + " / " + strField);
            e.printStackTrace();
        }
        return blResult;
    }
}
