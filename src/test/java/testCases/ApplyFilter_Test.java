package testCases;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import pageObjects.ApplyFilter_Action_Page;
import pageObjects.ApplyFilter_Validation_Page;


public class ApplyFilter_Test extends Base_Test {

    ApplyFilter_Action_Page actionPage;
    ApplyFilter_Validation_Page validationPage;

    @Test
    @Story("User Checking filters")
    @Severity(SeverityLevel.NORMAL)
    @Description("Run and Validate Filter option in Home page")
    public void validateAllFilters() {
        actionPage = new ApplyFilter_Action_Page(driver);
        validationPage = new ApplyFilter_Validation_Page(driver);

        System.out.println("Fetching all filters from dropdown...");
        for (String filter : actionPage.getAllFilters()) {

            // Apply filter
            actionPage.applyFilter(filter);

            // Validate filter
            boolean isValid = validationPage.validateFilter(filter);

            // Console output
            if (isValid) {
                System.out.println("Filter '" + filter + "' applied and validated successfully ✅");
            } else {
                System.out.println("Filter '" + filter + "' validation FAILED ❌");
            }

            // Optional TestNG assertion
            Assert.assertTrue(isValid, "Filter validation failed for: " + filter);
        }
    }
}
