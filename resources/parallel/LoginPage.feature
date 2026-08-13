Feature: Login Page Functionality


Scenario: Login page Title
Given user is on login page
When user gets the title of the page
Then Page title should be "Account Login"

Scenario: Forgot password link
Given user is on login page
Then forgot password link is visible

Scenario: Login with valid credentials  
Given user is on login page
When user enters the username "priyanka26katkar@gmail.com"
And user enters the password "Galaxy@2026"
And user clicks on the login button
Then Page title should be "Account Login"