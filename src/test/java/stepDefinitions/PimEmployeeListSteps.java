package stepDefinitions;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.testng.Assert;

import db.EmployeeQueries;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.PimEmployeeListPage;
//import utils.DriverFactory;

public class PimEmployeeListSteps {

    private final PimEmployeeListPage pimPage;

    public PimEmployeeListSteps() {
        this.pimPage = new PimEmployeeListPage(utilities.DriverFactory.getDriver());
    }

    @When("user navigates to PIM Employee List page")
    public void navigateToEmployeeList() {
        pimPage.navigateToEmployeeList();
    }

    @Then("all active employees from the database should be found across the paginated table")
    public void verifyDbEmployeesAcrossPaginatedTable() {
        List<Map<String,String>> dbEmployees = EmployeeQueries.getAllEmployees();
        Assert.assertFalse(dbEmployees.isEmpty(), "Database returned no employee records.");

        // Read UI table once across all pages instead of re-paginating per DB row
        List<Map<String,String>> uiEmployees = pimPage.getAllEmployeesAcrossPages();
        Assert.assertFalse(uiEmployees.isEmpty(), "UI Employee List table is empty.");

        List<String> missingEmployees = new ArrayList<>();

        for (Map<String, String> dbRow : dbEmployees) {
            String empId = dbRow.get("employee_id").trim();
            boolean found = uiEmployees.stream()
                .anyMatch(uiRow -> uiRow.getOrDefault("Id", "").trim().equalsIgnoreCase(empId));

            if (!found) {
                missingEmployees.add(empId);
            }
        }

        Assert.assertTrue(
            missingEmployees.isEmpty(),
            "Employees present in DB but missing in UI table: " + missingEmployees
        );
    }
}