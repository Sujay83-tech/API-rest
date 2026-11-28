package utils;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class TestContext {
    public Response response;
    public String requestBody;
    public String placeId;
    public String bookId;
    public String issueKey;
    public JsonPath jsonPath;
}