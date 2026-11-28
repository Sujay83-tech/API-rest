@regression @library
Feature: Library API Book Management

  Scenario Outline: Add and clean up multiple books dynamically
    Given Add Book payload with isbn "<isbn>" and aisle "<aisle>"
    When user sends a POST request to add the book
    Then library response status code should be 200
    And book ID should be generated in the response
    When user deletes the created book by its ID
    Then library response status code should be 200

    Examples:
      | isbn   | aisle |
      | milio  | 674   |
      | fgdfgf | 43534 |
      | fdasd  | 343   |