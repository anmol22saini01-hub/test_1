package testCases;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import pageObjects.Login_Page;


public class Login_Test extends Base_Test {

    Login_Page lp;

    @Test
    @Story("User Login")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Login to SauceDemo with valid credentials using Parameters")
    public void click_Login_link() {
        lp = new Login_Page(driver);
        lp.set_login_fields("standard_user", "secret_sauce");
    }
}
