package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountOverview extends BasePage {

	public AccountOverview(WebDriver driver) {
		super(driver);
	}
	
	// Elements
	
	
	@FindBy(xpath="//a[normalize-space()='Log Out']") 
	WebElement logOut;
	
	@FindBy(xpath="//h1[normalize-space()='Accounts Overview']")
	WebElement accountsOverview;
		

	
	
	// Methods
	
	
	
	public String getConfirmAccountLoggedIn() {
		
		try {
			return (accountsOverview.getText());
		} catch(Exception e) {
			return (e.getMessage());
		}
    }
	
	public void clickLogout() {
		logOut.click();
	}
	
}
