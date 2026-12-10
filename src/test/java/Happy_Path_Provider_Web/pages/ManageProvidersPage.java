package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import cap.utilities.TestDataUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.List;

public class ManageProvidersPage extends BasePage {

    public ManageProvidersPage(WebDriver driver) {
        super(driver);

    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Setup Practice')]")
    protected WebElement clickSetupPracticeButton;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Manage Providers')]")
    protected WebElement clickManageProvidersButton;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Manage Providers')]")
    protected WebElement verifyManageProvidersHeader;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='searchStaff']")
    protected WebElement elmntSearchTextBox;

    protected String strMyAppointmentContentLocator = new StringBuilder()
            .append("//td[contains(text(),'")
            .append("<<REPLACEMENT1>>").append("')]//following::td[contains(text(),'")
            .append("<<REPLACEMENT2>>").append("')]//following::td//following::td[contains(text(),'")
            .append("<<REPLACEMENT3>>").append("')]//following::td//i").toString();

    @FindBy(how = How.XPATH, using = "//label[contains(text(),'Nurse')]")
    protected WebElement elmntProviderType;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Edit provider type')]")
    protected WebElement verifyEditProviderTypeHeader;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Update')])[2]")
    protected WebElement clickUpdateButton;


    @FindBy(how = How.XPATH, using = "//p[contains(text(),'provider type updated successfully')]")
    protected WebElement verifyupdatesuccessfullyPopup;


    //td[contains(text(),'Gp2white4')]//following::td[contains(text(),'456')]//following::td//following::td[contains(text(),'Doctor')]//following::td//i


    public boolean clickSetupPracticeButton() {
        boolean blresult = false;
        try {
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(clickSetupPracticeButton);
            jsClick(clickSetupPracticeButton);
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(clickManageProvidersButton);
            jsClick(clickManageProvidersButton);
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(verifyManageProvidersHeader);
            blresult = verifyElement(verifyManageProvidersHeader);
        } catch (Exception e) {
            System.out.println("Failed to click Appointment Button >>> :: ");
        }
        return blresult;
    }

    public boolean selectSearchTextBox(String strdata) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            enterValue(elmntSearchTextBox, strdata);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = verifyElement(elmntSearchTextBox);
        } catch (Exception e) {
            System.out.println("Failed to select Search TextBox >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean VerifyManageProvidersTableData(List<String> lstDetails) {
        boolean blResult = false;
        try {
            System.out.println(">>>> lstDetails " + lstDetails);
            waitForSeconds(3);
            WebElement elmntManageProvidersTableData = waitForElementFewSeconds(By.xpath(strMyAppointmentContentLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(3)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(4)))));
System.out.println("elmntManageProvidersTableData ::"+elmntManageProvidersTableData);
            waitForElement(elmntManageProvidersTableData);
            verifyElement(elmntManageProvidersTableData);
            jsClick(elmntManageProvidersTableData);
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to Verify MyAppointment Table Data >>> :: ");
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean clickProviderTypeValue() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(verifyEditProviderTypeHeader);
            verifyElement(verifyEditProviderTypeHeader);
            waitForElement(elmntProviderType);
            jsClick(elmntProviderType);
            waitForElement(clickUpdateButton);
            blResult = verifyElement(clickUpdateButton);
        } catch (Exception e) {
            System.out.println("Failed to select Search TextBox >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickUpdateButton() {
        boolean blResult = false;
        try {
waitForSeconds(2);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(clickUpdateButton);
            click(clickUpdateButton);
            waitForElement(verifyupdatesuccessfullyPopup);
            blResult = verifyElement(verifyupdatesuccessfullyPopup);
        } catch (Exception e) {
            System.out.println("Failed to select Search TextBox >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean VerifyManageProvidersUpdateData(List<String> lstDetails) {
        boolean blResult = false;
        try {      waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntManageProvidersTableData = waitForElementFewSeconds(By.xpath(strMyAppointmentContentLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(3)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(4)))));

            waitForElement(elmntManageProvidersTableData);
            verifyElement(elmntManageProvidersTableData);

            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to Verify MyAppointment Table Data >>> :: ");
            e.printStackTrace();
        }

        return blResult;
    }

    // ---- pra03 batch additions (PP-PRA-03.01): parameterised provider type selection.
    // Locators mirror the verified conventions above (Angular Material labels and
    // the verified Manage Providers grid row structure); they are convention-based
    // pending live certification. See docs/migration/batches/pra03/REPORT.md.

    protected String strProviderTypeOptionLabel = new StringBuilder()
            .append("//label[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();

    // Same verified grid structure as strMyAppointmentContentLocator, with the
    // provider-type cell replaced by a plain following cell so the edit icon can
    // be opened without assuming the staff member's current provider type.
    protected String strProviderRowByNameAndCode = new StringBuilder()
            .append("//td[contains(text(),'")
            .append("<<REPLACEMENT1>>").append("')]//following::td[contains(text(),'")
            .append("<<REPLACEMENT2>>").append("')]//following::td//following::td//following::td//i").toString();

    // Verified grid structure up to the provider-type cell, without the edit icon.
    protected String strProviderRowByNameCodeAndType = new StringBuilder()
            .append("//td[contains(text(),'")
            .append("<<REPLACEMENT1>>").append("')]//following::td[contains(text(),'")
            .append("<<REPLACEMENT2>>").append("')]//following::td//following::td[contains(text(),'")
            .append("<<REPLACEMENT3>>").append("')]").toString();

    public boolean openProviderTypeEditorForStaff(String strStaffName, String strStaffCode) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntProviderRowEditIcon = waitForElementFewSeconds(By.xpath(strProviderRowByNameAndCode
                    .replace("<<REPLACEMENT1>>", strStaffName)
                    .replace("<<REPLACEMENT2>>", strStaffCode)));
            waitForElement(elmntProviderRowEditIcon);
            verifyElement(elmntProviderRowEditIcon);
            jsClick(elmntProviderRowEditIcon);
            waitForSeconds(2);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(verifyEditProviderTypeHeader);
            blResult = verifyElement(verifyEditProviderTypeHeader);
        } catch (Exception e) {
            System.out.println("Failed to open the Edit provider type editor for the staff >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectProviderType(String strProviderType) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(verifyEditProviderTypeHeader);
            verifyElement(verifyEditProviderTypeHeader);
            WebElement elmntProviderTypeOption = waitForElement(By.xpath(strProviderTypeOptionLabel
                    .replace("<<REPLACEMENT>>", strProviderType)));
            jsClick(elmntProviderTypeOption);
            waitForElement(clickUpdateButton);
            blResult = verifyElement(clickUpdateButton);
        } catch (Exception e) {
            System.out.println("Failed to select the provider type >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyProviderTypeInGrid(String strStaffName, String strStaffCode, String strProviderType) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntProviderRowType = waitForElementFewSeconds(By.xpath(strProviderRowByNameCodeAndType
                    .replace("<<REPLACEMENT1>>", strStaffName)
                    .replace("<<REPLACEMENT2>>", strStaffCode)
                    .replace("<<REPLACEMENT3>>", strProviderType)));
            waitForElement(elmntProviderRowType);
            blResult = verifyElement(elmntProviderRowType);
        } catch (Exception e) {
            System.out.println("Failed to verify the provider type in the Manage Providers grid >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }
}
