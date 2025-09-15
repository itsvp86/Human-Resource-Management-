package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class bluestacklogin {
  @Test
  public void tesl() 
  {
	  WebDriver driver=new ChromeDriver();
	  driver.get("https://bstackdemo.com/signin");
	  //driver.get("https://bstackdemo.com/checkout");
	driver.findElement(By.id("username")).click();
	  
//	  driver.findElement(By.xpath("(//*[name()='svg'])[2]")).click();
	   driver.findElement(By.xpath("//div[text()='demouser']")).click();
//	  
//	  //for select password
	  driver.findElement(By.xpath("(//*[name()='svg'])[3]")).click();
	  driver.findElement(By.xpath("//div[text()='testingisfun99']")).click();
//	  
	  driver.findElement(By.xpath("//button['login-btn']")).click();
//	  
//	  // for selecting p name
//	  driver.findElement(By.xpath("//p[text()='iPhone 12']"));
//	  
//	  //product price
//	  driver.findElement(By.xpath("//p[text()='$799']"));
	  
  
  
  
  
  
  }
}
