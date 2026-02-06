package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) {
		super(driver);
		
	}

	// ================== Locators ==================

	//Account Registeration
	
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement registerNow;
		
    @FindBy(id = "customer.firstName")
    WebElement txtFirstName;

    @FindBy(id = "customer.lastName")
    WebElement txtLastName;

    @FindBy(id = "customer.address.street")
    WebElement txtAddress;

    @FindBy(id = "customer.address.city")
    WebElement txtCity;

    @FindBy(id = "customer.address.state")
    WebElement txtState;

    @FindBy(id = "customer.address.zipCode")
    WebElement txtZipCode;

    @FindBy(id = "customer.phoneNumber")
    WebElement txtPhoneNumber;

    @FindBy(id = "customer.ssn")
    WebElement txtSSN;

    @FindBy(id = "customer.username")
    WebElement txtUsername;

    @FindBy(id = "customer.password")
    WebElement txtPassword;

    @FindBy(id = "repeatedPassword")
    WebElement txtConfirmPassword;

    @FindBy(xpath = "//input[@value='Register']")
    WebElement btnRegister;
    
    @FindBy(xpath="//p[contains(text(),'Your account was created successfully. You are now')]")
    WebElement AccountCreationMessage;
    
    
    // Login
    
	
	@FindBy(xpath="//input[@name='username']") 
	WebElement username;
	
	@FindBy(xpath="//input[@name='password']") 
	WebElement password;
	
	@FindBy(xpath="//input[@value='Log In']")
	WebElement logInBtn;

    // ================== Action Methods ==================

    public void RegisterButton() {
    	registerNow.click();
    }
    
    
    public void setFirstName(String fname) {
        txtFirstName.sendKeys(fname);
    }

    public void setLastName(String lname) {
        txtLastName.sendKeys(lname);
    }

    public void setAddress(String address) {
        txtAddress.sendKeys(address);
    }

    public void setCity(String city) {
        txtCity.sendKeys(city);
    }

    public void setState(String state) {
        txtState.sendKeys(state);
    }

    public void setZipCode(String zip) {
        txtZipCode.sendKeys(zip);
    }

    public void setPhoneNumber(String phone) {
        txtPhoneNumber.sendKeys(phone);
    }

    public void setSSN(String ssn) {
        txtSSN.sendKeys(ssn);
    }

    public void setUsername(String uname) {
        txtUsername.sendKeys(uname);
    }

    public void setPassword(String pwd) {
        txtPassword.sendKeys(pwd);
    }

    public void setConfirmPassword(String cpwd) {
        txtConfirmPassword.sendKeys(cpwd);
    }

    public void clickRegister() {
        btnRegister.click();
    }

    public String getConfirmationMsg() {
		
		try {
			return (AccountCreationMessage.getText());
		} catch(Exception e) {
			return (e.getMessage());
		}
    }
	
	
    // Login Methods
    
    public void EnterUserName(String uname) {
    	username.sendKeys(uname);
    }
    
    public void EnterPassword(String pwd) {
    	password.sendKeys(pwd);
    }
    
    public void LoginButton() {
    	logInBtn.click();
    }
    
    
    
    
    
}
