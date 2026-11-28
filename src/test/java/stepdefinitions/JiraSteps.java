package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.ContentType;
import org.testng.Assert;
import utils.ApiSpecBuilder;
import utils.Payloads;
import utils.ReUsableMethods;
import utils.TestContext;

import java.io.File;
import java.net.URL;

import static io.restassured.RestAssured.given;

public class JiraSteps {

    private final TestContext context;

    public JiraSteps(TestContext context) {
        this.context = context;
    }

    private String getRequiredEnv(String key) {
        String val = System.getenv(key);
        Assert.assertNotNull(val, "Missing required environment variable: " + key);
        return val;
    }

    @Given("Jira project key {string} and bug summary {string}")
    public void prepareJiraBug(String projectKey, String summary) {
        context.requestBody = Payloads.createJiraBug(projectKey, summary);
    }

    @When("user creates the Jira issue via API")
    public void createJiraIssue() {
        context.response = given()
                .spec(ApiSpecBuilder.jiraSpec())
                .auth().preemptive().basic(getRequiredEnv("JIRA_EMAIL"), getRequiredEnv("JIRA_API_TOKEN"))
                .contentType(ContentType.JSON)
                .body(context.requestBody)
                .when()
                .post("rest/api/3/issue");
    }

    @Then("Jira response status code should be {int}")
    public void verifyJiraStatus(int expectedCode) {
        Assert.assertEquals(context.response.getStatusCode(), expectedCode,
                "Response: " + context.response.asString());
    }

    @Then("Jira issue key is captured")
    public void captureIssueKey() {
        context.issueKey = ReUsableMethods.getJsonValue(context.response, "key");
        Assert.assertNotNull(context.issueKey, "Jira issue key was null!");
    }

    @When("user uploads attachment {string} to the created Jira issue")
    public void uploadAttachment(String resourcePath) throws Exception {
        URL fileUrl = getClass().getClassLoader().getResource(resourcePath);
        Assert.assertNotNull(fileUrl, "Test attachment missing in src/test/resources/" + resourcePath);
        File attachment = new File(fileUrl.toURI());

        context.response = given()
                .spec(ApiSpecBuilder.jiraSpec())
                .auth().preemptive().basic(getRequiredEnv("JIRA_EMAIL"), getRequiredEnv("JIRA_API_TOKEN"))
                .pathParam("key", context.issueKey)
                .header("X-Atlassian-Token", "no-check")
                .multiPart("file", attachment)
                .when()
                .post("rest/api/3/issue/{key}/attachments");
    }
}