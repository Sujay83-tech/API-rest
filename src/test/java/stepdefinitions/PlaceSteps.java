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

public class PlaceSteps {

    private final TestContext context;

    public PlaceSteps(TestContext context) {
        this.context = context;
    }

    @Given("Add Place payload is prepared")
    public void addPlacePayloadIsPrepared() {
        context.requestBody = Payloads.addPlace();
    }

    @When("user sends a {string} request to {string}")
    public void userSendsRequest(String method, String endpoint) {
        if ("POST".equalsIgnoreCase(method)) {
            context.response = given()
                    .spec(ApiSpecBuilder.placeSpec())
                    .body(context.requestBody)
                    .when()
                    .post(endpoint);
        }
    }

    @Then("response status code should be {int}")
    public void verifyStatusCode(int expectedCode) {
        Assert.assertEquals(context.response.getStatusCode(), expectedCode,
                "Unexpected status code. Body: " + context.response.asString());
    }

    @Then("response field {string} should be {string}")
    public void verifyResponseField(String field, String expectedValue) {
        String actualValue = ReUsableMethods.getJsonValue(context.response, field);
        Assert.assertEquals(actualValue, expectedValue);
    }

    @Then("place_id is extracted from the response")
    public void extractPlaceId() {
        context.placeId = ReUsableMethods.getJsonValue(context.response, "place_id");
        Assert.assertNotNull(context.placeId, "place_id was null!");
    }

    @When("user updates the place address to {string}")
    public void updatePlaceAddress(String newAddress) {
        context.response = given()
                .spec(ApiSpecBuilder.placeSpec())
                .body(Payloads.updatePlace(context.placeId, newAddress))
                .when()
                .put("maps/api/place/update/json");
    }

    @When("user fetches the place details using the saved place_id")
    public void getPlaceDetails() {
        context.response = given()
                .spec(ApiSpecBuilder.placeSpec())
                .queryParam("place_id", context.placeId)
                .when()
                .get("maps/api/place/get/json");
    }

    @When("user deletes the saved place")
    public void deleteSavedPlace() {
        context.response = given()
                .spec(ApiSpecBuilder.placeSpec())
                .body(Payloads.deletePlace(context.placeId))
                .when()
                .post("maps/api/place/delete/json");
    }
}