package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Page object for the provider "Configure Services" module (service-based
 * appointments), checklist cases PP-SVC-01.01 to PP-SVC-02.03.
 *
 * <h2>Ground truth (rewritten from UAT DOM dumps, read-only)</h2>
 * Every locator in this class is quoted from one of these captured dumps and
 * carries the dump file name in the comment above it:
 * <ul>
 *   <li>{@code diag-cs-final.html} - the Configure Services landing page for
 *       Rainbow Medical Centre (4 categories, Favourites empty).</li>
 *   <li>{@code diag-add-cat-dialog.html} - the same page with the
 *       "Add Service Category" dialog open (one textarea, Cancel / Add
 *       Category buttons).</li>
 *   <li>{@code diag-service-config.html} - the same page with the service
 *       create form open at step 1 ("Add New Services"), Pricing tab active.</li>
 * </ul>
 * No locator in this class is convention-based. Where the portal control was
 * never captured, the method fails fast with an
 * {@link UnsupportedOperationException} that names the missing ground truth;
 * it never guesses a locator and never silently passes.
 *
 * <h2>Landing page facts that shaped this rewrite</h2>
 * <ul>
 *   <li>The page marker is the {@code h1.view-info} "Configure Services".</li>
 *   <li>{@code add-service-btn} is shared by the page-level
 *       "+ ADD SERVICE CATEGORY" button and by the per-category
 *       "+ Add New Services" buttons, so both locators are scoped by label.</li>
 *   <li>Categories are {@code mat-card} children of
 *       {@code div.category-list}; the name lives in
 *       {@code span.category-name}. Names are rendered lower-cased by the
 *       portal (e.g. "skin health"), so every category comparison here is
 *       case-insensitive.</li>
 *   <li>Service names live in {@code div.service-name > u} inside
 *       {@code div.cdk-drag.service} rows; the row toggle
 *       {@code mat-slide-toggle.service-toggle} is the only persisted
 *       enable/favourite state on the row. There is no favourite star.</li>
 *   <li>Consultation modes are only persisted as the three
 *       {@code span.consultation-icons} ligatures
 *       ({@code location_on}/{@code smartphone}/{@code videocam}) with
 *       {@code custom-icon-active}/{@code custom-icon-inactive} classes.
 *       The row action group reuses the {@code consultation-icons} class,
 *       so the mode icons are selected by the custom-icon classes.</li>
 *   <li>No success toast, snackbar, Save span or "Changes Saved
 *       Successfully" text exists anywhere in the Configure Services dumps.
 *       Every save in this page object is therefore verified by the
 *       row/card that the save must produce.</li>
 * </ul>
 *
 * <h2>NOT-IN-DUMPS fail-fast policy</h2>
 * These controls/states were never captured, so the owning method throws
 * instead of guessing: the Add Category dialog visibility control (the dialog
 * has one field only), the category-tag click-to-toggle behaviour, the service
 * form step 2 (Locations &amp; Providers tab content and its submit button), the
 * delete confirmation dialog, the clone result state, the icon picker option
 * list, the duration value option list, the copy-pricing source options and
 * the category-less "add service" affordance.
 *
 * <h2>Payload schemas (semicolon lists, validated before any index read)</h2>
 * <pre>
 *   createServiceWithDetails          : 0 category; 1 name; 2 subtitle;
 *                                       3 internal description; 4 icon; 5 duration
 *   createServiceWithConsultationMode : 0..5 as above; 6 modes, '|'-separated
 *                                       (Visit / Phone / Video)
 *   createServiceWithBookingRoute     : 0..5 as above; 6 route label
 *   configureServiceFees              : 1 name; 6 registered; 7 casual;
 *                                       8 weekend; 9 after hours
 *   enableFavouriteService            : 1 name
 *   dragServiceAbove                  : 1 name (both lists)
 *   cloneService                      : 1 name; 2 subtitle; 3 description
 *   editServiceDetails                : fixture 0..5; edit 0 new name, 1 subtitle,
 *                                       2 internal description, 3 icon, 4 duration
 *   deleteService                     : 1 name
 *   copyServicePricing                : 1 name; 6 source type; 7 source name;
 *                                       8 expected fee (optional)
 *   configureServiceDurationType      : 1 name; 6 Slot|Minutes; 7 value (optional)
 *   selectServiceProviders            : 1 name; 6 location; 7 providers
 *   selectServiceLocations            : 1 name; 6 locations, '|'-separated
 *   enableService                     : 1 name
 * </pre>
 */
public class ConfigureServicesPage extends BasePage {

    public ConfigureServicesPage(WebDriver driver) {
        super(driver);
    }

    // ==================================================================
    // Landing page locators — diag-cs-final.html
    // ==================================================================

    /** diag-cs-final.html §2.a — page marker: &lt;h1 class="view-info"&gt; Configure Services &lt;/h1&gt;. */
    private static final String XP_CS_PAGE_HEADER =
            "//h1[contains(@class,'view-info') and normalize-space()='Configure Services']";

    /** diag-cs-final.html §2.c — page-level "+ ADD SERVICE CATEGORY"; add-service-btn is shared with the per-category buttons. */
    private static final String XP_ADD_CATEGORY_BUTTON =
            "//button[contains(@class,'add-service-btn')][.//span[contains(@class,'plus-icon')]]"
                    + "[contains(normalize-space(.),'ADD SERVICE CATEGORY')]";

    /** diag-cs-final.html §2.d — category cards are direct children of div.cdk-drop-list.category-list. */
    private static final String XP_CATEGORY_CARDS =
            "//div[contains(@class,'category-list')]/mat-card";

    /** diag-cs-final.html §2.d — category name span (rendered lower-cased, compared case-insensitively). */
    private static final String XP_CATEGORY_NAME_IN_CARD = ".//span[contains(@class,'category-name')]";

    /** diag-cs-final.html §2.d — category header edit icon (the edit-icon class exists only on category headers). */
    private static final String XP_CATEGORY_EDIT_ICON =
            ".//div[contains(@class,'category-header')]//mat-icon[@mattooltip='Edit']";

    /** diag-cs-final.html §2.d — category header delete icon. */
    private static final String XP_CATEGORY_DELETE_ICON =
            ".//div[contains(@class,'category-header')]//mat-icon[@mattooltip='Delete']";

    /** diag-cs-final.html §2.d — visibility tag: class visualtrue / visualfalse plus ligature visibility / visibility_off. */
    private static final String XP_CATEGORY_VISIBILITY_TAG =
            ".//span[contains(@class,'category-tag')]";

    /** diag-cs-final.html §2.d — the tag's ligature icon (visibility / visibility_off). */
    private static final String XP_CATEGORY_VISIBILITY_ICON =
            ".//span[contains(@class,'category-tag')]//mat-icon";

    /** diag-cs-final.html §2.d — category drag handle (mat-icon.cdk-drag-handle in the category header). */
    private static final String XP_CATEGORY_DRAG_HANDLE =
            ".//div[contains(@class,'category-header')]//mat-icon[contains(@class,'cdk-drag-handle')]";

    /** diag-cs-final.html §2.e — service rows are div.cdk-drag.service children of div.cdk-drop-list.service-list. */
    private static final String XP_SERVICE_ROWS =
            "//div[contains(@class,'service-list')]/div[contains(@class,'cdk-drag')][contains(@class,'service')]";

    /** diag-cs-final.html §2.e — service name cell: div.service-name &gt; u.cursor-pointer. */
    private static final String XP_SERVICE_NAME_IN_ROW = ".//div[contains(@class,'service-name')]/u";

    /** diag-cs-final.html §2.e — subtitle cell: div.service-desc (renders &amp;nbsp; when empty, trimmed before compare). */
    private static final String XP_SERVICE_SUBTITLE_IN_ROW = ".//div[contains(@class,'service-desc')]";

    /** diag-cs-final.html §2.e — the row enable switch: mat-slide-toggle.service-toggle &gt; button[role=switch]. */
    private static final String XP_SERVICE_TOGGLE_IN_ROW =
            ".//mat-slide-toggle[contains(@class,'service-toggle')]//button[@role='switch']";

    /** diag-cs-final.html §2.f — duration metric text ("1 Slot", "40 mins", "15 mins"). */
    private static final String XP_SERVICE_DURATION_IN_ROW = ".//span[contains(@class,'duration')]";

    /** diag-cs-final.html §2.f — persisted consultation-mode icons (only these carry the custom-icon-active/inactive classes). */
    private static final String XP_SERVICE_MODE_ICONS_IN_ROW =
            ".//span[contains(@class,'consultation-icons')]//mat-icon"
                    + "[contains(@class,'custom-icon-active') or contains(@class,'custom-icon-inactive')]";

    /** diag-cs-final.html §2.f — service icon image (the provider-count person.svg is excluded). */
    private static final String XP_SERVICE_ICON_IN_ROW =
            ".//div[contains(@class,'service-metrics')]//img[contains(@src,'.svg')]"
                    + "[not(contains(@src,'person.svg'))]";

    /** diag-cs-final.html §2.g — row edit action (no edit-icon class on service rows). */
    private static final String XP_SERVICE_EDIT_ICON =
            ".//div[contains(@class,'action-group')]//mat-icon[@mattooltip='Edit']";

    /** diag-cs-final.html §2.g — row clone action: img[mattooltip='Clone']. */
    private static final String XP_SERVICE_CLONE_ICON =
            ".//div[contains(@class,'action-group')]//img[@mattooltip='Clone']";

    /** diag-cs-final.html §2.g — row delete action. */
    private static final String XP_SERVICE_DELETE_ICON =
            ".//div[contains(@class,'action-group')]//mat-icon[@mattooltip='Delete']";

    /** diag-cs-final.html §2.e — service drag handle. */
    private static final String XP_SERVICE_DRAG_HANDLE = ".//mat-icon[contains(@class,'cdk-drag-handle')]";

    /** diag-cs-final.html §2.h — per-category "+ Add New Services" button inside the category card. */
    private static final String XP_ADD_NEW_SERVICES_BUTTON =
            ".//button[contains(@class,'add-service-btn')][contains(normalize-space(.),'Add New Services')]";

    // ==================================================================
    // Add Service Category dialog locators — diag-add-cat-dialog.html
    // ==================================================================

    /** diag-add-cat-dialog.html §3.a — dialog title "Add Service Category". */
    private static final String XP_CATEGORY_DIALOG_TITLE =
            "//app-add-categories//h2[normalize-space()='Add Service Category']";

    /** diag-add-cat-dialog.html §3.b — the only field: a textarea, not an input, with no formcontrolname. */
    private static final String XP_CATEGORY_NAME_FIELD =
            "//app-add-categories//textarea[@placeholder='Service Category Name']";

    /** diag-add-cat-dialog.html §3.c — submit button.continue-btn (label "Add Category"), once enabled by the textarea. */
    private static final String XP_CATEGORY_SUBMIT_ENABLED =
            "//app-add-categories//button[contains(@class,'continue-btn')][not(@disabled)]";

    /** diag-add-cat-dialog.html §3.c — cancel button. */
    private static final String XP_CATEGORY_CANCEL =
            "//app-add-categories//button[contains(@class,'cancel-btn')]";

    // ==================================================================
    // Service form step 1 locators — diag-service-config.html
    // ==================================================================

    /** diag-service-config.html §4 — the single open form; serviceName exists only in this form. */
    private static final String XP_SERVICE_FORM = "//form[.//input[@name='serviceName']]";

    /** diag-service-config.html §4.a — Service Name (name="serviceName", required). */
    private static final String XP_SERVICE_NAME_INPUT =
            XP_SERVICE_FORM + "//input[@name='serviceName']";

    /** diag-service-config.html §4.a — "Service Subtitle" is name="description" (the UI's internal text is elsewhere). */
    private static final String XP_SERVICE_SUBTITLE_INPUT =
            XP_SERVICE_FORM + "//input[@name='description']";

    /** diag-service-config.html §4.a — "Internal Description" is name="internalDescription". */
    private static final String XP_SERVICE_INTERNAL_DESCRIPTION_INPUT =
            XP_SERVICE_FORM + "//input[@name='internalDescription']";

    /** diag-service-config.html §4.b — "Enable Favourite" setting-block slide toggle (no formcontrolname). */
    private static final String XP_FAVOURITE_TOGGLE =
            XP_SERVICE_FORM + "//div[contains(@class,'setting-block')]"
                    + "[.//label[contains(.,'Enable Favourite')]]//button[@role='switch']";

    /** diag-service-config.html §4.c — duration type radios (mat-radio-button value="Slot" / value="Minutes"). */
    private static final String XP_DURATION_RADIO_SLOT_INPUT =
            XP_SERVICE_FORM + "//mat-radio-button[@value='Slot']//input[@type='radio']";

    /** diag-service-config.html §4.c — Minutes radio. */
    private static final String XP_DURATION_RADIO_MINUTES_INPUT =
            XP_SERVICE_FORM + "//mat-radio-button[@value='Minutes']//input[@type='radio']";

    /** diag-service-config.html §4.c — the mat-select of the Slot row (the other row's select is disabled). */
    private static final String XP_DURATION_VALUE_SELECT_SLOT =
            XP_SERVICE_FORM + "//div[contains(@class,'duration-selection')]"
                    + "[.//mat-radio-button[@value='Slot']]//mat-select";

    /** diag-service-config.html §4.c — the mat-select of the Minutes row. */
    private static final String XP_DURATION_VALUE_SELECT_MINUTES =
            XP_SERVICE_FORM + "//div[contains(@class,'duration-selection')]"
                    + "[.//mat-radio-button[@value='Minutes']]//mat-select";

    /** diag-service-config.html §4.d — the rendered icon grid of the "Select Icon" setting-block. */
    private static final String XP_ICON_PICKER_IMAGES =
            XP_SERVICE_FORM + "//div[contains(@class,'setting-block')]"
                    + "[.//label[contains(.,'Select Icon')]]//img";

    /** diag-service-config.html §4.e — consultation mode switches; stable name attributes ModeVisit/ModePhone/ModeVideo. */
    private static final String XP_CONSULTATION_MODE_SWITCH_PREFIX =
            XP_SERVICE_FORM + "//button[@role='switch'][@name='";

    /** diag-service-config.html §4.f — booking route switches: IsMyUsualProviderEnabled ... IsMyUsualLocationEnabled. */
    private static final String XP_ROUTE_SWITCH_PREFIX =
            XP_SERVICE_FORM + "//button[@role='switch'][@name='";

    /** diag-service-config.html §4.g — the Pricing tab (class token check; text label exact). */
    private static final String XP_PRICING_TAB =
            "//div[contains(concat(' ', normalize-space(@class), ' '), ' tab ')]"
                    + "[.//span[normalize-space()='Pricing']]";

    /** diag-service-config.html §4.g — the Locations &amp; Providers tab (content is NOT-IN-DUMPS). */
    private static final String XP_LOCATIONS_AND_PROVIDERS_TAB =
            "//div[contains(concat(' ', normalize-space(@class), ' '), ' tab ')]"
                    + "[.//span[contains(normalize-space(.),'Locations & Providers')]]";

    /** diag-service-config.html §4.h — copy-pricing source mat-select (no formcontrolname; placeholder only). */
    private static final String XP_COPY_SOURCE_SELECT =
            XP_SERVICE_FORM + "//div[contains(@class,'pricing-actions')]//mat-select";

    /** diag-service-config.html §4.h — COPY PRICING button. */
    private static final String XP_COPY_PRICING_BUTTON =
            XP_SERVICE_FORM + "//button[contains(@class,'copy-button')]";

    /** diag-service-config.html §4.i — step-1 NEXT (button.update-button, no mat-button wrapper) and CANCEL. */
    private static final String XP_STEP_ONE_NEXT_BUTTON =
            XP_SERVICE_FORM + "//div[contains(@class,'action-buttons')]//button[contains(@class,'update-button')]";

    /** diag-service-config.html §4.i — step-1 CANCEL. */
    private static final String XP_STEP_ONE_CANCEL_BUTTON =
            XP_SERVICE_FORM + "//div[contains(@class,'action-buttons')]//button[contains(@class,'cancel-button')]";

    /** diag-hc-2.html §1.g — Appointment Settings "Enable Service Based Appointments" switch (no formcontrolname). */
    private static final String XP_SERVICE_BASED_APPOINTMENTS_SWITCH =
            "//span[normalize-space()='Enable Service Based Appointments']"
                    + "/preceding::mat-slide-toggle[1]//button[@role='switch']";

    /** diag-hc-2.html §1.f — CONFIGURE SERVICES button (only rendered for Rainbow Medical Centre). */
    private static final String XP_CONFIGURE_SERVICES_BUTTON =
            "//button[contains(@class,'btn-primary-rect')]"
                    + "[.//span[normalize-space()='CONFIGURE SERVICES']]";

    /** diag-hc-2.html §1.g — the Configure Services tab (11th tab, fallback entry point). */
    private static final String XP_CONFIGURE_SERVICES_TAB =
            "//div[@role='tab'][.//span[contains(@class,'mdc-tab__text-label') "
                    + "and normalize-space()='Configure Services']]";

    // ==================================================================
    // Public API — every signature below is unchanged from base HEAD 5ec2456.
    // ==================================================================

    /**
     * PP-SVC-01.01: the Service Based Appointments toggle.
     *
     * diag-hc-2.html §1.g shows the toggle checked AND disabled for Rainbow,
     * with no Save button and no success toast anywhere on the page. The
     * method therefore asserts the persisted switch state instead of clicking
     * a Save span (there is none to click).
     */
    public boolean enableServiceBasedAppointmentsAndSave() {
        try {
            WebElement toggle = waitForElement(By.xpath(XP_SERVICE_BASED_APPOINTMENTS_SWITCH));
            jsScrollIntoView(toggle);
            boolean blChecked = "true".equalsIgnoreCase(toggle.getAttribute("aria-checked"));
            if (!blChecked && toggle.isEnabled()) {
                jsClick(toggle);
                waitForSeconds(1);
                blChecked = "true".equalsIgnoreCase(
                        driver.findElement(By.xpath(XP_SERVICE_BASED_APPOINTMENTS_SWITCH))
                                .getAttribute("aria-checked"));
            }
            return blChecked;
        } catch (Exception e) {
            System.out.println("Failed to verify the Service Based Appointments switch >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /** Click the CONFIGURE SERVICES entry (button, then tab fallback) and wait for the page marker. */
    public boolean clickConfigureServices() {
        try {
            WebElement entry = firstDisplayed(15,
                    By.xpath(XP_CONFIGURE_SERVICES_BUTTON),
                    By.xpath(XP_CONFIGURE_SERVICES_TAB));
            if (entry == null) {
                System.out.println("Neither the CONFIGURE SERVICES button nor the tab is displayed");
                return false;
            }
            jsScrollIntoView(entry);
            jsClick(entry);
            waitForElement(By.xpath(XP_CS_PAGE_HEADER));
            return true;
        } catch (Exception e) {
            System.out.println("Failed to click Configure Services >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /** Verify the Configure Services page is displayed (h1.view-info marker only; the spinner renders nothing when idle). */
    public boolean verifyConfigureServicesPage() {
        try {
            waitForElement(By.xpath(XP_CS_PAGE_HEADER));
            return verifyElement(By.xpath(XP_CS_PAGE_HEADER));
        } catch (Exception e) {
            System.out.println("Failed to verify the Configure Services page >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /**
     * PP-SVC-01.02: add a service category through the one-field dialog.
     *
     * diag-add-cat-dialog.html: the only field is a textarea, the submit
     * button.continue-btn starts disabled and is labelled "Add Category".
     * There is no toast, so the save is verified by the category card.
     */
    public boolean addServiceCategory(String strCategoryName) {
        if (strCategoryName == null || strCategoryName.trim().isEmpty()) {
            throw new IllegalArgumentException("Missing service category name; refusing to add");
        }
        try {
            waitForElement(By.xpath(XP_CS_PAGE_HEADER));
            WebElement addButton = waitForElement(By.xpath(XP_ADD_CATEGORY_BUTTON));
            jsScrollIntoView(addButton);
            jsClick(addButton);
            waitForElement(By.xpath(XP_CATEGORY_DIALOG_TITLE));
            enterValue(waitForElement(By.xpath(XP_CATEGORY_NAME_FIELD)), strCategoryName.trim());
            jsClick(waitForElement(By.xpath(XP_CATEGORY_SUBMIT_ENABLED)));
            return waitForCategoryCard(strCategoryName.trim()) != null;
        } catch (Exception e) {
            System.out.println("Failed to add the service category >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /**
     * PP-SVC-01.03: add a category that is visible to patients.
     *
     * NOT-IN-DUMPS: diag-add-cat-dialog.html has exactly one field and two
     * buttons - there is no visibility control in the dialog - and no dump
     * proves that span.category-tag can be clicked to toggle visibility.
     * Refusing to guess.
     */
    public boolean addServiceCategoryVisibleToPatients(String strCategoryName) {
        if (strCategoryName == null || strCategoryName.trim().isEmpty()) {
            throw new IllegalArgumentException("Missing service category name; refusing to add");
        }
        throw notInDumps("add a category visible to patients",
                "the Add Service Category dialog has one textarea only (no visibility control) "
                        + "and category-tag click-to-toggle behaviour");
    }

    /** PP-SVC-01.04: create a service with name, subtitle, internal description, icon and duration. */
    public boolean createServiceWithDetails(List<String> lstDetails) {
        return createService(lstDetails, null, null);
    }

    /** PP-SVC-01.05-.08: create a service with '|'-separated consultation mode(s). */
    public boolean createServiceWithConsultationMode(List<String> lstDetails) {
        requireServicePayload(lstDetails, 7);
        return createService(lstDetails, lstDetails.get(6), null);
    }

    /** PP-SVC-01.09-.13: create a service with a booking route label. */
    public boolean createServiceWithBookingRoute(List<String> lstDetails) {
        requireServicePayload(lstDetails, 7);
        return createService(lstDetails, null, lstDetails.get(6));
    }

    /** Verify the added category card exists; comparison is case-insensitive because the portal lower-cases the name. */
    public boolean verifyServiceCategorySaved(String strCategoryName) {
        if (strCategoryName == null || strCategoryName.trim().isEmpty()) {
            throw new IllegalArgumentException("Missing service category name; refusing to verify");
        }
        try {
            return waitForCategoryCard(strCategoryName.trim()) != null;
        } catch (Exception e) {
            System.out.println("Failed to verify the saved service category >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /** Verify the category tag says "Category is visible" (class visualtrue + ligature visibility). */
    public boolean verifyServiceCategoryVisibleToPatients(String strCategoryName) {
        if (strCategoryName == null || strCategoryName.trim().isEmpty()) {
            throw new IllegalArgumentException("Missing service category name; refusing to verify");
        }
        try {
            WebElement categoryCard = waitForCategoryCard(strCategoryName.trim());
            if (categoryCard == null) {
                return false;
            }
            WebElement visibilityTag = categoryCard.findElement(By.xpath(XP_CATEGORY_VISIBILITY_TAG));
            String strClass = visibilityTag.getAttribute("class");
            List<WebElement> icons = categoryCard.findElements(By.xpath(XP_CATEGORY_VISIBILITY_ICON));
            String strLigature = icons.isEmpty() ? "" : textOf(icons.get(0));
            return strClass != null
                    && strClass.contains("visualtrue")
                    && !strClass.contains("visualfalse")
                    && "visibility".equals(strLigature);
        } catch (Exception e) {
            System.out.println("Failed to verify the category visible to patients >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Verify a created service row: name, subtitle, duration and icon on the
     * row; the internal description is never displayed on the row, so it is
     * read back from the service form (the form fields are dump-verified).
     */
    public boolean verifyServiceDetailsSaved(List<String> lstDetails) {
        requireServicePayload(lstDetails, 6);
        try {
            WebElement serviceRow = waitForServiceRow(lstDetails.get(1).trim());
            if (serviceRow == null) {
                return false;
            }
            String strSubtitle = textOf(serviceRow.findElement(By.xpath(XP_SERVICE_SUBTITLE_IN_ROW)));
            if (!isBlank(lstDetails.get(2)) && !normalizeText(strSubtitle).contains(normalizeText(lstDetails.get(2)))) {
                return false;
            }
            if (!isBlank(lstDetails.get(4))) {
                String strIconSrc = serviceRow.findElement(By.xpath(XP_SERVICE_ICON_IN_ROW)).getAttribute("src");
                if (strIconSrc == null
                        || !strIconSrc.toLowerCase(Locale.ROOT).contains(lstDetails.get(4).trim().toLowerCase(Locale.ROOT))) {
                    return false;
                }
            }
            if (!isBlank(lstDetails.get(5))) {
                String strDuration = normalizeText(textOf(serviceRow.findElement(By.xpath(XP_SERVICE_DURATION_IN_ROW))));
                if (!strDuration.toLowerCase(Locale.ROOT)
                        .contains(normalizeText(lstDetails.get(5)).toLowerCase(Locale.ROOT))) {
                    return false;
                }
            }
            if (isBlank(lstDetails.get(3))) {
                return true;
            }
            if (!openServiceForEdit(lstDetails.get(1).trim())) {
                return false;
            }
            String strInternalDescription = driver.findElement(
                    By.xpath(XP_SERVICE_INTERNAL_DESCRIPTION_INPUT)).getAttribute("value");
            cancelServiceForm();
            return normalizeText(strInternalDescription).contains(normalizeText(lstDetails.get(3)));
        } catch (UnsupportedOperationException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("Failed to verify the created service details >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /** Verify the persisted consultation modes from the row's custom-icon-active ligatures. */
    public boolean verifyServiceConsultationModeSaved(List<String> lstDetails) {
        requireServicePayload(lstDetails, 7);
        try {
            WebElement serviceRow = waitForServiceRow(lstDetails.get(1).trim());
            if (serviceRow == null) {
                return false;
            }
            List<WebElement> modeIcons = serviceRow.findElements(By.xpath(XP_SERVICE_MODE_ICONS_IN_ROW));
            for (String strMode : lstDetails.get(6).split("\\|")) {
                if (strMode.trim().isEmpty()) {
                    continue;
                }
                String strLigature = consultationModeLigature(strMode.trim());
                boolean blActive = false;
                for (WebElement icon : modeIcons) {
                    String strClass = icon.getAttribute("class");
                    if (strLigature.equals(textOf(icon)) && strClass != null && strClass.contains("custom-icon-active")) {
                        blActive = true;
                        break;
                    }
                }
                if (!blActive) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedOperationException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("Failed to verify the saved consultation mode >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Verify the booking route. The service row carries no route indicator
     * (diag-cs-final.html §2.f), so the route switch is read from the reopened
     * service form, whose name attributes are dump-verified.
     */
    public boolean verifyServiceBookingRouteSaved(List<String> lstDetails) {
        requireServicePayload(lstDetails, 7);
        if (!openServiceForEdit(lstDetails.get(1).trim())) {
            return false;
        }
        try {
            String strSwitchName = routeSwitchName(lstDetails.get(6));
            WebElement routeSwitch = waitForElement(
                    By.xpath(XP_ROUTE_SWITCH_PREFIX + strSwitchName + "']"));
            return "true".equalsIgnoreCase(routeSwitch.getAttribute("aria-checked"));
        } catch (UnsupportedOperationException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("Failed to verify the saved booking route >>> :: ");
            e.printStackTrace();
            return false;
        } finally {
            cancelServiceForm();
        }
    }

    /**
     * PP-SVC-01.14: enable the four fee switches and fill the pricing grid.
     *
     * The grid is positional: each fee category has a div.action-toggles with
     * its switch, immediately followed (when enabled) by a
     * div.pricing-section whose first div.pricing-data-row holds the 18
     * input.price-input cells (3 modes x 6 age groups, diag-service-config.html
     * §4.h). This method writes the first cell (In-person, &lt;14) of the first
     * benefit row. The step-2 submit is NOT-IN-DUMPS, so the method advances
     * with NEXT and then fails fast rather than pretending the fees persisted.
     */
    public boolean configureServiceFees(List<String> lstDetails) {
        requireServicePayload(lstDetails, 10);
        if (!openServiceForEdit(lstDetails.get(1).trim())) {
            return false;
        }
        try {
            openPricingTab();
            setFee(FEE_REGISTERED, lstDetails.get(6));
            setFee(FEE_CASUAL, lstDetails.get(7));
            setFee(FEE_WEEKEND, lstDetails.get(8));
            setFee(FEE_AFTER_HOURS, lstDetails.get(9));
            clickNextStepOne();
        } catch (UnsupportedOperationException e) {
            cancelServiceForm();
            throw e;
        } catch (Exception e) {
            System.out.println("Failed to configure the service fees >>> :: ");
            e.printStackTrace();
            cancelServiceForm();
            return false;
        }
        cancelServiceForm();
        throw stepTwoNotInDumps("verify that the configured fees persisted");
    }

    /** PP-SVC-01.14: read the fee switches and the same positional cells back from the reopened form. */
    public boolean verifyServiceFeesSaved(List<String> lstDetails) {
        requireServicePayload(lstDetails, 10);
        if (!openServiceForEdit(lstDetails.get(1).trim())) {
            return false;
        }
        try {
            openPricingTab();
            return verifyFee(FEE_REGISTERED, lstDetails.get(6))
                    && verifyFee(FEE_CASUAL, lstDetails.get(7))
                    && verifyFee(FEE_WEEKEND, lstDetails.get(8))
                    && verifyFee(FEE_AFTER_HOURS, lstDetails.get(9));
        } catch (UnsupportedOperationException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("Failed to verify the saved service fees >>> :: ");
            e.printStackTrace();
            return false;
        } finally {
            cancelServiceForm();
        }
    }

    /** PP-SVC-01.15: enable the "Enable Favourite" switch, then advance (step-2 submit is NOT-IN-DUMPS). */
    public boolean enableFavouriteService(List<String> lstDetails) {
        requireServicePayload(lstDetails, 6);
        if (!openServiceForEdit(lstDetails.get(1).trim())) {
            return false;
        }
        try {
            ensureSwitchOn(XP_FAVOURITE_TOGGLE);
            clickNextStepOne();
        } catch (UnsupportedOperationException e) {
            cancelServiceForm();
            throw e;
        } catch (Exception e) {
            System.out.println("Failed to enable the Favourite Service toggle >>> :: ");
            e.printStackTrace();
            cancelServiceForm();
            return false;
        }
        cancelServiceForm();
        throw stepTwoNotInDumps("verify that the favourite switch persisted");
    }

    /** PP-SVC-01.15: verify the "Enable Favourite" switch from the reopened form (favourite rows are NOT-IN-DUMPS). */
    public boolean verifyFavouriteServiceEnabled(List<String> lstDetails) {
        requireServicePayload(lstDetails, 6);
        if (!openServiceForEdit(lstDetails.get(1).trim())) {
            return false;
        }
        try {
            return isSwitchOn(XP_FAVOURITE_TOGGLE);
        } catch (UnsupportedOperationException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("Failed to verify the enabled Favourite Service toggle >>> :: ");
            e.printStackTrace();
            return false;
        } finally {
            cancelServiceForm();
        }
    }

    /** PP-SVC-01.16: drag a service above another and verify the rendered order. */
    public boolean dragServiceAbove(List<String> lstSourceService, List<String> lstTargetService) {
        requireServicePayload(lstSourceService, 6);
        requireServicePayload(lstTargetService, 6);
        try {
            return dragEntryAbove(lstSourceService.get(1).trim(), lstTargetService.get(1).trim(), false)
                    && verifyServiceDisplayedAbove(lstSourceService, lstTargetService);
        } catch (Exception e) {
            System.out.println("Failed to drag and drop the service >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /** PP-SVC-01.16: drag a category above another and verify the rendered order. */
    public boolean dragCategoryAbove(String strSourceCategoryName, String strTargetCategoryName) {
        if (strSourceCategoryName == null || strSourceCategoryName.trim().isEmpty()
                || strTargetCategoryName == null || strTargetCategoryName.trim().isEmpty()) {
            throw new IllegalArgumentException("Missing category name; refusing to drag");
        }
        try {
            return dragEntryAbove(strSourceCategoryName.trim(), strTargetCategoryName.trim(), true)
                    && verifyCategoryDisplayedAbove(strSourceCategoryName, strTargetCategoryName);
        } catch (Exception e) {
            System.out.println("Failed to drag and drop the category >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /** PP-SVC-01.16: verify the first service row renders above the second (DOM order via rendered Y then X). */
    public boolean verifyServiceDisplayedAbove(List<String> lstAboveService, List<String> lstBelowService) {
        requireServicePayload(lstAboveService, 6);
        requireServicePayload(lstBelowService, 6);
        return verifyEntryDisplayedAbove(lstAboveService.get(1).trim(), lstBelowService.get(1).trim(), false);
    }

    /** PP-SVC-01.16: verify the first category card renders above the second. */
    public boolean verifyCategoryDisplayedAbove(String strAboveCategoryName, String strBelowCategoryName) {
        if (strAboveCategoryName == null || strAboveCategoryName.trim().isEmpty()
                || strBelowCategoryName == null || strBelowCategoryName.trim().isEmpty()) {
            throw new IllegalArgumentException("Missing category name; refusing to compare positions");
        }
        return verifyEntryDisplayedAbove(strAboveCategoryName.trim(), strBelowCategoryName.trim(), true);
    }

    /**
     * PP-SVC-01.17: clone a service.
     *
     * NOT-IN-DUMPS: the clone icon is captured, but the clone result state
     * (a prefilled form or an inline duplicate row) never was. Refusing to
     * click and guess what happens.
     */
    public boolean cloneService(List<String> lstDetails) {
        requireServicePayload(lstDetails, 6);
        throw notInDumps("clone a service", "the clone result state (clone form prefill vs inline duplicate row)");
    }

    /** PP-SVC-01.17: verify a clone row by the "Copy of &lt;name&gt;" convention captured in diag-cs-final.html. */
    public boolean verifyClonedServiceSaved(List<String> lstDetails) {
        requireServicePayload(lstDetails, 6);
        try {
            String strSourceName = lstDetails.get(1).trim();
            for (WebElement serviceRow : driver.findElements(By.xpath(XP_SERVICE_ROWS))) {
                String strRowName = textOf(serviceRow.findElement(By.xpath(XP_SERVICE_NAME_IN_ROW)));
                if (!strRowName.equalsIgnoreCase(strSourceName) && strRowName.contains(strSourceName)) {
                    String strSubtitle = textOf(serviceRow.findElement(By.xpath(XP_SERVICE_SUBTITLE_IN_ROW)));
                    return isBlank(lstDetails.get(2))
                            || normalizeText(strSubtitle).contains(normalizeText(lstDetails.get(2)));
                }
            }
            return false;
        } catch (Exception e) {
            System.out.println("Failed to verify the cloned service >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /** PP-SVC-01.18: edit the service step-1 details, then advance (step-2 submit is NOT-IN-DUMPS). */
    public boolean editServiceDetails(List<String> lstFixture, List<String> lstEditDetails) {
        if (lstFixture == null || lstFixture.size() < 6) {
            throw new IllegalArgumentException("Incomplete service fixture payload: expected 6 base fields, found "
                    + (lstFixture == null ? 0 : lstFixture.size()));
        }
        if (lstEditDetails == null || lstEditDetails.size() < 5) {
            throw new IllegalArgumentException("Incomplete service edit payload: expected 5 fields, found "
                    + (lstEditDetails == null ? 0 : lstEditDetails.size()));
        }
        if (!openServiceForEdit(lstFixture.get(1).trim())) {
            return false;
        }
        try {
            enterValue(waitForElement(By.xpath(XP_SERVICE_NAME_INPUT)), lstEditDetails.get(0).trim());
            enterValue(waitForElement(By.xpath(XP_SERVICE_SUBTITLE_INPUT)), lstEditDetails.get(1).trim());
            enterValue(waitForElement(By.xpath(XP_SERVICE_INTERNAL_DESCRIPTION_INPUT)), lstEditDetails.get(2).trim());
            applyDuration(lstEditDetails.get(4));
            applyIcon(lstEditDetails.get(3));
            clickNextStepOne();
        } catch (UnsupportedOperationException e) {
            cancelServiceForm();
            throw e;
        } catch (Exception e) {
            System.out.println("Failed to edit the service >>> :: ");
            e.printStackTrace();
            cancelServiceForm();
            return false;
        }
        cancelServiceForm();
        throw stepTwoNotInDumps("verify that the edited service persisted");
    }

    /** PP-SVC-01.18: verify the edited row (name, subtitle, duration and icon). */
    public boolean verifyServiceEditSaved(List<String> lstEditDetails) {
        if (lstEditDetails == null || lstEditDetails.size() < 5) {
            throw new IllegalArgumentException("Incomplete service edit payload: expected 5 fields, found "
                    + (lstEditDetails == null ? 0 : lstEditDetails.size()));
        }
        try {
            WebElement serviceRow = waitForServiceRow(lstEditDetails.get(0).trim());
            if (serviceRow == null) {
                return false;
            }
            String strSubtitle = textOf(serviceRow.findElement(By.xpath(XP_SERVICE_SUBTITLE_IN_ROW)));
            if (!isBlank(lstEditDetails.get(1))
                    && !normalizeText(strSubtitle).contains(normalizeText(lstEditDetails.get(1)))) {
                return false;
            }
            if (!isBlank(lstEditDetails.get(4))) {
                String strDuration = normalizeText(textOf(serviceRow.findElement(By.xpath(XP_SERVICE_DURATION_IN_ROW))));
                if (!strDuration.toLowerCase(Locale.ROOT)
                        .contains(normalizeText(lstEditDetails.get(4)).toLowerCase(Locale.ROOT))) {
                    return false;
                }
            }
            if (!isBlank(lstEditDetails.get(3))) {
                String strIconSrc = serviceRow.findElement(By.xpath(XP_SERVICE_ICON_IN_ROW)).getAttribute("src");
                return strIconSrc != null && strIconSrc.toLowerCase(Locale.ROOT)
                        .contains(lstEditDetails.get(3).trim().toLowerCase(Locale.ROOT));
            }
            return true;
        } catch (Exception e) {
            System.out.println("Failed to verify the edited service >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /** PP-SVC-01.18: rename a category through the edit icon and the same one-field dialog. */
    public boolean editServiceCategory(String strOldCategoryName, String strNewCategoryName) {
        if (strOldCategoryName == null || strOldCategoryName.trim().isEmpty()
                || strNewCategoryName == null || strNewCategoryName.trim().isEmpty()) {
            throw new IllegalArgumentException("Missing category name; refusing to edit");
        }
        try {
            WebElement categoryCard = waitForCategoryCard(strOldCategoryName.trim());
            if (categoryCard == null) {
                return false;
            }
            jsScrollIntoView(categoryCard);
            WebElement editIcon = categoryCard.findElement(By.xpath(XP_CATEGORY_EDIT_ICON));
            jsClick(editIcon);
            waitForElement(By.xpath(XP_CATEGORY_DIALOG_TITLE));
            enterValue(waitForElement(By.xpath(XP_CATEGORY_NAME_FIELD)), strNewCategoryName.trim());
            jsClick(waitForElement(By.xpath(XP_CATEGORY_SUBMIT_ENABLED)));
            return waitForCategoryCard(strNewCategoryName.trim()) != null;
        } catch (Exception e) {
            System.out.println("Failed to edit the service category >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /**
     * PP-SVC-01.19: delete a service.
     *
     * NOT-IN-DUMPS: the row delete icon is captured, but no delete
     * confirmation dialog (or the immediate-delete state) ever was; clicking
     * blindly would either orphan a dialog or destroy data unverified.
     */
    public boolean deleteService(List<String> lstDetails) {
        requireServicePayload(lstDetails, 6);
        throw notInDumps("delete a service", "the delete confirmation dialog and the post-delete state");
    }

    /** PP-SVC-01.19: verify the service name is no longer rendered. */
    public boolean verifyServiceNotDisplayed(List<String> lstDetails) {
        requireServicePayload(lstDetails, 6);
        try {
            return waitForServiceRowToDisappear(lstDetails.get(1).trim(), 15);
        } catch (Exception e) {
            System.out.println("Failed to verify the deleted service is not displayed >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /** PP-SVC-01.20: delete a service category (delete confirmation dialog is NOT-IN-DUMPS). */
    public boolean deleteServiceCategory(String strCategoryName) {
        if (strCategoryName == null || strCategoryName.trim().isEmpty()) {
            throw new IllegalArgumentException("Missing category name; refusing to delete");
        }
        throw notInDumps("delete a service category",
                "the category delete confirmation dialog and the post-delete state");
    }

    /** PP-SVC-01.20: verify the category card is no longer rendered. */
    public boolean verifyServiceCategoryNotDisplayed(String strCategoryName) {
        if (strCategoryName == null || strCategoryName.trim().isEmpty()) {
            throw new IllegalArgumentException("Missing category name; refusing to verify");
        }
        try {
            return waitForCategoryCardToDisappear(strCategoryName.trim(), 15);
        } catch (Exception e) {
            System.out.println("Failed to verify the deleted category is not displayed >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /**
     * PP-SVC-01.21: copy pricing into the service.
     *
     * The source mat-select and the COPY PRICING button are captured, but the
     * select's option list (it only renders a placeholder), the source-type
     * control and the post-copy state are NOT-IN-DUMPS. The controls are
     * asserted present, then the method refuses to guess a source.
     */
    public boolean copyServicePricing(List<String> lstDetails) {
        requireServicePayload(lstDetails, 8);
        if (!openServiceForEdit(lstDetails.get(1).trim())) {
            return false;
        }
        try {
            openPricingTab();
            waitForElement(By.xpath(XP_COPY_SOURCE_SELECT));
            waitForElement(By.xpath(XP_COPY_PRICING_BUTTON));
        } catch (Exception e) {
            System.out.println("The copy-pricing controls are not displayed >>> :: ");
            e.printStackTrace();
            return false;
        } finally {
            cancelServiceForm();
        }
        throw notInDumps("copy pricing",
                "the copy-pricing source option list, the source-type control and the post-copy state");
    }

    /**
     * PP-SVC-01.21: verify copied pricing by reading the positional
     * price-input grid back (shape-level: the first registered cell, or an
     * explicit expected fee when payload index 8 is present).
     */
    public boolean verifyCopiedPricingSaved(List<String> lstDetails) {
        requireServicePayload(lstDetails, 8);
        if (!openServiceForEdit(lstDetails.get(1).trim())) {
            return false;
        }
        try {
            openPricingTab();
            WebElement firstPriceInput = waitForFeeCell(FEE_REGISTERED, 5);
            String strActual = firstPriceInput.getAttribute("value");
            boolean blResult = !isBlank(lstDetails.get(8))
                    ? feeValueEquals(lstDetails.get(8), strActual)
                    : !isBlank(strActual);
            return blResult;
        } catch (UnsupportedOperationException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("Failed to verify the copied pricing >>> :: ");
            e.printStackTrace();
            return false;
        } finally {
            cancelServiceForm();
        }
    }

    /** PP-SVC-01.22/.23: select the duration type, then advance (step-2 submit is NOT-IN-DUMPS). */
    public boolean configureServiceDurationType(List<String> lstDetails) {
        requireServicePayload(lstDetails, 7);
        if (!openServiceForEdit(lstDetails.get(1).trim())) {
            return false;
        }
        try {
            selectDurationType(lstDetails.get(6).trim());
            if (lstDetails.size() > 7 && !isBlank(lstDetails.get(7))) {
                applyDurationValue(lstDetails.get(7).trim());
            }
            clickNextStepOne();
        } catch (UnsupportedOperationException e) {
            cancelServiceForm();
            throw e;
        } catch (Exception e) {
            System.out.println("Failed to configure the service duration type >>> :: ");
            e.printStackTrace();
            cancelServiceForm();
            return false;
        }
        cancelServiceForm();
        throw stepTwoNotInDumps("verify that the duration type persisted");
    }

    /** PP-SVC-01.22/.23: verify the row duration text and the reopened radio selection. */
    public boolean verifyServiceDurationTypeSaved(List<String> lstDetails) {
        requireServicePayload(lstDetails, 7);
        String strDurationType = lstDetails.get(6).trim();
        if (!"Slot".equalsIgnoreCase(strDurationType) && !"Minutes".equalsIgnoreCase(strDurationType)) {
            throw new IllegalArgumentException("Duration type must be Slot or Minutes, found '" + strDurationType + "'");
        }
        try {
            WebElement serviceRow = waitForServiceRow(lstDetails.get(1).trim());
            if (serviceRow == null) {
                return false;
            }
            String strRowDuration = normalizeText(
                    textOf(serviceRow.findElement(By.xpath(XP_SERVICE_DURATION_IN_ROW))))
                    .toLowerCase(Locale.ROOT);
            boolean blRowMatches = "Slot".equalsIgnoreCase(strDurationType)
                    ? strRowDuration.contains("slot")
                    : strRowDuration.contains("min");
            if (!blRowMatches) {
                return false;
            }
            if (!openServiceForEdit(lstDetails.get(1).trim())) {
                return false;
            }
            try {
                WebElement radio = driver.findElement(By.xpath(
                        "Slot".equalsIgnoreCase(strDurationType)
                                ? XP_DURATION_RADIO_SLOT_INPUT
                                : XP_DURATION_RADIO_MINUTES_INPUT));
                return radio.isSelected();
            } finally {
                cancelServiceForm();
            }
        } catch (Exception e) {
            System.out.println("Failed to verify the saved duration type >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /** PP-SVC-01.24: select providers for a location - Locations &amp; Providers content is NOT-IN-DUMPS. */
    public boolean selectServiceProviders(List<String> lstDetails) {
        requireServicePayload(lstDetails, 8);
        throw notInDumps("select service providers",
                "the Locations & Providers tab content (location list, provider list, search)");
    }

    /** PP-SVC-01.24: verify providers - Locations &amp; Providers content is NOT-IN-DUMPS. */
    public boolean verifyServiceProvidersSaved(List<String> lstDetails) {
        requireServicePayload(lstDetails, 8);
        throw notInDumps("verify service providers",
                "the Locations & Providers tab content (location list, provider list, search)");
    }

    /** PP-SVC-01.25: select locations - Locations &amp; Providers content is NOT-IN-DUMPS. */
    public boolean selectServiceLocations(List<String> lstDetails) {
        requireServicePayload(lstDetails, 7);
        throw notInDumps("select service locations",
                "the Locations & Providers tab content (location list, search, enable-all)");
    }

    /** PP-SVC-01.25: verify locations - Locations &amp; Providers content is NOT-IN-DUMPS. */
    public boolean verifyServiceLocationsSaved(List<String> lstDetails) {
        requireServicePayload(lstDetails, 7);
        throw notInDumps("verify service locations",
                "the Locations & Providers tab content (location list, search, enable-all)");
    }

    /** PP-SVC-01.26: enable the service through the row switch (persisted immediately, no save/toast). */
    public boolean enableService(List<String> lstDetails) {
        requireServicePayload(lstDetails, 6);
        try {
            WebElement serviceRow = waitForServiceRow(lstDetails.get(1).trim());
            if (serviceRow == null) {
                return false;
            }
            WebElement toggle = serviceRow.findElement(By.xpath(XP_SERVICE_TOGGLE_IN_ROW));
            jsScrollIntoView(toggle);
            if (!"true".equalsIgnoreCase(toggle.getAttribute("aria-checked"))) {
                jsClick(toggle);
                waitForSeconds(1);
                toggle = waitForServiceRow(lstDetails.get(1).trim())
                        .findElement(By.xpath(XP_SERVICE_TOGGLE_IN_ROW));
            }
            return "true".equalsIgnoreCase(toggle.getAttribute("aria-checked"));
        } catch (Exception e) {
            System.out.println("Failed to enable the service >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /** PP-SVC-01.26: verify the row switch is on. */
    public boolean verifyServiceEnabled(List<String> lstDetails) {
        requireServicePayload(lstDetails, 6);
        try {
            WebElement serviceRow = waitForServiceRow(lstDetails.get(1).trim());
            return serviceRow != null
                    && "true".equalsIgnoreCase(serviceRow.findElement(By.xpath(XP_SERVICE_TOGGLE_IN_ROW))
                    .getAttribute("aria-checked"));
        } catch (Exception e) {
            System.out.println("Failed to verify the enabled service >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /**
     * PP-SVC-02.03: create a service with no category.
     *
     * NOT-IN-DUMPS: there is no global "add service" affordance outside a
     * category card (diag-cs-final.html §2.h: exactly one Add New Services
     * button per rendered category).
     */
    public boolean createServiceWithoutCategory(List<String> lstDetails) {
        if (lstDetails == null || lstDetails.size() < 6) {
            throw new IllegalArgumentException("Incomplete service payload: expected 6 base fields, found "
                    + (lstDetails == null ? 0 : lstDetails.size()));
        }
        throw notInDumps("create a service without a category",
                "any global add-service affordance outside a category card");
    }

    // ==================================================================
    // Internal helpers (protected ones keep their base-HEAD names; all
    // locators they use are dump-verified constants above).
    // ==================================================================

    /** Open the step-1 service form for an existing service through its row Edit icon. */
    protected boolean openServiceForEdit(String strServiceName) {
        try {
            WebElement serviceRow = waitForServiceRow(strServiceName);
            if (serviceRow == null) {
                System.out.println("Service row not found for '" + strServiceName + "'");
                return false;
            }
            jsScrollIntoView(serviceRow);
            WebElement editIcon = serviceRow.findElement(By.xpath(XP_SERVICE_EDIT_ICON));
            jsClick(editIcon);
            waitForElement(By.xpath(XP_SERVICE_FORM));
            return verifyElement(By.xpath(XP_SERVICE_NAME_INPUT));
        } catch (Exception e) {
            System.out.println("Failed to open the service form for " + strServiceName + " >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Create a service: open the per-category form, fill every dump-verified
     * step-1 control, then advance. Step 2 and its submit are NOT-IN-DUMPS,
     * so the method always ends in a fail-fast exception after NEXT.
     */
    protected boolean createService(List<String> lstDetails, String strConsultationModes, String strBookingRoute) {
        requireServicePayload(lstDetails, 6);
        if (isBlank(lstDetails.get(0))) {
            throw new IllegalArgumentException("Missing category at payload index 0; refusing to create");
        }
        try {
            WebElement categoryCard = waitForCategoryCard(lstDetails.get(0).trim());
            if (categoryCard == null) {
                System.out.println("Category card not found for '" + lstDetails.get(0).trim() + "'");
                return false;
            }
            WebElement addServices = categoryCard.findElement(By.xpath(XP_ADD_NEW_SERVICES_BUTTON));
            jsScrollIntoView(addServices);
            jsClick(addServices);
            waitForElement(By.xpath(XP_SERVICE_FORM));

            enterValue(waitForElement(By.xpath(XP_SERVICE_NAME_INPUT)), lstDetails.get(1).trim());
            enterValue(waitForElement(By.xpath(XP_SERVICE_SUBTITLE_INPUT)), lstDetails.get(2).trim());
            enterValue(waitForElement(By.xpath(XP_SERVICE_INTERNAL_DESCRIPTION_INPUT)), lstDetails.get(3).trim());
            applyDuration(lstDetails.get(5));
            applyIcon(lstDetails.get(4));
            if (!isBlank(strConsultationModes)) {
                selectConsultationModes(strConsultationModes);
            }
            if (!isBlank(strBookingRoute)) {
                selectBookingRoute(strBookingRoute);
            }
            clickNextStepOne();
        } catch (UnsupportedOperationException e) {
            cancelServiceForm();
            throw e;
        } catch (Exception e) {
            System.out.println("Failed to create the service >>> :: ");
            e.printStackTrace();
            cancelServiceForm();
            return false;
        }
        cancelServiceForm();
        throw stepTwoNotInDumps("verify that the created service persisted");
    }

    /** Select each '|'-separated consultation mode through its ModeVisit/ModePhone/ModeVideo switch. */
    protected void selectConsultationModes(String strConsultationModes) {
        for (String strMode : strConsultationModes.split("\\|")) {
            if (strMode.trim().isEmpty()) {
                continue;
            }
            ensureSwitchOn(XP_CONSULTATION_MODE_SWITCH_PREFIX + consultationModeSwitchName(strMode.trim()) + "']");
        }
    }

    /** Enable the booking route switch that corresponds to the displayed label. */
    protected void selectBookingRoute(String strBookingRoute) {
        ensureSwitchOn(XP_ROUTE_SWITCH_PREFIX + routeSwitchName(strBookingRoute) + "']");
    }

    /** Select the duration radio (Slot / Minutes). The numeric value needs an option list that is NOT-IN-DUMPS. */
    protected void selectDurationType(String strDurationType) {
        if ("Slot".equalsIgnoreCase(strDurationType)) {
            jsClick(waitForElement(By.xpath(XP_DURATION_RADIO_SLOT_INPUT)));
        } else if ("Minutes".equalsIgnoreCase(strDurationType)) {
            jsClick(waitForElement(By.xpath(XP_DURATION_RADIO_MINUTES_INPUT)));
        } else {
            throw new IllegalArgumentException(
                    "Duration type must be Slot or Minutes, found '" + strDurationType + "'");
        }
        waitForSeconds(1);
    }

    /** Exact-text service row lookup, waiting up to 30s for the list to render. */
    protected WebElement findEntryByName(String strName) {
        if (strName == null || strName.trim().isEmpty()) {
            throw new IllegalArgumentException("Missing entry name; refusing to look it up");
        }
        return waitForServiceRow(strName.trim());
    }

    /** Verify a service row is displayed by its exact name. */
    protected boolean verifyServiceDisplayed(String strServiceName) {
        try {
            return waitForServiceRow(strServiceName.trim()) != null;
        } catch (Exception e) {
            return false;
        }
    }

    /** Validate a service payload: minimum size and a non-empty service name at index 1. */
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

    /** Drag one entry above another using the dump-verified cdk-drag handles. */
    protected boolean dragEntryAbove(String strSourceName, String strTargetName, boolean blCategory) {
        try {
            WebElement source = blCategory ? waitForCategoryCard(strSourceName) : waitForServiceRow(strSourceName);
            WebElement target = blCategory ? waitForCategoryCard(strTargetName) : waitForServiceRow(strTargetName);
            if (source == null || target == null) {
                throw new IllegalStateException("Drag source or target entry is not displayed; refusing to drag");
            }
            WebElement sourceHandle = source.findElement(By.xpath(
                    blCategory ? XP_CATEGORY_DRAG_HANDLE : XP_SERVICE_DRAG_HANDLE));
            WebElement targetHandle = target.findElement(By.xpath(
                    blCategory ? XP_CATEGORY_DRAG_HANDLE : XP_SERVICE_DRAG_HANDLE));
            jsScrollIntoView(sourceHandle);
            jsScrollIntoView(targetHandle);
            dragAndDrop(sourceHandle, targetHandle);
            waitForSeconds(2);
            return true;
        } catch (Exception e) {
            System.out.println("Failed to drag the entry above the target >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /** Compare rendered positions: above = smaller Y, or same Y and smaller X. */
    protected boolean verifyEntryDisplayedAbove(String strAboveName, String strBelowName, boolean blCategory) {
        try {
            WebElement above = blCategory ? waitForCategoryCard(strAboveName) : waitForServiceRow(strAboveName);
            WebElement below = blCategory ? waitForCategoryCard(strBelowName) : waitForServiceRow(strBelowName);
            if (above == null || below == null) {
                return false;
            }
            int intYAbove = above.getLocation().getY();
            int intYBelow = below.getLocation().getY();
            if (intYAbove < intYBelow) {
                return true;
            }
            return intYAbove == intYBelow && above.getLocation().getX() < below.getLocation().getX();
        } catch (Exception e) {
            System.out.println("Failed to compare the rendered entry positions >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Fee toggle names in the captured grid order:
     * RegisteredPatients, CasualPatients, Weekends, AfterHours
     * (diag-service-config.html §4.h).
     */
    private static final String FEE_REGISTERED = "RegisteredPatients";
    private static final String FEE_CASUAL = "CasualPatients";
    private static final String FEE_WEEKEND = "Weekends";
    private static final String FEE_AFTER_HOURS = "AfterHours";

    /** Enter a fee into the first cell of its section, enabling the switch first. */
    private void setFee(String strFeeToggleName, String strFeeValue) {
        if (isBlank(strFeeValue)) {
            return;
        }
        ensureSwitchOn(XP_SERVICE_FORM + "//button[@role='switch'][@name='" + strFeeToggleName + "']");
        WebElement priceInput = waitForFeeCell(strFeeToggleName, 10);
        jsScrollIntoView(priceInput);
        enterValue(priceInput, strFeeValue.trim());
    }

    /** Read a fee switch state and its positional first cell back. */
    private boolean verifyFee(String strFeeToggleName, String strFeeValue) {
        if (isBlank(strFeeValue)) {
            return true;
        }
        WebElement switchButton = waitForElement(
                By.xpath(XP_SERVICE_FORM + "//button[@role='switch'][@name='" + strFeeToggleName + "']"));
        if (!"true".equalsIgnoreCase(switchButton.getAttribute("aria-checked"))) {
            return false;
        }
        WebElement priceInput = waitForFeeCell(strFeeToggleName, 10);
        return feeValueEquals(strFeeValue, priceInput.getAttribute("value"));
    }

    /**
     * Positional fee cell: the first input.price-input of the first
     * div.pricing-data-row of the pricing-section that is the very next
     * element sibling of the fee switch's div.action-toggles
     * (diag-service-config.html §4.h). The strict next-sibling check stops a
     * disabled category from borrowing the following table.
     */
    private WebElement waitForFeeCell(String strFeeToggleName, int intSeconds) {
        String strCellXPath = XP_SERVICE_FORM
                + "//div[contains(@class,'action-toggles')]"
                + "[.//button[@role='switch'][@name='" + strFeeToggleName + "']]"
                + "/following-sibling::*[1][contains(@class,'pricing-section')]"
                + "//div[contains(@class,'pricing-data-row')][1]"
                + "//input[contains(@class,'price-input')][1]";
        long lngDeadline = System.currentTimeMillis() + (intSeconds * 1000L);
        while (System.currentTimeMillis() < lngDeadline) {
            List<WebElement> cells = driver.findElements(By.xpath(strCellXPath));
            if (!cells.isEmpty() && cells.get(0).isDisplayed()) {
                return cells.get(0);
            }
            waitForSeconds(1);
        }
        throw new IllegalStateException("The pricing-data-row grid for the fee switch '"
                + strFeeToggleName + "' did not render as the immediate section after its action-toggles. "
                + "Only the registered and after-hours tables were captured in diag-service-config.html; "
                + "refusing to guess another table.");
    }

    /** Ensure the Pricing tab is the active tab (it is active by default). */
    private void openPricingTab() {
        WebElement tab = waitForElement(By.xpath(XP_PRICING_TAB));
        String strClass = tab.getAttribute("class");
        if (strClass == null || !strClass.contains("active")) {
            jsClick(tab);
            waitForSeconds(1);
        }
    }

    /** Click step-1 NEXT (button.update-button). */
    private void clickNextStepOne() {
        WebElement next = waitForElement(By.xpath(XP_STEP_ONE_NEXT_BUTTON));
        jsScrollIntoView(next);
        jsClick(next);
        waitForSeconds(2);
    }

    /** Close the open service form without saving (CANCEL). */
    private void cancelServiceForm() {
        try {
            List<WebElement> cancelButtons = driver.findElements(By.xpath(XP_STEP_ONE_CANCEL_BUTTON));
            if (!cancelButtons.isEmpty() && cancelButtons.get(0).isDisplayed()) {
                jsClick(cancelButtons.get(0));
                waitForSeconds(1);
            }
        } catch (Exception e) {
            System.out.println("Could not cancel the open service form >>> :: " + e.getMessage());
        }
    }

    /** Apply the duration payload: type plus (when required) the numeric value. */
    private void applyDuration(String strDuration) {
        if (isBlank(strDuration)) {
            return;
        }
        String strValue = strDuration.trim();
        if (strValue.toLowerCase(Locale.ROOT).contains("slot")) {
            selectDurationType("Slot");
            String strNumber = extractNumber(strValue);
            if (!isBlank(strNumber)) {
                verifySelectedDurationValue(XP_DURATION_VALUE_SELECT_SLOT, strNumber);
            }
        } else {
            selectDurationType("Minutes");
            applyDurationValue(strValue);
        }
    }

    /**
     * Select a numeric duration value. The mat-select option list was never
     * captured, so only an already-selected matching value is accepted;
     * anything else fails fast.
     */
    private void applyDurationValue(String strValue) {
        String strNumber = extractNumber(strValue);
        if (isBlank(strNumber)) {
            throw new IllegalArgumentException(
                    "Duration value '" + strValue + "' contains no number; refusing to select");
        }
        String strSelectXPath = isSelectedDurationType("Slot")
                ? XP_DURATION_VALUE_SELECT_SLOT
                : XP_DURATION_VALUE_SELECT_MINUTES;
        verifySelectedDurationValue(strSelectXPath, strNumber);
    }

    /** Read the closed duration select's selected line; accept only an existing match. */
    private void verifySelectedDurationValue(String strSelectXPath, String strExpected) {
        WebElement select = waitForElement(By.xpath(strSelectXPath));
        String strSelected = normalizeText(textOf(select));
        if (strSelected.equals(strExpected)) {
            return;
        }
        // The number option list was never captured (diag-service-config.html
        // only records the closed select showing "1"), so no option may be
        // invented: fail fast and name the missing ground truth.
        throw notInDumps("select the duration value '" + strExpected + "'",
                "the duration number mat-select option list (the closed select shows '" + strSelected + "')");
    }

    /** Read which duration radio is selected. */
    private boolean isSelectedDurationType(String strDurationType) {
        WebElement radio = driver.findElement(By.xpath(
                "Slot".equalsIgnoreCase(strDurationType)
                        ? XP_DURATION_RADIO_SLOT_INPUT
                        : XP_DURATION_RADIO_MINUTES_INPUT));
        return radio.isSelected();
    }

    /**
     * Select the requested icon only when the rendered grid already offers
     * it. The icon picker option list is NOT-IN-DUMPS, so an unavailable icon
     * fails fast instead of guessing a picker interaction.
     */
    private void applyIcon(String strIcon) {
        if (isBlank(strIcon)) {
            return;
        }
        String strWanted = strIcon.trim().toLowerCase(Locale.ROOT);
        List<WebElement> icons = driver.findElements(By.xpath(XP_ICON_PICKER_IMAGES));
        List<String> lstRendered = new ArrayList<>();
        for (WebElement icon : icons) {
            String strAlt = icon.getAttribute("alt");
            String strSrc = icon.getAttribute("src");
            lstRendered.add(strAlt == null ? String.valueOf(strSrc) : strAlt);
            boolean blMatch = (strAlt != null && strAlt.equalsIgnoreCase(strWanted))
                    || (strSrc != null && strSrc.toLowerCase(Locale.ROOT).contains(strWanted + ".svg"));
            if (blMatch) {
                String strClass = icon.getAttribute("class");
                if (strClass == null || !strClass.contains("selected")) {
                    jsScrollIntoView(icon);
                    jsClick(icon);
                }
                return;
            }
        }
        throw notInDumps("select the service icon '" + strIcon.trim() + "'",
                "the icon picker option list (the Select Icon grid rendered only " + lstRendered + ")");
    }

    /** Ensure a switch is on (aria-checked=true). */
    private void ensureSwitchOn(String strSwitchXPath) {
        WebElement switchButton = waitForElement(By.xpath(strSwitchXPath));
        jsScrollIntoView(switchButton);
        if (!"true".equalsIgnoreCase(switchButton.getAttribute("aria-checked"))) {
            jsClick(switchButton);
            waitForSeconds(1);
        }
    }

    /** Read a switch state. */
    private boolean isSwitchOn(String strSwitchXPath) {
        return "true".equalsIgnoreCase(
                waitForElement(By.xpath(strSwitchXPath)).getAttribute("aria-checked"));
    }

    /** Mode label to DOM ligature: Visit/In-person -&gt; location_on, Phone -&gt; smartphone, Video -&gt; videocam. */
    private String consultationModeLigature(String strMode) {
        String strKey = normalizeText(strMode).toLowerCase(Locale.ROOT);
        if (strKey.equals("visit") || strKey.equals("in-person") || strKey.equals("in person")) {
            return "location_on";
        }
        if (strKey.equals("phone")) {
            return "smartphone";
        }
        if (strKey.equals("video")) {
            return "videocam";
        }
        throw new IllegalArgumentException("Unknown consultation mode '" + strMode
                + "'; expected Visit, Phone or Video");
    }

    /** Mode label to switch name: Visit -&gt; ModeVisit, Phone -&gt; ModePhone, Video -&gt; ModeVideo. */
    private String consultationModeSwitchName(String strMode) {
        String strKey = normalizeText(strMode).toLowerCase(Locale.ROOT);
        if (strKey.equals("visit") || strKey.equals("in-person") || strKey.equals("in person")) {
            return "ModeVisit";
        }
        if (strKey.equals("phone")) {
            return "ModePhone";
        }
        if (strKey.equals("video")) {
            return "ModeVideo";
        }
        throw new IllegalArgumentException("Unknown consultation mode '" + strMode
                + "'; expected Visit, Phone or Video");
    }

    /**
     * Displayed route label to switch name. diag-service-config.html §4.f
     * renders "My Usual provider", "By provider", "By earliest available",
     * "By location" and "By usual location"; the payload wording may differ,
     * hence the internal map.
     */
    private String routeSwitchName(String strRouteLabel) {
        String strKey = normalizeText(strRouteLabel).toLowerCase(Locale.ROOT);
        if (strKey.contains("usual location")) {
            return "IsMyUsualLocationEnabled";
        }
        if (strKey.contains("usual provider")) {
            return "IsMyUsualProviderEnabled";
        }
        if (strKey.contains("earliest")) {
            return "IsByEarliestAvailableEnabled";
        }
        if (strKey.contains("by location")) {
            return "IsByLocationEnabled";
        }
        if (strKey.contains("provider")) {
            return "IsByProviderEnabled";
        }
        throw new IllegalArgumentException("Unknown booking route label '" + strRouteLabel
                + "'; expected My Usual Provider, By Provider, Earliest Available, By Location or Usual Location");
    }

    /** Wait for a category card by name (case-insensitive; the portal lower-cases names). */
    private WebElement waitForCategoryCard(String strCategoryName) {
        String strWanted = normalizeText(strCategoryName);
        long lngDeadline = System.currentTimeMillis() + 30000L;
        while (System.currentTimeMillis() < lngDeadline) {
            for (WebElement categoryCard : driver.findElements(By.xpath(XP_CATEGORY_CARDS))) {
                for (WebElement nameSpan : categoryCard.findElements(By.xpath(XP_CATEGORY_NAME_IN_CARD))) {
                    if (normalizeText(nameSpan.getText()).equalsIgnoreCase(strWanted)) {
                        return categoryCard;
                    }
                }
            }
            waitForSeconds(1);
        }
        return null;
    }

    /** Wait for a service row by exact name (the portal keeps the service name's case). */
    private WebElement waitForServiceRow(String strServiceName) {
        String strWanted = normalizeText(strServiceName);
        long lngDeadline = System.currentTimeMillis() + 30000L;
        while (System.currentTimeMillis() < lngDeadline) {
            for (WebElement serviceRow : driver.findElements(By.xpath(XP_SERVICE_ROWS))) {
                List<WebElement> nameCells = serviceRow.findElements(By.xpath(XP_SERVICE_NAME_IN_ROW));
                if (!nameCells.isEmpty() && normalizeText(nameCells.get(0).getText()).equals(strWanted)) {
                    return serviceRow;
                }
            }
            waitForSeconds(1);
        }
        return null;
    }

    /** Poll until no service row carries the name (used by the not-displayed check). */
    private boolean waitForServiceRowToDisappear(String strServiceName, int intSeconds) {
        String strWanted = normalizeText(strServiceName);
        long lngDeadline = System.currentTimeMillis() + (intSeconds * 1000L);
        while (System.currentTimeMillis() < lngDeadline) {
            boolean blFound = false;
            for (WebElement serviceRow : driver.findElements(By.xpath(XP_SERVICE_ROWS))) {
                List<WebElement> nameCells = serviceRow.findElements(By.xpath(XP_SERVICE_NAME_IN_ROW));
                if (!nameCells.isEmpty() && normalizeText(nameCells.get(0).getText()).equals(strWanted)) {
                    blFound = true;
                    break;
                }
            }
            if (!blFound) {
                return true;
            }
            waitForSeconds(1);
        }
        return false;
    }

    /** Poll until no category card carries the name. */
    private boolean waitForCategoryCardToDisappear(String strCategoryName, int intSeconds) {
        String strWanted = normalizeText(strCategoryName);
        long lngDeadline = System.currentTimeMillis() + (intSeconds * 1000L);
        while (System.currentTimeMillis() < lngDeadline) {
            boolean blFound = false;
            for (WebElement categoryCard : driver.findElements(By.xpath(XP_CATEGORY_CARDS))) {
                for (WebElement nameSpan : categoryCard.findElements(By.xpath(XP_CATEGORY_NAME_IN_CARD))) {
                    if (normalizeText(nameSpan.getText()).equalsIgnoreCase(strWanted)) {
                        blFound = true;
                        break;
                    }
                }
                if (blFound) {
                    break;
                }
            }
            if (!blFound) {
                return true;
            }
            waitForSeconds(1);
        }
        return false;
    }

    /** First displayed element among the given locators, waiting up to the given seconds. */
    private WebElement firstDisplayed(int intSeconds, By... locators) {
        long lngDeadline = System.currentTimeMillis() + (intSeconds * 1000L);
        while (System.currentTimeMillis() < lngDeadline) {
            for (By locator : locators) {
                List<WebElement> elements = driver.findElements(locator);
                if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
                    return elements.get(0);
                }
            }
            waitForSeconds(1);
        }
        return null;
    }

    /** Text content of an element, normalised (ligatures included, non-breaking spaces folded). */
    private String textOf(WebElement element) {
        String strText = element.getAttribute("textContent");
        if (strText == null) {
            strText = element.getText();
        }
        return normalizeText(strText);
    }

    /** Collapse whitespace and non-breaking spaces. */
    private String normalizeText(String strValue) {
        if (strValue == null) {
            return "";
        }
        return strValue.replace('\u00A0', ' ').replaceAll("\\s+", " ").trim();
    }

    /** First integer in a duration string ("15", "15 mins", "1 Slot"). */
    private String extractNumber(String strValue) {
        String strText = normalizeText(strValue);
        StringBuilder strNumber = new StringBuilder();
        for (int i = 0; i < strText.length(); i++) {
            char ch = strText.charAt(i);
            if (Character.isDigit(ch)) {
                strNumber.append(ch);
            } else if (strNumber.length() > 0) {
                break;
            }
        }
        return strNumber.toString();
    }

    private boolean isBlank(String strValue) {
        return strValue == null || strValue.trim().isEmpty();
    }

    /** Fail-fast for a control or state that no capture covers. */
    private UnsupportedOperationException notInDumps(String strAction, String strMissingGroundTruth) {
        return new UnsupportedOperationException("Cannot " + strAction + ": " + strMissingGroundTruth
                + " is NOT-IN-DUMPS in diag-cs-final.html, diag-add-cat-dialog.html and "
                + "diag-service-config.html. Capture the live state before implementing; "
                + "refusing to guess a locator or a flow.");
    }

    /** Fail-fast for the step-2 boundary of the service form. */
    private UnsupportedOperationException stepTwoNotInDumps(String strAction) {
        return notInDumps(strAction,
                "the service form step 2 (Locations & Providers tab content and its submit button)");
    }
}
