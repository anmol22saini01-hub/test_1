package testCases;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import pageObjects.Checkout_Page;


public class Checkout_Test extends Base_Test {
	Checkout_Page ckp;
	
	@Test(priority=0,dataProvider = "checkoutData")
    @Story("User Checkout")
    @Severity(SeverityLevel.NORMAL)
    @Description("Entering user checkout details using DataProvider")
    public void checkout_pg(String fname, String lname, String zip) {
		Allure.parameter("First Name", fname);
	    Allure.parameter("Last Name", lname);
	    Allure.parameter("Zip Code", zip);
		
		ckp= new Checkout_Page(driver);
		ckp.checkout_pg(fname, lname, zip);
	}
	
	@Test(priority=1)
    @Story("User Checkout Continue page")
    @Severity(SeverityLevel.NORMAL)
    @Description("Clicking on Continue in Checkout page")
	public void checkout_continuee_pg() {
				
		ckp= new Checkout_Page(driver);
		ckp.checkout_continue_button();
	}

}
