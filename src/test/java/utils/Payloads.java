package utils;

public class Payloads {

    public static String addPlace() {
        return """
                {
                  "location": {
                    "lat": -38.383494,
                    "lng": 33.427362
                  },
                  "accuracy": 90,
                  "name": "Blli ce",
                  "phone_number": "(+91) 999 893 3937",
                  "address": "29, side laydffdt, cohen 09",
                  "types": [
                    "shoe pork",
                    "ship"
                  ],
                  "website": "http://google.com",
                  "language": "Jp-IN"
                }
                """;
    }

    public static String updatePlace(String placeId, String newAddress) {
        return """
                {
                  "place_id": "%s",
                  "address": "%s",
                  "key": "qaclick123"
                }
                """.formatted(placeId, newAddress);
    }

    public static String deletePlace(String placeId) {
        return """
                {
                  "place_id": "%s"
                }
                """.formatted(placeId);
    }

    public static String coursePrice() {
        return """
                {
                  "dashboard": {
                    "purchaseAmount": 910,
                    "website": "rahulshettyacademy.com"
                  },
                  "courses": [
                    { "title": "Selenium Python", "price": 50, "copies": 6 },
                    { "title": "Cypress",         "price": 40, "copies": 4 },
                    { "title": "RPA",             "price": 45, "copies": 10 }
                  ]
                }
                """;
    }

    public static String addBook(String isbn, String aisle) {
        return """
                {
                  "name": "Learn Appium Automation with Java",
                  "isbn": "%s",
                  "aisle": "%s",
                  "author": "John Foe"
                }
                """.formatted(isbn, aisle);
    }

    public static String deleteBook(String bookId) {
        return """
                {
                  "ID": "%s"
                }
                """.formatted(bookId);
    }

    public static String createJiraBug(String projectKey, String summary) {
        return """
                {
                  "fields": {
                    "project": {
                      "key": "%s"
                    },
                    "summary": "%s",
                    "issuetype": {
                      "name": "Bug"
                    }
                  }
                }
                """.formatted(projectKey, summary);
    }
}