@regression @courses
Feature: Mock Course Price JSON Parsing and Calculations

  Scenario: Verify course count, RPA copies, and total purchase amount
    Given the course price JSON payload is loaded
    Then total number of courses should be 3
    And the first course title should be "Selenium Python"
    And copies sold for course "RPA" should be 10
    And sum of all course prices multiplied by copies should equal dashboard purchaseAmount