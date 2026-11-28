package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import utils.Payloads;
import utils.ReUsableMethods;
import utils.TestContext;

public class CourseSteps {

    private final TestContext context;

    public CourseSteps(TestContext context) {
        this.context = context;
    }

    @Given("the course price JSON payload is loaded")
    public void loadCoursePayload() {
        context.jsonPath = ReUsableMethods.rawToJson(Payloads.coursePrice());
    }

    @Then("total number of courses should be {int}")
    public void verifyCourseCount(int expectedCount) {
        int actualCount = context.jsonPath.getInt("courses.size()");
        Assert.assertEquals(actualCount, expectedCount);
    }

    @Then("the first course title should be {string}")
    public void verifyFirstCourseTitle(String expectedTitle) {
        Assert.assertEquals(context.jsonPath.getString("courses[0].title"), expectedTitle);
    }

    @Then("copies sold for course {string} should be {int}")
    public void verifyCopiesForCourse(String targetTitle, int expectedCopies) {
        int count = context.jsonPath.getInt("courses.size()");
        Integer foundCopies = null;
        for (int i = 0; i < count; i++) {
            if (context.jsonPath.getString("courses[" + i + "].title").equalsIgnoreCase(targetTitle)) {
                foundCopies = context.jsonPath.getInt("courses[" + i + "].copies");
                break;
            }
        }
        Assert.assertNotNull(foundCopies, "Course not found: " + targetTitle);
        Assert.assertEquals(foundCopies.intValue(), expectedCopies);
    }

    @Then("sum of all course prices multiplied by copies should equal dashboard purchaseAmount")
    public void verifySumEqualsPurchaseAmount() {
        int count = context.jsonPath.getInt("courses.size()");
        int sum = 0;
        for (int i = 0; i < count; i++) {
            int price = context.jsonPath.getInt("courses[" + i + "].price");
            int copies = context.jsonPath.getInt("courses[" + i + "].copies");
            sum += price * copies;
        }
        int purchaseAmount = context.jsonPath.getInt("dashboard.purchaseAmount");
        Assert.assertEquals(sum, purchaseAmount);
    }
}