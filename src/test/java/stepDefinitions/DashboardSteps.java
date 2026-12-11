package stepDefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.DashboardPage;
import utilities.DriverFactory;

public class DashboardSteps {

    private DashboardPage dashboardPage;

    private DashboardPage getDashboardPage() {
        if (dashboardPage == null) {
            dashboardPage = new DashboardPage(DriverFactory.getDriver());
        }
        return dashboardPage;
    }

    @Then("Dashboard heading should be displayed")
    public void verifyDashboardHeading() {
        Assert.assertTrue(getDashboardPage().isDashboardDisplayed(), "Dashboard heading is not displayed");
    }

    @Then("actual url should match the expected url")
    public void verifyDashboardUrl() {
        Assert.assertTrue(getDashboardPage().verifyDashboardUrl(), "Dashboard URL did not match expected path");
    }

    @Then("dashboard widgets are displayed")
    public void verifyDashboardWidgets() {
        Assert.assertTrue(getDashboardPage().isdashboardWidgetsDisplayed(), "One or more Dashboard widgets are missing");
    }

    @Then("actual names should match the expected names in assign leave")
    public void verifyAssignLeaveLabels() {
        getDashboardPage().clickAssignLeave();
        Assert.assertTrue(getDashboardPage().isAssignLeaveWidgetsDisplayed(), "Assign Leave labels did not match");
    }
    
    @When("User clicks on the {string} footer link")
    public void user_clicks_on_the_footer_link(String linkName) {
        getDashboardPage().clickOrangeHrmFooterLink();
    }

    @Then("A new browser tab should open with title containing {string}")
    public void a_new_browser_tab_should_open_with_title_containing(String expectedTitlePart) {
        String actualTitle = getDashboardPage().switchToExternalTabAndGetTitle();
        Assert.assertTrue(actualTitle.contains(expectedTitlePart),
                "Expected child tab title to contain: " + expectedTitlePart + " but found: " + actualTitle);
    }

    @When("User closes the child tab and switches back to the main Dashboard window")
    public void user_closes_the_child_tab_and_switches_back_to_the_main_dashboard_window() {
        getDashboardPage().returnToDashboardWindow();
    }

    @Then("User should still be on the OrangeHRM Dashboard page")
    public void user_should_still_be_on_the_orange_hrm_dashboard_page() {
        Assert.assertTrue(getDashboardPage().isDashboardDisplayed(), "Dashboard header should be visible after switching back");
    }
}