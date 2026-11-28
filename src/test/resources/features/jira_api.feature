@jira
Feature: Jira Issue Creation and Attachment Upload

  Scenario: Create a Bug issue in Jira and attach a screenshot
    Given Jira project key "AT2002" and bug summary "Website items are not working - automation"
    When user creates the Jira issue via API
    Then Jira response status code should be 201
    And Jira issue key is captured
    When user uploads attachment "testdata/sample.jpg" to the created Jira issue
    Then Jira response status code should be 200