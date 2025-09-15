package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class AdminPage {
    private WebDriver driver;
    private WebDriverWait wait;
    
    // QUES 1: LEFT MENU VALIDATION
    private By leftMenuItems = By.xpath("//ul[@class='oxd-main-menu']/li/a/span");
    
    
    //  QUES 2: USERNAME SEARCH 
    private By usernameField = By.xpath("//label[text()='Username']/../following-sibling::div//input");
   
    
    // QUES 3: ROLE SEARCH 
    private By userRoleDropdown = By.xpath("(//div[contains(@class,'oxd-select-text')])[1]");
   
    
    //  QUES 4: STATUS SEARCH
    private By statusDropdown = By.xpath("(//div[contains(@class,'oxd-select-text')])[2]");
 
    
    //  COMMON LOCATORS 
    private By adminTab = By.xpath("//span[text()='Admin']");
    private By dropdownOptions = By.xpath("//div[@role='listbox']//span");
    private By searchButton = By.xpath("//button[text()=' Search ']");
    private By resetButton = By.xpath("//button[text()=' Reset ']");
    private By recordsFound = By.xpath("//div[contains(@class,'oxd-table-row')]");
    
    
    public AdminPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // QUES 1: LEFT MENU VALIDATION
    public int getLeftMenuCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(leftMenuItems));
        return driver.findElements(leftMenuItems).size();
    }

    public List<String> getLeftMenuNames() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(leftMenuItems));
        List<WebElement> elements = driver.findElements(leftMenuItems);
        List<String> names = new ArrayList<>();
        for (WebElement e : elements) {
            names.add(e.getText());
        }
        return names;
    }
    
    public void clickAdminTab() {
        WebElement adminTabElement = wait.until(ExpectedConditions.elementToBeClickable(adminTab));
        adminTabElement.click();
        waitForPageToLoad();
    }
  
    
    // QUES2: USERNAME SEARCH 
    public void searchByUsername(String username) {
        clickAdminTab();
        WebElement usernameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
        usernameInput.sendKeys(username);
        clickSearchButton();
        
        List<WebElement> records = driver.findElements(recordsFound);
        System.out.println("Total records found: " + records.size());
        
        driver.navigate().refresh();
        waitForPageToLoad();
    }
   
    
    //QUES 3: ROLE SEARCH 
    public void searchByRole(String role) {
        clickAdminTab();
        
        WebElement roleDropdown = wait.until(ExpectedConditions.elementToBeClickable(userRoleDropdown));
        roleDropdown.click();
        
        wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownOptions));
        List<WebElement> options = driver.findElements(dropdownOptions);
        
        for (WebElement option : options) {
            if (option.getText().equalsIgnoreCase(role)) {
                option.click();
                break;
            }
        }
        
        clickSearchButton();
        
        wait.until(ExpectedConditions.visibilityOfElementLocated(recordsFound));
        List<WebElement> records = driver.findElements(recordsFound);
        System.out.println("Search by role '" + role + "' completed. Records found: " + records.size());
        
        clickResetButton();
    }
 
    
    // QUES 4: STATUS SEARCH 
    public void searchByStatus(String status) {
        clickAdminTab();
        
        WebElement statusDropdownElement = wait.until(ExpectedConditions.elementToBeClickable(statusDropdown));
        statusDropdownElement.click();
        
        wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownOptions));
        List<WebElement> options = driver.findElements(dropdownOptions);
        
        for (WebElement option : options) {
            if (option.getText().equalsIgnoreCase(status)) {
                option.click();
                break;
            }
        }
        
        clickSearchButton();
        
        wait.until(ExpectedConditions.visibilityOfElementLocated(recordsFound));
        List<WebElement> records = driver.findElements(recordsFound);
        System.out.println("Search by status '" + status + "' completed. Records found: " + records.size());
        
        clickResetButton();
    }
    
    //  HELPER METHODS 
    private void clickSearchButton() {
        WebElement searchBtn = wait.until(ExpectedConditions.elementToBeClickable(searchButton));
        searchBtn.click();
        waitForResultsToLoad();
    }
    
    private void clickResetButton() {
        WebElement resetBtn = wait.until(ExpectedConditions.elementToBeClickable(resetButton));
        resetBtn.click();
        waitForPageToLoad();
    }
    
    private void waitForPageToLoad() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
    }
    
    private void waitForResultsToLoad() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(recordsFound));
    }
}