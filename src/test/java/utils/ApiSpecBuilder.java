package utils;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class ApiSpecBuilder {

    public static RequestSpecification placeSpec() {
        return new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com")
                .addQueryParam("key", "qaclick123")
                .setContentType(ContentType.JSON)
                .log(LogDetail.URI)
                .build();
    }

    public static RequestSpecification librarySpec() {
        return new RequestSpecBuilder()
                .setBaseUri("http://216.10.245.166")
                .setContentType(ContentType.JSON)
                .log(LogDetail.URI)
                .build();
    }

    public static RequestSpecification jiraSpec() {
        String baseUrl = System.getenv("JIRA_BASE_URL");
        if (baseUrl == null || baseUrl.isBlank()) {
            baseUrl = "https://sujaybiswas3102.atlassian.net";
        }
        return new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .log(LogDetail.URI)
                .build();
    }
}