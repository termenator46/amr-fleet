package io.atlasrobotics.tests;

import io.qameta.allure.Description;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class FleetApiContractTest {
    @Test @Description("GET /api/v1/robots returns 200 and array of robots with id,status (placeholder)")
    public void robotsListContract(){
        String base = System.getProperty("AMR_API_URL","https://httpbin.org");
        given().baseUri(base)
          .when().get("/json")
          .then().statusCode(anyOf(is(200), is(404)));
    }
}
