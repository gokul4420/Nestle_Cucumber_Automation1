package base;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.HomePage;

import java.io.File;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class TestBase {

    protected static WebDriver driver;
    protected static final String DOWNLOAD_DIR = System.getProperty("user.dir") + File.separator + "downloads";

    /**
     * Initializes ChromeDriver with download preferences, injects Cloudflare cookie,
     * opens Nestlé homepage and accepts cookie banner if present.
     */
    public void initializeDriver() {
        if (driver != null) return; // Prevent reinitialization

        try {
            // Create download folder if it doesn't exist
            File downloadFolder = new File(DOWNLOAD_DIR);
            if (!downloadFolder.exists()) downloadFolder.mkdir();

            // Chrome preferences
            Map<String, Object> prefs = new HashMap<>();
            prefs.put("download.default_directory", DOWNLOAD_DIR);
            prefs.put("download.prompt_for_download", false);
            prefs.put("profile.default_content_settings.popups", 0);
            prefs.put("plugins.always_open_pdf_externally", true);

            // Chrome options
            ChromeOptions options = new ChromeOptions();
            options.setExperimentalOption("prefs", prefs);
            options.addArguments("--remote-allow-origins=*");
            options.addArguments("--start-maximized");

            driver = new ChromeDriver(options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // Load initial page to set domain for cookies
            driver.get("https://www.nestle.com");
            Thread.sleep(3000);

            // Inject cf_clearance cookie
            driver.manage().deleteAllCookies();
            driver.manage().addCookie(new Cookie.Builder(
                    "cf_clearance",
                    "olxK8.FksHAF87kQA1yfIQwUnpKdEqB3X6gBYVDxU_w-1754021016-1.2.1.1-lNEOf69AgNSXLHXHRzyWtg0x7wRuU4JOJzxnjS4DS.iDJaFh9LIZW0DIks_hRg9DTa_1XRYc4SYN4ERsQZAzsKAB7HEuqLUfEd5z9GJv7ulXs8NKNwSaaueH1K1N364IUh_GfdF7VAcUeo6A8atDuGcKiCnB6HEXQwqitLGqJTx0ktsfhw7hGmURixV9xQo1iZlNeMrfXJA7gspNfWxKxBepsdgyx8rrxtIZQTvp63M")
                    .domain(".nestle.com")
                    .path("/")
                    .isSecure(true)
                    .isHttpOnly(true)
                    .expiresOn(Date.from(Instant.parse("2026-07-27T05:53:26Z")))
                    .build());

            // Refresh to apply cookie and accept cookie banner
            driver.navigate().refresh();
            Thread.sleep(2000);

            HomePage homePage = new HomePage(driver);
            homePage.acceptCookiesIfPresent();
            Thread.sleep(1000);

        } catch (Exception e) {
            throw new RuntimeException("Driver initialization failed: " + e.getMessage(), e);
        }
    }

    /**
     * Quits the WebDriver and resets instance to null.
     */
    public void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
