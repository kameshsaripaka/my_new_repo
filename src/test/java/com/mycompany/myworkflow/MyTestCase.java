package com.mycompany.myworkflow;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MyTestCase
{
	WebDriver driver;
	
    @BeforeTest
    public void setUp()
    {
    	ChromeOptions options = new ChromeOptions();
    	options.addArguments("--headless=new");  //run chorme in headless mode
    	options.addArguments("--no-sandbox");   //run in a Docker environment
    	options.addArguments("--disable-dev-shm-usage");  //disable /dev/shm usage
    	driver = new ChromeDriver(options);
    	
    }
    
    @Test
    public void verifyPageTitle()
    {
    	String expectedTitle = "Google";
    	driver.get("https://www.google.com");
    	String actualTitle = driver.getTitle();
    	
    	System.out.println("New plan after the first review....");
    	
    	System.out.println("Actual Title was: " + actualTitle);
    	System.out.println("Expected Title is: " + expectedTitle);
    	
    	if(actualTitle.equals(expectedTitle))
		{
			System.out.println("Test Passed!");
		}
		else
		{
			System.out.println("Test Failed!");
		}
    }
    
    @AfterTest
    public void tearDown()
	{
		if(driver != null)
		{
			driver.quit();
		}
	}
}
