package com.lifeshield.pages;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import com.lifeshield.base.BasePage;

public class LoginPage extends BasePage
{
	@FindBy(xpath = "//button[text()='Insurance Advisor (IRDAI IC-38)']")
	private WebElement insuranceAdvisor;

	@FindBy(id = "login-email")
	private WebElement usernameTextbox;

	@FindBy(id = "login-pass")
	private WebElement passwordTextbox;

	@FindBy(xpath = "//button[text()='Sign In']")
	private WebElement signinButton;

	public LoginPage(WebDriver driver)
	{
		super(driver);
	}

	public void clickOninsuranceAdvisor()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(insuranceAdvisor));
			insuranceAdvisor.click();
		}
		catch (ElementClickInterceptedException e) 
		{
			js.executeScript("arguments[0].click()", insuranceAdvisor);
		}
	}

	public void loginInsuranceAdvisor()
	{
		wait.until(ExpectedConditions.visibilityOf(usernameTextbox));
		usernameTextbox.clear();
		usernameTextbox.sendKeys(properties.getProperty("username(InsuranceAdvisor)"));

		wait.until(ExpectedConditions.visibilityOf(passwordTextbox));
		passwordTextbox.clear();
		passwordTextbox.sendKeys(properties.getProperty("password(InsuranceAdvisor)"));

		try
		{
			wait.until(ExpectedConditions.visibilityOf(signinButton));
			signinButton.click();
		}
		catch (ElementClickInterceptedException e) 
		{
			js.executeScript("arguments[0].click()", signinButton);
		}
	}
}