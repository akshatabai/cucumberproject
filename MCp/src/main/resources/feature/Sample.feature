Feature: process required to test login functinality

@first
Scenario:
   Given open browser
    When user click create account
    And user enter fullname
    And user enter email
    And user click check avaibility
    Then user validate message
    Then user close browser 