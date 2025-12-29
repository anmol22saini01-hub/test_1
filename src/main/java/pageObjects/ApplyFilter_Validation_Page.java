package pageObjects;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ApplyFilter_Validation_Page extends Base_Page {

    @FindBy(className = "inventory_item_name")
    List<WebElement> names;

    @FindBy(className = "inventory_item_price")
    List<WebElement> prices;

    public ApplyFilter_Validation_Page(WebDriver driver) {
        super(driver);
    }


    	public boolean validateFilter(String filter) {

    		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
    	            By.className("inventory_item_name"), 0));

    	    if (filter.contains("Price")) {

    	        List<Double> pricesList = new ArrayList<>();
    	        for (WebElement price : prices) {
    	            pricesList.add(
    	                Double.parseDouble(price.getText().replace("$", "").trim())
    	            );
    	        }

    	        for (int i = 0; i < pricesList.size() - 1; i++) {

    	            if (filter.equals("Price (low to high)")) {
    	                if (pricesList.get(i) > pricesList.get(i + 1)) return false;
    	            }

    	            if (filter.equals("Price (high to low)")) {
    	                if (pricesList.get(i) < pricesList.get(i + 1)) return false;
    	            }
    	        }
    	        return true;

    	    } else {

    	        List<String> namesList = new ArrayList<>();
    	        for (WebElement name : names) {
    	            namesList.add(name.getText().trim().toLowerCase());
    	        }

    	        for (int i = 0; i < namesList.size() - 1; i++) {

    	            if (filter.equals("Name (A to Z)")) {
    	                if (namesList.get(i).compareTo(namesList.get(i + 1)) > 0) return false;
    	            }

    	            if (filter.equals("Name (Z to A)")) {
    	                if (namesList.get(i).compareTo(namesList.get(i + 1)) < 0) return false;
    	            }
    	        }
    	        return true;
    	    }
    	}
    }
