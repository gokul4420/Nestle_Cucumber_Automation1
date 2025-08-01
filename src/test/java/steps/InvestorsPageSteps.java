package steps;

import base.TestBase;
import io.cucumber.java.en.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.SkipException;

import java.io.*;
import java.time.Duration;
import java.util.List;

public class InvestorsPageSteps extends TestBase {

    private final String downloadDir = System.getProperty("user.dir") + "/downloads/";
    private final String expectedFileName = "half-year-income-statement-2025.xlsx";

    @Given("I navigate to the Investors publications page")
    public void i_navigate_to_the_investors_page() {
        driver.get("https://www.nestle.com/investors/publications");
    }

    @And("I accept cookies if present")
    public void i_accept_cookies_if_present() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement cookieBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("button[data-testid='uc-accept-all-button']")));
            cookieBtn.click();
            System.out.println(":green_circle: Accepted cookies.");
        } catch (TimeoutException ignored) {}
    }

    @And("I download the half-year XLSX report")
    public void i_download_the_half_year_xlsx_report() throws Exception {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 500);");
        Thread.sleep(2000);

        List<WebElement> links = driver.findElements(By.cssSelector("a[href$='.xlsx']"));
        WebElement reportLink = links.stream()
                .filter(e -> e.getText().toLowerCase().contains("half-year"))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Report link not found"));

        String fileUrl = reportLink.getAttribute("href");
        System.out.println(":white_check_mark: Found link: " + fileUrl);

        File file = new File(downloadDir + expectedFileName);
        if (file.exists()) file.delete();

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", reportLink);
    }

    @Then("the file should be downloaded successfully")
    public void file_should_be_downloaded_successfully() throws InterruptedException {
        File file = new File(downloadDir + expectedFileName);
        int waited = 0;
        while (waited < 20) {
            if (file.exists() && file.length() > 0) {
                System.out.println(":white_check_mark: File downloaded: " + file.getAbsolutePath());
                return;
            }
            Thread.sleep(1000);
            waited++;
        }
        Assert.fail("Download failed or timed out");
    }

    @And("the XLSX file should contain a non-empty first cell")
    public void xlsx_file_should_have_data() throws Exception {
        FileInputStream fis = new FileInputStream(downloadDir + expectedFileName);
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheetAt(0);

        String value = sheet.getRow(0).getCell(0).getStringCellValue();
        System.out.println(":page_facing_up: First cell value: " + value);
        Assert.assertFalse(value.isEmpty(), "File appears empty or corrupt.");

        workbook.close();
    }

    @Given("Stock analytics are unavailable")
    public void stock_analytics_unavailable() {
        // Placeholder logic if needed
    }

    @Then("I skip the stock price analytics verification")
    public void skip_stock_analytics_test() {
        throw new SkipException("SKIPPED: No valid stock price URL available.");
    }
}
