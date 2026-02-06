package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountOverview;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC_002_LoginAccount extends BaseClass {

	@Test(groups= {"Regression","Master"})
	public void verify_login() throws InterruptedException {
		
		HomePage hp = new HomePage(driver);
		
		
		hp.EnterUserName(p.getProperty("username"));
		hp.EnterPassword(p.getProperty("password"));
		hp.LoginButton();
		
		Thread.sleep(3000);
		
		AccountOverview Ao = new AccountOverview(driver);
		/*
		String confMsgLogin = hp.getConfirmationMsg();
		Assert.assertEquals(confMsgLogin, "Accounts Overview");
		*/
		Ao.clickLogout();
		
		
	}
	
	
}
