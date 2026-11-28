package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import utils.ApiSpecBuilder;
import utils.Payloads;
import utils.ReUsableMethods;
import utils.TestContext;

import static io.restassured.RestAssured.given;

public class LibrarySteps {

    private final TestContext context;

    public LibrarySteps(TestContext context) {
        this.context = context;
    }

    @Given("Add Book payload with isbn {string} and aisle {string}")
    public void prepareAddBookPayload(String isbn, String aisle) {
        String uniqueAisle = aisle + (System.currentTimeMillis() % 10000);
        context.requestBody = Payloads.addBook(isbn, uniqueAisle);
    }

    @When("user sends a POST request to add the book")
    public void addBook() {
        context.response = given()
                .spec(ApiSpecBuilder.librarySpec())
                .body(context.requestBody)
                .when()
                .post("Library/Addbook.php");
    }

    @Then("library response status code should be {int}")
    public void verifyLibraryStatus(int expectedCode) {
        Assert.assertEquals(context.response.getStatusCode(), expectedCode,
                "Response: " + context.response.asString());
    }

    @Then("book ID should be generated in the response")
    public void verifyBookId() {
        context.bookId = ReUsableMethods.getJsonValue(context.response, "ID");
        Assert.assertNotNull(context.bookId, "Book ID was not returned!");
    }

    @When("user deletes the created book by its ID")
    public void deleteBook() {
        context.response = given()
                .spec(ApiSpecBuilder.librarySpec())
                .body(Payloads.deleteBook(context.bookId))
                .when()
                .post("Library/DeleteBook.php");
    }
}