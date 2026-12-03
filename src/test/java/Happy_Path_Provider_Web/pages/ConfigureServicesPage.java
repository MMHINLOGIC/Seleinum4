package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.List;

/**
 * Page object for the provider "Configure Services" module of the
 * service-based appointments stage, checklist cases PP-SVC-01.01 to
 * PP-SVC-01.13 (batch svc01a).
 *
 * Owns: enabling the Service Based Appointments toggle on the Appointment
 * Settings page, opening Configure Services, adding a service category
 * (optionally visible to patients), and creating a service under a category
 * with subtitle, description, icon, duration, consultation mode(s) and a
 * booking route, then verifying the persisted configuration.
 *
 * NAVIGATION NOTE: the entry path (provider home page -> system menu ->
 * Appointment Settings -> Configure Services) reuses the verified navigation
 * convention of {@code AppointmentSettingPage} (Appointment Settings entry,
 * Save span, "Changes Saved Successfully" toast).
 *
 * LOCATOR NOTE: every locator below is convention-based, mirroring the
 * verified Angular Material conventions of {@code SetupServicesPage} and
 * {@code AppointmentSettingPage} (@formcontrolname attributes,
 * "(//span[contains(text(),'...')])[1]" mat-select options, mat-checkbox /
 * mat-radio-group form controls, "//span[contains(text(),'Save')]" Save
 * button, "//p[contains(text(),'... Successfully')]" success toasts and
 * "//mat-progress-spinner[@role='progressbar']" spinner waits). No
 * authenticated live session was available during authoring, so they remain
 * execution-pending and must be certified against the live DOM before a
 * live run. @FindAll alternatives follow the same convention already used
 * by SetupServicesPage/PracticeDirectoryPage for uncertified controls.
 *
 * PAYLOAD SCHEMAS (semicolon lists; resolved once in the owning step, every
 * index documented before get(n); the variant field is always last and
 * never empty, so the split(";") trailing-field trap cannot drop it):
 *   createServiceWithDetails          : 0 category; 1 service name;
 *     2 subtitle; 3 description; 4 icon; 5 duration
 *   createServiceWithConsultationMode : 0..5 as above; 6 consultation
 *     mode option(s), '|'-separated ("Visit|Video|Phone" for the All
 *     variant, a single value otherwise)
 *   createServiceWithBookingRoute     : 0..5 as above; 6 booking route
 *     option label, exactly as displayed by the portal
 */
public class ConfigureServicesPage extends BasePage {

    public ConfigureServicesPage(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    // ------------------------------------------------------------------
    // Appointment Settings: Service Based Appointments toggle + Save.
    // Convention-based (mat-slide-toggle or mat-checkbox); unverified.
    // ------------------------------------------------------------------
    @FindAll({
            @FindBy(how = How.XPATH, using = "//mat-slide-toggle[@formcontrolname='ServiceBasedAppointments']"),
            @FindBy(how = How.XPATH, using = "//mat-checkbox[@formcontrolname='ServiceBasedAppointments']"),
            @FindBy(how = How.XPATH, using = "//input[@formcontrolname='ServiceBasedAppointments']")
    })
    protected WebElement elmntServiceBasedAppointmentsToggle;

    // Verified Save convention on the Appointment Settings page (AppointmentSettingPage).
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Save')]")
    protected WebElement elmntAppointmentSettingSaveButton;

    // Verified toast convention on the Appointment Settings page (AppointmentSettingPage).
    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Changes Saved Successfully')]")
    protected WebElement txtAppointmentSettingSavedSuccessfully;

    // ------------------------------------------------------------------
    // Configure Services entry (on the Appointment Settings page) + page header.
    // ------------------------------------------------------------------
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Configure Services')]")
    protected WebElement elmntConfigureServicesButton;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Configure Services')]")
    protected WebElement txtConfigureServicesHeader;

    // ------------------------------------------------------------------
    // Add Service Category dialog.
    // ------------------------------------------------------------------
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Add Service Category')]")
    protected WebElement elmntAddServiceCategoryButton;

    @FindAll({
            @FindBy(how = How.XPATH, using = "//input[@formcontrolname='CategoryName']"),
            @FindBy(how = How.XPATH, using = "//input[@formcontrolname='ServiceCategoryName']"),
            @FindBy(how = How.XPATH, using = "//input[@placeholder='Category Name']")
    })
    protected WebElement elmntServiceCategoryName;

    // Convention-based visible-to-patients control; unverified.
    @FindAll({
            @FindBy(how = How.XPATH, using = "//mat-checkbox[@formcontrolname='VisibleToPatients']"),
            @FindBy(how = How.XPATH, using = "//mat-slide-toggle[@formcontrolname='VisibleToPatients']"),
            @FindBy(how = How.XPATH, using = "//label[normalize-space()='Visible to patients']")
    })
    protected WebElement elmntCategoryVisibleToPatients;

    // ------------------------------------------------------------------
    // Add Service form fields.
    // ------------------------------------------------------------------
    @FindAll({
            @FindBy(how = How.XPATH, using = "//span[normalize-space()='Add Service']"),
            @FindBy(how = How.XPATH, using = "//span[normalize-space()='Add New Service']")
    })
    protected WebElement elmntAddServiceButton;

    // Verified ServiceCategory mat-select convention from SetupServicesPage.
    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='ServiceCategory']")
    protected WebElement elmntServiceCategorySelect;

    // Verified ServiceName input convention from SetupServicesPage.
    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='ServiceName']")
    protected WebElement elmntServiceName;

    @FindAll({
            @FindBy(how = How.XPATH, using = "//input[@formcontrolname='Subtitle']"),
            @FindBy(how = How.XPATH, using = "//input[@formcontrolname='ServiceSubtitle']")
    })
    protected WebElement elmntServiceSubtitle;

    // Verified Description textarea convention from SetupServicesPage.
    @FindBy(how = How.XPATH, using = "//textarea[@formcontrolname='Description']")
    protected WebElement elmntServiceDescription;

    // Convention-based icon picker (dropdown or icon grid input); unverified.
    @FindAll({
            @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='Icon']"),
            @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='ServiceIcon']"),
            @FindBy(how = How.XPATH, using = "//input[@formcontrolname='Icon']")
    })
    protected WebElement elmntServiceIcon;

    @FindAll({
            @FindBy(how = How.XPATH, using = "//input[@formcontrolname='Duration']"),
            @FindBy(how = How.XPATH, using = "//input[@formcontrolname='ServiceDuration']")
    })
    protected WebElement elmntServiceDuration;

    // Verified Save span convention used across provider settings pages.
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Save')]")
    protected WebElement elmntSaveButton;

    // Convention-based success toast for the Configure Services dialogs; the
    // "Added Successfully" contains-text covers the category and service
    // wording variants; "Saved Successfully" is the fallback wording.
    @FindAll({
            @FindBy(how = How.XPATH, using = "//p[contains(text(),'Added Successfully')]"),
            @FindBy(how = How.XPATH, using = "//p[contains(text(),'Saved Successfully')]")
    })
    protected WebElement txtSavedSuccessfullyPopup;

    // Verified option-span convention from SetupServicesPage.
    protected String strDropdownOption = new StringBuilder()
            .append("(//span[contains(text(),'")
            .append("<<NAME>>")
            .append("')])[1]").toString();

    // Convention-based consultation-mode checkbox scoped by its option label; unverified.
    protected String strConsultationModeCheckbox = new StringBuilder()
            .append("//mat-checkbox[.//label[normalize-space()='")
            .append("<<NAME>>")
            .append("']]").toString();

    // Convention-based booking-route radio option scoped by its formcontrolname; unverified.
    protected String strBookingRouteOption = new StringBuilder()
            .append("//mat-radio-group[@formcontrolname='BookingRoute']//label[normalize-space()='")
            .append("<<NAME>>")
            .append("']").toString();

    // Exact-text category/service entry on the Configure Services page.
    protected String strEntryByName = new StringBuilder()
            .append("//span[normalize-space()='")
            .append("<<NAME>>")
            .append("']").toString();

    /**
     * PP-SVC-01.01: enable the Service Based Appointments toggle on the
     * Appointment Settings page and save. Idempotent: only clicks the
     * toggle when it is not already enabled.
     */
    public boolean enableServiceBasedAppointmentsAndSave() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntServiceBasedAppointmentsToggle);
            jsScrollIntoView(elmntServiceBasedAppointmentsToggle);
            String strChecked = elmntServiceBasedAppointmentsToggle.getAttribute("aria-checked");
            if (strChecked == null || strChecked.trim().equalsIgnoreCase("false")) {
                jsClick(elmntServiceBasedAppointmentsToggle);
            }
            waitForElement(elmntAppointmentSettingSaveButton);
            jsClick(elmntAppointmentSettingSaveButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtAppointmentSettingSavedSuccessfully);
            blResult = verifyElement(txtAppointmentSettingSavedSuccessfully);
        } catch (Exception e) {
            System.out.println("Failed to enable Service Based Appointments and save >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Click the Configure Services entry on the Appointment Settings page. */
    public boolean clickConfigureServices() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntConfigureServicesButton);
            jsClick(elmntConfigureServicesButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtConfigureServicesHeader);
            blResult = verifyElement(txtConfigureServicesHeader);
        } catch (Exception e) {
            System.out.println("Failed to click Configure Services >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Verify the Configure Services page is displayed. */
    public boolean verifyConfigureServicesPage() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtConfigureServicesHeader);
            blResult = verifyElement(txtConfigureServicesHeader);
        } catch (Exception e) {
            System.out.println("Failed to verify the Configure Services page >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.02: add a service category. */
    public boolean addServiceCategory(String strCategoryName) {
        boolean blResult = false;
        try {
            if (strCategoryName == null || strCategoryName.trim().isEmpty()) {
                throw new IllegalArgumentException("Missing service category name; refusing to add");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddServiceCategoryButton);
            jsClick(elmntAddServiceCategoryButton);
            waitForElement(elmntServiceCategoryName);
            enterValue(elmntServiceCategoryName, strCategoryName.trim());
            blResult = clickSaveAndVerifySavedPopup();
        } catch (Exception e) {
            System.out.println("Failed to add the service category >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.03: add a service category with the visible-to-patients option enabled. */
    public boolean addServiceCategoryVisibleToPatients(String strCategoryName) {
        boolean blResult = false;
        try {
            if (strCategoryName == null || strCategoryName.trim().isEmpty()) {
                throw new IllegalArgumentException("Missing service category name; refusing to add");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddServiceCategoryButton);
            jsClick(elmntAddServiceCategoryButton);
            waitForElement(elmntServiceCategoryName);
            enterValue(elmntServiceCategoryName, strCategoryName.trim());
            jsScrollIntoView(elmntCategoryVisibleToPatients);
            waitForElement(elmntCategoryVisibleToPatients);
            String strChecked = elmntCategoryVisibleToPatients.getAttribute("aria-checked");
            if (strChecked == null || strChecked.trim().equalsIgnoreCase("false")) {
                jsClick(elmntCategoryVisibleToPatients);
            }
            blResult = clickSaveAndVerifySavedPopup();
        } catch (Exception e) {
            System.out.println("Failed to add the service category visible to patients >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-SVC-01.04: create a service under a category with name, subtitle,
     * description, icon and duration. Payload schema 0..5 (see class note).
     */
    public boolean createServiceWithDetails(List<String> lstDetails) {
        return createService(lstDetails, null, null);
    }

    /**
     * PP-SVC-01.05-.08: create a service and configure its consultation
     * mode option(s). Payload schema 0..6, index 6 carries the
     * '|'-separated mode options (see class note).
     */
    public boolean createServiceWithConsultationMode(List<String> lstDetails) {
        return createService(lstDetails, lstDetails.get(6), null);
    }

    /**
     * PP-SVC-01.09-.13: create a service and configure its booking route.
     * Payload schema 0..6, index 6 carries the route label (see class note).
     */
    public boolean createServiceWithBookingRoute(List<String> lstDetails) {
        return createService(lstDetails, null, lstDetails.get(6));
    }

    /** Verify the added service category is displayed on the Configure Services page. */
    public boolean verifyServiceCategorySaved(String strCategoryName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement categoryEntry = waitForElementFewSeconds(
                    By.xpath(strEntryByName.replace("<<NAME>>", strCategoryName.trim())));
            waitForElement(categoryEntry);
            blResult = verifyElement(categoryEntry);
        } catch (Exception e) {
            System.out.println("Failed to verify the saved service category >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verify the category is displayed with its visible-to-patients state:
     * the category container must show a checked control and a visible
     * marker text. Convention-based; pending live certification.
     */
    public boolean verifyServiceCategoryVisibleToPatients(String strCategoryName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement categoryEntry = waitForElementFewSeconds(
                    By.xpath(strEntryByName.replace("<<NAME>>", strCategoryName.trim())));
            waitForElement(categoryEntry);
            WebElement container = findNearestContainer(categoryEntry);
            if (container == null) {
                throw new IllegalStateException("No container found for category " + strCategoryName.trim());
            }
            List<WebElement> checkedControls = container.findElements(By.xpath(
                    ".//mat-checkbox[@aria-checked='true'] | .//mat-slide-toggle[@aria-checked='true']"));
            String strContainerText = container.getText().toLowerCase();
            blResult = !checkedControls.isEmpty() && strContainerText.contains("visible");
        } catch (Exception e) {
            System.out.println("Failed to verify the category visible to patients >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verify the created service is displayed with its configured details
     * (subtitle, description, icon and duration) under its category.
     */
    public boolean verifyServiceDetailsSaved(List<String> lstDetails) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // Index contract documented in the class note: 0 category;
            // 1 service name; 2 subtitle; 3 description; 4 icon; 5 duration.
            blResult = verifyServiceDisplayed(lstDetails.get(1));
            if (blResult) {
                WebElement serviceContainer = findNearestContainer(findEntryByName(lstDetails.get(1)));
                String strContainerText = serviceContainer.getText();
                blResult = strContainerText.contains(lstDetails.get(2))
                        && strContainerText.contains(lstDetails.get(3))
                        && strContainerText.contains(lstDetails.get(4))
                        && strContainerText.contains(lstDetails.get(5));
            }
        } catch (Exception e) {
            System.out.println("Failed to verify the created service details >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verify the created service is displayed with the configured
     * consultation mode option(s).
     */
    public boolean verifyServiceConsultationModeSaved(List<String> lstDetails) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // Index contract documented in the class note: 1 service name;
            // 6 consultation mode option(s), '|'-separated.
            blResult = verifyServiceDisplayed(lstDetails.get(1));
            if (blResult) {
                WebElement serviceContainer = findNearestContainer(findEntryByName(lstDetails.get(1)));
                String strContainerText = serviceContainer.getText();
                for (String strMode : lstDetails.get(6).split("\\|")) {
                    blResult = blResult && strContainerText.contains(strMode.trim());
                }
            }
        } catch (Exception e) {
            System.out.println("Failed to verify the saved consultation mode >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Verify the created service is displayed with the configured booking route. */
    public boolean verifyServiceBookingRouteSaved(List<String> lstDetails) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // Index contract documented in the class note: 1 service name;
            // 6 booking route option label.
            blResult = verifyServiceDisplayed(lstDetails.get(1));
            if (blResult) {
                WebElement serviceContainer = findNearestContainer(findEntryByName(lstDetails.get(1)));
                String strContainerText = serviceContainer.getText();
                blResult = strContainerText.contains(lstDetails.get(6).trim());
            }
        } catch (Exception e) {
            System.out.println("Failed to verify the saved booking route >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // Internal helpers. No step calls these directly; each returns a real
    // boolean and never swallows an exception into a success result.
    // ------------------------------------------------------------------

    /** Create a service with the shared 0..5 basic fields, optional mode(s)/route. */
    protected boolean createService(List<String> lstDetails, String strConsultationModes, String strBookingRoute) {
        boolean blResult = false;
        try {
            if (lstDetails == null || lstDetails.size() < 6) {
                throw new IllegalArgumentException(
                        "Incomplete service payload: expected 6 base fields, found "
                                + (lstDetails == null ? 0 : lstDetails.size()));
            }
            // Index contract documented in the class note: 0 category;
            // 1 service name; 2 subtitle; 3 description; 4 icon; 5 duration.
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddServiceButton);
            jsClick(elmntAddServiceButton);
            waitForElement(elmntServiceName);

            // Category, using the verified mat-select + option-span conventions.
            waitForElement(elmntServiceCategorySelect);
            jsClick(elmntServiceCategorySelect);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement categoryOption = driver.findElement(
                    By.xpath(strDropdownOption.replace("<<NAME>>", lstDetails.get(0).trim())));
            waitForElement(categoryOption);
            jsClick(categoryOption);

            enterValue(elmntServiceName, lstDetails.get(1).trim());
            enterValue(elmntServiceSubtitle, lstDetails.get(2).trim());
            enterValue(elmntServiceDescription, lstDetails.get(3).trim());

            // Icon picker, using the same option-span convention.
            jsScrollIntoView(elmntServiceIcon);
            jsClick(elmntServiceIcon);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement iconOption = driver.findElement(
                    By.xpath(strDropdownOption.replace("<<NAME>>", lstDetails.get(4).trim())));
            waitForElement(iconOption);
            jsClick(iconOption);

            enterValue(elmntServiceDuration, lstDetails.get(5).trim());

            if (strConsultationModes != null && !strConsultationModes.trim().isEmpty()) {
                selectConsultationModes(strConsultationModes);
            }
            if (strBookingRoute != null && !strBookingRoute.trim().isEmpty()) {
                selectBookingRoute(strBookingRoute);
            }
            blResult = clickSaveAndVerifySavedPopup();
        } catch (Exception e) {
            System.out.println("Failed to create the service >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Select each '|'-separated consultation mode option in the service form. */
    protected void selectConsultationModes(String strConsultationModes) {
        for (String strMode : strConsultationModes.split("\\|")) {
            String strModeValue = strMode.trim();
            if (strModeValue.isEmpty()) {
                continue;
            }
            WebElement modeCheckbox = driver.findElement(
                    By.xpath(strConsultationModeCheckbox.replace("<<NAME>>", strModeValue)));
            jsScrollIntoView(modeCheckbox);
            waitForElement(modeCheckbox);
            jsClick(modeCheckbox);
        }
    }

    /** Select the booking route radio option in the service form. */
    protected void selectBookingRoute(String strBookingRoute) {
        WebElement routeOption = driver.findElement(
                By.xpath(strBookingRouteOption.replace("<<NAME>>", strBookingRoute.trim())));
        jsScrollIntoView(routeOption);
        waitForElement(routeOption);
        jsClick(routeOption);
    }

    /** Save the open Configure Services dialog and verify its success toast. */
    protected boolean clickSaveAndVerifySavedPopup() {
        boolean blResult = false;
        try {
            waitForElement(elmntSaveButton);
            jsScrollIntoView(elmntSaveButton);
            jsClick(elmntSaveButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtSavedSuccessfullyPopup);
            blResult = verifyElement(txtSavedSuccessfullyPopup);
        } catch (Exception e) {
            System.out.println("Failed to save the Configure Services dialog >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Exact-text displayed entry by its test-owned name on the Configure Services page. */
    protected WebElement findEntryByName(String strName) {
        if (strName == null || strName.trim().isEmpty()) {
            throw new IllegalArgumentException("Missing entry name; refusing to look it up");
        }
        WebElement entry = waitForElementFewSeconds(
                By.xpath(strEntryByName.replace("<<NAME>>", strName.trim())));
        waitForElement(entry);
        return entry;
    }

    /** Verify a service is displayed by its exact name. */
    protected boolean verifyServiceDisplayed(String strServiceName) {
        return verifyElement(findEntryByName(strServiceName));
    }

    /**
     * Nearest card-like container of a displayed entry. Falls back from
     * mat-card to a card-classed div and then to the nearest div; the last
     * element of the ancestor list is the nearest ancestor in document
     * order. Convention-based; pending live certification.
     */
    protected WebElement findNearestContainer(WebElement entry) {
        List<WebElement> containers = entry.findElements(By.xpath("./ancestor::mat-card"));
        if (containers.isEmpty()) {
            containers = entry.findElements(By.xpath("./ancestor::div[contains(@class,'card')]"));
        }
        if (containers.isEmpty()) {
            containers = entry.findElements(By.xpath("./ancestor::div"));
        }
        if (containers.isEmpty()) {
            return null;
        }
        return containers.get(containers.size() - 1);
    }
}
