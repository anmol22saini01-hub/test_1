package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SelectProduct_Page extends Base_Page{
	
	@FindBy(xpath="//a[@id='item_5_title_link']")
	WebElement select_product;
	
	@FindBy(xpath="//button[@id='add-to-cart']")
	WebElement add_to_cart;
	

	public SelectProduct_Page(WebDriver driver) {
		super(driver);
		
	}
	
	public void select_product() {
		
		// Select "Sauce Labs Fleece Jacket"
		log.log("Opening product - Sauce Labs Fleece Jacket");
		waitForClickable(select_product).click();
		log.screenshot(driver);
		// Add to Cart
		log.log("Adding product to cart");
		waitForClickable(add_to_cart).click();
		log.screenshot(driver);
		
	}

}
