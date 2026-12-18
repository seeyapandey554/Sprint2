package com.Sprint2;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class BaseTest {
	 public static WebDriver driver; 
	 
	    @BeforeSuite 
	    public void setup() { 
	 
	        driver = new ChromeDriver(); 
	 
	        driver.manage().window().maximize(); 
	 
	        
	 
	        driver.get("file:///C:/Users/ASUS/OneDrive/Documents/Seeya/index.html"); 
	 
	    } 
	 
	    @AfterSuite 
	    public void tearDown() { 
	 
	        if (driver != null) { 
//	            driver.quit(); 
	        } 
	    }
}
