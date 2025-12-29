package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Checkout_Page extends Base_Page{
	
	@FindBy(id="first-name")
	WebElement first_name_input;
	
	@FindBy(id="last-name")
	WebElement last_name_input;
	
	@FindBy(name="postalCode")
	WebElement postal_code_input;
	
	@FindBy(id="continue")
	WebElement continue_button;

	public Checkout_Page(WebDriver driver) {
		super(driver);
	}
	
	public void checkout_pg(String fname, String lname, String zip) {
		log.log("Entering First Name: " + fname);
		first_name_input.clear();
		waitForVisibility(first_name_input).sendKeys(fname);
        log.screenshot(driver);

        log.log("Entering Last Name: " + lname);
        last_name_input.clear();
        waitForVisibility(last_name_input).sendKeys(lname);
        log.screenshot(driver);

        log.log("Entering Zip Code: " + zip);
        postal_code_input.clear();
        waitForVisibility(postal_code_input).sendKeys(zip);
        log.screenshot(driver);

       
	}
	
	public void checkout_continue_button() {
		
        log.log("Click on Continue");
        waitForClickable(continue_button).click();
        log.screenshot(driver);
	}

}
