Feature: Dashboard content visible

  Scenario: Successful dashboard heading verification
    Given user is logged in to OrangeHRM
    Then Dashboard heading should be displayed
    And actual url should match the expected url
    And dashboard widgets are displayed
    And actual names should match the expected names in assign leave

@windowHandling @regression @recent @skip
  Scenario: Verify OrangeHRM external portal opens in a new tab and user can switch back to Dashboard
    Given user is logged in to OrangeHRM
    When User clicks on the "OrangeHRM, Inc" footer link
    Then A new browser tab should open with title containing "Human Resources Management Software"
    When User closes the child tab and switches back to the main Dashboard window
    Then User should still be on the OrangeHRM Dashboard page