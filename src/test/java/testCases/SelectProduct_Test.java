package testCases;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import pageObjects.SelectProduct_Page;


public class SelectProduct_Test extends Base_Test{
	
	SelectProduct_Page sp;
	
	@Test
	@Story("Select Product")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Opening product page and adding item to cart")
	public void select_product_home_pg() {
	
		sp=new SelectProduct_Page(driver);
		sp.select_product();
		
	}
	}


