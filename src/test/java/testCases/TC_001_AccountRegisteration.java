package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import testBase.BaseClass;

public class TC_001_AccountRegisteration extends BaseClass{

	
	
	@Test(groups= {"Regression","Master"})
	public void verify_Account_registeration() throws InterruptedException {
		
		HomePage hp = new HomePage(driver);
		
		hp.RegisterButton();
		
		hp.setFirstName(randomeString().toUpperCase());
		hp.setLastName(randomeString().toUpperCase());
		
		hp.setAddress("C-262"+randomeString().toUpperCase());
		hp.setCity("Ajmer");
		
		hp.setState("Rajasthan");
		hp.setZipCode(randomeZipNumber());
		
		hp.setPhoneNumber(randomeNumber());
		hp.setSSN(randomeNumber());
		
		hp.setUsername(randomeString().toLowerCase());
		
		String password = randomAlphaNumeric();
		
		hp.setPassword(password);
		hp.setConfirmPassword(password);
		
		Thread.sleep(2000);
		
		hp.clickRegister();
		
		String confMsg = hp.getConfirmationMsg();
		Assert.assertEquals(confMsg, "Your account was created successfully. You are now logged in.");
		
		
		
	}
	
	
	
}
