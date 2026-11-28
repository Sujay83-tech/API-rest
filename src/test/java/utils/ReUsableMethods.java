package utils;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class ReUsableMethods {

    public static JsonPath rawToJson(String response) {
        return new JsonPath(response);
    }

    public static String getJsonValue(Response response, String key) {
        return rawToJson(response.asString()).getString(key);
    }
}