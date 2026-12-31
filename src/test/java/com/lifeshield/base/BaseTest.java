package com.lifeshield.base;

import java.io.IOException;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest extends BasePage
{
	@BeforeClass
	public void setup() throws IOException
	{
		driver = new ChromeDriver();
		Reporter.log("execution happening in :" +properties.getProperty("browser"),true);
		Reporter.log("execution happening in :" +properties.getProperty("environment"),true);
		driver.manage().window().maximize();
		driver.get(properties.getProperty("url"));
	}
	
	@AfterClass
	public void teardown()
	{
//		driver.quit();
	}
}