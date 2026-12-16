Feature: Add and Verify Employee in PIM

  @pim @regression @recent
  Scenario Outline: Verify user can add a new employee and search them in Employee List
    Given user is logged in to OrangeHRM
    When user navigates to PIM Add Employee page
    And user creates a new employee with unique Employee Id and details:
      | firstName   | middleName   | lastName   |
      | <firstName> | <middleName> | <lastName> |
    Then a success toast message "Success" should be displayed
    When user navigates to PIM Employee List page
    And user searches for the newly created employee by saved Employee Id
    Then the employee record should appear in the search results table

    Examples:
      | firstName | middleName | lastName |
      | Aarav     | Kumar      | Sharma   |
      | Ananya    | Devi       | Nair     |