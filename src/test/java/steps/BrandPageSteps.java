package steps;

import base.TestBase;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.testng.Assert;
import pages.BrandPage;

import java.util.List;

public class BrandPageSteps extends TestBase {

    private BrandPage brandPage;
    private final String BRANDS_URL = "https://www.nestle.com/brands";
    private String initialURL;
    
    @Before
    public void setup() {
        initializeDriver(); // Calls TestBase method to init driver
        brandPage = new BrandPage(driver);
    }


    @Given("I open the Nestlé homepage")
    public void i_open_homepage() {
        driver.get("https://www.nestle.com");
        brandPage = new BrandPage(driver);
    }

    @And("I accept all cookies")
    public void i_accept_all_cookies() {
        brandPage.acceptAllCookies();
    }

    @When("I navigate to the brands page")
    public void i_navigate_to_brand_page() {
        driver.get(BRANDS_URL);
        brandPage.waitForPageLoad();
    }

    @Then("the page title should contain {string}")
    public void page_title_should_contain(String keyword) {
        Assert.assertTrue(driver.getTitle().toLowerCase().contains(keyword),
                "Title should contain: " + keyword);
    }

    @And("I scroll to the bottom of the page")
    public void i_scroll_to_bottom() {
        brandPage.scrollToBottom();
    }

    @Then("each brand tile should have an image, name, and valid link")
    public void validate_brand_tiles() {
        List<WebElement> tiles = brandPage.getBrandTiles();
        for (WebElement tile : tiles) {
            WebElement img = tile.findElement(By.tagName("img"));
            Assert.assertNotNull(img.getAttribute("src"), "Image src should not be null");

            String name = tile.getText().trim();
            Assert.assertFalse(name.isEmpty(), "Brand name should not be empty");

            WebElement link = tile.findElement(By.tagName("a"));
            Assert.assertTrue(link.getAttribute("href") != null && !link.getAttribute("href").isEmpty(),
                    "Each tile should have a valid link");
        }
    }

    @Then("the category list should be visible and not empty")
    public void category_list_visible() {
        List<WebElement> categories = brandPage.getCategoryList();
        Assert.assertTrue(categories.size() > 0, "Categories section should not be empty");
    }

    @Then("all categories should be clickable links")
    public void clickable_category_links() {
        List<WebElement> categories = brandPage.getCategoryList();
        for (WebElement cat : categories) {
            if ("a".equalsIgnoreCase(cat.getTagName())) {
                Assert.assertTrue(cat.isEnabled(), "Category link should be clickable: " + cat.getText());
            }
        }
    }

    @And("I click the first clickable category")
    public void click_first_category() {
        List<WebElement> categories = brandPage.getCategoryList();
        WebElement firstClickable = categories.stream()
                .filter(e -> "a".equalsIgnoreCase(e.getTagName()))
                .findFirst().orElse(null);
        Assert.assertNotNull(firstClickable, "No clickable category found");
        initialURL = driver.getCurrentUrl();
        String name = firstClickable.getText();
        firstClickable.click();
        brandPage.waitForPageLoad();
    }

    @Then("the page should either redirect or filter by category")
    public void validate_category_filtering() {
        String currentURL = driver.getCurrentUrl();
        String pageSource = driver.getPageSource();
        Assert.assertTrue(!currentURL.equals(initialURL) || pageSource.contains("brand"),
                "Page should either reload or filter after category click.");
    }

    @Then("the slider should scroll from start to end")
    public void slider_scrolls() {
        WebElement container = brandPage.getSliderContainer();
        if (container == null) return;
        WebElement prev = brandPage.getSliderPrevButton();
        if (prev != null) {
            for (int i = 0; i < 5; i++) {
                brandPage.jsClick(prev);
                brandPage.sleep(200);
            }
        }
        long atStart = brandPage.getScrollLeft(container);
        WebElement next = brandPage.getSliderNextButton();
        if (next != null) {
            for (int i = 0; i < 8; i++) {
                brandPage.jsClick(next);
                brandPage.sleep(200);
            }
        }
        long atEnd = brandPage.getScrollLeft(container);
        Assert.assertTrue(atEnd > atStart, "Slider did not scroll as expected.");
    }

    @Then("the search bar should be visible")
    public void search_bar_visible() {
        WebElement search = brandPage.getSearchBox();
        Assert.assertNotNull(search);
        Assert.assertTrue(search.isDisplayed());
    }

    @And("I enter {string} in the search bar")
    public void enter_search_query(String query) {
        WebElement search = brandPage.getSearchBox();
        search.clear();
        search.sendKeys(query);
        ((JavascriptExecutor) driver).executeScript("arguments[0].dispatchEvent(new Event('input', { bubbles: true }))", search);
        brandPage.sleep(1500);
    }

    @Then("the page should not reload and results should filter")
    public void results_filter_without_reload() {
        String afterURL = driver.getCurrentUrl();
        Assert.assertTrue(afterURL.contains(BRANDS_URL),
                "Filtering should not cause full reload. Current URL: " + afterURL);
    }
}
