@regression @place
Feature: Google Maps Place API Validation

  Scenario: Add, update, verify, and delete a place end-to-end
    Given Add Place payload is prepared
    When user sends a "POST" request to "maps/api/place/add/json"
    Then response status code should be 200
    And response field "scope" should be "APP"
    And place_id is extracted from the response
    When user updates the place address to "Summer Walk, Africa"
    Then response status code should be 200
    And response field "msg" should be "Address successfully updated"
    When user fetches the place details using the saved place_id
    Then response status code should be 200
    And response field "address" should be "Summer Walk, Africa"
    When user deletes the saved place
    Then response status code should be 200
    And response field "status" should be "OK"