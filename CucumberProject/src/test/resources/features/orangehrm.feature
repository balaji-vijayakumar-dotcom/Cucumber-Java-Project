Feature: Clicking login functionality for orangeHRM page

  Background: 
    Given user launches the orangeHRM url

  @Outline
  Scenario: Login the orangeHRM page
    When user enter the username
    And user enter the password
    And user click the login button
    Then user should be on homepage page

  @Outline
  Scenario: Login the orangeHRM page using parameters
    When user enter the username "Admin"
    And user enter the password "admin123"
    And user click the login button
    Then user should be on homepage page

  Scenario Outline: Login the orangeHRM page using invalid credentials
    When user enter the username "<username>"
    And user enter the password "<password>"
    And user click the login button
    Then user should be on homepage page

    Examples: 
      | username      | password  |
      | laxminarayana | 123456789 |
      | tech123       | sdf1234   |
      | Admin         | admin123  |
