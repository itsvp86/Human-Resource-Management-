package utils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory 
{
	 public static WebDriver driver;

	    // Initialize Chrome browser
	    public static void initDriver() {
	        // Automatically setup ChromeDriver
	        WebDriverManager.chromedriver().setup();

	        // Launch Chrome
	        driver = new ChromeDriver();

	        // Maximize window
	        driver.manage().window().maximize();
	    }

	    // Get current driver
	    public static WebDriver getDriver() {
	        return driver;
	    }

	    // Quit browser
	    public static void quitDriver() {
	        if (driver != null) {
	            driver.quit();
	            driver = null; // optional: clear reference
	        }
	    }

}
