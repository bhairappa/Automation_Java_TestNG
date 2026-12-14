package pages;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	import base.BasePage;

	public class MyInfoPage extends BasePage {

	    public MyInfoPage(WebDriver driver) {
	        super(driver);
	        PageFactory.initElements(driver, this);
	    }

	    // Dynamic locators
	    private final By formLoader = By.cssSelector(".oxd-form-loader");

	    // Left menu navigation
	    @FindBy(xpath = "//span[text()='My Info']")
	    private WebElement myInfoMenu;

	    // Personal Details header
	    @FindBy(xpath = "//h6[text()='Personal Details']")
	    private WebElement personalDetailsHeader;

	    // Text inputs
	    @FindBy(name = "firstName")
	    private WebElement firstNameInput;

	    @FindBy(name = "middleName")
	    private WebElement middleNameInput;

	    @FindBy(name = "lastName")
	    private WebElement lastNameInput;

	    @FindBy(xpath = "//label[text()='Employee Id']/following::input[1]")
	    private WebElement employeeIdInput;

	    // Custom OXD dropdowns
	    @FindBy(xpath = "//label[text()='Nationality']/following::div[contains(@class,'oxd-select-text')][1]")
	    private WebElement nationalityDropdown;

	    @FindBy(xpath = "//label[text()='Marital Status']/following::div[contains(@class,'oxd-select-text')][1]")
	    private WebElement maritalStatusDropdown;

	    // Save button (Personal Details section is the first Save button on the page)
	    @FindBy(xpath = "(//button[@type='submit'])[1]")
	    private WebElement saveButton;

	    // Success toast notification
	    @FindBy(css = ".oxd-toast-content-text")
	    private WebElement toastMessage;

	    public void navigateToMyInfo() {
	        click(myInfoMenu);
	        waitForFormReady();
	    }

	    public void waitForFormReady() {
	        isDisplayed(personalDetailsHeader);
	        waitForElementToDisappear(formLoader);
	    }

	    public void enterFullName(String firstName, String middleName, String lastName) {
	        enterText(firstNameInput, firstName);
	        enterText(middleNameInput, middleName);
	        enterText(lastNameInput, lastName);
	    }

	    public void enterEmployeeId(String employeeId) {
	        enterText(employeeIdInput, employeeId);
	    }

	    public void selectNationality(String nationality) {
	        selectOxdDropdownByText(nationalityDropdown, nationality);
	    }

	    public void selectMaritalStatus(String maritalStatus) {
	        selectOxdDropdownByText(maritalStatusDropdown, maritalStatus);
	    }

	    public void selectGender(String gender) {
	        By radioLocator = By.xpath(
	            "//label[normalize-space()='" + gender + "']//span[contains(@class,'oxd-radio-input')]"
	        );
	        click(radioLocator);
	    }

	    public void clickSave() {
	        waitForElementToDisappear(formLoader);
	        click(saveButton);
	    }

	    public String getToastMessage() {
	        return getText(toastMessage);
	    }

	    public void refreshPage() {
	        driver.navigate().refresh();
	        waitForFormReady();
	    }

	    // Verification getters
	    public String getFirstName() {
	        return getAttribute(firstNameInput, "value").trim();
	    }

	    public String getMiddleName() {
	        return getAttribute(middleNameInput, "value").trim();
	    }

	    public String getLastName() {
	        return getAttribute(lastNameInput, "value").trim();
	    }

	    public String getEmployeeId() {
	        return getAttribute(employeeIdInput, "value").trim();
	    }

	    public String getSelectedNationality() {
	        return getText(nationalityDropdown);
	    }

	    public String getSelectedMaritalStatus() {
	        return getText(maritalStatusDropdown);
	    }

	    public boolean isGenderSelected(String gender) {
	        String value = gender.equalsIgnoreCase("Male") ? "1" : "2";
	        By radioInput = By.xpath("//input[@type='radio' and @value='" + value + "']");
	        return driver.findElement(radioInput).isSelected();
	    }
	}

