package testCases;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import pageObjects.Finishpg_Page;


public class Finishpg_Test extends Base_Test{
	Finishpg_Page fp;
	
	@Test(priority=4,groups = "class_1")
	@Story("Finish Purchase")
    @Severity(SeverityLevel.MINOR)
    @Description("Completing the purchase")
	public void finish_pg_test() {
		fp= new Finishpg_Page(driver);
		fp.finish_order();
	}

}
