package pages;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import base.BasePage;

public class PimEmployeeListPage extends BasePage {

    // Navigation
    private final By pimMenu = By.xpath("//span[text()='PIM']");
    private final By employeeListTab = By.xpath("//a[normalize-space()='Employee List']");

    // OrangeHRM OXD Table locators (div-based equivalent of th / tr / td)
    private final By tableHeaders = By.cssSelector(".oxd-table-header .oxd-table-header-cell");
    private final By tableRows = By.cssSelector(".oxd-table-body .oxd-table-card .oxd-table-row");
    private final By tableCells = By.cssSelector(".oxd-table-cell");

    // Loader & Pagination
    private final By loadingSpinner = By.cssSelector(".oxd-loading-spinner");
    private final By nextPageButton = By.xpath("//button[contains(@class,'oxd-pagination-page-item--previous-next')]//i[contains(@class,'bi-chevron-right')]/parent::button");

    public PimEmployeeListPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToEmployeeList() {
        click(pimMenu);
        click(employeeListTab);
        waitForUrlContains("pim/viewEmployeeList");
        waitForElementToDisappear(loadingSpinner);
    }

    /**
     * Reads all rows across every pagination page into a single List>
     */
    public List<Map<String,String>> getAllEmployeesAcrossPages() {
        List<Map<String,String>> allRows = new ArrayList<>();

        while (true) {
            waitForElementToDisappear(loadingSpinner);
            allRows.addAll(getTableData(tableHeaders, tableRows, tableCells));

            if (isNextPageAvailable()) {
                scrollToBottom();
                click(nextPageButton);
                waitForElementToDisappear(loadingSpinner);
            } else {
                break;
            }
        }
        return allRows;
    }

    /**
     * Stops early as soon as a specific Employee ID is found across pages
     */
    public Map<String, String> findEmployeeAcrossPages(String employeeId) {
        while (true) {
            waitForElementToDisappear(loadingSpinner);
            List<Map<String,String>> pageRows = getTableData(tableHeaders, tableRows, tableCells);

            for (Map<String, String> row : pageRows) {
                String uiId = row.getOrDefault("Id", "").trim();
                if (uiId.equalsIgnoreCase(employeeId)) {
                    return row;
                }
            }

            if (isNextPageAvailable()) {
                scrollToBottom();
                click(nextPageButton);
                waitForElementToDisappear(loadingSpinner);
            } else {
                break;
            }
        }
        return null;
    }

    private boolean isNextPageAvailable() {
        List<WebElement> nextButtons = driver.findElements(nextPageButton);
        return !nextButtons.isEmpty() && nextButtons.get(0).isEnabled();
    }
}