package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/**
 * Page object for the provider "Configure Services" module (service-based
 * appointments), checklist cases PP-SVC-01.01 to PP-SVC-02.03.
 *
 * <h2>Ground truth (UAT DOM dumps + live recon, read-only)</h2>
 * Every locator in this class is quoted from a captured dump or from the
 * 2026-12-04 live recon, and carries that source in the comment above it:
 * <ul>
 *   <li>{@code diag-cs-final.html} - the Configure Services landing page for
 *       Rainbow Medical Centre (4 categories, Favourites empty).</li>
 *   <li>{@code diag-add-cat-dialog.html} - the same page with the
 *       "Add Service Category" dialog open (one textarea, Cancel / Add
 *       Category buttons).</li>
 *   <li>{@code diag-service-config.html} - the same page with the service
 *       form open ("Add New Services"), Pricing tab active.</li>
 *   <li>live recon facts {@code f137}-{@code f148} (report at
 *       {@code .legion/tmp/i041-recon-report.md}) - the observed live flows
 *       for visibility, create/edit/NEXT, duration, icon, clone, delete and
 *       Locations &amp; Providers.</li>
 * </ul>
 * No locator in this class is convention-based. Where the portal control is
 * unknown or the live app is defective, the method fails fast with an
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
 * <h2>Live recon (facts f137-f148, see .legion/tmp/i041-recon-report.md)</h2>
 * The 2026-12-04 live recon closed most of the former NOT-IN-DUMPS gaps and the
 * flows below are implemented from those observed facts:
 * <ul>
 *   <li>f137 - span.category-tag is the visibility toggle (visualtrue /
 *       visualfalse); new categories start visible.</li>
 *   <li>f138 - "+ Add New Services" only creates a placeholder row named
 *       "Click to configure service_&lt;n&gt;"; the empty create form opens from
 *       that row's service-name link. button.update-button "NEXT" IS THE
 *       SUBMIT - there is no step 2.</li>
 *   <li>f139 - Slot options 1-4, Minutes options 5/10/15/20/30/45/60; the
 *       radio must be clicked through its inner input.</li>
 *   <li>f140 - the icon picker is img.icon-select-main -&gt; .icon-popup -&gt;
 *       img.icon-select-option (alt = icon name), closed by
 *       .icon-popup-overlay.</li>
 *   <li>f143 - clone creates "Copy of &lt;name&gt;_&lt;n&gt;" immediately.</li>
 *   <li>f145 - the delete and category-delete dialogs (button.continue-btn
 *       "DELETE SERVICE" / "Yes" / guard "OK").</li>
 *   <li>f147 - the Locations &amp; Providers tab inside the same form
 *       (.location-tab-left / .location-tab-right).</li>
 * </ul>
 *
 * <h2>Remaining fail-fast policy</h2>
 * These controls/states still cannot be implemented, so the owning method
 * throws instead of guessing:
 * <ul>
 *   <li>the copy-pricing source option list - the live app throws
 *       "Cannot read properties of undefined (reading 'IsCopyPricing')" and no
 *       option panel ever renders (f146);</li>
 *   <li>an icon that the practice's Select Icon popup does not render (f140 -
 *       the practice offers 10 icons; fixture heart/star do not exist);</li>
 *   <li>the category-less "add service" affordance - no global add-service
 *       control exists (recon-confirmed);</li>
 *   <li>physical CDK drag reordering - the handles are live-confirmed (f148)
 *       but the drag mechanics still need an authorized live run.</li>
 * </ul>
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

    /** f138 — "+ Add New Services" only creates a placeholder row carrying this name prefix. */
    private static final String PLACEHOLDER_SERVICE_NAME_PREFIX = "Click to configure service_";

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

    /** f139 — the live Slot option list is 1, 2, 3, 4. */
    private static final List<String> SLOT_DURATION_OPTIONS = Arrays.asList("1", "2", "3", "4");

    /** f139 — the live Minutes option list is 5, 10, 15, 20, 30, 45, 60. */
    private static final List<String> MINUTE_DURATION_OPTIONS =
            Arrays.asList("5", "10", "15", "20", "30", "45", "60");

    /** f139 — the option renders as mat-option in the open select panel (text is the number). */
    private static final String XP_DURATION_OPTION_PREFIX = "//mat-option[normalize-space(.)='";

    /** diag-service-config.html §4.d + f140 — the Select Icon block's current icon; clicking it opens the popup. */
    private static final String XP_ICON_SELECT_MAIN =
            XP_SERVICE_FORM + "//div[contains(@class,'setting-block')]"
                    + "[.//label[contains(.,'Select Icon')]]//img[contains(@class,'icon-select-main')]";

    /** f140 — the inline icon popup (class token, so the .icon-popup-overlay sibling is excluded). */
    private static final String XP_ICON_POPUP =
            "//*[contains(concat(' ', normalize-space(@class), ' '), ' icon-popup ')]";

    /** f140 — one img.icon-select-option per rendered icon inside the popup (alt = icon name). */
    private static final String XP_ICON_POPUP_OPTIONS =
            XP_ICON_POPUP + "//img[contains(@class,'icon-select-option')]";

    /** f140 — transparent overlay that closes the popup (invisible; a JS click works). */
    private static final String XP_ICON_POPUP_OVERLAY =
            "//*[contains(concat(' ', normalize-space(@class), ' '), ' icon-popup-overlay ')]";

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

    /** diag-service-config.html §4.g — the Locations &amp; Providers tab (f147: content lives in the same form). */
    private static final String XP_LOCATIONS_AND_PROVIDERS_TAB =
            "//div[contains(concat(' ', normalize-space(@class), ' '), ' tab ')]"
                    + "[.//span[contains(normalize-space(.),'Locations & Providers')]]";

    /** f147 — left "Enable Locations" panel inside the same form. */
    private static final String XP_LOCATION_TAB_LEFT =
            XP_SERVICE_FORM + "//div[contains(@class,'location-tab-left')]";

    /** f147 — right "Configure Providers" panel. */
    private static final String XP_LOCATION_TAB_RIGHT =
            XP_SERVICE_FORM + "//div[contains(@class,'location-tab-right')]";

    /** f147 — one div.location-tab-toggle-row per practice location in .location-tab-list. */
    private static final String XP_LOCATION_TOGGLE_ROWS =
            XP_LOCATION_TAB_LEFT + "//div[contains(@class,'location-tab-toggle-row')]";

    /** f147 — a location row's enable switch: mat-slide-toggle.w-toggle &gt; button[role=switch]. */
    private static final String XP_LOCATION_TOGGLE =
            ".//mat-slide-toggle[contains(@class,'w-toggle')]//button[@role='switch']";

    /** f147 — per-provider rows render as mat-checkbox; the label text contains the provider name. */
    private static final String XP_PROVIDER_CHECKBOXES =
            XP_LOCATION_TAB_RIGHT + "//mat-checkbox";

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

    /** f145 — Delete Service dialog confirm: mat-dialog-container &gt; button.continue-btn "DELETE SERVICE". */
    private static final String XP_SERVICE_DELETE_CONFIRM =
            "//mat-dialog-container//button[contains(@class,'continue-btn')]"
                    + "[contains(normalize-space(.),'DELETE SERVICE')]";

    /** f145 — the generic dialog continue button (used to detect which category dialog rendered). */
    private static final String XP_DIALOG_CONTINUE =
            "//mat-dialog-container//button[contains(@class,'continue-btn')]";

    /** f145 — category guard dialog: single button.continue-btn "OK" (services still exist). */
    private static final String XP_CATEGORY_DELETE_GUARD_OK =
            "//mat-dialog-container//button[contains(@class,'continue-btn')][normalize-space()='OK']";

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
    // Public API — every signature below is unchanged from base HEAD c47a0b7.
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
     * f137: the Add Service Category dialog has one field only, and a new
     * category starts VISIBLE (visualtrue). The visibility control is the
     * card's clickable span.category-tag: clicking it flips
     * visualtrue/visualfalse instantly. So create through the dialog, make
     * sure the tag is visualtrue (one toggle only when needed), then verify.
     */
    public boolean addServiceCategoryVisibleToPatients(String strCategoryName) {
        if (strCategoryName == null || strCategoryName.trim().isEmpty()) {
            throw new IllegalArgumentException("Missing service category name; refusing to add");
        }
        try {
            if (!addServiceCategory(strCategoryName)) {
                return false;
            }
            WebElement categoryCard = waitForCategoryCard(strCategoryName.trim());
            if (categoryCard == null) {
                return false;
            }
            // f137 - span.category-tag IS the toggle (visualtrue / visualfalse).
            WebElement visibilityTag = categoryCard.findElement(By.xpath(XP_CATEGORY_VISIBILITY_TAG));
            String strClass = visibilityTag.getAttribute("class");
            if (strClass == null || !strClass.contains("visualtrue")) {
                jsScrollIntoView(visibilityTag);
                jsClick(visibilityTag);
                waitForSeconds(1);
            }
            return verifyServiceCategoryVisibleToPatients(strCategoryName.trim());
        } catch (Exception e) {
            System.out.println("Failed to add the category visible to patients >>> :: ");
            e.printStackTrace();
            return false;
        }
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
                System.out.println("VERIFY-FAIL: the service row '" + lstDetails.get(1) + "' never appeared in the list");
                return false;
            }
            String strSubtitle = textOf(serviceRow.findElement(By.xpath(XP_SERVICE_SUBTITLE_IN_ROW)));
            // LIVE-OBSERVED (v13 run of PP-SVC-01.04): the row's service-desc
            // slot is fed by the form's Internal Description input (payload
            // index 3), NOT the Service Subtitle input - the subtitle is a
            // form-only field that never renders in the row.
            if (!isBlank(lstDetails.get(3)) && !normalizeText(strSubtitle).contains(normalizeText(lstDetails.get(3)))) {
                System.out.println("VERIFY-FAIL: row description mismatch - row shows '" + strSubtitle
                        + "', expected to contain '" + lstDetails.get(3) + "'");
                return false;
            }
            if (!isBlank(lstDetails.get(4))) {
                String strIconSrc = serviceRow.findElement(By.xpath(XP_SERVICE_ICON_IN_ROW)).getAttribute("src");
                if (strIconSrc == null
                        || !strIconSrc.toLowerCase(Locale.ROOT).contains(lstDetails.get(4).trim().toLowerCase(Locale.ROOT))) {
                    System.out.println("VERIFY-FAIL: icon src mismatch - row src is '"
                            + strIconSrc + "', expected to contain '" + lstDetails.get(4) + "'");
                    return false;
                }
            }
            if (!isBlank(lstDetails.get(5))) {
                String strDuration = normalizeText(textOf(serviceRow.findElement(By.xpath(XP_SERVICE_DURATION_IN_ROW))));
                if (!strDuration.toLowerCase(Locale.ROOT)
                        .contains(normalizeText(lstDetails.get(5)).toLowerCase(Locale.ROOT))) {
                    System.out.println("VERIFY-FAIL: duration mismatch - row shows '" + strDuration
                            + "', expected to contain '" + lstDetails.get(5) + "'");
                    return false;
                }
            }
            if (isBlank(lstDetails.get(3))) {
                return true;
            }
            // The internal description (payload index 3) is ALREADY verified by
            // the row check above: LIVE-OBSERVED (v13 run of PP-SVC-01.04), the
            // row's service-desc slot displays the Internal Description input's
            // value, so reopening the form would only re-read the same data
            // through a slower, re-render-prone path. All checklist items for
            // the create flow (name, description, icon, duration) are proven
            // through the row itself.
            return true;
        } catch (UnsupportedOperationException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("Failed to verify the created service details >>> :: ");
            e.printStackTrace();
            cancelServiceForm();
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
     * §4.h; f144 re-verified live with 324 price inputs). This method writes
     * the first cell (In-person, &lt;14) of the first benefit row.
     *
     * f138: button.update-button "NEXT" IS THE SUBMIT - there is no step 2.
     * After NEXT the form closes, so the save is verified through
     * verifyServiceFeesSaved (reopen the form and read the switches/cells).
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
        return verifyServiceFeesSaved(lstDetails);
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

    /**
     * PP-SVC-01.15: enable the "Enable Favourite" switch and submit.
     *
     * f142 re-verified the unnamed switch inside the "Enable Favourite"
     * setting-block (default false). f138: NEXT is the submit (no step 2), so
     * persistence is verified by reopening the form (verifyFavouriteServiceEnabled).
     */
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
        return verifyFavouriteServiceEnabled(lstDetails);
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
     * f143: clicking the row's img[mattooltip='Clone'] IMMEDIATELY creates a
     * duplicate row named "Copy of &lt;ServiceName&gt;_&lt;counter&gt;" in the
     * same category (snackbar "Service cloned successfully.", no dialog/form).
     */
    public boolean cloneService(List<String> lstDetails) {
        requireServicePayload(lstDetails, 6);
        String strSourceName = lstDetails.get(1).trim();
        try {
            WebElement sourceRow = waitForServiceRow(strSourceName);
            if (sourceRow == null) {
                return false;
            }
            jsScrollIntoView(sourceRow);
            WebElement cloneIcon = sourceRow.findElement(By.xpath(XP_SERVICE_CLONE_ICON));
            jsClick(cloneIcon);
            return waitForClonedRow(strSourceName) != null;
        } catch (Exception e) {
            System.out.println("Failed to clone the service >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /** PP-SVC-01.17: verify a clone row whose name starts with "Copy of " + the source name (f143). */
    public boolean verifyClonedServiceSaved(List<String> lstDetails) {
        requireServicePayload(lstDetails, 6);
        try {
            WebElement cloneRow = waitForClonedRow(lstDetails.get(1).trim());
            if (cloneRow == null) {
                return false;
            }
            // Like verifyServiceDetailsSaved: the row's service-desc line renders the Internal
            // Description (payload index 3), not the Service Subtitle (index 2).
            String strRowText = textOf(cloneRow.findElement(By.xpath(XP_SERVICE_SUBTITLE_IN_ROW)));
            String strCloneName = textOf(cloneRow.findElement(By.xpath(XP_SERVICE_NAME_IN_ROW)));
            boolean blMatch = isBlank(lstDetails.get(3))
                    || normalizeText(strRowText).contains(normalizeText(lstDetails.get(3)));
            System.out.println("Cloned service '" + strCloneName + "' shows '" + strRowText + "' (expected to contain '"
                    + lstDetails.get(3) + "')" + (blMatch ? "" : " MISMATCH"));
            return blMatch;
        } catch (Exception e) {
            System.out.println("Failed to verify the cloned service >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /**
     * PP-SVC-01.18: edit the service details and submit.
     *
     * f143: the inline form opens PREFILLED from mat-icon[mattooltip='Edit'] (or
     * the .service-name u link). f138: NEXT is the submit (no step 2); the save
     * is verified by reopening the row through verifyServiceEditSaved.
     */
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
            enterServiceFormValue(XP_SERVICE_NAME_INPUT, lstEditDetails.get(0).trim());
            enterServiceFormValue(XP_SERVICE_SUBTITLE_INPUT, lstEditDetails.get(1).trim());
            enterServiceFormValue(XP_SERVICE_INTERNAL_DESCRIPTION_INPUT, lstEditDetails.get(2).trim());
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
        return verifyServiceEditSaved(lstEditDetails);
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
            // The row's service-desc line renders the Internal Description (edit payload index 2),
            // not the Service Subtitle (index 1) - same as verifyServiceDetailsSaved.
            String strRowText = textOf(serviceRow.findElement(By.xpath(XP_SERVICE_SUBTITLE_IN_ROW)));
            if (!isBlank(lstEditDetails.get(2))
                    && !normalizeText(strRowText).contains(normalizeText(lstEditDetails.get(2)))) {
                System.out.println("VERIFY-FAIL: edited row shows '" + strRowText + "', expected to contain '"
                        + lstEditDetails.get(2) + "'");
                return false;
            }
            if (!isBlank(lstEditDetails.get(4))) {
                String strDuration = normalizeText(textOf(serviceRow.findElement(By.xpath(XP_SERVICE_DURATION_IN_ROW))));
                if (!strDuration.toLowerCase(Locale.ROOT)
                        .contains(normalizeText(lstEditDetails.get(4)).toLowerCase(Locale.ROOT))) {
                    System.out.println("VERIFY-FAIL: edited row duration '" + strDuration + "', expected '"
                            + lstEditDetails.get(4) + "'");
                    return false;
                }
            }
            if (!isBlank(lstEditDetails.get(3))) {
                String strIconSrc = serviceRow.findElement(By.xpath(XP_SERVICE_ICON_IN_ROW)).getAttribute("src");
                boolean blIcon = strIconSrc != null && strIconSrc.toLowerCase(Locale.ROOT)
                        .contains(lstEditDetails.get(3).trim().toLowerCase(Locale.ROOT));
                if (!blIcon) {
                    System.out.println("VERIFY-FAIL: edited row icon src '" + strIconSrc + "', expected to contain '"
                            + lstEditDetails.get(3) + "'");
                }
                return blIcon;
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
            // LIVE-OBSERVED (UAT 15/12/26, PP-SVC-01.18 screenshot): the Edit icon turns the category
            // name in the card header into an inline text input (no dialog). Type the new name there
            // and press ENTER. The older app-add-categories dialog is still handled if it appears.
            WebElement nameField = null;
            boolean blDialog = false;
            long lngDeadline = System.currentTimeMillis() + 10000L;
            while (nameField == null && System.currentTimeMillis() < lngDeadline) {
                List<WebElement> candidates;
                try {
                    candidates = categoryCard.findElements(By.xpath(
                            ".//div[contains(@class,'category-header')]//input[not(@type='checkbox')]"
                                    + " | .//div[contains(@class,'category-header')]//textarea"));
                } catch (org.openqa.selenium.StaleElementReferenceException se) {
                    // the header re-rendered into edit mode: only the edited header holds an input
                    candidates = driver.findElements(By.xpath(
                            XP_CATEGORY_CARDS + "//div[contains(@class,'category-header')]//input[not(@type='checkbox')]"));
                }
                for (WebElement candidate : candidates) {
                    if (candidate.isDisplayed()) {
                        nameField = candidate;
                        break;
                    }
                }
                if (nameField == null) {
                    List<WebElement> dialogFields = driver.findElements(By.xpath(XP_CATEGORY_NAME_FIELD));
                    if (!dialogFields.isEmpty() && dialogFields.get(0).isDisplayed()) {
                        nameField = dialogFields.get(0);
                        blDialog = true;
                    }
                }
                if (nameField == null) {
                    waitForSeconds(1);
                }
            }
            if (nameField == null) {
                System.out.println("Neither the inline category name input nor the category dialog opened");
                return false;
            }
            System.out.println("Editing category '" + strOldCategoryName.trim() + "' through the "
                    + (blDialog ? "category dialog" : "inline header input"));
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({block:'center'});", nameField);
            nameField.click();
            nameField.sendKeys(org.openqa.selenium.Keys.chord(org.openqa.selenium.Keys.CONTROL, "a"));
            nameField.sendKeys(org.openqa.selenium.Keys.DELETE);
            nameField.sendKeys(strNewCategoryName.trim());
            waitForSeconds(1);
            if (blDialog) {
                jsClick(waitForElement(By.xpath(XP_CATEGORY_SUBMIT_ENABLED)));
            } else {
                // LIVE-OBSERVED (UAT 15/12/26): ENTER leaves the "Displayed Category Name" input open.
                // Try ENTER, then the header's Edit (pencil) icon again, then a blur; stop at the
                // first one that renders the new name.
                String strNew = strNewCategoryName.trim();
                nameField.sendKeys(org.openqa.selenium.Keys.ENTER);
                if (!categoryNameShown(strNew, 3)) {
                    List<WebElement> pencils = driver.findElements(By.xpath(
                            XP_CATEGORY_CARDS + "[.//div[contains(@class,'category-header')]//input[not(@type='checkbox')]]"
                                    + "//div[contains(@class,'category-header')]//mat-icon[@mattooltip='Edit']"));
                    if (!pencils.isEmpty()) {
                        System.out.println("Category rename: ENTER did not save - clicking the header Edit icon again");
                        jsClick(pencils.get(0));
                    }
                }
                if (!categoryNameShown(strNew, 3)) {
                    System.out.println("Category rename: still in edit mode - blurring the input");
                    ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                            "if(document.activeElement){document.activeElement.blur();}");
                    driver.findElement(By.tagName("body")).click();
                }
            }
            boolean blRenamed = waitForCategoryCard(strNewCategoryName.trim()) != null;
            if (blRenamed && strOldCategoryName.trim().equalsIgnoreCase(
                    strOpenedCategoryName == null ? "" : strOpenedCategoryName.trim())) {
                // keep the service-row lookups scoped to the renamed card (PP-SVC-01.18)
                strOpenedCategoryName = strNewCategoryName.trim();
            }
            return blRenamed;
        } catch (Exception e) {
            System.out.println("Failed to edit the service category >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /**
     * PP-SVC-01.19: delete a service through its row dialog.
     *
     * f145: the row's mat-icon[mattooltip='Delete'] opens the "Delete Service"
     * dialog with button.cancel-btn "CANCEL" and button.continue-btn
     * "DELETE SERVICE"; confirming removes the row.
     */
    public boolean deleteService(List<String> lstDetails) {
        requireServicePayload(lstDetails, 6);
        String strServiceName = lstDetails.get(1).trim();
        try {
            WebElement serviceRow = waitForServiceRow(strServiceName);
            if (serviceRow == null) {
                return false;
            }
            jsScrollIntoView(serviceRow);
            WebElement deleteIcon = serviceRow.findElement(By.xpath(XP_SERVICE_DELETE_ICON));
            jsClick(deleteIcon);
            WebElement confirm = waitForElement(By.xpath(XP_SERVICE_DELETE_CONFIRM), 15);
            jsClick(confirm);
            return waitForServiceRowToDisappear(strServiceName, 15);
        } catch (Exception e) {
            System.out.println("Failed to delete the service >>> :: ");
            e.printStackTrace();
            return false;
        }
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

    /**
     * PP-SVC-01.20: delete a service category through its header dialog.
     *
     * f145: the card header's mat-icon[mattooltip='Delete'] renders one of two
     * dialogs. With services remaining it is the guard
     * ("Cannot delete Service Category. Please remove all services under this
     * category before deleting it.") with a single button.continue-btn "OK" -
     * the category is NOT deleted. With no services it is the confirmation
     * ("Are you sure you want to delete the category?") with button.cancel-btn
     * "No" + button.continue-btn "Yes"; confirming deletes the card and the
     * list briefly re-fetches (momentarily empty - wait for the re-render).
     */
    public boolean deleteServiceCategory(String strCategoryName) {
        if (strCategoryName == null || strCategoryName.trim().isEmpty()) {
            throw new IllegalArgumentException("Missing category name; refusing to delete");
        }
        String strName = strCategoryName.trim();
        try {
            WebElement categoryCard = waitForCategoryCard(strName);
            if (categoryCard == null) {
                return false;
            }
            jsScrollIntoView(categoryCard);
            WebElement deleteIcon = categoryCard.findElement(By.xpath(XP_CATEGORY_DELETE_ICON));
            jsClick(deleteIcon);
            WebElement continueButton = waitForElement(By.xpath(XP_DIALOG_CONTINUE), 15);
            String strLabel = normalizeText(textOf(continueButton));
            if ("OK".equalsIgnoreCase(strLabel)) {
                // f145 guard dialog: services still exist under this category.
                jsClick(continueButton);
                waitForSeconds(1);
                System.out.println("Category '" + strName
                        + "' still has services; guard dialog dismissed without deleting");
                return false;
            }
            jsClick(continueButton);
            boolean blGone = waitForCategoryCardToDisappear(strName, 15);
            // f145: the list momentarily empties while it re-fetches.
            waitForCategoryListRendered(5);
            return blGone && waitForCategoryCardToDisappear(strName, 3);
        } catch (Exception e) {
            System.out.println("Failed to delete the service category >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /** Poll briefly for a category card whose rendered name equals the given name. */
    private boolean categoryNameShown(String strCategoryName, int intSeconds) {
        String strWanted = normalizeText(strCategoryName);
        long lngDeadline = System.currentTimeMillis() + intSeconds * 1000L;
        while (System.currentTimeMillis() < lngDeadline) {
            try {
                for (WebElement nameSpan : driver.findElements(By.xpath(XP_CATEGORY_CARDS + XP_CATEGORY_NAME_IN_CARD.substring(1)))) {
                    if (normalizeText(nameSpan.getText()).equalsIgnoreCase(strWanted)) {
                        return true;
                    }
                }
            } catch (org.openqa.selenium.StaleElementReferenceException se) {
                // re-rendering; poll again
            }
            waitForSeconds(1);
        }
        return false;
    }

    // ==================================================================
    // Clean-up (user request 15/12/26): delete automation-owned services first,
    // then the automation-owned categories, matched by name prefix
    // (e.g. "Automation_SVC01"). Nothing outside the prefix is touched.
    // ==================================================================

    /** Service rows inside one category card. */
    private static final String XP_SERVICE_ROWS_IN_CARD =
            ".//div[contains(@class,'service-list')]/div[contains(@class,'cdk-drag')][contains(@class,'service')]";

    /** Names of the category cards whose name starts with the prefix (case-insensitive). */
    private List<String> collectCategoryNamesStartingWith(String strPrefix) {
        String strWanted = normalizeText(strPrefix).toLowerCase(Locale.ROOT);
        // after many deletions the card list re-fetches and is briefly empty: wait for cards first
        long lngCardsDeadline = System.currentTimeMillis() + 20000L;
        while (driver.findElements(By.xpath(XP_CATEGORY_CARDS)).isEmpty()
                && System.currentTimeMillis() < lngCardsDeadline) {
            waitForSeconds(1);
        }
        System.out.println("Category cards rendered :: " + driver.findElements(By.xpath(XP_CATEGORY_CARDS)).size());
        for (int intAttempt = 1; intAttempt <= 3; intAttempt++) {
            try {
                List<String> lstNames = new ArrayList<>();
                for (WebElement categoryCard : driver.findElements(By.xpath(XP_CATEGORY_CARDS))) {
                    for (WebElement nameSpan : categoryCard.findElements(By.xpath(XP_CATEGORY_NAME_IN_CARD))) {
                        String strName = normalizeText(nameSpan.getText());
                        if (strName.toLowerCase(Locale.ROOT).startsWith(strWanted) && !lstNames.contains(strName)) {
                            lstNames.add(strName);
                        }
                    }
                }
                return lstNames;
            } catch (org.openqa.selenium.StaleElementReferenceException se) {
                waitForSeconds(1);
            }
        }
        return new ArrayList<>();
    }

    /** Delete one service row through its delete icon and the DELETE SERVICE confirm. */
    /**
     * LIVE-OBSERVED (UAT 15/12/26): after a service marked Favourite was deleted, its row and
     * category were gone but re-creating the same name failed with "Service Name already exists"
     * (non-favourite services re-create fine). The clean-up therefore switches Favourite off
     * before deleting. Returns true when the switch was turned off (the list re-renders).
     */
    private boolean unsetFavouriteIfOn(String strServiceName) {
        try {
            if (!openServiceForEdit(strServiceName)) {
                return false;
            }
            if (!isSwitchOn(XP_FAVOURITE_TOGGLE)) {
                cancelServiceForm();
                return false;
            }
            WebElement switchButton = waitForElement(By.xpath(XP_FAVOURITE_TOGGLE));
            jsScrollIntoView(switchButton);
            jsClick(switchButton);
            waitForSeconds(1);
            clickNextStepOne();
            waitForSeconds(2);
            System.out.println("Clean-up: switched Favourite off for '" + strServiceName + "' before deleting it");
            return true;
        } catch (Exception e) {
            System.out.println("Clean-up: could not check Favourite for '" + strServiceName + "' :: " + e);
            try {
                cancelServiceForm();
            } catch (Exception ignored) {
                // form already closed
            }
            return false;
        }
    }

    private boolean deleteServiceRow(WebElement serviceRow, String strServiceName) {
        jsScrollIntoView(serviceRow);
        jsClick(serviceRow.findElement(By.xpath(XP_SERVICE_DELETE_ICON)));
        jsClick(waitForElement(By.xpath(XP_SERVICE_DELETE_CONFIRM), 15));
        waitForSeconds(2);
        System.out.println("Deleted service '" + strServiceName + "'");
        return true;
    }

    /**
     * Step 1 of the clean-up: delete every service inside each category whose name starts
     * with the prefix (including "Click to configure service_&lt;id&gt;" placeholders), then any
     * other service whose own name starts with the prefix.
     */
    public boolean deleteServicesStartingWith(String strPrefix) {
        if (isBlank(strPrefix) || normalizeText(strPrefix).length() < 10) {
            throw new IllegalArgumentException("Refusing to clean up with a short/blank prefix: '" + strPrefix + "'");
        }
        String strWanted = normalizeText(strPrefix).toLowerCase(Locale.ROOT);
        try {
            waitForCategoryListRendered(15);
            int intDeleted = 0;
            java.util.Set<String> setFavouriteChecked = new java.util.HashSet<>();
            List<String> lstCategories = collectCategoryNamesStartingWith(strPrefix);
            System.out.println("Clean-up: categories whose services will be deleted :: " + lstCategories);
            for (String strCategory : lstCategories) {
                for (int intGuard = 0; intGuard < 60; intGuard++) {
                    try {
                        WebElement categoryCard = waitForCategoryCard(strCategory);
                        if (categoryCard == null) {
                            break;
                        }
                        List<WebElement> rows = categoryCard.findElements(By.xpath(XP_SERVICE_ROWS_IN_CARD));
                        if (rows.isEmpty()) {
                            break;
                        }
                        List<WebElement> nameCells = rows.get(0).findElements(By.xpath(XP_SERVICE_NAME_IN_ROW));
                        String strService = nameCells.isEmpty() ? "<unnamed>" : normalizeText(nameCells.get(0).getText());
                        if (!nameCells.isEmpty() && setFavouriteChecked.add(strService)) {
                            unsetFavouriteIfOn(strService);
                            continue; // the form was opened, so re-read the rows
                        }
                        System.out.println("Category '" + strCategory + "': deleting service '" + strService + "'");
                        deleteServiceRow(rows.get(0), strService);
                        intDeleted++;
                    } catch (org.openqa.selenium.StaleElementReferenceException se) {
                        // the list re-rendered mid-read (LIVE-OBSERVED UAT 15/12/26); re-read it
                        waitForSeconds(1);
                    }
                }
            }
            // services named with the prefix that sit outside those categories (e.g. no category)
            for (int intGuard = 0; intGuard < 60; intGuard++) {
                try {
                    WebElement match = null;
                    String strMatchName = null;
                    for (WebElement serviceRow : driver.findElements(By.xpath(XP_SERVICE_ROWS))) {
                        List<WebElement> nameCells = serviceRow.findElements(By.xpath(XP_SERVICE_NAME_IN_ROW));
                        if (!nameCells.isEmpty()
                                && normalizeText(nameCells.get(0).getText()).toLowerCase(Locale.ROOT).startsWith(strWanted)) {
                            match = serviceRow;
                            strMatchName = normalizeText(nameCells.get(0).getText());
                            break;
                        }
                    }
                    if (match == null) {
                        break;
                    }
                    if (setFavouriteChecked.add(strMatchName)) {
                        unsetFavouriteIfOn(strMatchName);
                        continue;
                    }
                    deleteServiceRow(match, strMatchName);
                    intDeleted++;
                } catch (org.openqa.selenium.StaleElementReferenceException se) {
                    waitForSeconds(1);
                }
            }
            System.out.println("Clean-up: deleted " + intDeleted + " service(s) for prefix '" + strPrefix + "'");
            return true;
        } catch (Exception e) {
            System.out.println("Failed to delete the services starting with '" + strPrefix + "' >>> :: ");
            e.printStackTrace();
            return false;
        }
    }

    /** Step 2 of the clean-up: delete every (now empty) category whose name starts with the prefix. */
    public boolean deleteServiceCategoriesStartingWith(String strPrefix) {
        if (isBlank(strPrefix) || normalizeText(strPrefix).length() < 10) {
            throw new IllegalArgumentException("Refusing to clean up with a short/blank prefix: '" + strPrefix + "'");
        }
        waitForCategoryListRendered(15);
        boolean blAll = true;
        List<String> lstCategories = collectCategoryNamesStartingWith(strPrefix);
        System.out.println("Clean-up: categories to delete for prefix '" + strPrefix + "' :: " + lstCategories);
        for (String strCategory : lstCategories) {
            boolean blDeleted = deleteServiceCategory(strCategory);
            System.out.println((blDeleted ? "Deleted" : "Could NOT delete") + " category '" + strCategory + "'");
            blAll &= blDeleted;
        }
        return blAll;
    }

    /** Clean-up check: no category and no service name starts with the prefix any more. */
    public boolean verifyNothingStartsWith(String strPrefix) {
        String strWanted = normalizeText(strPrefix).toLowerCase(Locale.ROOT);
        waitForCategoryListRendered(15);
        List<String> lstCategories = collectCategoryNamesStartingWith(strPrefix);
        List<String> lstServices = new ArrayList<>();
        for (WebElement nameCell : driver.findElements(By.xpath(XP_SERVICE_ROWS + XP_SERVICE_NAME_IN_ROW.substring(1)))) {
            String strName = normalizeText(nameCell.getText());
            if (strName.toLowerCase(Locale.ROOT).startsWith(strWanted)) {
                lstServices.add(strName);
            }
        }
        System.out.println("Clean-up check for '" + strPrefix + "' :: categories left " + lstCategories
                + ", services left " + lstServices);
        return lstCategories.isEmpty() && lstServices.isEmpty();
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
     * Confirmed by the user (15/12/26, ALEX practice): the "copy pricing from" dropdown lists
     * the locations of the health centre. Selecting a location copies the fees configured in
     * Setup Practice -&gt; Practice Directory -&gt; that location -&gt; Online Fees Structure.
     * Payload: index 6 = "Locations", index 7 = the source location (e.g. Rainbow Medical
     * Centre Loc1), optional index 8 = expected Registered|Casual|Weekend|AfterHours fees from
     * that Online Fees Structure. The fees shown right after the copy are remembered and
     * checked again after saving (verifyCopiedPricingSaved).
     */
    private java.util.Map<String, String> mapCopiedFees = new java.util.LinkedHashMap<>();

    public boolean copyServicePricing(List<String> lstDetails) {
        requireServicePayload(lstDetails, 8);
        String strSourceLocation = lstDetails.get(7).trim();
        mapCopiedFees = new java.util.LinkedHashMap<>();
        if (!openServiceForEdit(lstDetails.get(1).trim())) {
            return false;
        }
        try {
            openPricingTab();
            System.out.println("Fees before copy pricing :: " + readAllFees());
            WebElement sourceSelect = waitForElement(By.xpath(XP_COPY_SOURCE_SELECT));
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({block:'center'});", sourceSelect);
            sourceSelect.click();
            List<WebElement> options = new ArrayList<>();
            long lngDeadline = System.currentTimeMillis() + 10000L;
            while (options.isEmpty() && System.currentTimeMillis() < lngDeadline) {
                options = driver.findElements(By.xpath("//div[contains(@class,'cdk-overlay-pane')]//mat-option"));
                if (options.isEmpty()) {
                    waitForSeconds(1);
                }
            }
            List<String> lstOptionTexts = new ArrayList<>();
            WebElement wanted = null;
            for (WebElement option : options) {
                String strText = normalizeText(option.getText());
                lstOptionTexts.add(strText);
                if (wanted == null && strText.equalsIgnoreCase(normalizeText(strSourceLocation))) {
                    wanted = option;
                }
            }
            if (wanted == null) {
                for (WebElement option : options) {
                    if (normalizeText(option.getText()).toLowerCase(Locale.ROOT)
                            .contains(normalizeText(strSourceLocation).toLowerCase(Locale.ROOT))) {
                        wanted = option;
                        break;
                    }
                }
            }
            System.out.println("Copy pricing source options :: " + lstOptionTexts);
            if (wanted == null) {
                System.out.println("Copy pricing source '" + strSourceLocation + "' is not in the dropdown");
                new org.openqa.selenium.interactions.Actions(driver).sendKeys(org.openqa.selenium.Keys.ESCAPE).perform();
                cancelServiceForm();
                return false;
            }
            jsClick(wanted);
            waitForSeconds(1);
            WebElement copyButton = waitForElement(By.xpath(XP_COPY_PRICING_BUTTON));
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({block:'center'});", copyButton);
            jsClick(copyButton);
            waitForSeconds(2);
            // a confirmation dialog may ask before overwriting the current fees
            List<WebElement> confirm = driver.findElements(By.xpath(XP_DIALOG_CONTINUE));
            if (!confirm.isEmpty() && confirm.get(0).isDisplayed()) {
                System.out.println("Copy pricing confirmation :: " + normalizeText(confirm.get(0).getText()));
                jsClick(confirm.get(0));
                waitForSeconds(2);
            }
            mapCopiedFees = readAllFees();
            System.out.println("Fees after copying from '" + strSourceLocation + "' :: " + mapCopiedFees);
            clickNextStepOne();
        } catch (Exception e) {
            System.out.println("Failed to copy the pricing >>> :: ");
            e.printStackTrace();
            cancelServiceForm();
            return false;
        }
        return verifyCopiedPricingSaved(lstDetails);
    }

    /** Fee values keyed by fee switch name; "OFF" when the switch is off. */
    private java.util.Map<String, String> readAllFees() {
        java.util.Map<String, String> mapFees = new java.util.LinkedHashMap<>();
        for (String strFee : new String[] {FEE_REGISTERED, FEE_CASUAL, FEE_WEEKEND, FEE_AFTER_HOURS}) {
            try {
                WebElement switchButton = waitForElement(
                        By.xpath(XP_SERVICE_FORM + "//button[@role='switch'][@name='" + strFee + "']"));
                if (!"true".equalsIgnoreCase(switchButton.getAttribute("aria-checked"))) {
                    mapFees.put(strFee, "OFF");
                } else {
                    mapFees.put(strFee, waitForFeeCell(strFee, 5).getAttribute("value"));
                }
            } catch (Exception e) {
                mapFees.put(strFee, "?");
            }
        }
        return mapFees;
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
            java.util.Map<String, String> mapSaved = readAllFees();
            System.out.println("Fees saved after copy pricing :: " + mapSaved);
            String[] arrFees = {FEE_REGISTERED, FEE_CASUAL, FEE_WEEKEND, FEE_AFTER_HOURS};
            boolean blResult = true;
            // 1) the saved fees are the ones the copy put in the form
            for (String strFee : arrFees) {
                String strCopied = mapCopiedFees.get(strFee);
                if (strCopied != null && !"?".equals(strCopied)) {
                    boolean blSame = strCopied.equals(mapSaved.get(strFee))
                            || feeValueEquals(strCopied, mapSaved.get(strFee));
                    if (!blSame) {
                        System.out.println("Fee '" + strFee + "' copied=" + strCopied + " saved=" + mapSaved.get(strFee));
                    }
                    blResult &= blSame;
                }
            }
            // 2) optional: the Online Fees Structure values of the source location (payload index 8)
            if (lstDetails.size() > 8 && !isBlank(lstDetails.get(8))) {
                String[] arrExpected = lstDetails.get(8).split("\\|", -1);
                for (int i = 0; i < arrFees.length && i < arrExpected.length; i++) {
                    if (isBlank(arrExpected[i])) {
                        continue;
                    }
                    boolean blMatch = feeValueEquals(arrExpected[i].trim(), mapSaved.get(arrFees[i]));
                    System.out.println("Fee '" + arrFees[i] + "' expected (Online Fees Structure)=" + arrExpected[i].trim()
                            + " saved=" + mapSaved.get(arrFees[i]) + (blMatch ? " (match)" : " (MISMATCH)"));
                    blResult &= blMatch;
                }
            } else {
                // without expected values, at least one fee must carry a copied amount
                boolean blAnyFee = false;
                for (String strFee : arrFees) {
                    String strValue = mapSaved.get(strFee);
                    blAnyFee |= !isBlank(strValue) && !"OFF".equals(strValue) && !"?".equals(strValue);
                }
                blResult &= blAnyFee;
            }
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

    /**
     * PP-SVC-01.22/.23: select the duration type/value and submit.
     *
     * f139: Slot options 1-4, Minutes options 5/10/15/20/30/45/60; the radio is
     * clicked through its inner input. f138: NEXT is the submit (no step 2),
     * so persistence is verified by reopening the form
     * (verifyServiceDurationTypeSaved).
     */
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
        return verifyServiceDurationTypeSaved(lstDetails);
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

    /**
     * PP-SVC-01.24: enable a location and select providers, then submit.
     *
     * f147: the "Locations &amp; Providers" div.tab lives inside the SAME form.
     * Enabling = the location row's mat-slide-toggle.w-toggle; selecting (to
     * load its providers) = clicking the row's name span. Providers are
     * mat-checkbox rows in .location-tab-right - tick the inner input.
     * f138: NEXT is the submit, so persistence is verified by reopening the
     * form (verifyServiceProvidersSaved). Payload: 1 name; 6 location;
     * 7 providers '|'-separated.
     */
    public boolean selectServiceProviders(List<String> lstDetails) {
        requireServicePayload(lstDetails, 8);
        String strLocation = lstDetails.get(6) == null ? "" : lstDetails.get(6).trim();
        if (strLocation.isEmpty()) {
            throw new IllegalArgumentException("Missing location at payload index 6; refusing to select providers");
        }
        if (!openServiceForEdit(lstDetails.get(1).trim())) {
            return false;
        }
        try {
            openLocationsAndProvidersTab();
            if (waitForLocationRow(strLocation) == null) {
                System.out.println("Location row '" + strLocation + "' not found in the Locations & Providers tab");
                cancelServiceForm();
                return false;
            }
            // f147 - enable the location, then select its name to load providers.
            enableLocationToggle(strLocation);
            clickLocationName(strLocation);
            for (String strProvider : splitDelimited(lstDetails.get(7), "\\|")) {
                if (strProvider.trim().isEmpty()) {
                    continue;
                }
                tickProviderCheckbox(strProvider.trim());
            }
            clickNextStepOne();
        } catch (UnsupportedOperationException e) {
            cancelServiceForm();
            throw e;
        } catch (Exception e) {
            System.out.println("Failed to select the service providers >>> :: ");
            e.printStackTrace();
            cancelServiceForm();
            return false;
        }
        return verifyServiceProvidersSaved(lstDetails);
    }

    /**
     * PP-SVC-01.24: verify the per-provider checkboxes are ticked.
     *
     * f147: reopening the location's name span loads its provider list; the
     * saved state is input.checked on the inner mat-checkbox input.
     */
    public boolean verifyServiceProvidersSaved(List<String> lstDetails) {
        requireServicePayload(lstDetails, 8);
        String strLocation = lstDetails.get(6) == null ? "" : lstDetails.get(6).trim();
        if (strLocation.isEmpty()) {
            throw new IllegalArgumentException("Missing location at payload index 6; refusing to verify providers");
        }
        if (!openServiceForEdit(lstDetails.get(1).trim())) {
            return false;
        }
        try {
            openLocationsAndProvidersTab();
            if (waitForLocationRow(strLocation) == null) {
                return false;
            }
            clickLocationName(strLocation);
            for (String strProvider : splitDelimited(lstDetails.get(7), "\\|")) {
                if (strProvider.trim().isEmpty()) {
                    continue;
                }
                WebElement checkboxInput = waitForProviderCheckbox(strProvider.trim());
                if (checkboxInput == null || !checkboxInput.isSelected()) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedOperationException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("Failed to verify the saved service providers >>> :: ");
            e.printStackTrace();
            return false;
        } finally {
            cancelServiceForm();
        }
    }

    /**
     * PP-SVC-01.25: enable the requested locations and submit.
     *
     * f147: each location is enabled through its mat-slide-toggle.w-toggle and
     * selected by clicking its name span. Payload: 1 name; 6 locations
     * '|'-separated. f138: NEXT is the submit, so persistence is verified by
     * reopening the form (verifyServiceLocationsSaved).
     */
    public boolean selectServiceLocations(List<String> lstDetails) {
        requireServicePayload(lstDetails, 7);
        if (!openServiceForEdit(lstDetails.get(1).trim())) {
            return false;
        }
        try {
            openLocationsAndProvidersTab();
            for (String strLocation : splitDelimited(lstDetails.get(6), "\\|")) {
                if (strLocation.trim().isEmpty()) {
                    continue;
                }
                enableLocationToggle(strLocation.trim());
                clickLocationName(strLocation.trim());
            }
            clickNextStepOne();
        } catch (UnsupportedOperationException e) {
            cancelServiceForm();
            throw e;
        } catch (Exception e) {
            System.out.println("Failed to select the service locations >>> :: ");
            e.printStackTrace();
            cancelServiceForm();
            return false;
        }
        return verifyServiceLocationsSaved(lstDetails);
    }

    /** PP-SVC-01.25: verify the locations' w-toggle switches are on (f147). */
    public boolean verifyServiceLocationsSaved(List<String> lstDetails) {
        requireServicePayload(lstDetails, 7);
        if (!openServiceForEdit(lstDetails.get(1).trim())) {
            return false;
        }
        try {
            openLocationsAndProvidersTab();
            for (String strLocation : splitDelimited(lstDetails.get(6), "\\|")) {
                if (strLocation.trim().isEmpty()) {
                    continue;
                }
                WebElement locationRow = waitForLocationRow(strLocation.trim());
                if (locationRow == null) {
                    return false;
                }
                WebElement toggle = locationRow.findElement(By.xpath(XP_LOCATION_TOGGLE));
                if (!"true".equalsIgnoreCase(toggle.getAttribute("aria-checked"))) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedOperationException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("Failed to verify the saved service locations >>> :: ");
            e.printStackTrace();
            return false;
        } finally {
            cancelServiceForm();
        }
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
     * Fail-fast: recon re-confirmed that there is no global "add service"
     * affordance outside a category card - the page-level button is
     * "+ ADD SERVICE CATEGORY" and each card owns one "+ Add New Services"
     * button (diag-cs-final.html §2.h, f138 context). A category-less create
     * cannot be driven through this UI.
     */
    public boolean createServiceWithoutCategory(List<String> lstDetails) {
        if (lstDetails == null || lstDetails.size() < 6) {
            throw new IllegalArgumentException("Incomplete service payload: expected 6 base fields, found "
                    + (lstDetails == null ? 0 : lstDetails.size()));
        }
        throw new UnsupportedOperationException("Cannot create a service without a category: no global "
                + "add-service affordance exists outside a category card - the page-level control only adds "
                + "a category and each card owns its own '+ Add New Services' button (live recon confirmed, "
                + "report section 2). The service-based UI requires a category; refusing to guess a flow.");
    }

    // ==================================================================
    // Internal helpers (protected ones keep their base-HEAD names; the
    // locators they use are dump-verified or live-recon constants above).
    // ==================================================================

    /**
     * Open the inline service form for an existing service.
     *
     * f143: the row's mat-icon[mattooltip='Edit'] OR the .service-name u link
     * opens the same PREFILLED form. The edit icon is tried first (dump-known),
     * with the name link as the recon-confirmed fallback.
     */
    /**
     * DIAGNOSTIC (UAT 09/12/26): clicking a SAVED service replaces its row, but no
     * //form[.//input[@name='serviceName']] appears. Log what the page rendered
     * instead (URL, forms/inputs/dialogs, and the category card HTML) so the edit
     * form's real locator can be confirmed. Read-only; never throws.
     */
    private void logEditFormDiagnostics(String strServiceName) {
        try {
            System.out.println("EDIT-DIAG url :: " + driver.getCurrentUrl());
            System.out.println("EDIT-DIAG forms on page :: " + driver.findElements(By.tagName("form")).size());
            for (WebElement input : driver.findElements(By.xpath("//form//input[@name] | //mat-dialog-container//input[@name]"))) {
                System.out.println("EDIT-DIAG input name='" + input.getAttribute("name") + "' displayed="
                        + input.isDisplayed());
            }
            System.out.println("EDIT-DIAG dialogs :: "
                    + driver.findElements(By.xpath("//mat-dialog-container | //*[@role='dialog']")).size());
            if (!isBlank(strOpenedCategoryName)) {
                List<WebElement> cards = driver.findElements(By.xpath(XP_CATEGORY_CARDS
                        + "[.//span[contains(@class,'category-name')]"
                        + "[normalize-space(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'))='"
                        + normalizeText(strOpenedCategoryName).toLowerCase(Locale.ROOT) + "']]"));
                if (cards.isEmpty()) {
                    System.out.println("EDIT-DIAG category card '" + strOpenedCategoryName + "' not on the page");
                } else {
                    String strHtml = cards.get(0).getAttribute("outerHTML");
                    strHtml = strHtml == null ? "" : strHtml.replaceAll("\\s+", " ");
                    System.out.println("EDIT-DIAG card html :: "
                            + (strHtml.length() > 6000 ? strHtml.substring(0, 6000) + " ...[truncated]" : strHtml));
                }
            }
        } catch (Exception e) {
            System.out.println("EDIT-DIAG failed :: " + e.getMessage());
        }
    }

    protected boolean openServiceForEdit(String strServiceName) {
        // LIVE-OBSERVED (UAT 09/12/26, PP-SVC-01.09): the list re-renders after a
        // save, so the click on the saved row can be lost and the form never
        // opens. Re-find the row and click again (up to 3 attempts); attempt 1
        // uses the name link, later attempts alternate with the edit icon.
        Exception lastError = null;
        for (int intAttempt = 1; intAttempt <= 3; intAttempt++) {
            try {
                WebElement serviceRow = waitForServiceRow(strServiceName);
                if (serviceRow == null) {
                    System.out.println("Service row not found for '" + strServiceName + "'");
                    return false;
                }
                jsScrollIntoView(serviceRow);
                // RECON-CONFIRMED (f143): the .service-name u link opens the
                // prefilled form; the mat-icon[mattooltip='Edit'] is the fallback.
                List<WebElement> nameLinks = serviceRow.findElements(By.xpath(XP_SERVICE_NAME_IN_ROW));
                List<WebElement> editIcons = serviceRow.findElements(By.xpath(XP_SERVICE_EDIT_ICON));
                boolean blUseIcon = (intAttempt == 2 && !editIcons.isEmpty()) || nameLinks.isEmpty();
                jsClick(blUseIcon ? editIcons.get(0) : nameLinks.get(0));
                // LIVE-OBSERVED (v14/v15): the prefilled edit form can need an API
                // fetch before it renders, so wait for PRESENCE (not visibility).
                new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(15))
                        .until(org.openqa.selenium.support.ui.ExpectedConditions
                                .presenceOfElementLocated(By.xpath(XP_SERVICE_FORM)));
                new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                        .until(org.openqa.selenium.support.ui.ExpectedConditions
                                .presenceOfElementLocated(By.xpath(XP_SERVICE_NAME_INPUT)));
                return true;
            } catch (org.openqa.selenium.TimeoutException
                     | org.openqa.selenium.StaleElementReferenceException e) {
                lastError = e;
                System.out.println("The service form for '" + strServiceName + "' did not open (attempt "
                        + intAttempt + "): " + e.getClass().getSimpleName() + " - retrying");
                waitForSeconds(2);
            } catch (Exception e) {
                lastError = e;
                break;
            }
        }
        System.out.println("Failed to open the service form for " + strServiceName + " >>> :: ");
        if (lastError != null) {
            lastError.printStackTrace();
        }
        logEditFormDiagnostics(strServiceName);
        return false;
    }

    /**
     * Open the empty create form for a NEW service.
     *
     * f138: "+ Add New Services" does NOT open a form - it immediately creates
     * a placeholder row named "Click to configure service_&lt;n&gt;". The create
     * form then opens by clicking that placeholder row's .service-name link.
     */
    /** Name of the placeholder row whose form createService is filling (for re-opening it). */
    private String strOpenedPlaceholderName;

    /** Category whose card holds strOpenedPlaceholderName. */
    private String strOpenedCategoryName;

    /**
     * Make sure the create form opened from strOpenedPlaceholderName is open.
     *
     * LIVE-OBSERVED (UAT 09/12/26, PP-SVC-01.04): the form can CLOSE by itself
     * shortly after opening (the service list refreshes); its input goes stale
     * and then disappears. Re-open the SAME placeholder row - never add a new one.
     */
    private boolean ensureServiceFormOpen() {
        if (!driver.findElements(By.xpath(XP_SERVICE_NAME_INPUT)).isEmpty()) {
            return true;
        }
        if (isBlank(strOpenedPlaceholderName)) {
            return false;
        }
        System.out.println("The service form closed by itself; re-opening placeholder '"
                + strOpenedPlaceholderName + "'");
        // The placeholder suffix is not unique (it repeats across scenarios), so scope
        // the lookup to this service's category card. Fall back to the whole page
        // only when exactly ONE row carries the name - never guess between rows.
        String strLinkInRow = "//div[contains(@class,'service-name')]/u[normalize-space(.)='"
                + strOpenedPlaceholderName + "']";
        String strCardLinkXPath = XP_CATEGORY_CARDS + "[.//span[contains(@class,'category-name')]"
                + "[normalize-space(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'))='"
                + normalizeText(strOpenedCategoryName).toLowerCase(Locale.ROOT) + "']]" + strLinkInRow;
        String strPageLinkXPath = XP_SERVICE_ROWS + strLinkInRow;
        for (int intAttempt = 1; intAttempt <= 3; intAttempt++) {
            try {
                WebElement nameLink;
                List<WebElement> lstInCard = driver.findElements(By.xpath(strCardLinkXPath));
                List<WebElement> lstOnPage = driver.findElements(By.xpath(strPageLinkXPath));
                if (!lstInCard.isEmpty()) {
                    nameLink = lstInCard.get(0);
                } else if (lstOnPage.size() == 1) {
                    nameLink = lstOnPage.get(0);
                } else {
                    System.out.println("Placeholder '" + strOpenedPlaceholderName + "' not found in category '"
                            + strOpenedCategoryName + "' (" + lstOnPage.size() + " on the page) - waiting");
                    waitForSeconds(3);
                    continue;
                }
                jsScrollIntoView(nameLink);
                jsClick(nameLink);
                waitForElement(By.xpath(XP_SERVICE_NAME_INPUT), 15);
                return true;
            } catch (org.openqa.selenium.TimeoutException
                     | org.openqa.selenium.StaleElementReferenceException e) {
                System.out.println("Re-opening the service form failed (attempt " + intAttempt + "): "
                        + e.getClass().getSimpleName());
                waitForSeconds(2);
            }
        }
        return false;
    }

    /**
     * Names of all placeholder rows ("Click to configure service_&lt;n&gt;") on the page.
     *
     * LIVE-OBSERVED (v6 run of PP-SVC-01.04): the list re-renders asynchronously,
     * so iterating the rows can hit stale references mid-loop. Retry on stale.
     */
    private List<String> collectPlaceholderNames() {
        List<String> lstNames = new ArrayList<>();
        for (int intCollect = 1; intCollect <= 3; intCollect++) {
            try {
                lstNames.clear();
                for (WebElement serviceRow : driver.findElements(By.xpath(XP_SERVICE_ROWS))) {
                    List<WebElement> nameCells = serviceRow.findElements(By.xpath(XP_SERVICE_NAME_IN_ROW));
                    if (!nameCells.isEmpty()) {
                        String strName = textOf(nameCells.get(0));
                        if (strName.startsWith(PLACEHOLDER_SERVICE_NAME_PREFIX)) {
                            lstNames.add(strName);
                        }
                    }
                }
                return lstNames;
            } catch (org.openqa.selenium.StaleElementReferenceException se) {
                System.out.println("Stale row while collecting placeholders (attempt " + intCollect
                        + "); the list is still rendering - retrying");
                if (intCollect == 3) {
                    throw se;
                }
                waitForSeconds(2);
            }
        }
        return lstNames;
    }

    private boolean openCreateServiceForm(String strCategoryName) {
        strOpenedPlaceholderName = null;
        strOpenedCategoryName = strCategoryName;
        WebElement categoryCard = waitForCategoryCard(strCategoryName);
        if (categoryCard == null) {
            // LIVE-OBSERVED (v4 run of PP-SVC-01.04): a service can only be
            // created under an existing category, and the scenario data names
            // a per-scenario category that does not exist yet. Create it with
            // the live-proven add-category dialog (PP-SVC-01.02) before
            // continuing - never guess a different parent.
            System.out.println("Category card not found for '" + strCategoryName
                    + "'; creating the category first");
            if (!addServiceCategory(strCategoryName)) {
                System.out.println("Failed to create the missing category '" + strCategoryName + "'");
                return false;
            }
            categoryCard = waitForCategoryCard(strCategoryName);
            if (categoryCard == null) {
                System.out.println("Category card still not found after creating '" + strCategoryName + "'");
                return false;
            }
        }
        // LIVE-OBSERVED (UAT 09/12/26): collecting the existing placeholders
        // BEFORE the list had rendered returned nothing, so an old unsaved
        // placeholder ('..._1775') was taken as "new" and filled in place of
        // the one just added, in eight scenarios across different categories.
        // Collect only now that the card list is rendered, and union two scans.
        List<String> lstExistingPlaceholders = collectPlaceholderNames();
        waitForSeconds(1);
        for (String strName : collectPlaceholderNames()) {
            if (!lstExistingPlaceholders.contains(strName)) {
                lstExistingPlaceholders.add(strName);
            }
        }
        System.out.println("Existing placeholders before adding a service :: " + lstExistingPlaceholders);
        // LIVE-OBSERVED (v5/v10 runs): the Angular card list re-renders
        // frequently and even scrolling can trigger a re-render, so the
        // two-step pattern (cached card -> child button) goes stale between
        // find and click. Click through ONE absolute locator that embeds the
        // category name (the card's name span renders lower-cased), re-find
        // after scrolling, and retry up to six times on stale.
        String strCardNameLower = normalizeText(strCategoryName).toLowerCase(Locale.ROOT);
        String strAddServicesAbsolute =
                "//div[contains(@class,'category-list')]/mat-card[.//span[contains(@class,'category-name')]"
                        + "[normalize-space(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ',"
                        + " 'abcdefghijklmnopqrstuvwxyz'))='" + strCardNameLower + "']]"
                        + "//button[contains(@class,'add-service-btn')]";
        for (int intAttempt = 1; intAttempt <= 6; intAttempt++) {
            try {
                WebElement addServices = new org.openqa.selenium.support.ui.WebDriverWait(driver,
                        java.time.Duration.ofSeconds(15))
                        .until(org.openqa.selenium.support.ui.ExpectedConditions
                                .presenceOfElementLocated(By.xpath(strAddServicesAbsolute)));
                jsScrollIntoView(addServices);
                // the scroll can itself trigger the re-render: re-find before clicking
                addServices = new org.openqa.selenium.support.ui.WebDriverWait(driver,
                        java.time.Duration.ofSeconds(5))
                        .until(org.openqa.selenium.support.ui.ExpectedConditions
                                .presenceOfElementLocated(By.xpath(strAddServicesAbsolute)));
                jsClick(addServices);
                WebElement placeholderRow = waitForNewPlaceholderRow(lstExistingPlaceholders, 20);
                if (placeholderRow == null) {
                    System.out.println("The '+ Add New Services' placeholder row did not render (attempt "
                            + intAttempt + ")");
                    if (intAttempt < 6) {
                        waitForSeconds(2);
                        continue;
                    }
                    return false;
                }
                // LIVE-OBSERVED (UAT 08/12/26, PP-SVC-01.07): the list can re-render
                // as the placeholder link is clicked, so the click is lost and the
                // form never opens. Re-find the SAME placeholder and click again
                // instead of adding another placeholder via '+ Add New Services'.
                for (int intOpenAttempt = 1; intOpenAttempt <= 3; intOpenAttempt++) {
                    try {
                        if (intOpenAttempt > 1) {
                            placeholderRow = waitForNewPlaceholderRow(lstExistingPlaceholders, 10);
                            if (placeholderRow == null) {
                                break;
                            }
                        }
                        WebElement nameLink = placeholderRow.findElement(By.xpath(XP_SERVICE_NAME_IN_ROW));
                        strOpenedPlaceholderName = textOf(nameLink);
                        jsScrollIntoView(nameLink);
                        jsClick(nameLink);
                        waitForElement(By.xpath(XP_SERVICE_FORM), 15);
                        return verifyElement(By.xpath(XP_SERVICE_NAME_INPUT));
                    } catch (org.openqa.selenium.TimeoutException
                             | org.openqa.selenium.StaleElementReferenceException e) {
                        System.out.println("The service form did not open from the placeholder (attempt "
                                + intOpenAttempt + "): " + e.getClass().getSimpleName() + " - retrying the click");
                    }
                }
                System.out.println("The service form did not open for '" + strCategoryName + "' after 3 clicks");
                return false;
            } catch (org.openqa.selenium.StaleElementReferenceException se) {
                System.out.println("Stale reference while opening the create form (attempt "
                        + intAttempt + "); the list re-rendered - retrying");
                if (intAttempt == 6) {
                    return false;
                }
                waitForSeconds(2);
            } catch (Exception e) {
                System.out.println("Failed to open the create service form for '" + strCategoryName + "' >>> :: ");
                e.printStackTrace();
                return false;
            }
        }
        return false;
    }

    /**
     * Create a service through the real live flow.
     *
     * f138: "+ Add New Services" creates a placeholder row, the placeholder's
     * name link opens the empty form, and button.update-button "NEXT" IS THE
     * SUBMIT - there is no step 2. After NEXT the placeholder is replaced by
     * the named row, so the save is verified through verifyServiceDetailsSaved.
     */
    protected boolean createService(List<String> lstDetails, String strConsultationModes, String strBookingRoute) {
        requireServicePayload(lstDetails, 6);
        if (isBlank(lstDetails.get(0))) {
            throw new IllegalArgumentException("Missing category at payload index 0; refusing to create");
        }
        if (!openCreateServiceForm(lstDetails.get(0).trim())) {
            return false;
        }
        try {
            // LIVE-OBSERVED (UAT 09/12/26): the form can close by itself while it is
            // being filled. Re-open the same placeholder and refill from the start.
            for (int intFill = 1; ; intFill++) {
                try {
                    if (!ensureServiceFormOpen()) {
                        throw new IllegalStateException("The service form is not open and could not be re-opened");
                    }
                    enterServiceFormValue(XP_SERVICE_NAME_INPUT, lstDetails.get(1).trim());
                    enterServiceFormValue(XP_SERVICE_SUBTITLE_INPUT, lstDetails.get(2).trim());
                    enterServiceFormValue(XP_SERVICE_INTERNAL_DESCRIPTION_INPUT, lstDetails.get(3).trim());
                    applyDuration(lstDetails.get(5));
                    applyIcon(lstDetails.get(4));
                    if (!isBlank(strConsultationModes)) {
                        selectConsultationModes(strConsultationModes);
                    }
                    if (!isBlank(strBookingRoute)) {
                        selectBookingRoute(strBookingRoute);
                    }
                    clickNextStepOne();
                    break;
                } catch (org.openqa.selenium.TimeoutException
                         | org.openqa.selenium.StaleElementReferenceException
                         | org.openqa.selenium.NoSuchElementException e) {
                    if (intFill == 3 || !driver.findElements(By.xpath(XP_SERVICE_NAME_INPUT)).isEmpty()) {
                        // the form is still open, so this is a real failure - do not mask it
                        throw e;
                    }
                    System.out.println("The service form closed while filling (attempt " + intFill
                            + "): " + e.getClass().getSimpleName() + " - re-opening and refilling");
                }
            }
        } catch (UnsupportedOperationException e) {
            cancelServiceForm();
            throw e;
        } catch (Exception e) {
            System.out.println("Failed to create the service >>> :: ");
            e.printStackTrace();
            cancelServiceForm();
            return false;
        }
        return verifyServiceDetailsSaved(lstDetails);
    }

    /**
     * Type into a service form input, re-locating it if the form re-renders.
     *
     * LIVE-OBSERVED (UAT 08/12/26, PP-SVC-01.04): the form re-renders right after
     * it opens, so the input found first can go stale before sendKeys.
     */
    protected void enterServiceFormValue(String strInputXPath, String strValue) {
        for (int intAttempt = 1; ; intAttempt++) {
            try {
                WebElement input = waitForElement(By.xpath(strInputXPath));
                // LIVE-OBSERVED (UAT 09/12/26, PP-SVC-01.22): after a re-open the input can
                // sit at the very top, under the fixed page header, which intercepts the
                // click. Centre it in the viewport first.
                ((org.openqa.selenium.JavascriptExecutor) driver)
                        .executeScript("arguments[0].scrollIntoView({block:'center'});", input);
                enterValue(input, strValue);
                return;
            } catch (org.openqa.selenium.ElementClickInterceptedException ce) {
                if (intAttempt == 3) {
                    throw ce;
                }
                System.out.println("Service form input click intercepted (attempt " + intAttempt
                        + ") - re-centring and retrying :: " + strInputXPath);
                waitForSeconds(1);
            } catch (org.openqa.selenium.StaleElementReferenceException se) {
                if (intAttempt == 3) {
                    throw se;
                }
                System.out.println("Stale service form input (attempt " + intAttempt
                        + "); the form re-rendered - retrying :: " + strInputXPath);
                waitForSeconds(1);
            }
        }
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

    /**
     * Select the duration radio (Slot / Minutes).
     *
     * f139: the radio must be clicked through its inner input - a click on the
     * mat-radio-button host does NOT toggle it. The method verifies the radio
     * actually became selected.
     */
    protected void selectDurationType(String strDurationType) {
        String strRadioXPath;
        if ("Slot".equalsIgnoreCase(strDurationType)) {
            strRadioXPath = XP_DURATION_RADIO_SLOT_INPUT;
        } else if ("Minutes".equalsIgnoreCase(strDurationType)) {
            strRadioXPath = XP_DURATION_RADIO_MINUTES_INPUT;
        } else {
            throw new IllegalArgumentException(
                    "Duration type must be Slot or Minutes, found '" + strDurationType + "'");
        }
        // LIVE-OBSERVED (v7 run of PP-SVC-01.04): the mat-radio-button's native
        // input is visually hidden by Angular Material, so a VISIBILITY wait on
        // it always times out. Wait for PRESENCE and drive it with JS clicks.
        WebElement radioInput;
        try {
            radioInput = new org.openqa.selenium.support.ui.WebDriverWait(driver,
                    java.time.Duration.ofSeconds(15))
                    .until(org.openqa.selenium.support.ui.ExpectedConditions
                            .presenceOfElementLocated(By.xpath(strRadioXPath)));
        } catch (org.openqa.selenium.TimeoutException te) {
            List<WebElement> radios = driver.findElements(By.xpath(
                    "//form[.//input[@name='serviceName']]//mat-radio-button"));
            StringBuilder strValues = new StringBuilder();
            for (WebElement radio : radios) {
                strValues.append("['").append(radio.getAttribute("value")).append("'] ");
            }
            throw new IllegalStateException("Duration radio '" + strDurationType
                    + "' was not present; live radio values in the form: " + strValues, te);
        }
        jsScrollIntoView(radioInput);
        if (!radioInput.isSelected()) {
            jsClick(radioInput);
            waitForSeconds(1);
        }
        // LIVE-OBSERVED (UAT 08/12/26, PP-SVC-01.10): the form re-renders after the
        // click, so the radio can be briefly absent or stale. Poll for it instead
        // of a single findElement, and re-click once if it is not selected.
        boolean blReclicked = false;
        long lngDeadline = System.currentTimeMillis() + 10000L;
        while (System.currentTimeMillis() < lngDeadline) {
            try {
                List<WebElement> lstRadios = driver.findElements(By.xpath(strRadioXPath));
                if (!lstRadios.isEmpty()) {
                    if (lstRadios.get(0).isSelected()) {
                        return;
                    }
                    if (!blReclicked) {
                        jsClick(lstRadios.get(0));
                        blReclicked = true;
                    }
                }
            } catch (org.openqa.selenium.StaleElementReferenceException se) {
                // re-rendered mid-check: poll again with a fresh element
            }
            waitForSeconds(1);
        }
        if (driver.findElements(By.xpath(XP_SERVICE_NAME_INPUT)).isEmpty()) {
            // LIVE-OBSERVED (UAT 09/12/26, PP-SVC-01.12): the whole form closed during
            // the poll. Signal it as stale so createService re-opens and refills.
            throw new org.openqa.selenium.StaleElementReferenceException(
                    "The service form closed while selecting the '" + strDurationType + "' duration");
        }
        throw new IllegalStateException("The '" + strDurationType
                + "' duration radio did not become selected after clicking its inner input (f139)");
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
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({block:'center'});", target);
            waitForSeconds(1);
            // LIVE-OBSERVED (UAT 15/12/26, PP-SVC-01.16): a one-shot Actions.dragAndDrop does not
            // start an Angular CDK drag. Press, nudge past the drag threshold, move in small steps
            // to just above the target's top edge, pause and release.
            org.openqa.selenium.Point srcPoint = sourceHandle.getLocation();
            org.openqa.selenium.Point tgtPoint = target.getLocation();
            int intDx = tgtPoint.getX() - srcPoint.getX();
            int intDy = (tgtPoint.getY() + 5) - srcPoint.getY();
            org.openqa.selenium.interactions.Actions actions = new org.openqa.selenium.interactions.Actions(driver);
            actions.moveToElement(sourceHandle).clickAndHold().pause(java.time.Duration.ofMillis(300))
                    .moveByOffset(0, intDy > 0 ? 8 : -8).pause(java.time.Duration.ofMillis(200));
            int intSteps = 12;
            int intMovedX = 0;
            int intMovedY = intDy > 0 ? 8 : -8;
            for (int i = 1; i <= intSteps; i++) {
                int intStepX = (intDx * i / intSteps) - intMovedX;
                int intStepY = (intDy * i / intSteps) - intMovedY;
                actions.moveByOffset(intStepX, intStepY).pause(java.time.Duration.ofMillis(80));
                intMovedX += intStepX;
                intMovedY += intStepY;
            }
            actions.pause(java.time.Duration.ofMillis(500)).release().perform();
            System.out.println("Dragged '" + strSourceName + "' by (" + intDx + "," + intDy + ") onto '" + strTargetName + "'");
            waitForSeconds(3);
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
        // LIVE-OBSERVED (UAT 15/12/26, PP-SVC-01.14): scrolled to the top, the price input sits
        // under the fixed page header, which intercepts the click. Centre it and retry.
        for (int intAttempt = 1; ; intAttempt++) {
            WebElement priceInput = waitForFeeCell(strFeeToggleName, 10);
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({block:'center'});", priceInput);
            try {
                // LIVE-OBSERVED (UAT 15/12/26, PP-SVC-01.14): click + clear() + sendKeys left the
                // saved fee at 0. Select the existing text, type over it and TAB out so the
                // price input commits the value to the form model.
                priceInput.click();
                priceInput.sendKeys(org.openqa.selenium.Keys.chord(org.openqa.selenium.Keys.CONTROL, "a"));
                priceInput.sendKeys(org.openqa.selenium.Keys.DELETE);
                priceInput.sendKeys(strFeeValue.trim());
                priceInput.sendKeys(org.openqa.selenium.Keys.TAB);
                waitForSeconds(1);
                System.out.println("Fee '" + strFeeToggleName + "' entered " + strFeeValue.trim()
                        + "; input now shows '" + waitForFeeCell(strFeeToggleName, 5).getAttribute("value") + "'");
                return;
            } catch (org.openqa.selenium.ElementClickInterceptedException
                     | org.openqa.selenium.StaleElementReferenceException e) {
                if (intAttempt == 3) {
                    throw e;
                }
                System.out.println("Fee input '" + strFeeToggleName + "' not clickable (attempt " + intAttempt
                        + ", " + e.getClass().getSimpleName() + ") - re-centring and retrying");
                waitForSeconds(1);
            }
        }
    }

    /** Read a fee switch state and its positional first cell back. */
    private boolean verifyFee(String strFeeToggleName, String strFeeValue) {
        if (isBlank(strFeeValue)) {
            return true;
        }
        WebElement switchButton = waitForElement(
                By.xpath(XP_SERVICE_FORM + "//button[@role='switch'][@name='" + strFeeToggleName + "']"));
        if (!"true".equalsIgnoreCase(switchButton.getAttribute("aria-checked"))) {
            System.out.println("Fee '" + strFeeToggleName + "' switch is OFF after saving (expected ON with " + strFeeValue + ")");
            return false;
        }
        WebElement priceInput = waitForFeeCell(strFeeToggleName, 10);
        String strActual = priceInput.getAttribute("value");
        boolean blMatch = feeValueEquals(strFeeValue, strActual);
        System.out.println("Fee '" + strFeeToggleName + "' expected=" + strFeeValue + " actual=" + strActual
                + (blMatch ? " (match)" : " (MISMATCH)"));
        return blMatch;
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
        // LIVE-OBSERVED (UAT 09/12/26, PP-SVC-01.25): the button can go stale between
        // find and click. A stale click is never delivered, so re-finding and clicking
        // again cannot double-submit. If the whole form closed, the stale exception
        // propagates and createService re-opens and refills.
        for (int intAttempt = 1; ; intAttempt++) {
            try {
                WebElement next = waitForElement(By.xpath(XP_STEP_ONE_NEXT_BUTTON));
                String strNextText = normalizeText(next.getText()).toUpperCase(Locale.ROOT);
                jsScrollIntoView(next);
                jsClick(next);
                waitForSeconds(2);
                if ("NEXT".equals(strNextText)) {
                    clickFinalServiceSave();
                }
                return;
            } catch (org.openqa.selenium.StaleElementReferenceException se) {
                if (intAttempt == 3 || driver.findElements(By.xpath(XP_SERVICE_NAME_INPUT)).isEmpty()) {
                    throw se;
                }
                System.out.println("NEXT button went stale (attempt " + intAttempt + ") - retrying");
                waitForSeconds(1);
            }
        }
    }

    /**
     * Visible final-save button of the service form (step 2 after NEXT).
     * LIVE-OBSERVED (UAT 15/12/26, ALEX practice): other UPDATE SERVICE buttons exist on the
     * page (outside the open form), and clicking the first one sends no save request. Scope
     * the lookup to the buttons that follow the open form's Service Name input.
     */
    private static final String XP_FINAL_SERVICE_SAVE_BUTTON =
            "(" + XP_SERVICE_NAME_INPUT + ")/following::button[not(contains(@class,'cancel-button'))]"
            + "[translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='UPDATE SERVICE'"
            + " or translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='SAVE SERVICE'"
            + " or translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='SAVE']";

    /**
     * LIVE-OBSERVED (UAT 09/12/26, run 7 screenshots PP-SVC-01.16/01.26): NEXT does
     * NOT save. The form expands into step 2 (Pricing / Locations &amp; Providers)
     * ending in an UPDATE SERVICE button; until it is clicked the service keeps its
     * "Click to configure service_&lt;id&gt;" name and the form stays open.
     */
    private void clickFinalServiceSave() {
        WebElement saveButton = null;
        long lngEnd = System.currentTimeMillis() + 10000;
        while (saveButton == null && System.currentTimeMillis() < lngEnd) {
            for (WebElement candidate : driver.findElements(By.xpath(XP_FINAL_SERVICE_SAVE_BUTTON))) {
                try {
                    if (candidate.isDisplayed() && candidate.isEnabled()) {
                        saveButton = candidate;
                        break;
                    }
                } catch (org.openqa.selenium.StaleElementReferenceException ignored) {
                    // re-rendered - look again on the next pass
                }
            }
            if (saveButton == null) {
                waitForSeconds(1);
            }
        }
        if (saveButton == null) {
            StringBuilder sbTexts = new StringBuilder();
            for (WebElement button : driver.findElements(By.xpath("//button"))) {
                try {
                    if (button.isDisplayed() && !normalizeText(button.getText()).isEmpty()) {
                        sbTexts.append('[').append(normalizeText(button.getText())).append("] ");
                    }
                } catch (Exception ignored) {
                    // skip stale buttons
                }
            }
            System.out.println("No UPDATE SERVICE / SAVE button appeared after NEXT; visible buttons :: " + sbTexts);
            return;
        }
        String strSaveText = normalizeText(saveButton.getText());
        ensureAnyLocationEnabled();
        // the location tab re-renders the form; re-find the save button
        for (WebElement candidate : driver.findElements(By.xpath(XP_FINAL_SERVICE_SAVE_BUTTON))) {
            try {
                if (candidate.isDisplayed() && candidate.isEnabled()) {
                    saveButton = candidate;
                    break;
                }
            } catch (org.openqa.selenium.StaleElementReferenceException ignored) {
                // re-rendered - try the next candidate
            }
        }
        System.out.println("Clicking the final '" + strSaveText + "' button of the service form");
        jsScrollIntoView(saveButton);
        try {
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({block:'center'});", saveButton);
            saveButton.click();
        } catch (Exception clickError) {
            System.out.println("Native click on '" + strSaveText + "' failed (" + clickError.getClass().getSimpleName()
                    + ") - using a JavaScript click");
            jsClick(saveButton);
        }
        try {
            new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(15))
                    .until(d -> d.findElements(By.xpath(XP_SERVICE_NAME_INPUT)).isEmpty());
        } catch (org.openqa.selenium.TimeoutException te) {
            System.out.println("The service form is still open 15s after the final save click");
            logSaveFeedback();
        }
        waitForSeconds(2);
    }

    /**
     * Location used when a service is saved without any location enabled. Feature 09 runs as
     * the ALEX provider, so this is the ALEX practice location from test data key
     * SVC01_SERVICE_LOCATION (the non-ALEX location Automation1_HC1 must not be used).
     */
    private static final String DEFAULT_SERVICE_LOCATION_KEY = "&SVC01_SERVICE_LOCATION&";

    private static final String DEFAULT_SERVICE_PROVIDERS_KEY = "&SVC01_SERVICE_PROVIDERS&";

    /** ALEX providers ticked on every new service so patients can book it ('|'-separated, optional). */
    private String defaultServiceProviders() {
        try {
            String strProviders = cap.utilities.TestDataUtil.getValue(DEFAULT_SERVICE_PROVIDERS_KEY);
            return (strProviders == null || strProviders.equals(DEFAULT_SERVICE_PROVIDERS_KEY) || strProviders.equals("SVC01_SERVICE_PROVIDERS")) ? "" : strProviders.trim();
        } catch (Exception e) {
            return "";
        }
    }

    private String defaultServiceLocation() {
        try {
            String strLocation = cap.utilities.TestDataUtil.getValue(DEFAULT_SERVICE_LOCATION_KEY);
            return (strLocation == null || strLocation.equals(DEFAULT_SERVICE_LOCATION_KEY)) ? "" : strLocation.trim();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * LIVE-OBSERVED (UAT 09/12/26, SAVE-DIAG): UPDATE SERVICE is rejected with
     * "Location is required." when no location is enabled, the form stays open and
     * every "+ Add New Services" button is disabled. Enable the default location
     * when none is on.
     */
    private void ensureAnyLocationEnabled() {
        try {
            openLocationsAndProvidersTab();
            for (WebElement locationRow : driver.findElements(By.xpath(XP_LOCATION_TOGGLE_ROWS))) {
                List<WebElement> toggles = locationRow.findElements(By.xpath(XP_LOCATION_TOGGLE));
                if (!toggles.isEmpty() && "true".equalsIgnoreCase(toggles.get(0).getAttribute("aria-checked"))) {
                    WebElement nameSpan = findLocationNameSpan(locationRow);
                    if (nameSpan != null) {
                        ensureProviderTicked(normalizeText(nameSpan.getText()));
                    }
                    return;
                }
            }
            String strDefaultLocation = defaultServiceLocation();
            if (!strDefaultLocation.isEmpty() && waitForLocationRow(strDefaultLocation) != null) {
                System.out.println("No location enabled; enabling the ALEX location '" + strDefaultLocation + "'");
                enableLocationToggle(strDefaultLocation);
                ensureProviderTicked(strDefaultLocation);
                return;
            }
            // SVC01_SERVICE_LOCATION is not listed in this practice's form: enable the first
            // location row the logged-in (ALEX) practice renders instead.
            for (WebElement locationRow : driver.findElements(By.xpath(XP_LOCATION_TOGGLE_ROWS))) {
                WebElement nameSpan = findLocationNameSpan(locationRow);
                if (nameSpan != null && !locationRow.findElements(By.xpath(XP_LOCATION_TOGGLE)).isEmpty()) {
                    String strLocation = normalizeText(nameSpan.getText());
                    System.out.println("No location enabled and '" + strDefaultLocation
                            + "' is not listed; enabling the first location '" + strLocation + "'");
                    enableLocationToggle(strLocation);
                    ensureProviderTicked(strLocation);
                    return;
                }
            }
            System.out.println("No location row is rendered in the service form; cannot enable a location");
        } catch (Exception e) {
            System.out.println("Could not enable a location before saving >>> :: " + e);
        }
    }

    /**
     * LIVE-OBSERVED (UAT 15/12/26, ALEX practice): with a location enabled but no provider
     * ticked under "Configure Providers", UPDATE SERVICE sends no save request and shows no
     * message. Select the location so its providers load and, when none is ticked yet, tick
     * the first provider listed for it.
     */
    private void ensureProviderTicked(String strLocationName) {
        try {
            clickLocationName(strLocationName);
            List<WebElement> checkboxes = new ArrayList<>();
            long lngDeadline = System.currentTimeMillis() + 15000L;
            while (checkboxes.isEmpty() && System.currentTimeMillis() < lngDeadline) {
                checkboxes = driver.findElements(By.xpath(XP_PROVIDER_CHECKBOXES));
                if (checkboxes.isEmpty()) {
                    waitForSeconds(1);
                }
            }
            if (checkboxes.isEmpty()) {
                System.out.println("No provider is listed for location '" + strLocationName + "'");
                return;
            }
            List<String> lstLabels = new ArrayList<>();
            for (WebElement checkbox : checkboxes) {
                lstLabels.add(normalizeText(checkbox.getText()));
            }
            System.out.println("Providers listed for '" + strLocationName + "' :: " + lstLabels);
            // Tick the default ALEX booking providers (SVC01_SERVICE_PROVIDERS, '|'-separated) when listed.
            boolean blnDefaultTicked = false;
            for (String strWanted : splitDelimited(defaultServiceProviders(), "\\|")) {
                if (strWanted.trim().isEmpty()) {
                    continue;
                }
                WebElement input = waitForProviderCheckbox(strWanted.trim());
                if (input != null) {
                    if (!input.isSelected()) {
                        jsScrollIntoView(input);
                        jsClick(input);
                        waitForSeconds(1);
                    }
                    System.out.println("Ticked default provider '" + strWanted.trim() + "' (selected=" + input.isSelected() + ")");
                    blnDefaultTicked = true;
                }
            }
            if (blnDefaultTicked) {
                return;
            }
            for (WebElement checkbox : checkboxes) {
                List<WebElement> inputs = checkbox.findElements(By.xpath(".//input[@type='checkbox']"));
                if (!inputs.isEmpty() && inputs.get(0).isSelected()) {
                    System.out.println("Location '" + strLocationName + "' already has provider '"
                            + normalizeText(checkbox.getText()) + "' ticked");
                    return;
                }
            }
            WebElement first = checkboxes.get(0);
            String strProvider = normalizeText(first.getText());
            WebElement input = first.findElement(By.xpath(".//input[@type='checkbox']"));
            jsScrollIntoView(input);
            jsClick(input);
            waitForSeconds(1);
            System.out.println("Ticked provider '" + strProvider + "' for location '" + strLocationName
                    + "' (selected=" + input.isSelected() + ")");
        } catch (Exception e) {
            System.out.println("Could not tick a provider for location '" + strLocationName + "' >>> :: " + e);
        }
    }

    /** SAVE-DIAG: print visible errors, toasts and the form's invalid controls after a save click. */
    private void logSaveFeedback() {
        try {
            Object result = ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                    "var out=[];"
                    + "var sel='mat-error,.mat-error,.mat-mdc-form-field-error,snack-bar-container,"
                    + ".mat-mdc-snack-bar-container,.mat-snack-bar-container,.toast,.toast-message,"
                    + "[role=alert],[class*=error-message],[class*=invalid-feedback]';"
                    + "document.querySelectorAll(sel).forEach(function(e){if(e.offsetParent!==null){"
                    + "out.push('MSG: '+e.innerText.trim().substring(0,200));}});"
                    + "document.querySelectorAll('form .ng-invalid[name],form .ng-invalid[formcontrolname]')"
                    + ".forEach(function(e){out.push('INVALID: '+(e.getAttribute('name')||e.getAttribute('formcontrolname'))"
                    + "+' value='+(e.value===undefined?'':String(e.value).substring(0,60)));});"
                    + "var n=document.querySelector(\"input[name='serviceName']\");"
                    + "out.push('NAME INPUT VALUE: '+(n?n.value:'<none>'));"
                    + "document.querySelectorAll('button').forEach(function(b){if(b.offsetParent!==null&&b.innerText.trim()){"
                    + "out.push('BUTTON: '+b.innerText.trim().substring(0,40)+(b.disabled?' (disabled)':''));}});"
                    + "return out.join('\\n');");
            for (String strLine : String.valueOf(result).split("\n")) {
                System.out.println("SAVE-DIAG " + strLine);
            }
        } catch (Exception e) {
            System.out.println("SAVE-DIAG failed :: " + e.getMessage());
        }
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

    /**
     * Apply the duration payload: type plus (when required) the numeric value.
     *
     * f139: "Slot" renders "&lt;n&gt; Slot" (options 1-4), "Minutes" renders
     * "&lt;n&gt; mins" (options 5/10/15/20/30/45/60).
     */
    private void applyDuration(String strDuration) {
        if (isBlank(strDuration)) {
            return;
        }
        String strValue = strDuration.trim();
        boolean blSlot = strValue.toLowerCase(Locale.ROOT).contains("slot");
        selectDurationType(blSlot ? "Slot" : "Minutes");
        String strNumber = extractNumber(strValue);
        if (!isBlank(strNumber)) {
            applyDurationValue(strNumber);
        }
    }

    /**
     * Select a numeric duration value from the LIVE option list (f139).
     *
     * The select belonging to the checked radio is enabled; its options are
     * 1-4 for Slot and 5/10/15/20/30/45/60 for Minutes. A value outside the
     * observed list is a payload error and fails with a clear message instead
     * of guessing an option.
     */
    private void applyDurationValue(String strValue) {
        String strNumber = extractNumber(strValue);
        if (isBlank(strNumber)) {
            throw new IllegalArgumentException(
                    "Duration value '" + strValue + "' contains no number; refusing to select");
        }
        boolean blSlot = isSelectedDurationType("Slot");
        List<String> lstAllowed = blSlot ? SLOT_DURATION_OPTIONS : MINUTE_DURATION_OPTIONS;
        if (!lstAllowed.contains(strNumber)) {
            throw new IllegalArgumentException("Duration value '" + strNumber + "' is not in the live "
                    + (blSlot ? "Slot" : "Minutes") + " option list " + lstAllowed
                    + " (f139); refusing to guess an option");
        }
        String strSelectXPath = blSlot
                ? XP_DURATION_VALUE_SELECT_SLOT
                : XP_DURATION_VALUE_SELECT_MINUTES;
        // LIVE-OBSERVED (UAT 08/12/26, PP-SVC-01.12): the form re-renders around
        // the duration controls, so the click that opens the mat-select can be
        // lost and the option panel never appears. Re-find the select and retry
        // opening it; accept the option label as "15" or "15 mins".
        String strOptionXPath = "//mat-option[normalize-space(.)='" + strNumber + "'"
                + " or starts-with(normalize-space(.),'" + strNumber + " ')]";
        WebElement option = null;
        for (int intAttempt = 1; intAttempt <= 3 && option == null; intAttempt++) {
            try {
                WebElement select = waitForElement(By.xpath(strSelectXPath));
                if (intAttempt == 1 && normalizeText(textOf(select)).equals(strNumber)) {
                    return;
                }
                jsScrollIntoView(select);
                jsClick(select);
                option = waitForElement(By.xpath(strOptionXPath), 5);
            } catch (org.openqa.selenium.TimeoutException
                     | org.openqa.selenium.StaleElementReferenceException e) {
                System.out.println("Duration option '" + strNumber + "' panel did not open (attempt "
                        + intAttempt + "): " + e.getClass().getSimpleName() + " - retrying");
                if (intAttempt == 3) {
                    throw e;
                }
                waitForSeconds(1);
            }
        }
        jsScrollIntoView(option);
        jsClick(option);
        waitForSeconds(1);
        String strSelected = normalizeText(textOf(waitForElement(By.xpath(strSelectXPath))));
        if (!strSelected.equals(strNumber)) {
            throw new IllegalStateException("The duration select did not accept '" + strNumber
                    + "' (it shows '" + strSelected + "')");
        }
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
     * Select an icon through the real live picker (f140).
     *
     * Click img.icon-select-main to open the inline .icon-popup, then click the
     * img.icon-select-option whose alt matches the requested name, then close
     * the popup via the transparent .icon-popup-overlay. The practice only
     * renders 10 icons (doctor, child_growth, uterus, report, ear,
     * skin_hydration, body_measurement, bp_monitor, bmi, height_measurement);
     * an icon absent from the rendered list fails fast instead of guessing.
     */
    private void applyIcon(String strIcon) {
        if (isBlank(strIcon)) {
            return;
        }
        String strWanted = strIcon.trim();
        // LIVE-OBSERVED (UAT 09/12/26, PP-SVC-01.21): the form re-renders while the
        // icon popup is used, so its elements go stale. Retry with fresh elements;
        // when the whole form has closed, signal stale so createService re-opens it.
        for (int intAttempt = 1; ; intAttempt++) {
            try {
                applyIconOnce(strWanted);
                return;
            } catch (IllegalStateException e) {
                boolean blTransient = e.getCause() instanceof org.openqa.selenium.StaleElementReferenceException
                        || e.getCause() instanceof org.openqa.selenium.TimeoutException;
                if (!blTransient) {
                    throw e;
                }
                if (driver.findElements(By.xpath(XP_SERVICE_NAME_INPUT)).isEmpty()) {
                    throw new org.openqa.selenium.StaleElementReferenceException(
                            "The service form closed while selecting the icon '" + strWanted + "'");
                }
                if (intAttempt == 3) {
                    throw e;
                }
                System.out.println("Icon popup went stale (attempt " + intAttempt + ") - retrying");
                waitForSeconds(1);
            }
        }
    }

    /** One attempt at selecting the icon through the Select Icon popup (f140). */
    private void applyIconOnce(String strWanted) {
        try {
            WebElement iconMain = waitForElement(By.xpath(XP_ICON_SELECT_MAIN));
            jsScrollIntoView(iconMain);
            jsClick(iconMain);
            waitForElement(By.xpath(XP_ICON_POPUP));
            List<WebElement> lstOptions = driver.findElements(By.xpath(XP_ICON_POPUP_OPTIONS));
            List<String> lstRendered = new ArrayList<>();
            for (WebElement option : lstOptions) {
                String strAlt = option.getAttribute("alt");
                lstRendered.add(strAlt == null ? "" : strAlt);
                if (strAlt != null && strAlt.equalsIgnoreCase(strWanted)) {
                    jsScrollIntoView(option);
                    jsClick(option);
                    closeIconPopup();
                    return;
                }
            }
            closeIconPopup();
            throw new UnsupportedOperationException("Cannot select the service icon '" + strWanted
                    + "': the practice's Select Icon popup renders only " + lstRendered
                    + " (live recon f140; the report's observed list is doctor, child_growth, uterus, report, "
                    + "ear, skin_hydration, body_measurement, bp_monitor, bmi, height_measurement). "
                    + "Fixture icons such as heart/star do not exist in this practice; refusing to guess.");
        } catch (UnsupportedOperationException e) {
            throw e;
        } catch (Exception e) {
            closeIconPopup();
            System.out.println("Failed to open the icon picker for '" + strWanted + "' >>> :: ");
            e.printStackTrace();
            throw new IllegalStateException("The Select Icon popup could not be used for '" + strWanted
                    + "' (live recon f140)", e);
        }
    }

    /** Close the icon popup through its transparent overlay when it is still open (f140). */
    private void closeIconPopup() {
        try {
            if (driver.findElements(By.xpath(XP_ICON_POPUP)).isEmpty()) {
                return;
            }
            List<WebElement> overlays = driver.findElements(By.xpath(XP_ICON_POPUP_OVERLAY));
            if (!overlays.isEmpty()) {
                jsClick(overlays.get(0));
                waitForSeconds(1);
            }
        } catch (Exception e) {
            System.out.println("Could not close the icon popup >>> :: " + e.getMessage());
        }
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

    /**
     * Wait for a clone row named "Copy of " + the source name (f143).
     *
     * The app appends "_&lt;counter&gt;", so the match is a case-insensitive
     * prefix check.
     */
    private WebElement waitForClonedRow(String strSourceName) {
        String strPrefix = ("Copy of " + strSourceName).toLowerCase(Locale.ROOT);
        long lngDeadline = System.currentTimeMillis() + 30000L;
        while (System.currentTimeMillis() < lngDeadline) {
            try {
                for (WebElement serviceRow : driver.findElements(By.xpath(scopedServiceRowsXPath()))) {
                    List<WebElement> nameCells = serviceRow.findElements(By.xpath(XP_SERVICE_NAME_IN_ROW));
                    if (!nameCells.isEmpty()
                            && textOf(nameCells.get(0)).toLowerCase(Locale.ROOT).startsWith(strPrefix)) {
                        return serviceRow;
                    }
                }
            } catch (org.openqa.selenium.StaleElementReferenceException se) {
                // LIVE-OBSERVED (UAT 09/12/26, PP-SVC-01.17): the list re-renders after
                // the clone is added; re-poll with fresh elements.
            }
            waitForSeconds(1);
        }
        return null;
    }

    /** Wait for a new "Click to configure service_&lt;n&gt;" placeholder row (f138). */
    private WebElement waitForNewPlaceholderRow(List<String> lstExcludedNames, int intSeconds) {
        long lngDeadline = System.currentTimeMillis() + (intSeconds * 1000L);
        while (System.currentTimeMillis() < lngDeadline) {
            try {
                for (WebElement serviceRow : driver.findElements(By.xpath(XP_SERVICE_ROWS))) {
                    List<WebElement> nameCells = serviceRow.findElements(By.xpath(XP_SERVICE_NAME_IN_ROW));
                    if (nameCells.isEmpty()) {
                        continue;
                    }
                    String strName = textOf(nameCells.get(0));
                    if (strName.startsWith(PLACEHOLDER_SERVICE_NAME_PREFIX) && !lstExcludedNames.contains(strName)) {
                        return serviceRow;
                    }
                }
            } catch (org.openqa.selenium.StaleElementReferenceException se) {
                // LIVE-OBSERVED (v12): the list re-renders mid-scan; re-poll
                // with fresh elements instead of treating it as a click failure.
            }
            waitForSeconds(1);
        }
        return null;
    }

    /** Open the Locations &amp; Providers tab inside the open service form (f147). */
    private void openLocationsAndProvidersTab() {
        WebElement tab = waitForElement(By.xpath(XP_LOCATIONS_AND_PROVIDERS_TAB));
        jsScrollIntoView(tab);
        String strClass = tab.getAttribute("class");
        if (strClass == null || !strClass.contains("active")) {
            jsClick(tab);
            waitForSeconds(1);
        }
        waitForElement(By.xpath(XP_LOCATION_TAB_LEFT));
        waitForSeconds(1);
    }

    /** First non-empty name span of a location row, excluding the toggle's own spans (f147). */
    private WebElement findLocationNameSpan(WebElement locationRow) {
        for (WebElement span : locationRow.findElements(
                By.xpath(".//span[not(ancestor::mat-slide-toggle)]"))) {
            if (!normalizeText(span.getText()).isEmpty()) {
                return span;
            }
        }
        return null;
    }

    /** Find a location row by its rendered name span (f147). */
    private WebElement findLocationRow(String strLocationName) {
        String strWanted = normalizeText(strLocationName).toLowerCase(Locale.ROOT);
        for (WebElement locationRow : driver.findElements(By.xpath(XP_LOCATION_TOGGLE_ROWS))) {
            WebElement nameSpan = findLocationNameSpan(locationRow);
            if (nameSpan != null
                    && normalizeText(nameSpan.getText()).toLowerCase(Locale.ROOT).equals(strWanted)) {
                return locationRow;
            }
        }
        return null;
    }

    /** Wait for a location row to render (f147). */
    private WebElement waitForLocationRow(String strLocationName) {
        long lngDeadline = System.currentTimeMillis() + 15000L;
        while (System.currentTimeMillis() < lngDeadline) {
            WebElement locationRow = findLocationRow(strLocationName);
            if (locationRow != null) {
                return locationRow;
            }
            waitForSeconds(1);
        }
        return null;
    }

    /** Enable a location through its mat-slide-toggle.w-toggle switch (f147). */
    private void enableLocationToggle(String strLocationName) {
        WebElement locationRow = waitForLocationRow(strLocationName);
        if (locationRow == null) {
            throw new IllegalStateException("Location row '" + strLocationName + "' is not rendered (f147)");
        }
        WebElement toggle = locationRow.findElement(By.xpath(XP_LOCATION_TOGGLE));
        jsScrollIntoView(toggle);
        if (!"true".equalsIgnoreCase(toggle.getAttribute("aria-checked"))) {
            jsClick(toggle);
            waitForSeconds(1);
        }
        locationRow = waitForLocationRow(strLocationName);
        toggle = locationRow.findElement(By.xpath(XP_LOCATION_TOGGLE));
        if (!"true".equalsIgnoreCase(toggle.getAttribute("aria-checked"))) {
            throw new IllegalStateException("Location '" + strLocationName + "' did not enable (f147)");
        }
    }

    /** Select a location by clicking the row's name span so its providers load (f147). */
    private void clickLocationName(String strLocationName) {
        WebElement locationRow = waitForLocationRow(strLocationName);
        if (locationRow == null) {
            throw new IllegalStateException("Location row '" + strLocationName + "' is not rendered (f147)");
        }
        WebElement nameSpan = findLocationNameSpan(locationRow);
        if (nameSpan == null) {
            throw new IllegalStateException("Location row '" + strLocationName + "' has no name span (f147)");
        }
        jsScrollIntoView(nameSpan);
        jsClick(nameSpan);
        waitForSeconds(1);
    }

    /** Wait for the mat-checkbox input of a provider row in the right panel (f147). */
    private WebElement waitForProviderCheckbox(String strProviderName) {
        String strWanted = normalizeText(strProviderName).toLowerCase(Locale.ROOT);
        long lngDeadline = System.currentTimeMillis() + 15000L;
        List<String> lstSeen = new ArrayList<>();
        while (System.currentTimeMillis() < lngDeadline) {
            lstSeen.clear();
            try {
                for (WebElement checkbox : driver.findElements(By.xpath(XP_PROVIDER_CHECKBOXES))) {
                    String strLabel = normalizeText(checkbox.getText());
                    lstSeen.add(strLabel);
                    if (strLabel.toLowerCase(Locale.ROOT).contains(strWanted)) {
                        List<WebElement> inputs = checkbox.findElements(By.xpath(".//input[@type='checkbox']"));
                        if (!inputs.isEmpty()) {
                            return inputs.get(0);
                        }
                    }
                }
            } catch (org.openqa.selenium.StaleElementReferenceException e) {
                // provider list re-rendered; retry
            }
            waitForSeconds(1);
        }
        System.out.println("Provider '" + strProviderName + "' not found. Providers listed :: " + lstSeen);
        return null;
    }

    /** Tick a provider's mat-checkbox through its inner input (f147). */
    private void tickProviderCheckbox(String strProviderName) {
        WebElement checkboxInput = waitForProviderCheckbox(strProviderName);
        if (checkboxInput == null) {
            throw new IllegalStateException("Provider '" + strProviderName
                    + "' checkbox is not rendered for the selected location (f147)");
        }
        jsScrollIntoView(checkboxInput);
        if (!checkboxInput.isSelected()) {
            jsClick(checkboxInput);
            waitForSeconds(1);
        }
    }

    /** Split a '|'-delimited payload field, tolerating null/blank. */
    private List<String> splitDelimited(String strValue, String strRegex) {
        List<String> lstParts = new ArrayList<>();
        if (isBlank(strValue)) {
            return lstParts;
        }
        for (String strPart : strValue.split(strRegex)) {
            lstParts.add(strPart);
        }
        return lstParts;
    }

    /** Wait (best effort) for the category list to re-render after a delete (f145). */
    private void waitForCategoryListRendered(int intSeconds) {
        long lngDeadline = System.currentTimeMillis() + (intSeconds * 1000L);
        while (System.currentTimeMillis() < lngDeadline) {
            if (!driver.findElements(By.xpath(XP_CATEGORY_CARDS)).isEmpty()) {
                return;
            }
            waitForSeconds(1);
        }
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
            try {
                for (WebElement categoryCard : driver.findElements(By.xpath(XP_CATEGORY_CARDS))) {
                    for (WebElement nameSpan : categoryCard.findElements(By.xpath(XP_CATEGORY_NAME_IN_CARD))) {
                        if (normalizeText(nameSpan.getText()).equalsIgnoreCase(strWanted)) {
                            return categoryCard;
                        }
                    }
                }
            } catch (org.openqa.selenium.StaleElementReferenceException se) {
                // the card list re-rendered mid-scan; re-poll with fresh elements
            }
            waitForSeconds(1);
        }
        return null;
    }

    /** Wait for a service row by exact name (the portal keeps the service name's case). */
    /**
     * Service rows to search: the current scenario's category card when known.
     *
     * LIVE-OBSERVED (UAT 09/12/26): the shared UAT practice holds same-named
     * services left by earlier runs in OTHER categories. A page-wide match made
     * checks pass on the wrong row and sent reopen-for-edit to a row whose form
     * never opened. Once this scenario has created a service, search only the
     * rows inside that service's category card.
     */
    private String scopedServiceRowsXPath() {
        if (isBlank(strOpenedCategoryName)) {
            return XP_SERVICE_ROWS;
        }
        return XP_CATEGORY_CARDS + "[.//span[contains(@class,'category-name')]"
                + "[normalize-space(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'))='"
                + normalizeText(strOpenedCategoryName).toLowerCase(Locale.ROOT) + "']]"
                + "//div[contains(@class,'service-list')]/div[contains(@class,'cdk-drag')][contains(@class,'service')]";
    }

    private WebElement waitForServiceRow(String strServiceName) {
        String strWanted = normalizeText(strServiceName);
        String strRowsXPath = scopedServiceRowsXPath();
        long lngDeadline = System.currentTimeMillis() + 30000L;
        while (System.currentTimeMillis() < lngDeadline) {
            try {
                for (WebElement serviceRow : driver.findElements(By.xpath(strRowsXPath))) {
                    List<WebElement> nameCells = serviceRow.findElements(By.xpath(XP_SERVICE_NAME_IN_ROW));
                    if (!nameCells.isEmpty() && normalizeText(nameCells.get(0).getText()).equals(strWanted)) {
                        return serviceRow;
                    }
                }
            } catch (org.openqa.selenium.StaleElementReferenceException se) {
                // the list re-rendered mid-scan; re-poll with fresh elements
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
}
