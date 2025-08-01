package steps;

import base.TestBase;
import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.testng.Assert;
import pages.HomePage;

public class HomePageSteps extends TestBase {

    HomePage homepage;

    @Given("I launch the Nestlé homepage")
    public void i_launch_the_homepage() {
        homepage = new HomePage(driver);
        driver.get("https://www.nestle.com/");
    }

    @And("I accept cookies if banner is visible")
    @When("I accept cookies")
    public void i_accept_cookies() {
        homepage.acceptAllCookies();
    }

    @Then("the cookie banner should disappear")
    public void cookie_banner_should_disappear() {
        Assert.assertFalse(homepage.isCookieBannerVisible());
    }

    @When("I click on the region dropdown")
    public void i_click_region_dropdown() {
        homepage.openGeoDropdown();
    }

    @Then("the region dropdown should be visible")
    public void region_dropdown_should_be_visible() {
        Assert.assertTrue(homepage.isDropdownVisible());
    }

    @When("I select {string} from region dropdown")
    public void i_select_iran_from_dropdown(String country) {
        if (country.equalsIgnoreCase("Iran")) {
            homepage.selectIranAndSwitchToNewTab();
        }
    }
//
//    @Then("a new tab should open with the Iran Nestlé site")
//    public void iran_tab_should_open() {
//        String currentUrl = driver.getCurrentUrl();
//        Assert.assertTrue(currentUrl.contains("nestle.ir"));
//    }

//    @Then("the Iran page should load with correct title and URL")
//    public void iran_page_should_load_correctly() {
//        Assert.assertTrue(homepage.isIranPageLoadedCorrectly());
//    }

    @Then("the original homepage tab should be intact")
    public void original_tab_should_remain() {
        String originalWindow = driver.getWindowHandles().iterator().next();
        Assert.assertTrue(homepage.isOriginalTabUnchanged(originalWindow));
        driver.navigate().to("https://www.nestle.com/");
    }

//    @When("I navigate to Contact Us via homepage")
//    public void go_to_contact_page() {
//        homepage.navigateToContactUs();
//    }

//    @And("I fill out the contact form")
//    public void fill_contact_form() {
//        homepage.fillContactForm();
//    }
//
//    @Then("the form should be submitted successfully")
//    public void verify_contact_submission() {
//        // You can add verification by checking confirmation text or URL
//    }
//
//    @And("I should return to the homepage")
//    public void return_to_homepage() {
//        homepage.returnViaBreadcrumb();
//    }

    @When("I click the logo")
    public void click_logo() {
        homepage.clickLogo();
    }

    @Then("I should be on the homepage")
    public void verify_homepage_redirect() {
        Assert.assertTrue(homepage.isOnHomePage());
    }

    @When("I go to the Brands page via menu")
    public void go_to_brands() {
        homepage.clickBrandsMenuItem();
        homepage.clickGoToBrandsInPopup();
    }

    @Then("I should land on the Brands page")
    public void verify_brands_page() {
        Assert.assertTrue(homepage.isOnBrandsPage());
    }

    @And("I return back to homepage from Brands")
    public void return_from_brands() {
        homepage.clickHomeLink();
    }

    @When("I click the next arrow on the carousel")
    public void next_carousel_arrow() throws InterruptedException {
        homepage.clickNextArrow();
        Thread.sleep(2000);
    }

    @Then("the slide should move forward")
    public void verify_next_slide() {
        // already validated in clickNextArrow()
    }

    @When("I click the previous arrow")
    public void previous_carousel_arrow() throws InterruptedException {
        homepage.clickPrevArrow();
        Thread.sleep(2000);
    }

    @Then("the slide should move back")
    public void verify_prev_slide() {
        // already validated in clickPrevArrow()
    }

//    @When("I click Find out more on card {int}")
//    public void click_find_out_more(int index) {
//        homepage.clickFindOutMore(index);
//    }
//
//    @Then("I should be navigated to the Sustainability page")
//    public void verify_sustainability_page() {
//        Assert.assertTrue(homepage.getCurrentUrl().contains("sustainability"));
//    }

    @When("I scroll to the Latest News section")
    public void scroll_latest_news() {
        homepage.scrollToLatestNewsSection();
    }

    @And("I click the More news button")
    public void click_more_news() {
        homepage.clickMoreNews();
    }

    @Then("I should be redirected to the News page")
    public void verify_news_page() {
        Assert.assertTrue(homepage.getCurrentUrl().contains("/media/news"));
    }
}
