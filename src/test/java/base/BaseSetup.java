package base;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeSuite;

public class BaseSetup {

    protected static RequestSpecification requestSpec;

    @BeforeSuite(alwaysRun = true)
    public void setupEnvironment() {
        String baseUrl = "http://localhost:8000";
        requestSpec = new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setContentType(ContentType.JSON)
                .addHeader("Accept", "application/json")
                .addFilter(new RequestLoggingFilter())
                .addFilter(new ResponseLoggingFilter())
                // .addFilter(new AllureRestAssured()) // We will uncomment this in Phase 4 for reporting
                .build();

        RestAssured.requestSpecification = requestSpec;
    }
}
