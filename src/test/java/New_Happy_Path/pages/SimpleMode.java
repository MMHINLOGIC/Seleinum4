package java.New_Happy_Path.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.Arrays;
import java.util.List;

/** Page actions for the patient Simple Mode dashboard. */
public class SimpleMode extends BasePage {

    private static final List<String> DASHBOARD_ACTIONS = Arrays.asList(
            "Book an appointment",
            "Request a prescription",
            "View lab results",
            "Message your doctor");
    private String returnUrl;

    public SimpleMode(WebDriver driver) {
        super(driver);
    }

    public boolean setSimpleMode(boolean enabled) {
        clickText("Profile");
        clickTextContaining("simple mode");
        return wait.until(driver -> enabled
                ? hasVisibleText("Other features") || hasAllDashboardActions()
                : hasVisibleText("Appointments") || hasVisibleText("My Home page"));
    }

    public boolean verifyDashboardActions() {
        return hasAllDashboardActions();
    }

    public boolean openActionAndReturn(String action) {
        if (!DASHBOARD_ACTIONS.contains(action) || !hasVisibleText(action)) {
            return false;
        }
        returnUrl = driver.getCurrentUrl();
        clickText(action);
        wait.until(driver -> !driver.getCurrentUrl().equals(returnUrl));
        driver.navigate().back();
        wait.until(ExpectedConditions.urlToBe(returnUrl));
        return hasAllDashboardActions();
    }

    public boolean verifySupportAndRecentActivity() {
        return hasVisibleText("Get help & support")
                && (hasVisibleText("Recent activity") || hasVisibleText("Recent activities"));
    }

    public boolean openSupport() {
        returnUrl = driver.getCurrentUrl();
        clickText("Get help & support");
        wait.until(driver -> !driver.getCurrentUrl().equals(returnUrl));
        return true;
    }

    public boolean returnToDashboard() {
        driver.navigate().back();
        wait.until(ExpectedConditions.urlToBe(returnUrl));
        return hasAllDashboardActions();
    }

    public boolean openOtherFeatures() {
        clickText("Other features");
        return wait.until(driver -> hasVisibleText("Appointments")
                || hasVisibleText("My Home page")
                || hasVisibleText("Dashboard"));
    }

    public boolean verifyStandardMenuIsReachable() {
        return hasVisibleText("Appointments")
                || hasVisibleText("My Home page")
                || hasVisibleText("Dashboard");
    }

    public boolean verifyModePersistsAfterDashboardNavigation() {
        clickText("Dashboard");
        return wait.until(driver -> hasAllDashboardActions());
    }

    public boolean verifyStandardDashboard() {
        return hasVisibleText("Appointments")
                || hasVisibleText("My Home page")
                || hasVisibleText("Dashboard");
    }

    private boolean hasAllDashboardActions() {
        return DASHBOARD_ACTIONS.stream().allMatch(this::hasVisibleText);
    }

    private boolean hasVisibleText(String text) {
        List<WebElement> elements = driver.findElements(exactTextLocator(text));
        return elements.stream().anyMatch(WebElement::isDisplayed);
    }

    private WebElement clickText(String text) {
        By locator = exactTextLocator(text);
        WebElement element = waitForElementClickable(locator);
        element.click();
        return element;
    }

    private WebElement clickTextContaining(String text) {
        By locator = By.xpath("//button[contains(translate(normalize-space(.), "
                + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), "
                + xpathLiteral(text.toLowerCase()) + ")]"
                + " | //a[contains(translate(normalize-space(.), "
                + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), "
                + xpathLiteral(text.toLowerCase()) + ")]"
                + " | //*[@role='button' or @role='switch' or @role='checkbox'][contains(translate(normalize-space(.), "
                + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), "
                + xpathLiteral(text.toLowerCase()) + ")]");
        WebElement element = waitForElementClickable(locator);
        element.click();
        return element;
    }

    private By exactTextLocator(String text) {
        return By.xpath("//*[normalize-space(text())=" + xpathLiteral(text) + "]");
    }

    private String xpathLiteral(String value) {
        if (!value.contains("'")) {
            return "'" + value + "'";
        }
        if (!value.contains("\"")) {
            return "\"" + value + "\"";
        }
        String[] parts = value.split("'", -1);
        return "concat('" + String.join("', \"'\", '", parts) + "')";
    }
}
