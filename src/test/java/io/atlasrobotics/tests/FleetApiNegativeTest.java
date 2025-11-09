package io.atlasrobotics.tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;

public class FleetApiNegativeTest {
    @DataProvider
    public Object[][] codes(){
        return new Object[][]{{401},{403},{409},{422}};
    }
    @Test(dataProvider="codes")
    public void negativeStatuses(int code){
        String base = System.getProperty("AMR_API_URL","https://httpbin.org");
        given().baseUri(base)
          .when().get("/status/" + code)
          .then().statusCode(code);
    }
}
