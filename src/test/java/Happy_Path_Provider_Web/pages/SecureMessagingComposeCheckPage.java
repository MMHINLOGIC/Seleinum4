package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import cap.utilities.TestDataUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.ArrayList;
import java.util.List;

/**
 * Page object for the PP-MSG (MSG group) cross-portal checks that follow a provider configuration change:
 *
 * - Compose (provider portal and patient portal share the same Angular form: mat-select
 *   formcontrolname healthCenter / location / serviceName) - which Secure Messaging services are
 *   offered for a health centre + location, and the cost / terms shown for a chargeable service
 *   (PP-MSG-05.02, 05.09, 05.11, 05.12).
 * - Patient Request New Script (RRP) while the provider is out of office with "Do not allow patient
 *   to request RRP" (PP-MSG-04.05).
 *
 * Locators are convention-based (no live UI was available while scripting): the formcontrolname values
 * mirror the verified patient MessagesPage / RepeatPrescription locators; options are read from the
 * mat-option overlay; text matching is case-insensitive where the label wording is not certain.
 */
public class SecureMessagingComposeCheckPage extends BasePage {
    public SecureMessagingComposeCheckPage(WebDriver driver) {
        super(driver);
    }

    protected static final String CC_LOWER_DOT = "translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    protected String elmntComposeSelect = "(//mat-select[@formcontrolname='<<REPLACEMENT>>'])[1]";

    protected String elmntComposeOption = "(//mat-option[contains(normalize-space(.),'<<REPLACEMENT>>')])[1]";

    protected String elmntAllOptions = "//mat-option";

    protected String elmntRrpLocationSelect = "(//mat-select[@formcontrolname='Location'])[1]";

    protected String elmntRrpDoctorSelect = "(//mat-select[@formcontrolname='SelectedDoctor'])[1]";

    protected String elmntRrpSubmit = "(//div[text()='Submit'] | //button[contains(" + CC_LOWER_DOT + ",'submit')])[1]";

    /** Closes an open mat-select overlay. */
    private void closeOverlay() {
        try {
            new Actions(driver).sendKeys(Keys.ESCAPE).perform();
            waitForElementDisappear(driver, By.xpath(elmntAllOptions));
        } catch (Exception e) {
            System.out.println("Overlay already closed >>> ::");
        }
    }

    /** Selects an option of a compose mat-select (formcontrolname) by its visible text. */
    public boolean selectComposeOption(String strFormControlName, String strValue) {
        boolean blResult = false;
        try {
            String strOption = TestDataUtil.getValue(strValue);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement select = waitForElement(By.xpath(elmntComposeSelect.replace("<<REPLACEMENT>>", strFormControlName)), 30);
            jsScrollIntoView(select);
            jsClick(select);
            WebElement option = waitForElement(By.xpath(elmntComposeOption.replace("<<REPLACEMENT>>", strOption)));
            jsScrollIntoView(option);
            jsClick(option);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
            System.out.println("Compose '" + strFormControlName + "' selected >>> :: " + strOption);
        } catch (Exception e) {
            System.out.println("Failed to select the compose option >>> :: " + strFormControlName + " = " + strValue);
            e.printStackTrace();
            closeOverlay();
        }
        return blResult;
    }

    /** Reads every option offered by a compose mat-select (formcontrolname). */
    public List<String> getComposeOptions(String strFormControlName) {
        List<String> lstOptions = new ArrayList<>();
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement select = waitForElement(By.xpath(elmntComposeSelect.replace("<<REPLACEMENT>>", strFormControlName)), 30);
            jsScrollIntoView(select);
            jsClick(select);
            try {
                waitForElement(By.xpath("(" + elmntAllOptions + ")[1]"));
            } catch (Exception noOptions) {
                System.out.println("No options offered for >>> :: " + strFormControlName);
            }
            for (WebElement option : driver.findElements(By.xpath(elmntAllOptions))) {
                lstOptions.add(option.getText().trim());
            }
            takeScreenshot(driver);
            closeOverlay();
        } catch (Exception e) {
            System.out.println("Failed to read the compose options >>> :: " + strFormControlName);
            e.printStackTrace();
        }
        System.out.println("Compose '" + strFormControlName + "' options >>> :: " + lstOptions);
        return lstOptions;
    }

    private boolean containsOption(List<String> lstOptions, String strExpected) {
        for (String strOption : lstOptions) {
            if (strOption.toLowerCase().contains(strExpected.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Selects health centre (optional, empty to skip) and location on the opened Compose page, then verifies
     * whether the service is offered in the Service Name list.
     */
    public boolean verifyComposeServiceOffered(String strHealthCentre, String strLocation, String strServiceName, boolean blExpectedOffered) {
        boolean blResult = false;
        try {
            boolean blSelected = true;
            if (strHealthCentre != null && !strHealthCentre.trim().isEmpty()) {
                blSelected = selectComposeOption("healthCenter", strHealthCentre);
            }
            if (strLocation != null && !strLocation.trim().isEmpty()) {
                blSelected = selectComposeOption("location", strLocation) && blSelected;
            }
            List<String> lstServices = getComposeOptions("serviceName");
            boolean blOffered = containsOption(lstServices, strServiceName);
            blResult = blSelected && (blOffered == blExpectedOffered);
            System.out.println("Compose service '" + strServiceName + "' offered >>> :: " + blOffered + " (expected " + blExpectedOffered + ")");
        } catch (Exception e) {
            System.out.println("Failed to verify the compose service list >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Verifies whether the service is offered without re-selecting health centre / location. */
    public boolean verifyComposeServiceOfferedForCurrentSelection(String strServiceName, boolean blExpectedOffered) {
        List<String> lstServices = getComposeOptions("serviceName");
        boolean blOffered = containsOption(lstServices, strServiceName);
        System.out.println("Compose service '" + strServiceName + "' offered >>> :: " + blOffered + " (expected " + blExpectedOffered + ")");
        return blOffered == blExpectedOffered;
    }

    /** Selects the chargeable service on Compose and verifies its cost and terms and conditions are shown to the patient. */
    public boolean verifyChargeableServiceCostAndTermsShown(String strServiceName, String strCost, String strTerms) {
        boolean blResult = false;
        try {
            String strCostValue = TestDataUtil.getValue(strCost);
            String strTermsValue = TestDataUtil.getValue(strTerms);
            blResult = selectComposeOption("serviceName", strServiceName);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String strPageText = driver.findElement(By.tagName("body")).getText();
            boolean blCostShown = strPageText.contains(strCostValue);
            boolean blTermsShown = strPageText.contains(strTermsValue);
            if (!blTermsShown) {
                List<WebElement> lstTermsLink = driver.findElements(By.xpath("(//*[self::a or self::span or self::button][contains(" + CC_LOWER_DOT + ",'terms')])[1]"));
                if (!lstTermsLink.isEmpty()) {
                    jsClick(lstTermsLink.get(0));
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
                    blTermsShown = driver.findElement(By.tagName("body")).getText().contains(strTermsValue);
                }
            }
            takeScreenshot(driver);
            System.out.println("Chargeable service cost shown >>> :: " + blCostShown + " ; terms shown >>> :: " + blTermsShown);
            blResult = blResult && blCostShown && blTermsShown;
        } catch (Exception e) {
            System.out.println("Failed to verify the chargeable service cost and terms >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Patient Request New Script: selects the location and the (out of office) provider. */
    public boolean selectRrpLocationAndProvider(String strDetails) {
        boolean blResult = false;
        try {
            List<String> lstDetails = TestDataUtil.getListOfValue(strDetails);
            String strLocation = TestDataUtil.getValue(lstDetails.get(0));
            String strDoctor = TestDataUtil.getValue(lstDetails.get(1));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement location = waitForElement(By.xpath(elmntRrpLocationSelect), 30);
            jsClick(location);
            jsClick(waitForElement(By.xpath(elmntComposeOption.replace("<<REPLACEMENT>>", strLocation))));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement doctor = waitForElement(By.xpath(elmntRrpDoctorSelect), 30);
            jsClick(doctor);
            jsClick(waitForElement(By.xpath(elmntComposeOption.replace("<<REPLACEMENT>>", strDoctor))));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            takeScreenshot(driver);
            blResult = true;
            System.out.println("RRP location / provider selected >>> :: " + strLocation + " / " + strDoctor);
        } catch (Exception e) {
            System.out.println("Failed to select the RRP location and provider >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies the RRP request is blocked for the out of office provider: the out of office notice is shown
     * and the request cannot be submitted (Submit absent or disabled).
     */
    public boolean verifyRrpBlockedByOutOfOffice(String strNotice) {
        boolean blResult = false;
        try {
            String strExpected = TestDataUtil.getValue(strNotice).toLowerCase();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement notice = waitForElement(By.xpath("(//*[text()[contains(" + CC_LOWER_DOT + ",'" + strExpected + "')]])[1]"), 30);
            boolean blNoticeShown = verifyElement(notice);
            takeScreenshot(driver);
            // Dismiss a modal notice (OK) so the form state can be read.
            List<WebElement> lstOk = driver.findElements(By.xpath("(//mat-dialog-container//button | //span[normalize-space(text())='OK'])[1]"));
            if (!lstOk.isEmpty() && lstOk.get(0).isDisplayed()) {
                jsClick(lstOk.get(0));
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
            List<WebElement> lstSubmit = driver.findElements(By.xpath(elmntRrpSubmit));
            boolean blSubmitBlocked = lstSubmit.isEmpty() || !lstSubmit.get(0).isDisplayed();
            if (!blSubmitBlocked) {
                WebElement submit = lstSubmit.get(0);
                List<WebElement> lstButton = submit.findElements(By.xpath("ancestor-or-self::button[1]"));
                WebElement button = lstButton.isEmpty() ? submit : lstButton.get(0);
                blSubmitBlocked = !button.isEnabled() || button.getAttribute("disabled") != null
                        || "true".equalsIgnoreCase(button.getAttribute("aria-disabled"));
            }
            System.out.println("RRP out of office notice shown >>> :: " + blNoticeShown + " ; submit blocked >>> :: " + blSubmitBlocked);
            blResult = blNoticeShown && blSubmitBlocked;
        } catch (Exception e) {
            System.out.println("Failed to verify the RRP out of office block >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }
}
