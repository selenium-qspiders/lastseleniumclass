package com.lifeshield.pages;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import com.lifeshield.base.BasePage;
import com.lifeshield.utilities.ExcelLibrary;

public class CustomerPage extends BasePage
{
	@FindBy(id = "c-fn")
	private WebElement firstname;
	
	@FindBy(id = "c-ln")
	private WebElement lastname;
	
	@FindBy(id = "c-dob")
	private WebElement dob;
	
	@FindBy(id = "c-gen")
	private WebElement gender;
	
	@FindBy(id = "c-mob")
	private WebElement mobileNumber;
	
	@FindBy(id = "c-mail")
	private WebElement emailAddress;
	
	@FindBy(id = "c-pan")
	private WebElement pan;
	
	@FindBy(id = "c-occ")
	private WebElement occupationRiskClass;
	
	@FindBy(id = "c-inc")
	private WebElement annualIncome;
	
	@FindBy(id = "c-addr")
	private WebElement residentialAddress;
	
	@FindBy(id = "c-submit-btn")
	private WebElement saveCustomer;
	
	public CustomerPage(WebDriver driver) throws FileNotFoundException
	{
		super(driver);
	}
	
	public void addCustomer() throws IOException
	{
		wait.until(ExpectedConditions.visibilityOf(firstname));
		firstname.sendKeys(ExcelLibrary.getStringDataFromCell("customer", 1, 0));
		
		wait.until(ExpectedConditions.visibilityOf(lastname));
		lastname.sendKeys(ExcelLibrary.getStringDataFromCell("customer", 1, 1));
		
		wait.until(ExpectedConditions.visibilityOf(dob));
		dob.sendKeys(ExcelLibrary.getStringDataFromCell("customer", 1, 2));
		
		wait.until(ExpectedConditions.visibilityOf(gender));
		selectVisibleTextFromDropdown(gender, ExcelLibrary.getStringDataFromCell("customer", 1, 3));
		
		wait.until(ExpectedConditions.visibilityOf(mobileNumber));
		mobileNumber.sendKeys(ExcelLibrary.getStringDataFromCell("customer", 1, 4));
		
		wait.until(ExpectedConditions.visibilityOf(emailAddress));
		emailAddress.sendKeys(ExcelLibrary.getStringDataFromCell("customer", 1, 5));
		
		wait.until(ExpectedConditions.visibilityOf(pan));
		pan.sendKeys(ExcelLibrary.getStringDataFromCell("customer", 1, 6));
		
		wait.until(ExpectedConditions.visibilityOf(occupationRiskClass));
		selectVisibleTextFromDropdown(occupationRiskClass, ExcelLibrary.getStringDataFromCell("customer", 1, 7));
		
		wait.until(ExpectedConditions.visibilityOf(annualIncome));
		annualIncome.sendKeys(ExcelLibrary.getStringDataFromCell("customer", 1, 8));
		
		wait.until(ExpectedConditions.visibilityOf(residentialAddress));
		residentialAddress.sendKeys(ExcelLibrary.getStringDataFromCell("customer", 1, 9));
		
		try
		{
			wait.until(ExpectedConditions.visibilityOf(saveCustomer));
			saveCustomer.click();
		}
		catch(ElementClickInterceptedException e)
		{
			js.executeScript("arguments[0].click()", saveCustomer);
		}
	}
}