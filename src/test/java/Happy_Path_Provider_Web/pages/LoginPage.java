package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URI;
import java.time.Duration;
import java.util.HashSet;
import java.util.Set;

/** Unauthenticated provider login footer; no account credentials are required. */
public class LoginPage extends BasePage {
    private static final By FOOTER = By.cssSelector("footer.mainContent-footer");
    private static final By COPYRIGHT = By.cssSelector("footer.mainContent-footer p");
    private final WebDriverWait destinationWait;
    private final Set<String> originalWindows = new HashSet<String>();
    private String loginWindow;
    private String loginUrl;

    public LoginPage(WebDriver driver) {
        super(driver);
        destinationWait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void open(String applicationUrl) {
        URI application = URI.create(applicationUrl);
        if (application.getHost() == null || application.getUserInfo() != null
                || !("https".equalsIgnoreCase(application.getScheme())
                || "http".equalsIgnoreCase(application.getScheme()))) {
            throw new IllegalArgumentException("The application URL must be an HTTP(S) URL without credentials");
        }
        loginUrl = application.resolve("/authentication/login").toString();
        loginWindow = driver.getWindowHandle();
        originalWindows.clear();
        originalWindows.addAll(driver.getWindowHandles());
        driver.get(loginUrl);
        // The SPA renders the footer after load; under parallel-run machine load the
        // render can exceed the default 10s wait, so allow up to 30s here.
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(ExpectedConditions.visibilityOfElementLocated(FOOTER));
    }

    public void openFooterLink(String label) {
        By link = By.xpath("//footer[contains(concat(' ', normalize-space(@class), ' '),"
                + " ' mainContent-footer ')]//a[normalize-space(.)=" + xpathLiteral(label) + "]");
        WebElement element = waitForElementClickable(link);
        String href = element.getAttribute("href");
        if (href == null || !(href.startsWith("https://") || href.startsWith("http://"))) {
            throw new IllegalStateException("The selected footer item has no HTTP(S) destination: " + label);
        }
        final Set<String> beforeClick = new HashSet<String>(driver.getWindowHandles());
        // The Angular SPA re-renders the footer between find and click, stale-ing the
        // located element; click by locator so the element is re-found at click time.
        jsClick(link);
        destinationWait.until(current -> {
            Set<String> opened = new HashSet<String>(current.getWindowHandles());
            opened.removeAll(beforeClick);
            if (opened.size() > 1) {
                throw new IllegalStateException("The footer link opened more than one new window");
            }
            if (!opened.isEmpty()) {
                current.switchTo().window(opened.iterator().next());
                return !"about:blank".equals(current.getCurrentUrl());
            }
            return !loginUrl.equals(current.getCurrentUrl());
        });
    }

    public String destinationUrl() {
        return driver.getCurrentUrl();
    }

    public String destinationText(String expected) {
        // The four policy pages use an h2. Technical Support uses div.text-overlay.
        By content = By.xpath("//*[self::h1 or self::h2 or self::h3"
                + " or (self::div and contains(concat(' ',normalize-space(@class),' '),' text-overlay '))]"
                + "[normalize-space(.)=" + xpathLiteral(expected) + "]");
        return destinationWait.until(ExpectedConditions.visibilityOfElementLocated(content)).getText().trim();
    }

    public String copyrightText() {
        return waitForElement(COPYRIGHT).getText().trim();
    }

    public void restoreLoginWindow() {
        if (loginWindow == null) {
            return;
        }
        Set<String> opened = new HashSet<String>(driver.getWindowHandles());
        opened.removeAll(originalWindows);
        for (String window : opened) {
            driver.switchTo().window(window);
            driver.close();
        }
        if (!driver.getWindowHandles().contains(loginWindow)) {
            throw new IllegalStateException("The original login window was closed unexpectedly");
        }
        driver.switchTo().window(loginWindow);
    }

    private static String xpathLiteral(String text) {
        if (!text.contains("'")) {
            return "'" + text + "'";
        }
        if (!text.contains("\"")) {
            return "\"" + text + "\"";
        }
        String[] parts = text.split("'", -1);
        StringBuilder literal = new StringBuilder("concat(");
        for (int index = 0; index < parts.length; index++) {
            if (index > 0) {
                literal.append(",\"'\",");
            }
            literal.append("'").append(parts[index]).append("'");
        }
        return literal.append(")").toString();
    }
}
