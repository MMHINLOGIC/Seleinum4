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

    // ------------------------------------------------------------------
    // svc01b additions: checklist cases PP-SVC-01.14 to PP-SVC-01.26.
    // Every locator below is convention-based like the svc01a set above
    // and pending live certification. The service edit form is opened by
    // clicking the exact-name entry of an existing service; row action
    // controls (drag handle, edit, clone, delete) are resolved from the
    // entry's nearest card-like container with alternative conventions
    // (mattooltip img, mat-icon ligature text, aria-label button,
    // cdkDragHandle) — the same uncertainty convention as the @FindAll
    // sets above. Deletion always runs the exact-match ownership guard
    // BEFORE any destructive click and refuses when the target is
    // missing or ambiguous.
    //
    // PAYLOAD SCHEMAS (semicolon lists; the reused svc01a create
    // binding consumes only the shared 0..5 prefix of these keys, the
    // svc01b bindings consume their documented suffix; every method
    // validates the size before any get):
    //   configureServiceFees / verifyServiceFeesSaved :
    //     1 service name; 6 registered fee; 7 casual fee; 8 weekend fee;
    //     9 after hours fee
    //   enableFavouriteService / verifyFavouriteServiceEnabled :
    //     1 service name
    //   dragServiceAbove / verifyServiceDisplayedAbove (both params) :
    //     1 service name
    //   cloneService / verifyClonedServiceSaved : 1 service name;
    //     2 subtitle; 3 description (clone comparison fields)
    //   editServiceDetails : first param 1 old service name; second
    //     param 0 new service name; 1 new subtitle; 2 new description;
    //     3 new icon; 4 new duration
    //   verifyServiceEditSaved : 0..4 as the edit payload above
    //   deleteService / verifyServiceNotDisplayed : 1 service name
    //   copyServicePricing / verifyCopiedPricingSaved : 1 service name;
    //     6 pricing source type (Locations or Services); 7 pricing
    //     source name; 8 expected fee after copy (optional, asserted
    //     only when present)
    //   configureServiceDurationType / verifyServiceDurationTypeSaved :
    //     1 service name; 6 duration type (Slot or Minutes); 7 slot size
    //     (optional, filled only when present)
    //   selectServiceProviders / verifyServiceProvidersSaved : 1 service
    //     name; 6 location name; 7 provider names, '|'-separated
    //   selectServiceLocations / verifyServiceLocationsSaved : 1 service
    //     name; 6 location names, '|'-separated
    //   enableService / verifyServiceEnabled : 1 service name
    // ------------------------------------------------------------------

    // Convention-based service fee inputs; unverified.
    @FindAll({
            @FindBy(how = How.XPATH, using = "//input[@formcontrolname='RegisteredFee']"),
            @FindBy(how = How.XPATH, using = "//input[@formcontrolname='RegisteredFees']"),
            @FindBy(how = How.XPATH, using = "//input[@placeholder='Registered Fee']")
    })
    protected WebElement elmntRegisteredFee;

    @FindAll({
            @FindBy(how = How.XPATH, using = "//input[@formcontrolname='CasualFee']"),
            @FindBy(how = How.XPATH, using = "//input[@formcontrolname='CasualFees']"),
            @FindBy(how = How.XPATH, using = "//input[@placeholder='Casual Fee']")
    })
    protected WebElement elmntCasualFee;

    @FindAll({
            @FindBy(how = How.XPATH, using = "//input[@formcontrolname='WeekendFee']"),
            @FindBy(how = How.XPATH, using = "//input[@formcontrolname='WeekendFees']"),
            @FindBy(how = How.XPATH, using = "//input[@placeholder='Weekend Fee']")
    })
    protected WebElement elmntWeekendFee;

    @FindAll({
            @FindBy(how = How.XPATH, using = "//input[@formcontrolname='AfterHoursFee']"),
            @FindBy(how = How.XPATH, using = "//input[@formcontrolname='AfterHoursFees']"),
            @FindBy(how = How.XPATH, using = "//input[@placeholder='After Hours Fee']")
    })
    protected WebElement elmntAfterHoursFee;

    // Convention-based Favourite Service toggle inside the opened service; unverified.
    @FindAll({
            @FindBy(how = How.XPATH, using = "//mat-slide-toggle[@formcontrolname='Favourite']"),
            @FindBy(how = How.XPATH, using = "//mat-slide-toggle[@formcontrolname='Favorite']"),
            @FindBy(how = How.XPATH, using = "//mat-checkbox[@formcontrolname='Favourite']"),
            @FindBy(how = How.XPATH, using = "//mat-checkbox[@formcontrolname='Favorite']")
    })
    protected WebElement elmntFavouriteServiceToggle;

    // Convention-based enable-service toggle inside the opened service; unverified.
    @FindAll({
            @FindBy(how = How.XPATH, using = "//mat-slide-toggle[@formcontrolname='Enabled']"),
            @FindBy(how = How.XPATH, using = "//mat-slide-toggle[@formcontrolname='IsActive']"),
            @FindBy(how = How.XPATH, using = "//mat-checkbox[@formcontrolname='Enabled']"),
            @FindBy(how = How.XPATH, using = "//mat-checkbox[@formcontrolname='IsActive']")
    })
    protected WebElement elmntServiceEnabledToggle;

    // Convention-based tabs inside the opened service form; unverified.
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Pricing')]")
    protected WebElement elmntPricingTab;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Location & Provider')]")
    protected WebElement elmntLocationAndProviderTab;

    // Convention-based pricing-copy controls; unverified.
    @FindAll({
            @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='CopyPricingSource']"),
            @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='PricingSource']"),
            @FindBy(how = How.XPATH, using = "//mat-radio-group[@formcontrolname='CopyPricingSource']"),
            @FindBy(how = How.XPATH, using = "//mat-radio-group[@formcontrolname='PricingSource']")
    })
    protected WebElement elmntPricingSourceTypeSelect;

    @FindAll({
            @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='PricingSourceName']"),
            @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='Source']"),
            @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='CopyPricingSourceName']")
    })
    protected WebElement elmntPricingSourceNameSelect;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Copy Pricing')]")
    protected WebElement elmntCopyPricingButton;

    @FindAll({
            @FindBy(how = How.XPATH, using = "//span[contains(text(),'Next')]"),
            @FindBy(how = How.XPATH, using = "//button[contains(text(),'Next')]")
    })
    protected WebElement elmntNextButton;

    @FindAll({
            @FindBy(how = How.XPATH, using = "//span[contains(text(),'Update')]"),
            @FindBy(how = How.XPATH, using = "//button[contains(text(),'Update')]")
    })
    protected WebElement elmntUpdateServiceButton;

    // Convention-based location mat-select on the Location & Provider tab; unverified.
    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='Location']")
    protected WebElement elmntServiceLocationSelect;

    // Convention-based delete confirmation dialog; unverified.
    protected String elmntDeleteConfirmationDialog = "//mat-dialog-container";

    @FindAll({
            @FindBy(how = How.XPATH, using = "//mat-dialog-container//span[contains(text(),'Yes')]"),
            @FindBy(how = How.XPATH, using = "//mat-dialog-container//span[normalize-space()='Delete']"),
            @FindBy(how = How.XPATH, using = "//mat-dialog-container//button[contains(text(),'Confirm')]")
    })
    protected WebElement elmntConfirmDeleteButton;

    // Convention-based deletion success toast; the "Deleted/Removed
    // Successfully" contains-text covers the portal wording variants.
    @FindAll({
            @FindBy(how = How.XPATH, using = "//p[contains(text(),'Deleted Successfully')]"),
            @FindBy(how = How.XPATH, using = "//p[contains(text(),'Removed Successfully')]"),
            @FindBy(how = How.XPATH, using = "//p[contains(text(),'Saved Successfully')]")
    })
    protected WebElement txtDeletedSuccessfullyPopup;

    // Convention-based update success toast for the "Update service" action.
    @FindAll({
            @FindBy(how = How.XPATH, using = "//p[contains(text(),'Updated Successfully')]"),
            @FindBy(how = How.XPATH, using = "//p[contains(text(),'Saved Successfully')]")
    })
    protected WebElement txtUpdatedSuccessfullyPopup;

    // Convention-based duration-type radio option scoped by its formcontrolname; unverified.
    protected String strDurationTypeOption = new StringBuilder()
            .append("//mat-radio-group[@formcontrolname='DurationType']//label[normalize-space()='")
            .append("<<NAME>>").append("']").toString();

    // Convention-based generic radio option scoped by its label; unverified.
    protected String strOptionRadio = new StringBuilder()
            .append("//mat-radio-group//label[normalize-space()='")
            .append("<<NAME>>").append("']").toString();

    // Convention-based provider/location checkbox scoped by its option label; unverified.
    protected String strOptionCheckbox = new StringBuilder()
            .append("//mat-checkbox[.//label[normalize-space()='")
            .append("<<NAME>>").append("']]").toString();

    // Contains-text entry template for the clone verification.
    protected String strEntryContainsText = new StringBuilder()
            .append("//span[contains(text(),'")
            .append("<<NAME>>").append("')]").toString();

    // Convention-based entry row controls, resolved from the entry's
    // nearest container (same fallback chain as findNearestContainer);
    // unverified.
    protected String strEntryDragHandle = ".//*[@cdkDragHandle] | .//mat-icon[contains(@class,'drag')] | .//img[@mattooltip='Drag']";
    protected String strEntryEditIcon = ".//img[@mattooltip='Edit'] | .//mat-icon[contains(text(),'edit')] | .//button[@aria-label='Edit'] | .//*[@mattooltip='Edit']";
    protected String strEntryCloneIcon = ".//img[@mattooltip='Clone'] | .//mat-icon[contains(text(),'clone')] | .//button[@aria-label='Clone'] | .//*[@mattooltip='Clone']";
    protected String strEntryDeleteIcon = ".//img[@mattooltip='Delete'] | .//mat-icon[contains(text(),'delete')] | .//button[@aria-label='Delete'] | .//*[@mattooltip='Delete']";

    /** Open an existing service's form by clicking its exact-name entry. */
    protected boolean openServiceForEdit(String strServiceName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement entry = findEntryByName(strServiceName);
            jsScrollIntoView(entry);
            jsClick(entry);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntServiceName);
            blResult = verifyElement(elmntServiceName);
        } catch (Exception e) {
            System.out.println("Failed to open the service form for " + strServiceName + " >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Validate a service payload: minimum size and non-empty service name (index 1). */
    protected void requireServicePayload(List<String> lstDetails, int intMinimumFields) {
        if (lstDetails == null || lstDetails.size() < intMinimumFields) {
            throw new IllegalArgumentException("Incomplete service payload: expected at least "
                    + intMinimumFields + " fields, found " + (lstDetails == null ? 0 : lstDetails.size()));
        }
        if (lstDetails.get(1) == null || lstDetails.get(1).trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Missing service name at payload index 1; refusing to act on an unspecified service");
        }
    }

    /**
     * Exact-match ownership guard for a configuration entry: exactly one
     * entry may match the name, otherwise the mutation is refused BEFORE
     * any destructive click. Mirrors the verified PracticeDirectoryPage
     * delete-guard convention.
     */
    protected void guardExactlyOneEntry(String strEntryName) {
        if (strEntryName == null || strEntryName.trim().isEmpty()) {
            throw new IllegalArgumentException("Missing entry name; refusing to act on an unspecified entry");
        }
        List<WebElement> matchingEntries = driver.findElements(
                By.xpath(strEntryByName.replace("<<NAME>>", strEntryName.trim())));
        if (matchingEntries.size() != 1) {
            throw new IllegalStateException("Exact-match guard failed for entry '" + strEntryName.trim()
                    + "': expected exactly one matching entry, found " + matchingEntries.size()
                    + "; refusing to mutate the live configuration");
        }
    }

    /** Locate a row control of an entry (drag handle, edit, clone or delete icon). */
    protected WebElement findEntryControl(WebElement entry, String strControlXPath) {
        WebElement container = findNearestContainer(entry);
        if (container == null) {
            return null;
        }
        for (WebElement control : container.findElements(By.xpath(strControlXPath))) {
            if (control.isDisplayed()) {
                return control;
            }
        }
        return null;
    }

    /**
     * Confirm a deletion. Convention: a mat-dialog confirmation appears
     * and is confirmed; when the portal deletes without a dialog, the
     * deletion toast or the entry's disappearance proves the result.
     */
    protected boolean confirmDeletion(String strEntryName) {
        boolean blResult = false;
        try {
            if (!driver.findElements(By.xpath(elmntDeleteConfirmationDialog)).isEmpty()) {
                waitForElement(elmntConfirmDeleteButton);
                jsClick(elmntConfirmDeleteButton);
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = verifyElement(txtDeletedSuccessfullyPopup)
                    || notVerifyElement(By.xpath(strEntryByName.replace("<<NAME>>", strEntryName.trim())));
        } catch (Exception e) {
            System.out.println("Failed to confirm the deletion of " + strEntryName + " >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Fee comparison tolerant of numeric formatting (e.g. 50 vs 50.00). */
    protected boolean feeValueEquals(String strExpected, String strActual) {
        if (strExpected == null || strActual == null) {
            return false;
        }
        String strExpectedValue = strExpected.trim();
        String strActualValue = strActual.trim();
        if (strExpectedValue.equals(strActualValue)) {
            return true;
        }
        try {
            return Double.parseDouble(strExpectedValue) == Double.parseDouble(strActualValue);
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /** PP-SVC-01.14: configure the service fees. Payload schema 1, 6..9 (see class note). */
    public boolean configureServiceFees(List<String> lstDetails) {
        boolean blResult = false;
        try {
            requireServicePayload(lstDetails, 10);
            if (!openServiceForEdit(lstDetails.get(1))) {
                return false;
            }
            enterValue(elmntRegisteredFee, lstDetails.get(6).trim());
            enterValue(elmntCasualFee, lstDetails.get(7).trim());
            enterValue(elmntWeekendFee, lstDetails.get(8).trim());
            enterValue(elmntAfterHoursFee, lstDetails.get(9).trim());
            blResult = clickSaveAndVerifySavedPopup();
        } catch (Exception e) {
            System.out.println("Failed to configure the service fees >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.14: verify the service fees persisted. Payload schema 1, 6..9. */
    public boolean verifyServiceFeesSaved(List<String> lstDetails) {
        boolean blResult = false;
        try {
            requireServicePayload(lstDetails, 10);
            if (!openServiceForEdit(lstDetails.get(1))) {
                return false;
            }
            blResult = feeValueEquals(lstDetails.get(6), elmntRegisteredFee.getAttribute("value"))
                    && feeValueEquals(lstDetails.get(7), elmntCasualFee.getAttribute("value"))
                    && feeValueEquals(lstDetails.get(8), elmntWeekendFee.getAttribute("value"))
                    && feeValueEquals(lstDetails.get(9), elmntAfterHoursFee.getAttribute("value"));
        } catch (Exception e) {
            System.out.println("Failed to verify the saved service fees >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.15: enable the Favourite Service toggle of the service. */
    public boolean enableFavouriteService(List<String> lstDetails) {
        boolean blResult = false;
        try {
            requireServicePayload(lstDetails, 6);
            if (!openServiceForEdit(lstDetails.get(1))) {
                return false;
            }
            jsScrollIntoView(elmntFavouriteServiceToggle);
            String strChecked = elmntFavouriteServiceToggle.getAttribute("aria-checked");
            if (strChecked == null || strChecked.trim().equalsIgnoreCase("false")) {
                jsClick(elmntFavouriteServiceToggle);
            }
            blResult = clickSaveAndVerifySavedPopup();
        } catch (Exception e) {
            System.out.println("Failed to enable the Favourite Service toggle >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.15: verify the Favourite Service toggle stays enabled after reopening. */
    public boolean verifyFavouriteServiceEnabled(List<String> lstDetails) {
        boolean blResult = false;
        try {
            requireServicePayload(lstDetails, 6);
            if (!openServiceForEdit(lstDetails.get(1))) {
                return false;
            }
            jsScrollIntoView(elmntFavouriteServiceToggle);
            String strChecked = elmntFavouriteServiceToggle.getAttribute("aria-checked");
            blResult = strChecked != null && strChecked.trim().equalsIgnoreCase("true");
        } catch (Exception e) {
            System.out.println("Failed to verify the enabled Favourite Service toggle >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.16: drag the source service entry above the target service entry. */
    public boolean dragServiceAbove(List<String> lstSourceService, List<String> lstTargetService) {
        boolean blResult = false;
        try {
            requireServicePayload(lstSourceService, 6);
            requireServicePayload(lstTargetService, 6);
            blResult = dragEntryAbove(lstSourceService.get(1), lstTargetService.get(1));
        } catch (Exception e) {
            System.out.println("Failed to drag and drop the service >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.16: drag the source category entry above the target category entry. */
    public boolean dragCategoryAbove(String strSourceCategoryName, String strTargetCategoryName) {
        boolean blResult = false;
        try {
            if (strSourceCategoryName == null || strSourceCategoryName.trim().isEmpty()
                    || strTargetCategoryName == null || strTargetCategoryName.trim().isEmpty()) {
                throw new IllegalArgumentException("Missing category name; refusing to drag");
            }
            blResult = dragEntryAbove(strSourceCategoryName.trim(), strTargetCategoryName.trim());
        } catch (Exception e) {
            System.out.println("Failed to drag and drop the category >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Drag an entry above another using the verified BasePage dragAndDrop helper. */
    protected boolean dragEntryAbove(String strSourceName, String strTargetName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement sourceHandle = findEntryControl(findEntryByName(strSourceName), strEntryDragHandle);
            WebElement targetHandle = findEntryControl(findEntryByName(strTargetName), strEntryDragHandle);
            if (sourceHandle == null || targetHandle == null) {
                throw new IllegalStateException("Drag handle not found for the entry; refusing to drag");
            }
            jsScrollIntoView(sourceHandle);
            jsScrollIntoView(targetHandle);
            dragAndDrop(sourceHandle, targetHandle);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to drag the entry above the target >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.16: verify the source service entry renders above the target. */
    public boolean verifyServiceDisplayedAbove(List<String> lstAboveService, List<String> lstBelowService) {
        boolean blResult = false;
        try {
            requireServicePayload(lstAboveService, 6);
            requireServicePayload(lstBelowService, 6);
            blResult = verifyEntryDisplayedAbove(lstAboveService.get(1), lstBelowService.get(1));
        } catch (Exception e) {
            System.out.println("Failed to verify the service displayed above the target >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.16: verify the source category entry renders above the target. */
    public boolean verifyCategoryDisplayedAbove(String strAboveCategoryName, String strBelowCategoryName) {
        boolean blResult = false;
        try {
            if (strAboveCategoryName == null || strAboveCategoryName.trim().isEmpty()
                    || strBelowCategoryName == null || strBelowCategoryName.trim().isEmpty()) {
                throw new IllegalArgumentException("Missing category name; refusing to compare positions");
            }
            blResult = verifyEntryDisplayedAbove(strAboveCategoryName.trim(), strBelowCategoryName.trim());
        } catch (Exception e) {
            System.out.println("Failed to verify the category displayed above the target >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Compare rendered positions: above = smaller Y, or same Y and smaller X. */
    protected boolean verifyEntryDisplayedAbove(String strAboveName, String strBelowName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement entryAbove = findEntryByName(strAboveName);
            WebElement entryBelow = findEntryByName(strBelowName);
            int intYAbove = entryAbove.getLocation().getY();
            int intYBelow = entryBelow.getLocation().getY();
            if (intYAbove < intYBelow) {
                blResult = true;
            } else if (intYAbove == intYBelow) {
                blResult = entryAbove.getLocation().getX() < entryBelow.getLocation().getX();
            }
        } catch (Exception e) {
            System.out.println("Failed to compare the rendered entry positions >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.17: clone the service via its row clone control. */
    public boolean cloneService(List<String> lstDetails) {
        boolean blResult = false;
        try {
            requireServicePayload(lstDetails, 6);
            guardExactlyOneEntry(lstDetails.get(1));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement entry = findEntryByName(lstDetails.get(1));
            WebElement cloneControl = findEntryControl(entry, strEntryCloneIcon);
            if (cloneControl == null) {
                throw new IllegalStateException("Clone control not found for service "
                        + lstDetails.get(1).trim() + "; refusing to clone");
            }
            jsScrollIntoView(cloneControl);
            jsClick(cloneControl);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // Convention: cloning opens the service form prefilled with the
            // cloned values, which is saved; a portal that creates the clone
            // inline without a form is still covered by the verification step.
            if (!driver.findElements(
                    By.xpath("//input[@formcontrolname='ServiceName']")).isEmpty()) {
                blResult = clickSaveAndVerifySavedPopup();
            } else {
                blResult = true;
            }
        } catch (Exception e) {
            System.out.println("Failed to clone the service >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-SVC-01.17: verify the cloned service is displayed. Convention:
     * the clone carries the source service name with a portal-specific
     * prefix or suffix (e.g. "Copy of <name>"), so an entry containing
     * the source name but not equal to it identifies the clone; the
     * clone's container must also show the source subtitle/description.
     */
    public boolean verifyClonedServiceSaved(List<String> lstDetails) {
        boolean blResult = false;
        try {
            requireServicePayload(lstDetails, 6);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String strServiceName = lstDetails.get(1).trim();
            List<WebElement> matchingEntries = driver.findElements(
                    By.xpath(strEntryContainsText.replace("<<NAME>>", strServiceName)));
            boolean blCloneFound = false;
            for (WebElement entry : matchingEntries) {
                if (!entry.getText().trim().equalsIgnoreCase(strServiceName)) {
                    blCloneFound = true;
                    WebElement cloneContainer = findNearestContainer(entry);
                    blResult = cloneContainer != null
                            && cloneContainer.getText().contains(lstDetails.get(2).trim())
                            && cloneContainer.getText().contains(lstDetails.get(3).trim());
                    break;
                }
            }
            blResult = blCloneFound && blResult;
        } catch (Exception e) {
            System.out.println("Failed to verify the cloned service >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.18: edit the service with the updated details (see class note for schemas). */
    public boolean editServiceDetails(List<String> lstFixture, List<String> lstEditDetails) {
        boolean blResult = false;
        try {
            if (lstFixture == null || lstFixture.size() < 6) {
                throw new IllegalArgumentException("Incomplete service fixture payload: expected 6 base fields, found "
                        + (lstFixture == null ? 0 : lstFixture.size()));
            }
            if (lstEditDetails == null || lstEditDetails.size() < 5) {
                throw new IllegalArgumentException("Incomplete service edit payload: expected 5 fields, found "
                        + (lstEditDetails == null ? 0 : lstEditDetails.size()));
            }
            if (!openServiceForEdit(lstFixture.get(1))) {
                return false;
            }
            enterValue(elmntServiceName, lstEditDetails.get(0).trim());
            enterValue(elmntServiceSubtitle, lstEditDetails.get(1).trim());
            enterValue(elmntServiceDescription, lstEditDetails.get(2).trim());
            jsScrollIntoView(elmntServiceIcon);
            jsClick(elmntServiceIcon);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement iconOption = driver.findElement(
                    By.xpath(strDropdownOption.replace("<<NAME>>", lstEditDetails.get(3).trim())));
            waitForElement(iconOption);
            jsClick(iconOption);
            enterValue(elmntServiceDuration, lstEditDetails.get(4).trim());
            blResult = clickSaveAndVerifySavedPopup();
        } catch (Exception e) {
            System.out.println("Failed to edit the service >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.18: verify the edited service details persisted (schema 0..4). */
    public boolean verifyServiceEditSaved(List<String> lstEditDetails) {
        boolean blResult = false;
        try {
            if (lstEditDetails == null || lstEditDetails.size() < 5) {
                throw new IllegalArgumentException("Incomplete service edit payload: expected 5 fields, found "
                        + (lstEditDetails == null ? 0 : lstEditDetails.size()));
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = verifyServiceDisplayed(lstEditDetails.get(0).trim());
            if (blResult) {
                WebElement serviceContainer = findNearestContainer(findEntryByName(lstEditDetails.get(0).trim()));
                String strContainerText = serviceContainer.getText();
                blResult = strContainerText.contains(lstEditDetails.get(1).trim())
                        && strContainerText.contains(lstEditDetails.get(2).trim())
                        && strContainerText.contains(lstEditDetails.get(4).trim());
            }
        } catch (Exception e) {
            System.out.println("Failed to verify the edited service >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.18: edit the service category to its new name. */
    public boolean editServiceCategory(String strOldCategoryName, String strNewCategoryName) {
        boolean blResult = false;
        try {
            if (strOldCategoryName == null || strOldCategoryName.trim().isEmpty()
                    || strNewCategoryName == null || strNewCategoryName.trim().isEmpty()) {
                throw new IllegalArgumentException("Missing category name; refusing to edit");
            }
            guardExactlyOneEntry(strOldCategoryName);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement entry = findEntryByName(strOldCategoryName);
            WebElement editControl = findEntryControl(entry, strEntryEditIcon);
            if (editControl == null) {
                throw new IllegalStateException("Edit control not found for category "
                        + strOldCategoryName.trim() + "; refusing to edit");
            }
            jsScrollIntoView(editControl);
            jsClick(editControl);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntServiceCategoryName);
            enterValue(elmntServiceCategoryName, strNewCategoryName.trim());
            blResult = clickSaveAndVerifySavedPopup();
        } catch (Exception e) {
            System.out.println("Failed to edit the service category >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.19: delete the automation-owned service. */
    public boolean deleteService(List<String> lstDetails) {
        boolean blResult = false;
        try {
            requireServicePayload(lstDetails, 6);
            // Exact-match ownership guard BEFORE any destructive click.
            guardExactlyOneEntry(lstDetails.get(1));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement entry = findEntryByName(lstDetails.get(1));
            WebElement deleteControl = findEntryControl(entry, strEntryDeleteIcon);
            if (deleteControl == null) {
                throw new IllegalStateException("Delete control not found for service "
                        + lstDetails.get(1).trim() + "; refusing to delete");
            }
            jsScrollIntoView(deleteControl);
            jsClick(deleteControl);
            blResult = confirmDeletion(lstDetails.get(1));
        } catch (Exception e) {
            System.out.println("Failed to delete the service >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.19: verify the deleted service no longer displays. */
    public boolean verifyServiceNotDisplayed(List<String> lstDetails) {
        boolean blResult = false;
        try {
            requireServicePayload(lstDetails, 6);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = notVerifyElement(
                    By.xpath(strEntryByName.replace("<<NAME>>", lstDetails.get(1).trim())));
        } catch (Exception e) {
            System.out.println("Failed to verify the deleted service is not displayed >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.20: delete the automation-owned, empty service category. */
    public boolean deleteServiceCategory(String strCategoryName) {
        boolean blResult = false;
        try {
            if (strCategoryName == null || strCategoryName.trim().isEmpty()) {
                throw new IllegalArgumentException("Missing category name; refusing to delete");
            }
            // Exact-match ownership guard BEFORE any destructive click.
            guardExactlyOneEntry(strCategoryName);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement entry = findEntryByName(strCategoryName);
            WebElement deleteControl = findEntryControl(entry, strEntryDeleteIcon);
            if (deleteControl == null) {
                throw new IllegalStateException("Delete control not found for category "
                        + strCategoryName.trim() + "; refusing to delete");
            }
            jsScrollIntoView(deleteControl);
            jsClick(deleteControl);
            blResult = confirmDeletion(strCategoryName);
        } catch (Exception e) {
            System.out.println("Failed to delete the service category >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.20: verify the deleted category no longer displays. */
    public boolean verifyServiceCategoryNotDisplayed(String strCategoryName) {
        boolean blResult = false;
        try {
            if (strCategoryName == null || strCategoryName.trim().isEmpty()) {
                throw new IllegalArgumentException("Missing category name; refusing to verify");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = notVerifyElement(
                    By.xpath(strEntryByName.replace("<<NAME>>", strCategoryName.trim())));
        } catch (Exception e) {
            System.out.println("Failed to verify the deleted category is not displayed >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.21: copy pricing from a Locations or Services source into the service. */
    public boolean copyServicePricing(List<String> lstDetails) {
        boolean blResult = false;
        try {
            requireServicePayload(lstDetails, 8);
            if (!openServiceForEdit(lstDetails.get(1))) {
                return false;
            }
            jsScrollIntoView(elmntPricingTab);
            jsClick(elmntPricingTab);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            selectPricingSourceType(lstDetails.get(6).trim());
            selectPricingSourceName(lstDetails.get(7).trim());
            jsScrollIntoView(elmntCopyPricingButton);
            waitForElement(elmntCopyPricingButton);
            jsClick(elmntCopyPricingButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntNextButton);
            jsClick(elmntNextButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntUpdateServiceButton);
            jsClick(elmntUpdateServiceButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = verifyElement(txtUpdatedSuccessfullyPopup);
        } catch (Exception e) {
            System.out.println("Failed to copy the pricing for the service >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Select the pricing source type (Locations or Services). */
    protected void selectPricingSourceType(String strSourceType) {
        List<WebElement> radioOptions = driver.findElements(
                By.xpath(strOptionRadio.replace("<<NAME>>", strSourceType)));
        if (!radioOptions.isEmpty()) {
            jsScrollIntoView(radioOptions.get(0));
            jsClick(radioOptions.get(0));
            return;
        }
        jsScrollIntoView(elmntPricingSourceTypeSelect);
        jsClick(elmntPricingSourceTypeSelect);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        WebElement sourceTypeOption = waitForElement(
                By.xpath(strDropdownOption.replace("<<NAME>>", strSourceType)));
        jsClick(sourceTypeOption);
    }

    /** Select the pricing source name (a location or a service). */
    protected void selectPricingSourceName(String strSourceName) {
        jsScrollIntoView(elmntPricingSourceNameSelect);
        jsClick(elmntPricingSourceNameSelect);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        WebElement sourceOption = waitForElement(
                By.xpath(strDropdownOption.replace("<<NAME>>", strSourceName)));
        jsClick(sourceOption);
    }

    /** PP-SVC-01.21: verify the copied pricing persisted (schema 1, 6..8). */
    public boolean verifyCopiedPricingSaved(List<String> lstDetails) {
        boolean blResult = false;
        try {
            requireServicePayload(lstDetails, 8);
            if (!openServiceForEdit(lstDetails.get(1))) {
                return false;
            }
            jsScrollIntoView(elmntPricingTab);
            jsClick(elmntPricingTab);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (lstDetails.size() > 8 && lstDetails.get(8) != null && !lstDetails.get(8).trim().isEmpty()) {
                // An explicit expected fee is asserted exactly.
                blResult = feeValueEquals(lstDetails.get(8), elmntRegisteredFee.getAttribute("value"));
            } else {
                // Without a known source fee amount, the copy is proven by
                // the registered fee being populated after the copy.
                String strRegisteredFee = elmntRegisteredFee.getAttribute("value");
                blResult = strRegisteredFee != null && !strRegisteredFee.trim().isEmpty();
            }
        } catch (Exception e) {
            System.out.println("Failed to verify the copied pricing >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.22/.23: configure the service duration type (Slot or Minutes). */
    public boolean configureServiceDurationType(List<String> lstDetails) {
        boolean blResult = false;
        try {
            requireServicePayload(lstDetails, 7);
            if (!openServiceForEdit(lstDetails.get(1))) {
                return false;
            }
            selectDurationType(lstDetails.get(6).trim());
            if (lstDetails.size() > 7 && lstDetails.get(7) != null && !lstDetails.get(7).trim().isEmpty()) {
                enterValue(elmntServiceDuration, lstDetails.get(7).trim());
            }
            waitForElement(elmntNextButton);
            jsClick(elmntNextButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntUpdateServiceButton);
            jsClick(elmntUpdateServiceButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = verifyElement(txtUpdatedSuccessfullyPopup);
        } catch (Exception e) {
            System.out.println("Failed to configure the service duration type >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Select the duration type option (Slot or Minutes) in the service form. */
    protected void selectDurationType(String strDurationType) {
        List<WebElement> radioOptions = driver.findElements(
                By.xpath(strDurationTypeOption.replace("<<NAME>>", strDurationType)));
        if (radioOptions.isEmpty()) {
            radioOptions = driver.findElements(
                    By.xpath(strOptionRadio.replace("<<NAME>>", strDurationType)));
        }
        if (!radioOptions.isEmpty()) {
            jsScrollIntoView(radioOptions.get(0));
            jsClick(radioOptions.get(0));
            return;
        }
        List<WebElement> durationSelects = driver.findElements(
                By.xpath("//mat-select[@formcontrolname='DurationType']"));
        if (durationSelects.isEmpty()) {
            throw new IllegalStateException("Duration type control not found for value '" + strDurationType + "'");
        }
        jsScrollIntoView(durationSelects.get(0));
        jsClick(durationSelects.get(0));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        WebElement typeOption = waitForElement(
                By.xpath(strDropdownOption.replace("<<NAME>>", strDurationType)));
        jsClick(typeOption);
    }

    /** PP-SVC-01.22/.23: verify the duration type persisted for the service. */
    public boolean verifyServiceDurationTypeSaved(List<String> lstDetails) {
        boolean blResult = false;
        try {
            requireServicePayload(lstDetails, 7);
            if (!openServiceForEdit(lstDetails.get(1))) {
                return false;
            }
            String strDurationType = lstDetails.get(6).trim();
            List<WebElement> radioOptions = driver.findElements(
                    By.xpath(strDurationTypeOption.replace("<<NAME>>", strDurationType)));
            if (radioOptions.isEmpty()) {
                radioOptions = driver.findElements(
                        By.xpath(strOptionRadio.replace("<<NAME>>", strDurationType)));
            }
            if (!radioOptions.isEmpty()) {
                WebElement radioButton = radioOptions.get(0)
                        .findElement(By.xpath("./ancestor::mat-radio-button[1]"));
                String strChecked = radioButton.getAttribute("aria-checked");
                String strClass = radioButton.getAttribute("class");
                blResult = (strChecked != null && strChecked.trim().equalsIgnoreCase("true"))
                        || (strClass != null && strClass.contains("mat-radio-checked"));
            } else {
                // mat-select fallback: the closed select must show the type text.
                List<WebElement> durationSelects = driver.findElements(
                        By.xpath("//mat-select[@formcontrolname='DurationType']"));
                if (durationSelects.isEmpty()) {
                    throw new IllegalStateException("Duration type control not found for value '"
                            + strDurationType + "'");
                }
                blResult = durationSelects.get(0).getText().trim().contains(strDurationType);
            }
        } catch (Exception e) {
            System.out.println("Failed to verify the saved duration type >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.24: select the service providers for the given location. */
    public boolean selectServiceProviders(List<String> lstDetails) {
        boolean blResult = false;
        try {
            requireServicePayload(lstDetails, 8);
            if (!openServiceForEdit(lstDetails.get(1))) {
                return false;
            }
            jsScrollIntoView(elmntLocationAndProviderTab);
            jsClick(elmntLocationAndProviderTab);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntServiceLocationSelect);
            jsClick(elmntServiceLocationSelect);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement locationOption = waitForElement(
                    By.xpath(strDropdownOption.replace("<<NAME>>", lstDetails.get(6).trim())));
            jsClick(locationOption);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            for (String strProvider : lstDetails.get(7).split("\\|")) {
                String strProviderName = strProvider.trim();
                if (strProviderName.isEmpty()) {
                    continue;
                }
                List<WebElement> providerControls = driver.findElements(
                        By.xpath(strOptionCheckbox.replace("<<NAME>>", strProviderName)));
                // HPI dedup convention: the provider must be listed exactly once.
                if (providerControls.size() != 1) {
                    throw new IllegalStateException("Provider '" + strProviderName + "' is listed "
                            + providerControls.size() + " times; expected exactly one entry");
                }
                jsScrollIntoView(providerControls.get(0));
                String strChecked = providerControls.get(0).getAttribute("aria-checked");
                if (strChecked == null || strChecked.trim().equalsIgnoreCase("false")) {
                    jsClick(providerControls.get(0));
                }
            }
            blResult = clickSaveAndVerifySavedPopup();
        } catch (Exception e) {
            System.out.println("Failed to select the service providers >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.24: verify the selected providers persisted for the location. */
    public boolean verifyServiceProvidersSaved(List<String> lstDetails) {
        boolean blResult = false;
        try {
            requireServicePayload(lstDetails, 8);
            if (!openServiceForEdit(lstDetails.get(1))) {
                return false;
            }
            jsScrollIntoView(elmntLocationAndProviderTab);
            jsClick(elmntLocationAndProviderTab);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntServiceLocationSelect);
            jsClick(elmntServiceLocationSelect);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement locationOption = waitForElement(
                    By.xpath(strDropdownOption.replace("<<NAME>>", lstDetails.get(6).trim())));
            jsClick(locationOption);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            for (String strProvider : lstDetails.get(7).split("\\|")) {
                String strProviderName = strProvider.trim();
                if (strProviderName.isEmpty()) {
                    continue;
                }
                List<WebElement> providerControls = driver.findElements(
                        By.xpath(strOptionCheckbox.replace("<<NAME>>", strProviderName)));
                // HPI dedup convention: the provider must be listed exactly once.
                if (providerControls.size() != 1) {
                    throw new IllegalStateException("Provider '" + strProviderName + "' is listed "
                            + providerControls.size() + " times; expected exactly one entry");
                }
                String strChecked = providerControls.get(0).getAttribute("aria-checked");
                blResult = strChecked != null && strChecked.trim().equalsIgnoreCase("true");
                if (!blResult) {
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println("Failed to verify the saved service providers >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.25: select the service locations. */
    public boolean selectServiceLocations(List<String> lstDetails) {
        boolean blResult = false;
        try {
            requireServicePayload(lstDetails, 7);
            if (!openServiceForEdit(lstDetails.get(1))) {
                return false;
            }
            for (String strLocation : lstDetails.get(6).split("\\|")) {
                String strLocationName = strLocation.trim();
                if (strLocationName.isEmpty()) {
                    continue;
                }
                List<WebElement> locationControls = driver.findElements(
                        By.xpath(strOptionCheckbox.replace("<<NAME>>", strLocationName)));
                if (locationControls.isEmpty()) {
                    throw new IllegalStateException("Location checkbox not found for location '"
                            + strLocationName + "'");
                }
                jsScrollIntoView(locationControls.get(0));
                String strChecked = locationControls.get(0).getAttribute("aria-checked");
                if (strChecked == null || strChecked.trim().equalsIgnoreCase("false")) {
                    jsClick(locationControls.get(0));
                }
            }
            blResult = clickSaveAndVerifySavedPopup();
        } catch (Exception e) {
            System.out.println("Failed to select the service locations >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.25: verify the selected service locations persisted. */
    public boolean verifyServiceLocationsSaved(List<String> lstDetails) {
        boolean blResult = false;
        try {
            requireServicePayload(lstDetails, 7);
            if (!openServiceForEdit(lstDetails.get(1))) {
                return false;
            }
            for (String strLocation : lstDetails.get(6).split("\\|")) {
                String strLocationName = strLocation.trim();
                if (strLocationName.isEmpty()) {
                    continue;
                }
                List<WebElement> locationControls = driver.findElements(
                        By.xpath(strOptionCheckbox.replace("<<NAME>>", strLocationName)));
                if (locationControls.isEmpty()) {
                    throw new IllegalStateException("Location checkbox not found for location '"
                            + strLocationName + "'");
                }
                String strChecked = locationControls.get(0).getAttribute("aria-checked");
                blResult = strChecked != null && strChecked.trim().equalsIgnoreCase("true");
                if (!blResult) {
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println("Failed to verify the saved service locations >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.26: enable the service. */
    public boolean enableService(List<String> lstDetails) {
        boolean blResult = false;
        try {
            requireServicePayload(lstDetails, 6);
            if (!openServiceForEdit(lstDetails.get(1))) {
                return false;
            }
            jsScrollIntoView(elmntServiceEnabledToggle);
            String strChecked = elmntServiceEnabledToggle.getAttribute("aria-checked");
            if (strChecked == null || strChecked.trim().equalsIgnoreCase("false")) {
                jsClick(elmntServiceEnabledToggle);
            }
            blResult = clickSaveAndVerifySavedPopup();
        } catch (Exception e) {
            System.out.println("Failed to enable the service >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-SVC-01.26: verify the service stays enabled after reopening. */
    public boolean verifyServiceEnabled(List<String> lstDetails) {
        boolean blResult = false;
        try {
            requireServicePayload(lstDetails, 6);
            if (!openServiceForEdit(lstDetails.get(1))) {
                return false;
            }
            jsScrollIntoView(elmntServiceEnabledToggle);
            String strChecked = elmntServiceEnabledToggle.getAttribute("aria-checked");
            blResult = strChecked != null && strChecked.trim().equalsIgnoreCase("true");
        } catch (Exception e) {
            System.out.println("Failed to verify the enabled service >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-SVC-02.03 (batch svc02): create a service with NO category. The
     * payload keeps the svc01 create schema (0 category — EMPTY here;
     * 1 service name; 2 subtitle; 3 description; 4 icon; 5 duration);
     * the category mat-select is left untouched so the service saves
     * category-less. Convention-based; pending live certification.
     */
    public boolean createServiceWithoutCategory(List<String> lstDetails) {
        boolean blResult = false;
        try {
            if (lstDetails == null || lstDetails.size() < 6) {
                throw new IllegalArgumentException(
                        "Incomplete service payload: expected 6 base fields, found "
                                + (lstDetails == null ? 0 : lstDetails.size()));
            }
            if (lstDetails.get(0) != null && !lstDetails.get(0).trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Category field must be empty for the category-less service payload; refusing to create");
            }
            if (lstDetails.get(1) == null || lstDetails.get(1).trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Missing service name at payload index 1; refusing to create an unspecified service");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddServiceButton);
            jsClick(elmntAddServiceButton);
            waitForElement(elmntServiceName);
            enterValue(elmntServiceName, lstDetails.get(1).trim());
            enterValue(elmntServiceSubtitle, lstDetails.get(2).trim());
            enterValue(elmntServiceDescription, lstDetails.get(3).trim());
            jsScrollIntoView(elmntServiceIcon);
            jsClick(elmntServiceIcon);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement iconOption = driver.findElement(
                    By.xpath(strDropdownOption.replace("<<NAME>>", lstDetails.get(4).trim())));
            waitForElement(iconOption);
            jsClick(iconOption);
            enterValue(elmntServiceDuration, lstDetails.get(5).trim());
            blResult = clickSaveAndVerifySavedPopup();
        } catch (Exception e) {
            System.out.println("Failed to create the category-less service >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }
}
