package testCases;

import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import pageObjects.Cart_Page;


public class Cart_Test extends Base_Test{
	
	Cart_Page cp;
	
	@Test
    @Parameters({"username", "password"})
    @Story("User Login")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Login to SauceDemo with valid credentials using Parameters")
	
	public void click_Cart() {
		cp=new Cart_Page(driver);
		cp.cart_pg_icon();
		
	}

}
