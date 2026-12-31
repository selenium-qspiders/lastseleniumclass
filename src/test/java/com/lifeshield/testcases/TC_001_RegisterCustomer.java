package com.lifeshield.testcases;

import java.io.IOException;
import org.testng.annotations.Test;
import com.lifeshield.base.BaseTest;
import com.lifeshield.pages.CustomerPage;
import com.lifeshield.pages.LoginPage;

public class TC_001_RegisterCustomer extends BaseTest
{
	@Test(retryAnalyzer = com.lifeshield.utilities.RetryAnalyzer.class)
	public void loginInsuranceAdvisor()
	{
		LoginPage loginPage=new LoginPage(driver);
		loginPage.clickOninsuranceAdvisor();
		loginPage.loginInsuranceAdvisor();
	}
	
	@Test(dependsOnMethods = "loginInsuranceAdvisor", retryAnalyzer = com.lifeshield.utilities.RetryAnalyzer.class)
	public void registerCustomer() throws IOException
	{
		CustomerPage customerPage=new CustomerPage(driver);
		customerPage.addCustomer();
	}
}