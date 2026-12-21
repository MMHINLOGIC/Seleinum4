package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class AlternativeProviderPage extends BasePage {
    public AlternativeProviderPage(WebDriver driver) {
        super(driver);
    }

    @FindAll({
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome,')]//span[contains(text(),' Timprefer!')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Gp2White')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Barry')]")
    })
    protected WebElement txtProviderPortalWelcomePage;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Dashboard')]")
    protected WebElement elmntDashboard;

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    @FindBy(xpath = "//span[contains(text(),'Setup Modules')]")
    protected WebElement elmtSetupModules;

    @FindBy (how = How.XPATH, using = "//span[text()='Appointments']")
    protected WebElement elmntAppointments;

    @FindBy(xpath = "//span[text()='Alternative Appointment Providers']")
    protected WebElement elmtAlternativeAppointmentProvider;

    @FindBy(xpath = "//span[contains(text(),'Appointment Reasons')]")
    protected WebElement elmtAppointmentReasons;

    @FindBy(xpath = "//span[contains(text(),'Pre Screening Questionnaire')]")
    protected WebElement elmtPreScreeningQuestionnaire;

    @FindBy(xpath = "//h1[text()='Alternative Appointment Providers']")
    protected WebElement elmtAlternativeAppointmentProviderHeader;

    @FindBy(xpath = "//h1[contains(text(),'Appointment Reasons')] ")
    protected WebElement elmtAppointmentReasonHeader;

    @FindBy(xpath = "//h1[contains(text(),'Pre Screening Questionnaire')] ")
    protected WebElement elmtPreScreeningQuestionnaireHeader;

    @FindBy(xpath = "//mat-select[@role='combobox']")
    protected WebElement elmtHealthcentre;

    @FindBy(xpath = "(//mat-select[@role='combobox'])[1]")
    protected WebElement elmtAppointmentReasonHealthcentre;

    protected String elmntHealthCentreDrop = new StringBuilder().append("(//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')])[2]").toString();

    protected String elmntAppointmentReasonHealthCentreDrop = new StringBuilder().append("(//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')])[1]").toString();

    @FindBy(xpath = "//a[text()='EDIT']")
    protected WebElement elmtEditButton;

    @FindBy(xpath = "(//img[@mattooltip='Edit'])[1]")
    protected WebElement verifyEditButton;

    @FindBy(xpath = "(//img[@mattooltip='Delete'])[1]")
    protected WebElement verifyDeleteButton;

    @FindBy(xpath = " //span[contains(text(),'CANCEL')]")
    protected WebElement verifycancelButton;

    @FindBy(xpath = "//span[contains(text(),'Save')]")
    protected WebElement verifysaveButton;

    @FindBy(xpath = "//h3[contains(text(),'Alternative Appointment Provider Details')]")
    protected WebElement verifyheader;

    @FindBy(xpath = "(//span[contains(text(),'Edit')])[2]")
    protected WebElement elmtEdit;

    @FindBy(xpath = "//div[contains(text(),'Enable Alternative Appointment Provider')]")
    protected WebElement verifyAlternativeAppointmentProvider;

    @FindBy(xpath = "(//mat-radio-group[@formcontrolname='AlternativeProiderIsEnable']//following::label)[1]")
    protected WebElement elmntAlternativeProiderIsEnable;
    @FindBy(xpath = "(//mat-radio-group[@formcontrolname='AlternativeProiderIsEnable']//following::label)[2]")
    protected WebElement elmntAlternativeProiderIsDisable;

    @FindBy(xpath = "//span[contains(text(),'Save')]")
    protected WebElement verifySaveButton;

    @FindBy(xpath = "//span[contains(text(),'Save')]")
    protected WebElement clickSaveButton;

    @FindBy(xpath = "//button[text()=' Back ']")
    protected WebElement verifyBackButton;

    @FindBy(xpath = "//p[text()='Name : CareHQ']")
    protected WebElement verifyName;




    @FindBy(xpath = "//p[text()='Changes saved successfully']")
    protected WebElement clickChangessavedsuccessfully;

    public boolean clickAlternativeAppointmentProviders() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntDashboard);
            waitForElement(elmntDashboard);
            click(elmntDashboard);
            waitForSeconds(3);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            jsScrollIntoView(elmtSetupModules);
            waitForSeconds(2);
            waitForElementClickable(elmtSetupModules);
            jsClick(elmtSetupModules);
            jsScrollIntoView(elmtAlternativeAppointmentProvider);
            verifyElement(elmtAlternativeAppointmentProvider);
            click(elmtAlternativeAppointmentProvider);
            // Feature 05 (18/12/26): the header can render a few seconds after the menu click; wait for it and
            // click the menu item once more if the page did not open.
            By byHeader = By.xpath("//h1[normalize-space()='Alternative Appointment Providers']");
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = waitForElementToAppear(driver, byHeader, 20);
            if (!blResult) {
                System.out.println(">>> Alternative Appointment Providers page not open, clicking the menu again");
                jsScrollIntoView(elmtAlternativeAppointmentProvider);
                jsClick(elmtAlternativeAppointmentProvider);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                blResult = waitForElementToAppear(driver, byHeader, 30);
            }
        } catch (Exception e) {
            System.out.println("Failed to click Secure Messages >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // Feature 06 (18/12/26): the first element matching the locator that is really on screen (collapsed side-menu
    // items still report isDisplayed() = true, so use the browser's own visibility check and a non-zero height).
    private WebElement getShown(By by) {
        try {
            for (WebElement elmnt : driver.findElements(by)) {
                Object objShown = ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                        "var e=arguments[0], r=e.getBoundingClientRect();"
                                + "var v = e.checkVisibility ? e.checkVisibility({checkOpacity:true, checkVisibilityCSS:true}) : e.offsetParent !== null;"
                                + "return v && r.height > 0 && r.width > 0;", elmnt);
                if (Boolean.TRUE.equals(objShown)) {
                    return elmnt;
                }
            }
        } catch (Exception e) {
            // stale or detached element - treat as not shown
        }
        return null;
    }

    private boolean isShown(By by) {
        return getShown(by) != null;
    }

    private boolean waitUntilShown(By by, int inSeconds) {
        for (int i = 0; i < inSeconds * 2; i++) {
            if (isShown(by)) {
                return true;
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        return isShown(by);
    }

    private void clickShown(By by) {
        WebElement elmnt = getShown(by);
        if (elmnt != null) {
            jsScrollIntoView(elmnt);
            jsClick(elmnt);
        }
    }

    public boolean clickAppointmentReason() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntDashboard);
//            waitForElement(elmntDashboard);
            click(elmntDashboard);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            // Feature 06 (18/12/26): the Setup Modules / Appointments menus are toggles - clicking one that is
            // already open closes it and hides "Appointment Reasons". Expand only what is not visible, then wait
            // for the page header; up to 3 attempts.
            By bySetupModules = By.xpath("//span[contains(text(),'Setup Modules')]");
            By byAppointments = By.xpath("//span[text()='Appointments']");
            By byMenuItem = By.xpath("//span[contains(text(),'Appointment Reasons')]");
            By byHeader = By.xpath("//h1[contains(normalize-space(),'Appointment Reasons')]");
            for (int attempt = 1; attempt <= 3 && !blResult; attempt++) {
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                if (!isShown(byMenuItem)) {
                    if (!isShown(byAppointments)) {
                        clickShown(bySetupModules);
                        waitUntilShown(byAppointments, 5);
                    }
                    if (isShown(byAppointments)) {
                        clickShown(byAppointments);
                        if (!waitUntilShown(byMenuItem, 5)) {
                            // the Appointments group may have been open already and the click closed it
                            clickShown(byAppointments);
                            waitUntilShown(byMenuItem, 5);
                        }
                    }
                }
                System.out.println(">>> Appointment Reasons navigation attempt " + attempt + " :: Setup Modules shown="
                        + isShown(bySetupModules) + ", Appointments shown=" + isShown(byAppointments)
                        + ", Appointment Reasons shown=" + isShown(byMenuItem));
                if (!isShown(byMenuItem)) {
                    System.out.println(">>> Appointment Reasons menu item not shown on attempt " + attempt);
                    continue;
                }
                clickShown(byMenuItem);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                blResult = waitForElementToAppear(driver, byHeader, 20);
                if (!blResult) {
                    System.out.println(">>> Appointment Reasons page not open on attempt " + attempt);
                }
            }
        } catch (Exception e) {
            System.out.println("Failed to click Secure Messages >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }
    public boolean clickPreScreeningQuestionnaire() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntDashboard);
//            waitForElement(elmntDashboard);
            click(elmntDashboard);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            jsScrollIntoView(elmtSetupModules);
            waitForSeconds(2);
            waitForElementClickable(elmtSetupModules);
            jsClick(elmtSetupModules);
            waitForElement(elmntAppointments);
            jsClick(elmntAppointments);
            jsScrollIntoView(elmtPreScreeningQuestionnaire);
            verifyElement(elmtPreScreeningQuestionnaire);
            jsClick(elmtPreScreeningQuestionnaire);
            jsScrollIntoView(elmtPreScreeningQuestionnaireHeader);
            blResult = verifyElement(elmtPreScreeningQuestionnaireHeader);
        } catch (Exception e) {
            System.out.println("Failed to click Secure Messages >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }



    public boolean clickHealthCenterLocation(String Strdata) {
        boolean blresult = false;
        try {
            waitForSeconds(3);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            waitForElement(elmtHealthcentre);
            mouseClick(elmtHealthcentre);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntHealthCentreDrop.replace("<<REPLACEMENT>>", Strdata)));
            System.out.printf("elmntEntriesFromHealthCentre"+elmntEntriesFromHealthCentre);
            jsClick(elmntEntriesFromHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult =verifyElement(elmtHealthcentre);
        } catch (Exception e) {
            System.out.println("Failed to click Health Center Location >>> :: ");
            e.printStackTrace();

        }
        return blresult;
    }

    public boolean clickAppointmentReasonHealthCenterLocation(String Strdata) {
        boolean blresult = false;
        try {
            waitForElement(elmtAppointmentReasonHealthcentre);
            jsClick(elmtAppointmentReasonHealthcentre);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntAppointmentReasonHealthCentreDrop.replace("<<REPLACEMENT>>", Strdata)));
            System.out.printf("elmntEntriesFromHealthCentre"+elmntEntriesFromHealthCentre);
            jsClick(elmntEntriesFromHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult =verifyElement(elmtAppointmentReasonHealthcentre);
        } catch (Exception e) {
            System.out.println("Failed to click Health Center Location >>> :: ");
            e.printStackTrace();

        }
        return blresult;
    }


    public boolean clickEditButton() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmtEditButton);
            click(elmtEditButton);
            waitForElement(verifyheader);
            blResult = verifyElement(verifyheader);
            waitForElement(elmtEdit);
            blResult=verifyElement(elmtEdit);
            click(elmtEdit);
            waitForElement(verifyheader);
            blResult=verifyElement(verifyheader);
        } catch (Exception e) {
            System.out.println("Failed to click Secure Messages >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyAllElements() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(verifyEditButton);
            click(verifyEditButton);
            waitForElement(verifyDeleteButton);
            blResult = verifyElement(verifyDeleteButton);
            waitForElement(verifycancelButton);
            blResult=verifyElement(verifycancelButton);
            waitForElement(verifysaveButton);
            blResult=verifyElement(verifysaveButton);
        } catch (Exception e) {
            System.out.println("Failed to click Secure Messages >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean ClickYesButton() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(verifyAlternativeAppointmentProvider);
            verifyElement(verifyAlternativeAppointmentProvider);
            waitForElement(verifyName);
            verifyElement(verifyName);
            waitForElement(elmntAlternativeProiderIsEnable);
            jsClick(elmntAlternativeProiderIsEnable);
            waitForElement(verifyBackButton);
            blResult=verifyElement(verifyBackButton);
            waitForElement(verifySaveButton);
            blResult = verifyElement(verifySaveButton);
            waitForElement(clickSaveButton);
            blResult=verifyElement(clickSaveButton);
        } catch (Exception e) {
            System.out.println("Failed to click Secure Messages >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }
    public boolean ClickNoButton() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(verifyAlternativeAppointmentProvider);
            verifyElement(verifyAlternativeAppointmentProvider);
            waitForElement(verifyName);
            verifyElement(verifyName);
            waitForElement(elmntAlternativeProiderIsDisable);
            click(elmntAlternativeProiderIsDisable);
            waitForElement(verifyBackButton);
            blResult=verifyElement(verifyBackButton);
            waitForElement(verifySaveButton);
            blResult = verifyElement(verifySaveButton);
            waitForElement(clickSaveButton);
            blResult=verifyElement(clickSaveButton);
        } catch (Exception e) {
            System.out.println("Failed to click Secure Messages >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean ClickSaveButton() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(clickSaveButton);
            click(clickSaveButton);
            waitForElement(clickChangessavedsuccessfully);
            blResult=verifyElement(clickChangessavedsuccessfully);
        } catch (Exception e) {
            System.out.println("Failed to click Secure Messages >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-APC-09.01 (batch apc09): verifies the patient is redirected off the MMH patient
     * portal to the external alternative (CareHQ) practice booking page after accepting the
     * alternative-provider consent form. The consent YES click is performed by the existing
     * patient binding (AppointmentsPage.verifyAlternativeProvider); this method then asserts
     * that the focused window's URL no longer contains the patient portal host
     * (mirrors the same-window getCurrentUrl() convention used by that method).
     * Convention-based locator/expectation pending live certification.
     */
    public boolean verifyPatientRedirectedToExternalProvider(String strPortalUrl) {
        boolean blResult = false;
        try {
            String strPortalHost = strPortalUrl.trim();
            int intProtocolIndex = strPortalHost.indexOf("://");
            if (intProtocolIndex >= 0) {
                strPortalHost = strPortalHost.substring(intProtocolIndex + 3);
            }
            int intPathIndex = strPortalHost.indexOf('/');
            if (intPathIndex >= 0) {
                strPortalHost = strPortalHost.substring(0, intPathIndex);
            }
            int intPortIndex = strPortalHost.indexOf(':');
            if (intPortIndex >= 0) {
                strPortalHost = strPortalHost.substring(0, intPortIndex);
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            final String host = strPortalHost;
            // LIVE-OBSERVED: after consent the external booking page can open in
            // a NEW window while the original tab stays on the MMH portal, so the
            // redirect is proven if ANY open window leaves the portal host.
            blResult = wait.until(current -> {
                for (String handle : current.getWindowHandles()) {
                    current.switchTo().window(handle);
                    String url = current.getCurrentUrl();
                    if (url != null && !url.contains(host) && !url.equals("about:blank")
                            && !url.startsWith("data:")) {
                        return true;
                    }
                }
                return Boolean.FALSE;
            });
        } catch (Exception e) {
            System.out.println("Failed to verify patient redirect to external alternative provider >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }
}
