package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Login_Page extends Base_Page{
//WebDriver driver;
	
	@FindBy(xpath="//input[@id='user-name']")
	WebElement Login_username;
	
	@FindBy(xpath="//input[@id='password']")
	WebElement Login_password;
	
	@FindBy(id="login-button")
	WebElement Login_button;
	

	public Login_Page(WebDriver driver) {
		super(driver);
	}
		 
	 
	 public void set_login_fields(String username, String password) {
		 	
		 	//Email
		 	log.log("Entering Username: " + username);
		 	waitForVisibility(Login_username).sendKeys(username);
		 	log.screenshot(driver);
		 	
		 	//Password
		 	log.log("Entering Password");
		 	waitForVisibility(Login_password).sendKeys(password);
		 	log.screenshot(driver);
		 	
		 	// Login button
		 	log.log("Click on Login");
		 	waitForClickable(Login_button).click();
		 	log.screenshot(driver);
		 	
		}

}
