package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BrandPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public BrandPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    private static final By ACCEPT_COOKIES_BTN = By.xpath("//button[contains(text(),'Accept all cookies')]");
    private static final By TILE_LOCATOR = By.cssSelector("[data-testid='brand-tile'], .brand-card, .card a, .teaser a");

    private static final List<By> CATEGORY_LIST_CANDIDATES = List.of(
            By.xpath("//section[contains(@id,'categories')]//li|//section[contains(@id,'categories')]//a"),
            By.xpath("//*[self::h2 or self::h3][contains(normalize-space(.),'Categories')]/following::*[self::li or self::a]")
    );

    private static final List<By> SEARCH_BOX_CANDIDATES = List.of(
            By.cssSelector("input[type='search']"),
            By.cssSelector("input[data-testid='brand-search']"),
            By.xpath("//input[contains(@placeholder,'Search') or contains(@aria-label,'Search')]")
    );

    private static final List<By> SLIDER_CONTAINER_CANDIDATES = List.of(
            By.cssSelector("section[id*='categories'] .slick-list"),
            By.cssSelector("section[id*='categories'] .swiper-wrapper"),
            By.cssSelector("section[id*='categories'] .carousel, section[id*='categories'] .slider"),
            By.xpath("//section[contains(.,'Categories')]//*[contains(@class,'carousel') or contains(@class,'slider') or contains(@class,'swiper') or contains(@class,'slick-list')]")
    );

    private static final List<By> SLIDER_NEXT_CANDIDATES = List.of(
            By.cssSelector("section[id*='categories'] .slick-next"),
            By.cssSelector("section[id*='categories'] .swiper-button-next"),
            By.cssSelector("section[id*='categories'] [aria-label*='next']"),
            By.xpath("//section[contains(.,'Categories')]//*[contains(@class,'next') or @aria-label='Next']")
    );

    private static final List<By> SLIDER_PREV_CANDIDATES = List.of(
            By.cssSelector("section[id*='categories'] .slick-prev"),
            By.cssSelector("section[id*='categories'] .swiper-button-prev"),
            By.cssSelector("section[id*='categories'] [aria-label*='prev']"),
            By.xpath("//section[contains(.,'Categories')]//*[contains(@class,'prev') or @aria-label='Previous']")
    );

    // --- Public Actions ---

    public void acceptAllCookies() {
        try {
            WebElement acceptBtn = wait.until(ExpectedConditions.elementToBeClickable(ACCEPT_COOKIES_BTN));
            acceptBtn.click();
            System.out.println(":white_check_mark: Cookies accepted.");
        } catch (TimeoutException e) {
            System.out.println(":information_source: No cookie banner displayed.");
        }
    }

    public void scrollToBottom() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
        sleep(1500);
    }

    public void waitForPageLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(
                d -> ((JavascriptExecutor) d).executeScript("return document.readyState").equals("complete"));
    }

    public List<WebElement> getBrandTiles() {
        return driver.findElements(TILE_LOCATOR);
    }

    public List<WebElement> getCategoryList() {
        return findFirstNonEmptyList(CATEGORY_LIST_CANDIDATES);
    }

    public WebElement getSearchBox() {
        return getFirstPresent(SEARCH_BOX_CANDIDATES);
    }

    public WebElement getSliderContainer() {
        return getFirstPresent(SLIDER_CONTAINER_CANDIDATES);
    }

    public WebElement getSliderNextButton() {
        return getFirstPresent(SLIDER_NEXT_CANDIDATES);
    }

    public WebElement getSliderPrevButton() {
        return getFirstPresent(SLIDER_PREV_CANDIDATES);
    }

    public void jsClick(WebElement el) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
    }

    public long getScrollLeft(WebElement el) {
        Object val = ((JavascriptExecutor) driver).executeScript("return arguments[0].scrollLeft || 0;", el);
        return val instanceof Number ? ((Number) val).longValue() : 0L;
    }

    public void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // --- Helper Methods ---

    private WebElement getFirstPresent(List<By> candidates) {
        for (By by : candidates) {
            List<WebElement> found = driver.findElements(by);
            if (!found.isEmpty()) return found.get(0);
        }
        return null;
    }

    private List<WebElement> findFirstNonEmptyList(List<By> candidates) {
        for (By by : candidates) {
            List<WebElement> found = driver.findElements(by);
            if (!found.isEmpty()) return found;
        }
        return List.of();
    }
}
