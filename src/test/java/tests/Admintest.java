package tests;

import java.util.List;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import base.Basetest;
import pages.AdminPage;
import pages.LoginPage;

public class Admintest extends Basetest {
    private AdminPage adminPage;

    @BeforeMethod
    public void loginAndSetup() {
        // Login for all tests
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");
        adminPage = new AdminPage(driver);
    }

    //  QUES 1: LEFT MENU VALIDATION 
    @Test
    public void testLeftMenuCountAndClickAdmin() {
        int count = adminPage.getLeftMenuCount();
        System.out.println("Total left menu items: " + count);

        List<String> names = adminPage.getLeftMenuNames();
        System.out.println("Menu names: " + names);

        Assert.assertEquals(count, 12, "Left menu count should be 12");
        adminPage.clickAdminTab();
        System.out.println("Clicked on Admin tab successfully!");
    }
    // ====================================================================
    
    //  QUESTIO 2: USERNAME SEARCH 
    @Test
    public void testSearchByUsername() {
        adminPage.searchByUsername("Admin");
    }
    // ====================================================================
    
    //  QUES 3: ROLE SEARCH 
    @Test
    public void testSearchByRole() {
        adminPage.searchByRole("Admin");
    }
    // ====================================================================
    
    //  QUES 4: STATUS SEARCH 
    @Test
    public void testSearchByStatus() {
        adminPage.searchByStatus("Disabled"); // Testing Disabled status
    }
    
    @Test
    public void testSearchByEnabledStatus() {
        adminPage.searchByStatus("Enabled"); // Additional: Testing Enabled status
    }
    // ====================================================================
}