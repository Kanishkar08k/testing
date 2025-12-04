package runner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import utils.Base;
import utils.Reporter;
import utils.Screenshot;
import utils.WebDriverHelper;

public class TestRunner extends Base {
WebDriver driver;
WebDriverHelper helper;
ExtentReports reports;
ExtentTest test;

@BeforeMethod
public void open() {
driver = openBrowser();
helper = new WebDriverHelper(driver);
reports = Reporter.generateExtentReport("Agronetto_report");
}

@Test
public void test1() throws InterruptedException {
driver.get("https://agronetto.com/"); // removed leading space
Thread.sleep(5000);

test = reports.createTest("Testcase 1");

// Login button (shorter, stable locator)
helper.clickOnElement(By.cssSelector("div.login-button.js-hrf"));
test.log(Status.INFO, "Click on signin");
Thread.sleep(3000);

// Slick carousel control (dynamic IDs → use starts-with)
helper.clickOnElement(By.cssSelector("[id^='slick-slide-control']"));
Thread.sleep(1000);

// First slide link (use contains for robustness)
helper.clickOnElement(By.xpath("//div[contains(@id,'slick-slide')]/div/div[3]/a[1]"));
Thread.sleep(2000);

// Switch to new window
helper.switchToNewWindow();

// Verified dealer link (shorter locator)
By dealerLink = By.cssSelector("div.verified-dealer-container a");
helper.javascriptScroll(dealerLink);
helper.clickOnElement(dealerLink);
Thread.sleep(5000);

// Contact dealer button (use id instead of linkText)
helper.clickOnElement(By.xpath("//*[@id='ui-id-1']/div/div/div[4]/a"));
Thread.sleep(5000);

// Screenshot
Screenshot sc = new Screenshot();
sc.captureScreenShot("agronetto_screenshot");
Reporter.attachScreenshotToReport("agronetto_screenshot", test, "Dealer contact page screenshot");
}

@AfterMethod
public void close() {
if (driver != null) {
driver.quit();
}
if(reports!=null){
    reports.flush();
}
}
}