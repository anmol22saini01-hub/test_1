package pageObjects;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Base_Page {
	protected WebDriver driver;
	protected WebDriverWait wait;
	public Properties prop;
    protected Allure_Logger log;
    
    public Base_Page(WebDriver driver) {
		this.driver= driver;
		 this.wait = new WebDriverWait(driver, Duration.ofSeconds(40));
		this.log = new Allure_Logger();
		PageFactory.initElements(driver, this);
	}

    public WebDriver  setup_base() throws Exception {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");                 // incognito
        options.addArguments("--disable-notifications");     // block notifications
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        
//        String projectPath = System.getProperty("user.dir");
//        String configPath = projectPath + "/configuration/config.properties";
//        
//        FileInputStream file = new FileInputStream(configPath);
//        prop = new Properties();
//        prop.load(file);
//
//        driver.get(prop.getProperty("url"));
        driver.get("https://www.saucedemo.com/");
        return driver;
    }
    
    

    
    public void exitdown_base() throws Exception {

        // Close browser//        
    	if (driver != null) {
            driver.quit();
        }
    }
    
    protected WebElement waitForVisibility(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    protected WebElement waitForClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

}

