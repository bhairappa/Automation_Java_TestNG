package pages;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;

public class PIMPage extends BasePage {

    public PIMPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[text()='PIM']")
    private WebElement pimMenu;

    @FindBy(xpath = "//a[text()='Add Employee']")
    private WebElement addEmployeeTab;

    @FindBy(xpath = "//a[text()='Employee List']")
    private WebElement employeeListTab;

    @FindBy(name = "firstName")
    private WebElement firstNameInput;

    @FindBy(name = "middleName")
    private WebElement middleNameInput;

    @FindBy(name = "lastName")
    private WebElement lastNameInput;

    @FindBy(xpath = "//label[text()='Employee Id']/following::input[1]")
    private WebElement employeeIdInput;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement saveButton;

    @FindBy(xpath = "//label[text()='Employee Id']/following::input[1]")
    private WebElement searchEmployeeIdInput;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement searchButton;

    @FindBy(css = ".oxd-toast-content-text")
    private WebElement toastMessage;

    private By formLoader = By.cssSelector(".oxd-form-loader");
    private By tableHeaders = By.cssSelector(".oxd-table-header .oxd-table-header-cell");
    private By tableRows = By.cssSelector(".oxd-table-body .oxd-table-row");
    private By tableCells = By.cssSelector(".oxd-table-cell");

    public void navigateToAddEmployee() {
        click(pimMenu);
        click(addEmployeeTab);
        isDisplayed(firstNameInput);
        waitForElementToDisappear(formLoader);
    }

    public void fillEmployeeDetails(String firstName, String middleName, String lastName, String empId) {
        enterText(firstNameInput, firstName);
        enterText(middleNameInput, middleName);
        enterText(lastNameInput, lastName);
        enterText(employeeIdInput, empId);
    }

    public void clickSave() {
        waitForElementToDisappear(formLoader);
        click(saveButton);
    }

    public String getToastMessage() {
        return getText(toastMessage);
    }

    public void navigateToEmployeeList() {
        click(employeeListTab);
        isDisplayed(searchEmployeeIdInput);
        waitForElementToDisappear(formLoader);
    }

    public void searchByEmployeeId(String empId) {
        enterText(searchEmployeeIdInput, empId);
        click(searchButton);
        waitForElementToDisappear(formLoader);
    }

    public boolean isEmployeePresentInResults(String empId, String firstAndMiddleName, String lastName) {
        List<Map<String, String>> rows = getTableData(tableHeaders, tableRows, tableCells);
        return rows.stream().anyMatch(row ->
            empId.equals(row.get("Id"))
                && firstAndMiddleName.equals(row.get("First (& Middle) Name"))
                && lastName.equals(row.get("Last Name"))
        );
    }
}