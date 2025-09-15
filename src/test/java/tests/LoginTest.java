package tests;

import org.testng.annotations.Test;

import base.Basetest;
import pages.LoginPage;


public class LoginTest extends Basetest
{
	 @Test
	    public void testValidLogin() {
		 LoginPage loginPage = new LoginPage(driver);
	        loginPage.login("Admin", "admin123");
	    }
}
