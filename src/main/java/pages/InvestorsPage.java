package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class InvestorsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private final By acceptCookiesBtn = By.cssSelector("button[data-testid='uc-accept-all-button']");
    private final By xlsxLinks = By.cssSelector("a[href$='.xlsx']");

    public InvestorsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openPage() {
        driver.get("https://www.nestle.com/investors/publications");
    }

    public void acceptCookiesIfPresent() {
        try {
            WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(acceptCookiesBtn));
            btn.click();
            System.out.println(":green_circle: Accepted cookies.");
        } catch (TimeoutException e) {
            System.out.println(":yellow_circle: Cookie popup not shown.");
        }
    }

    public WebElement findHalfYearReportLink() {
        List<WebElement> links = driver.findElements(xlsxLinks);
        return links.stream()
                .filter(link -> link.getText().toLowerCase().contains("half-year"))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Half-year XLSX report link not found"));
    }

    public void scrollToReportSection() {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 500);");
    }

    public void clickDownloadLink(WebElement linkElement) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", linkElement);
    }
}
