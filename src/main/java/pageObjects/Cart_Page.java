package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Cart_Page extends Base_Page{
	
	@FindBy(xpath="//a[@class='shopping_cart_link']")
	WebElement click_cart_icon;
	
	@FindBy(xpath="//button[@id='checkout']")
	WebElement click_checkout_button;

	public Cart_Page(WebDriver driver) {
		super(driver);
	
	}
	
	public void cart_pg_icon() {
		//Click on "Cart"
		log.log("Opening cart");
		waitForClickable(click_cart_icon).click();
		log.screenshot(driver);
		
		//Click on "Checkout"
		log.log("Clicking Checkout");
		waitForClickable(click_checkout_button).click();
		log.screenshot(driver);
		
	}

}
