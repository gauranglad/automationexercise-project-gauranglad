package com.automationexercise.testsuite;

import com.automationexercise.constants.EndPoints;
import com.automationexercise.testbase.TestBase;
import io.restassured.path.json.JsonPath;
import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class NagativeSearchValidation extends TestBase {

    @Test
    public void validateSearchResponse() {
        String response = given()
                .contentType("application/x-www-form-urlencoded")
                .when()
                .post(EndPoints.SEARCH_PRODUCT)
                .then().log().all()
                .extract().asString();

        String jsonString = response.substring(response.indexOf("{"), response.lastIndexOf("}") + 1);
        JsonPath jsonPath = new JsonPath(jsonString);
        System.out.println(jsonPath);

        // Validate response code
        assertEquals(400, jsonPath.getInt("responseCode"));

        assertEquals("Bad request, search_product parameter is missing in POST request.", jsonPath.get("message"));
    }


    @Test
    public void validateEmptySearchResponse() {
        String response = given()
                .contentType("application/x-www-form-urlencoded")
                .formParam("search_product", "")
                .when()
                .post(EndPoints.SEARCH_PRODUCT)
                .then().log().all()
                .extract().asString();

        String jsonString = response.substring(response.indexOf("{"), response.lastIndexOf("}") + 1);
        JsonPath jsonPath = new JsonPath(jsonString);
        System.out.println(jsonPath);

        // Validate response code
        assertEquals(200, jsonPath.getInt("responseCode"));

        if (jsonPath.getInt("responseCode") == 200) {
            assertTrue(
                    jsonPath.getList("products").isEmpty(),
                    "Products should be empty for empty search value"
            );
        }
    }
}
