package com.lifeshield.base;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage 
{
	protected WebDriverWait wait;
	protected JavascriptExecutor js;
	public static WebDriver driver;
	protected FileInputStream fis;
	protected Properties properties;
	
	public BasePage()
	{
		try
		{
			properties=new Properties();
			fis = new FileInputStream("./src/main/resources/config.properties");
			properties.load(fis);
			fis.close();
		}
		catch (Exception e) 
		{
			throw new RuntimeException("Unable to load config.properties", e);
		}
	}
	
	public BasePage(WebDriver driver)
	{
		this();
		BasePage.driver=driver;
		wait=new WebDriverWait(driver, Duration.ofSeconds(5));
		js=(JavascriptExecutor)driver;
		PageFactory.initElements(driver, this);
	}
	
	public void selectVisibleTextFromDropdown(WebElement ele, String text)
	{
		Select select=new Select(ele);
		select.selectByVisibleText(text);
	}
	
	public WebElement getFirstSelectedOptionFromDropdown(WebElement ele)
	{
		Select select=new Select(ele);
		return select.getFirstSelectedOption();
	}
}