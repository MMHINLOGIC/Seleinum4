package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.List;

/**
 * Page object for the provider "Practice Directory" module.
 *
 * Owns PP-PRA-01.02 "Add new staff": add staff, enter details, languages and
 * locations, save, and confirm the new staff appears in the directory list.
 *
 * NAVIGATION NOTE: the "Setup Practice" entry and the Angular Material form
 * conventions below follow the verified pattern already used by
 * {@code ManageProvidersPage} (Setup Practice navigation) and
 * {@code SetupServicesPage} (Add-new form, mat-select dropdowns, Save button).
 * The specific "Practice Directory" submenu and "Add Staff" form-field
 * locators have NOT been certified against the live DOM: live discovery is
 * blocked by the two-step-verification login and the LIVE BOUNDARY that
 * prohibits creating staff during authoring. They remain execution-pending
 * and must be certified before a live run.
 */
public class PracticeDirectoryPage extends BasePage {

    public PracticeDirectoryPage(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Setup Practice')]")
    protected WebElement elmntSetupPracticeButton;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Practice Directory')]")
    protected WebElement elmntPracticeDirectoryButton;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Practice Directory')]")
    protected WebElement txtPracticeDirectoryHeader;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Add Staff')]")
    protected WebElement elmntAddStaffButton;

    // "Add staff" form fields (details). Angular Material conventions; unverified.
    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='firstName']")
    protected WebElement elmntFirstName;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='lastName']")
    protected WebElement elmntLastName;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='email']")
    protected WebElement elmntEmail;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='role']")
    protected WebElement elmntRole;

    // Languages and locations multi-selects. Angular Material conventions; unverified.
    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='languages']")
    protected WebElement elmntLanguages;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='locations']")
    protected WebElement elmntLocations;

    protected String strDropdownOption = new StringBuilder()
            .append("//span[contains(text(),'")
            .append("<<NAME>>")
            .append("')]").toString();

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Save')]")
    protected WebElement elmntSaveButton;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Staff Added Successfully')]")
    protected WebElement txtStaffAddedSuccessfully;

    protected String strStaffRow = new StringBuilder()
            .append("//td[contains(normalize-space(),'")
            .append("<<NAME>>")
            .append("')]").toString();

    public boolean navigateToPracticeDirectory() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSetupPracticeButton);
            jsClick(elmntSetupPracticeButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntPracticeDirectoryButton);
            jsClick(elmntPracticeDirectoryButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtPracticeDirectoryHeader);
            blResult = verifyElement(txtPracticeDirectoryHeader);
        } catch (Exception e) {
            System.out.println("Failed to navigate to Practice Directory >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickAddStaff() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddStaffButton);
            jsClick(elmntAddStaffButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to click Add Staff >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean enterStaffDetails(List<String> lstDetails) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntFirstName);
            enterValue(elmntFirstName, lstDetails.get(0));
            enterValue(elmntLastName, lstDetails.get(1));
            enterValue(elmntEmail, lstDetails.get(2));
            if (lstDetails.size() > 3) {
                waitForElement(elmntRole);
                jsClick(elmntRole);
                WebElement roleOption = driver.findElement(
                        By.xpath(strDropdownOption.replace("<<NAME>>", lstDetails.get(3))));
                waitForElement(roleOption);
                jsClick(roleOption);
            }
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to enter staff details >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectStaffLanguages(List<String> lstLanguages) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntLanguages);
            jsClick(elmntLanguages);
            for (String strLanguage : lstLanguages) {
                WebElement option = driver.findElement(
                        By.xpath(strDropdownOption.replace("<<NAME>>", strLanguage)));
                waitForElement(option);
                jsClick(option);
            }
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to select staff languages >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectStaffLocations(List<String> lstLocations) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntLocations);
            jsClick(elmntLocations);
            for (String strLocation : lstLocations) {
                WebElement option = driver.findElement(
                        By.xpath(strDropdownOption.replace("<<NAME>>", strLocation)));
                waitForElement(option);
                jsClick(option);
            }
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to select staff locations >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickAddStaffSave() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSaveButton);
            jsScrollIntoView(elmntSaveButton);
            jsClick(elmntSaveButton);
            waitForElement(txtStaffAddedSuccessfully);
            blResult = verifyElement(txtStaffAddedSuccessfully);
        } catch (Exception e) {
            System.out.println("Failed to click Save on Add Staff >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyNewStaffInList(String strIdentifier) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement staffRow = waitForElementFewSeconds(
                    By.xpath(strStaffRow.replace("<<NAME>>", strIdentifier)));
            waitForElement(staffRow);
            blResult = verifyElement(staffRow);
        } catch (Exception e) {
            System.out.println("Failed to verify new staff in Practice Directory list >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }
}
