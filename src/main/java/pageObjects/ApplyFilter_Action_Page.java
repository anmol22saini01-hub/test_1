package pageObjects;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class ApplyFilter_Action_Page extends Base_Page {

    @FindBy(className = "product_sort_container")
    WebElement filterDropdown;

    public ApplyFilter_Action_Page(WebDriver driver) {
        super(driver);
    }

    // Get all filter options
    public List<String> getAllFilters() {
        List<String> filters = new ArrayList<>();
        Select select = new Select(filterDropdown);
        for (WebElement option : select.getOptions()) {
            filters.add(option.getText());
        }
        return filters;
    }

    // Apply a single filter
    public void applyFilter(String filter) {
        new Select(filterDropdown).selectByVisibleText(filter);
    }
}
