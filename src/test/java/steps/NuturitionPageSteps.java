package steps;

import base.TestBase;
import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import pages.HomePage;
import pages.NuturitionPage;

import java.io.File;
import java.util.List;

public class NuturitionPageSteps extends TestBase {
    HomePage homePage;
    NuturitionPage nuturitionPage;
    String originalTab;

    @Given("I launch the browser and open the Nestle homepage")
    public void i_launch_the_browser() {
    	initializeDriver();
        homePage = new HomePage(driver);
        nuturitionPage = new NuturitionPage(driver);
    }

    @And("I accept all cookies on homepage")
    public void i_accept_all_cookies() {
        homePage.acceptAllCookies();
        try {
            driver.findElement(By.cssSelector("button#onetrust-accept-btn-handler")).click();
        } catch (Exception ignored) {}
    }

    @When("I click on the Nutrition menu item")
    public void i_click_on_nutrition_menu_item() {
        nuturitionPage.clickNutritionMenuItem();
    }

    @Then("I should see the Go to Ask Nestlé popup")
    public void i_should_see_popup() {
        Assert.assertTrue(nuturitionPage.isNutritionPopupVisible(), "Popup not visible.");
    }

    @When("I click the Go to Ask Nestlé button")
    public void i_click_go_to_ask_nestle_button() {
        nuturitionPage.clickGoToAskNestle();
    }

    @Then("I should be redirected to the Ask Nestlé page")
    public void i_should_be_redirected_to_ask_nestle_page() {
        Assert.assertTrue(nuturitionPage.isOnAskNestlePage(), "Not redirected to Ask Nestlé page.");
    }

    @Given("I am on the Nutrition page")
    public void i_am_on_nutrition_page() throws InterruptedException {
        nuturitionPage.clickNutritionMenuItem();
        if (nuturitionPage.isNutritionPopupVisible()) {
            nuturitionPage.clickGoToAskNestle();
        }
        Thread.sleep(2000);
    }

    @When("I click the LinkedIn social share icon")
    public void i_click_linkedin_icon() throws InterruptedException {
        originalTab = driver.getWindowHandle();
        By iconSelector = By.cssSelector("a.social-share-item--linkedin");
        List<WebElement> icons = driver.findElements(iconSelector);
        Assert.assertFalse(icons.isEmpty(), "LinkedIn icon not found.");
        icons.get(0).click();
        Thread.sleep(3000);
    }

    @Then("a new tab should open with LinkedIn share URL")
    public void validate_linkedin_tab() {
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalTab)) {
                driver.switchTo().window(handle);
                Assert.assertTrue(driver.getCurrentUrl().contains("linkedin"), "Invalid LinkedIn share URL.");
                driver.close();
                driver.switchTo().window(originalTab);
                break;
            }
        }
    }

    @When("I scroll to the Downloads section")
    public void scroll_to_download_section() throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 1000);");
        Thread.sleep(2000);
    }

    @When("I click the Creating Shared Value PDF download link")
    public void click_pdf_download_link() {
        WebElement downloadLink = driver.findElement(By.xpath("//a[contains(@href, 'creating-shared-value-nestle-2024.pdf')]"));
        Assert.assertTrue(downloadLink.isDisplayed(), "PDF link not visible.");
        String pdfUrl = downloadLink.getAttribute("href");
        String expectedFileName = pdfUrl.substring(pdfUrl.lastIndexOf("/") + 1);
        File file = new File(DOWNLOAD_DIR + File.separator + expectedFileName);
        if (file.exists()) file.delete();
        downloadLink.click();
    }

    @Then("the PDF file should be downloaded successfully")
    public void validate_pdf_download() throws InterruptedException {
        String expectedFile = "creating-shared-value-nestle-2024.pdf";
        File file = new File(DOWNLOAD_DIR + File.separator + expectedFile);
        boolean downloaded = false;
        for (int i = 0; i < 20; i++) {
            if (file.exists()) {
                downloaded = true;
                break;
            }
            Thread.sleep(1000);
        }
        Assert.assertTrue(downloaded, "PDF not downloaded.");
    }
}
