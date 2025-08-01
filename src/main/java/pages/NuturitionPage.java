package pages;
import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
public class NuturitionPage {
    private WebDriver driver;
    private WebDriverWait wait;
    public NuturitionPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }
    // Nutrition menu item in the top nav
    @FindBy(xpath = "//nav//a[contains(., 'Nutrition')]")
    private WebElement nutritionMenu;
    // Popup button: Go to Ask Nestlé
    @FindBy(xpath = "//a[contains(@href, '/nutrition-health') and contains(., 'Go to')]")
    private WebElement goToButton;
    // Step 1: Click Nutrition menu item
    public void clickNutritionMenuItem() {
        wait.until(ExpectedConditions.elementToBeClickable(nutritionMenu)).click();
    }
    // Step 2: Check if popup is visible
    public boolean isNutritionPopupVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(goToButton)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
    // Step 3: Click 'Go to Ask Nestlé' in popup
    public void clickGoToAskNestle() {
        wait.until(ExpectedConditions.elementToBeClickable(goToButton)).click();  // :white_check_mark: FIXED
    }
    // Step 4: Check redirection to Ask Nestlé page
    public boolean isOnAskNestlePage() {
        return wait.until(ExpectedConditions.urlContains("/nutrition-health"));
    }
}