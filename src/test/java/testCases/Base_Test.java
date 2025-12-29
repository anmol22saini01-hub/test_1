package testCases;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;

import pageObjects.Base_Page;

public class Base_Test {
    public static WebDriver driver;
    protected Properties prop;
    Base_Page bp;

    @BeforeTest
    public void setup() throws Exception {

    	// ⭐ Start video recording BEFORE test begins
        VideoRecorder.startRecording();
    	
        bp = new Base_Page(driver);
    	driver=bp.setup_base();
    	prop = bp.prop;
    }

    @AfterTest
    public void exitdown() throws Exception {

        // ⭐ Stop video recording + Attach to Allure
        VideoRecorder.stopRecordingAndAttach();
        bp = new Base_Page(driver);
        bp.exitdown_base();
        prop = bp.prop;
    }

    @DataProvider(name = "checkoutData")
    public Object[][] checkoutData() {
        return new Object[][] {
        	{"Alex", "Miller", "00001"},
            {"123", "*&^", "Abc"},
            {"AA", "Mmm1", "GG"},
            {"@#$%", "Mi@", "00001"},
            {"aa", "*&^%$#", "00"},
            {" ", " ", " "},
            {"", "", ""},
            
        };
    }
    
}

