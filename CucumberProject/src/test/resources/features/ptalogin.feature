Feature: Clicking login functionality for practice test automation page

  Scenario: Login the practic test automation page using parameters
    Given user launches the practic test automation url
    When user enters the username "<username>"
    And user enters the password "<password>"
    And user clicks the submit button
    Then user should be on loggedin page
    And user verify the login success message
    And user clicks the logout button
