
Feature: stay signed in functionality

  Scenario: User selects Stay Signed In checkbox
    Given user is on the Yahoo login page
    When user enters username "shreya@gmail.com"
    And user selects the Stay Signed In checkbox
    And user clicks on Next button
    Then Stay Signed In option should be selected
