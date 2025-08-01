package hooks;

import base.TestBase;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks extends TestBase {

    @Before
    public void setUp() {
        System.out.println(">>> [HOOK] Starting Scenario: WebDriver setup <<<");
        initializeDriver();
    }

    @After
    public void tearDown(Scenario scenario) {
        System.out.println(">>> [HOOK] Ending Scenario: " + scenario.getName());

        // Take screenshot if scenario failed
        if (scenario.isFailed() && driver != null) {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Failed_Screenshot");
            System.out.println(">>> Screenshot captured for failed scenario <<<");
        }

        // Quit browser
        quitDriver();
        System.out.println(">>> WebDriver quit <<<");
    }
}
