Feature: Update Personal Details in My Info

  @myinfo @regression @recent
  Scenario Outline: Verify user can update and persist personal details
    Given user is logged in to OrangeHRM
    When user navigates to My Info page
    And user updates Personal Details with:
      | firstName   | middleName   | lastName   | employeeId   | nationality   | maritalStatus   | gender   |
      | <firstName> | <middleName> | <lastName> | <employeeId> | <nationality> | <maritalStatus> | <gender> |
    And user clicks on Save button in Personal Details
    Then a success toast message "Success" should be displayed
    And after refreshing the page, the updated Personal Details should persist

    Examples:
      | firstName | middleName | lastName | employeeId | nationality | maritalStatus | gender |
      | Zula      | Reagan     | Tillman  | QA17607098 | Indian      | Married       | Female |