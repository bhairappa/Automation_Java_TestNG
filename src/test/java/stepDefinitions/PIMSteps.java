package stepDefinitions;

import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

import org.testng.Assert;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.PIMPage;
import utilities.DriverFactory;
import utilities.ScenarioContext;

public class PIMSteps {

    private PIMPage pimPage;

    private PIMPage getPimPage() {
        if (pimPage == null) {
            pimPage = new PIMPage(DriverFactory.getDriver());
        }
        return pimPage;
    }

    @When("user navigates to PIM Add Employee page")
    public void navigateToAddEmployeePage() {
        getPimPage().navigateToAddEmployee();
    }

    @And("user creates a new employee with unique Employee Id and details:")
    public void createNewEmployeeWithUniqueId(DataTable dataTable) {
        Map<String, String> row = dataTable.asMaps(String.class, String.class).get(0);

        String uniqueEmpId;
        do {
            uniqueEmpId = "EMP" + ThreadLocalRandom.current().nextInt(10000, 99999);
        } while (ScenarioContext.isEmployeeIdInUse(uniqueEmpId));

        String firstName = row.get("firstName");
        String middleName = row.get("middleName");
        String lastName = row.get("lastName");
        String fullName = firstName + " " + middleName + " " + lastName;

        ScenarioContext.registerCreatedEmployee(uniqueEmpId, fullName);
        ScenarioContext.set("empId", uniqueEmpId);
        ScenarioContext.set("firstAndMiddle", firstName + " " + middleName);
        ScenarioContext.set("lastName", lastName);

        getPimPage().fillEmployeeDetails(firstName, middleName, lastName, uniqueEmpId);
        getPimPage().clickSave();
    }

    @When("user navigates to PIM Employee List page")
    public void navigateToEmployeeListPage() {
        getPimPage().navigateToEmployeeList();
    }

    @And("user searches for the newly created employee by saved Employee Id")
    public void searchCreatedEmployeeById() {
        String savedEmpId = ScenarioContext.get("empId", String.class);
        getPimPage().searchByEmployeeId(savedEmpId);
    }

    @Then("the employee record should appear in the search results table")
    public void verifyEmployeeRecordInTable() {
        String savedEmpId = ScenarioContext.get("empId", String.class);
        String firstAndMiddle = ScenarioContext.get("firstAndMiddle", String.class);
        String lastName = ScenarioContext.get("lastName", String.class);

        boolean found = getPimPage().isEmployeePresentInResults(savedEmpId, firstAndMiddle, lastName);
        Assert.assertTrue(
            found,
            "Employee with ID " + savedEmpId + " (" + firstAndMiddle + " " + lastName + ") was not found in Employee List!"
        );
    }
}