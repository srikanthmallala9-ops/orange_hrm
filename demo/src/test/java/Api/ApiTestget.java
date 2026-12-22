package Api;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.ITestResult;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterMethod;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
public class ApiTestget {
    String BaseApi = "https://petstore.swagger.io/v2";
    // Extent Reports objects
    ExtentReports extent;
    // Before Suite
    @BeforeSuite
    public void setupReport() {
        ExtentSparkReporter spark =
                new ExtentSparkReporter("ApiReport.html");
        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Project", "API Automation");
        extent.setSystemInfo("Tool", "Rest Assured");
        extent.setSystemInfo("Framework", "TestNG");
    }
    // GET DataProvider
    @DataProvider(name = "getData")
    public Object[][] getData() {
        return new Object[][] {
                { "/store/inventory", 200 }
        };
    }
    // GET Test
    @Test(dataProvider = "getData")
    public void getStoreInventory(String endpoint, int status) {
        ExtentTest test =
                extent.createTest("GET Store Inventory");
        Reporter.getCurrentTestResult()
                .setAttribute("extentTest", test);
        String Api = BaseApi + endpoint;
        test.info("Request Type: GET");
        test.info("Request URL: " + Api);
        Response response = RestAssured.given()
                .get(Api)
                .then()
                .extract()
                .response();
        test.info("Actual Status Code: " + response.statusCode());
        Assert.assertEquals(response.statusCode(), status);
    }
    // POST DataProvider
    @DataProvider(name = "postData")
    public Object[][] postData() {
        return new Object[][] {
                { 4, 30, 1, "placed", 200 },
                { 5, 20, 2, "placed", 200 }
        };
    }
    // POST Test
    @Test(dataProvider = "postData")
    public void postStoreInventory(int id, int petId,
            int quantity, String status,
            int expectedStatus) {
        ExtentTest test =
                extent.createTest("POST Store Order ID: " + id);
        Reporter.getCurrentTestResult()
                .setAttribute("extentTest", test);
        String Api = BaseApi + "/store/order";
        String body = "{"
                + "\"id\":" + id + ","
                + "\"petId\":" + petId + ","
                + "\"quantity\":" + quantity + ","
                + "\"status\":\"" + status + "\""
                + "}";
        test.info("Request Type: POST");
        test.info("Request URL: " + Api);
        test.info("Request Body: " + body);
        Response response = RestAssured.given()
                .contentType("application/json")
                .body(body)
                .post(Api)
                .then()
                .extract()
                .response();
        test.info("Actual Status Code: " + response.statusCode());
        Assert.assertEquals(response.statusCode(), expectedStatus);
    }
    // DELETE DataProvider
    @DataProvider(name = "deleteData")
    public Object[][] deleteData() {
        return new Object[][] {
                { 4, 200 },
                { 5, 200 }
        };
    }
    // DELETE Test
    @Test(dataProvider = "deleteData",
          dependsOnMethods = "postStoreInventory")
    public void deleteStoreInventory(int orderId, int expectedStatus) {
        ExtentTest test =
                extent.createTest("DELETE Store Order ID: " + orderId);
        Reporter.getCurrentTestResult()
                .setAttribute("extentTest", test);
        String Api = BaseApi + "/store/order/" + orderId;
        test.info("Request Type: DELETE");
        test.info("Request URL: " + Api);
        Response response = RestAssured.given()
                .delete(Api)
                .then()
                .extract()
                .response();
        test.info("Actual Status Code: " + response.statusCode());
        Assert.assertEquals(response.statusCode(), expectedStatus);
    }
    // Capture PASS / FAIL / SKIP
    @AfterMethod
    public void getResult(ITestResult result) {
        ExtentTest test =
                (ExtentTest) result.getAttribute("extentTest");
        if (test == null) {
            return;
        }
        if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test Passed Successfully");
        } else if (result.getStatus() == ITestResult.FAILURE) {
            test.fail(result.getThrowable());
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.skip("Test Skipped");
        }
    }
    // After Suite
    @AfterSuite
    public void flushReport() {
        extent.flush();
    }
}