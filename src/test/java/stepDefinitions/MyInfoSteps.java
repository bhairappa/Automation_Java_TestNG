package stepDefinitions;

import java.util.Map;

import org.testng.Assert;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.MyInfoPage;
import utilities.DriverFactory;

public class MyInfoSteps {

    private MyInfoPage myInfoPage;
    private Map<String, String> expectedData;

    private MyInfoPage getMyInfoPage() {
        if (myInfoPage == null) {
            myInfoPage = new MyInfoPage(DriverFactory.getDriver());
        }
        return myInfoPage;
    }

    @When("user navigates to My Info page")
    public void navigateToMyInfoPage() {
        getMyInfoPage().navigateToMyInfo();
    }

    @And("user updates Personal Details with:")
    public void updatePersonalDetails(DataTable dataTable) {
        expectedData = dataTable.asMaps(String.class, String.class).get(0);

        getMyInfoPage().enterFullName(
            expectedData.get("firstName"),
            expectedData.get("middleName"),
            expectedData.get("lastName")
        );
        getMyInfoPage().enterEmployeeId(expectedData.get("employeeId"));
        getMyInfoPage().selectNationality(expectedData.get("nationality"));
        getMyInfoPage().selectMaritalStatus(expectedData.get("maritalStatus"));
        getMyInfoPage().selectGender(expectedData.get("gender"));
    }

    @And("user clicks on Save button in Personal Details")
    public void clickSaveButtonInPersonalDetails() {
        getMyInfoPage().clickSave();
    }

    @Then("a success toast message {string} should be displayed")
    public void verifySuccessToastMessage(String expectedMessage) {
        String actualMessage = getMyInfoPage().getToastMessage();
        Assert.assertTrue(
            actualMessage.contains(expectedMessage),
            "Expected toast containing '" + expectedMessage + "' but found '" + actualMessage + "'"
        );
    }

    @And("after refreshing the page, the updated Personal Details should persist")
    public void verifyPersonalDetailsPersistAfterRefresh() {
        getMyInfoPage().refreshPage();

        Assert.assertEquals(getMyInfoPage().getFirstName(), expectedData.get("firstName"), "First Name mismatch");
        Assert.assertEquals(getMyInfoPage().getMiddleName(), expectedData.get("middleName"), "Middle Name mismatch");
        Assert.assertEquals(getMyInfoPage().getLastName(), expectedData.get("lastName"), "Last Name mismatch");
        Assert.assertEquals(getMyInfoPage().getEmployeeId(), expectedData.get("employeeId"), "Employee Id mismatch");
        Assert.assertEquals(getMyInfoPage().getSelectedNationality(), expectedData.get("nationality"), "Nationality mismatch");
        Assert.assertEquals(getMyInfoPage().getSelectedMaritalStatus(), expectedData.get("maritalStatus"), "Marital Status mismatch");
        Assert.assertTrue(getMyInfoPage().isGenderSelected(expectedData.get("gender")), "Gender radio selection mismatch");
    }
}