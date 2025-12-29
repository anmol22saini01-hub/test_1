package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Finishpg_Page extends Base_Page{
	
	@FindBy(id="finish")
	WebElement finish_button;
	
	@FindBy(id="cancel")
	WebElement cancel_button;

	public Finishpg_Page(WebDriver driver) {
		super(driver);
	}
	
	public void finish_order() {
		log.log("Clicking Finish Button");
		waitForClickable(finish_button).click();
		log.screenshot(driver);
	}

}
