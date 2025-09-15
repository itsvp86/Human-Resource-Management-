package tests;

import org.testng.Assert;
import org.testng.annotations.*;

import org.openqa.selenium.WebDriver;
import pages.LoginPages;
import utils.DriverFactory;

import utils.ScreenshotUtils;
import utils.ExtentManager;

import com.WebTesting.ExcelReader;
import com.aventstack.extentreports.*;

public class LoginTests {

    WebDriver driver;
    ExtentReports extent;
    ExtentTest test;
    LoginPages login;

    @BeforeClass
    public void setUp() {
        // Initialize WebDriver
        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();

        // Initialize LoginPages
        login = new LoginPages(driver);

        // Initialize ExtentReports
        extent = ExtentManager.getInstance();
    }

    // DataProvider to fetch Excel data
    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return ExcelReader.getExcelData(
            "E:\\SA_seleniumWD\\vyankatesh_seleniumDemos\\capstoneproject\\TestData\\LData.xlsx",
            "Sheet1"
        );
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password, String expected) throws InterruptedException {
        test = extent.createTest("Login Test - " + username);

        // Open OrangeHRM login page
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        // Perform login
        login.setUsername(username);
        login.setPassword(password);
        login.clickLogin();

        // Wait for page to load
        Thread.sleep(2000);

        // Capture screenshot
        String screenshotPath = ScreenshotUtils.takeScreenshot(driver, "LoginAttempt_" + username);
        test.addScreenCaptureFromPath(screenshotPath);

        // Assertion based on expected result
        try {
            if (expected.equalsIgnoreCase("Pass")) {
                // Valid login
                Assert.assertTrue(login.isUserLoggedIn(), "User should be logged in");
                test.pass("Login Passed as expected");
                login.logout();
            } else {
                // Invalid login
                Assert.assertTrue(login.isLoginPageDisplayed(), "Login page should be displayed for invalid credentials");
                test.pass("Login Failed as expected");
            }
        } catch (Exception e) {
            test.fail("Test Failed: " + e.getMessage(), MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
            Assert.fail();
        }
    }

    @AfterClass
    public void tearDown() {
        // Close browser
        DriverFactory.quitDriver();

        // Generate Extent Report
        extent.flush();
    }
}
