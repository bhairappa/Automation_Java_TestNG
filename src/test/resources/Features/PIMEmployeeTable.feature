Feature: PIM Employee List Table Validation with Pagination and DB

  @pim @pagination @db
  Scenario: Verify employees from database are present across paginated PIM Employee List table
    Given user is logged in to OrangeHRM
    When user navigates to PIM Employee List page
    Then all active employees from the database should be found across the paginated table