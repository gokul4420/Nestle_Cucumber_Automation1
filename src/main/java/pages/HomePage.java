package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }

    By cookieBanner = By.id("onetrust-banner-sdk");
    By acceptCookies = By.id("onetrust-accept-btn-handler");
    By geoDropdown = By.xpath("//*[@id='block-da-vinci-code-globallinksmenu']/div/div/span/a/span/span");
    By iranLink = By.xpath("//a[contains(@href, 'nestle.ir') and contains(text(),'Iran')]");
    By regionListContainer = By.id("mCSB_1_container");

    public boolean isCookieBannerVisible() {
        return driver.findElements(cookieBanner).size() > 0 &&
               driver.findElement(cookieBanner).isDisplayed();
    }

    public void acceptAllCookies() {
        if (isCookieBannerVisible()) {
            wait.until(ExpectedConditions.elementToBeClickable(acceptCookies)).click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(cookieBanner));
        }
    }

    public void openGeoDropdown() {
        WebElement dropdown = wait.until(ExpectedConditions.presenceOfElementLocated(geoDropdown));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dropdown);
    }

    public boolean isDropdownVisible() {
        try {
            WebElement container = wait.until(ExpectedConditions.visibilityOfElementLocated(regionListContainer));
            return container.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void selectIranAndSwitchToNewTab() {
        WebElement iran = wait.until(ExpectedConditions.presenceOfElementLocated(iranLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", iran);
        String originalWindow = driver.getWindowHandle();
        int tabsBefore = driver.getWindowHandles().size();
        iran.click();
        wait.until(driver -> driver.getWindowHandles().size() > tabsBefore);
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalWindow)) {
                driver.switchTo().window(handle);
                break;
            }
        }
        wait.until(ExpectedConditions.urlContains("nestle.ir"));
    }

    public boolean isIranPageLoadedCorrectly() {
        String url = driver.getCurrentUrl();
        String title = driver.getTitle();
        boolean urlValid = url.contains("nestle.ir");
        boolean titleHasPersian = title.matches(".*[\\u0600-\\u06FF]+.*");
        return urlValid && titleHasPersian;
    }

    public boolean isOriginalTabUnchanged(String originalWindowHandle) {
        try {
            driver.switchTo().window(originalWindowHandle);
            return driver.getTitle().toLowerCase().contains("nestl");
        } catch (Exception e) {
            return false;
        }
    }

    public void navigateToContactUs() {
        WebElement contactLink = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Contact us")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", contactLink);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", contactLink);
        wait.until(ExpectedConditions.urlContains("contactus"));
    }

    public void fillContactForm() {
        Select topicDropdown = new Select(wait.until(ExpectedConditions.elementToBeClickable(By.id("edit-question-about"))));
        topicDropdown.selectByIndex(1);
        driver.findElement(By.id("edit-your-message")).sendKeys("Automated contact message.");
        new Select(driver.findElement(By.id("edit-country"))).selectByVisibleText("India");
        driver.findElement(By.id("edit-your-first-name")).sendKeys("Gokul");
        driver.findElement(By.id("edit-your-last-name")).sendKeys("A");

        WebElement emailRadio = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[id*='edit-email-me']")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", emailRadio);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", emailRadio);

        driver.findElement(By.cssSelector("input[id*='edit-email']")).sendKeys("gokul@example.com");
        driver.findElement(By.cssSelector("input[id*='edit-country-code']")).sendKeys("+91");
        driver.findElement(By.cssSelector("input[id*='edit-contact-number']")).sendKeys("9876543210");

        WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[contains(., 'Nestlé will protect my data')]")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);

        WebElement sendButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(.,'Send')]")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", sendButton);
    }

    public void returnViaBreadcrumb() {
        WebElement breadcrumb = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id='main']//ol/li[1]/a")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", breadcrumb);
    }

    @FindBy(css = "a.logo")
    WebElement logo;

    public void clickLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(logo)).click();
    }

    public boolean isOnHomePage() {
        return wait.until(ExpectedConditions.urlToBe("https://www.nestle.com/"));
    }

    By brandsMenu = By.xpath("//a[@role='button' and contains(text(), 'Brands')]");
    By brandsPopupGoTo = By.xpath("//a[@href='/brands' and contains(., 'Go to')]");

    public void clickBrandsMenuItem() {
        wait.until(ExpectedConditions.elementToBeClickable(brandsMenu)).click();
    }

    public void clickGoToBrandsInPopup() {
        wait.until(ExpectedConditions.elementToBeClickable(brandsPopupGoTo)).click();
    }

    public boolean isOnBrandsPage() {
        return wait.until(ExpectedConditions.urlContains("/brands"));
    }

    public void clickHomeLink() {
        driver.findElement(By.xpath("//a[@href='/' and .//span[text()='Home']]")).click();
    }

    @FindBy(css = "button.slick-next")
    WebElement nextArrow;

    @FindBy(css = "button.slick-prev")
    WebElement prevArrow;

    public void clickNextArrow() {
        scrollToView(nextArrow);
        wait.until(ExpectedConditions.elementToBeClickable(nextArrow)).click();
    }

    public void clickPrevArrow() {
        scrollToView(prevArrow);
        wait.until(ExpectedConditions.elementToBeClickable(prevArrow)).click();
    }

    public void clickFindOutMore(int cardIndex) {
        List<WebElement> buttons = driver.findElements(By.cssSelector(".card-item__more"));
        if (buttons.size() > cardIndex) {
            scrollToView(buttons.get(cardIndex));
            wait.until(ExpectedConditions.elementToBeClickable(buttons.get(cardIndex))).click();
            wait.until(ExpectedConditions.urlContains("sustainability"));
        } else {
            throw new IllegalArgumentException("Find out more card not available at index: " + cardIndex);
        }
    }

    By moreNewsButton = By.xpath("//a[contains(text(),'More news') or contains(text(),'See all news')]");

    public void scrollToLatestNewsSection() {
        try {
            WebElement section = driver.findElement(By.cssSelector("section.latest-news, section.media"));
            scrollToView(section);
        } catch (NoSuchElementException e) {
            System.out.println("Latest news section not found.");
        }
    }

    public void clickMoreNews() {
        WebElement moreNews = wait.until(ExpectedConditions.elementToBeClickable(moreNewsButton));
        scrollToView(moreNews);
        moreNews.click();
    }
    public void acceptCookiesIfPresent() {
        try {
            WebElement cookieBanner = driver.findElement(By.id("onetrust-banner-sdk"));
            if (cookieBanner.isDisplayed()) {
                WebElement acceptButton = driver.findElement(By.id("onetrust-accept-btn-handler"));
                acceptButton.click();
            }
        } catch (NoSuchElementException e) {
            // Cookie banner not present – ignore
        }
    }
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    private void scrollToView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }
}
