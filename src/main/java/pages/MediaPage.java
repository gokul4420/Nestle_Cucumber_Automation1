package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.List;

public class MediaPage {
    WebDriver driver;

    public MediaPage(WebDriver driver) {
        this.driver = driver;
    }

    private void waitForPageLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(
                d -> ((JavascriptExecutor) d).executeScript("return document.readyState").equals("complete"));
    }

    public void navigateTo(String url) {
        driver.get(url);
        waitForPageLoad();
    }

    public void acceptAllCookies() {
        try {
            WebElement acceptButton = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(By.cssSelector("button#onetrust-accept-btn-handler")));
            acceptButton.click();
        } catch (TimeoutException ignored) {}
    }

    public boolean isNewsListAvailable() {
        List<WebElement> dates = driver.findElements(By.cssSelector("time[datetime]"));
        return dates.size() > 1;
    }

    public boolean openFirstMultimediaAsset() {
        List<WebElement> multi = driver.findElements(By.xpath("//a[contains(@href,'multimedia')]"));
        if (!multi.isEmpty()) {
            multi.get(0).click();
            waitForPageLoad();
            return true;
        }
        return false;
    }

    public boolean captionsExist() {
        List<WebElement> captions = driver.findElements(By.cssSelector(".media-asset__caption, .asset__caption"));
        return !captions.isEmpty();
    }

    public boolean eventsExist() {
        List<WebElement> events = driver.findElements(By.cssSelector(".event__item, .event-row"));
        return !events.isEmpty();
    }

    public boolean openFirstEventAndCheckDetails() {
        List<WebElement> events = driver.findElements(By.cssSelector(".event__item a, .event-row a"));
        if (!events.isEmpty()) {
            WebElement first = events.get(0);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", first);
            first.click();
            waitForPageLoad();
            String pageSource = driver.getPageSource();
            return pageSource.contains("Agenda") || pageSource.contains("Speaker") || pageSource.contains("Register");
        }
        return false;
    }

    public boolean isMediaContactsPage() {
        return driver.getTitle().toLowerCase().contains("contact");
    }

    public boolean isContactListVisible() {
        List<WebElement> contacts = driver.findElements(By.cssSelector(".contact-person, .person__name"));
        return !contacts.isEmpty();
    }

    public boolean isFeedbackButtonPresent() {
        List<WebElement> feedback = driver.findElements(By.xpath("//*[contains(text(),'Feedback') or contains(text(),'Give Feedback')]"));
        return !feedback.isEmpty();
    }

    public boolean isSignupButtonVisible() {
        List<WebElement> buttons = driver.findElements(By.xpath("//button[contains(.,'Sign Up') or contains(.,'Submit')]"));
        return !buttons.isEmpty();
    }
}
