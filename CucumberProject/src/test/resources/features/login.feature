Feature: Clicking login functionality for facebook page

Scenario: Login the facebook page
Given user launches the fb url
When user enters the username
And user enters the password
And user clicks the login button
Then user should be on facebook page