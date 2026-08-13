Feature: Accouts Page Functionality

  Background:
    Given User is logged in to Application
      | Username                   | Password    |
      | priyanka26katkar@gmail.com | Galaxy@2026 |

  Scenario: Accouts page Title
    Given user is on accounts page
    When user gets the title of the page
    Then Page title should be "My Account"

  Scenario: Account Section Count
    Given user is on login page
    Then user gets the account section details
      | My Account         |
      | Edit Account       |
      | Password           |
      | Address Book       |
      | Wish List          |
      | Order History      |
      | Downloads          |
      | Recurring payments |
      | Reward Points      |
      | Returns            |
      | Transaction        |
      | Newsletter         |
      | Logout             |
    And account section count should be 13
