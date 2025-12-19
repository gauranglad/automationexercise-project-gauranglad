package com.automationexercise.testsuite;

import com.automationexercise.constants.EndPoints;
import com.automationexercise.testbase.TestBase;
import io.restassured.path.json.JsonPath;
import org.junit.Test;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class NagativeValidationBrands extends TestBase {

    @Test
    public void nagetiveValidataion() {
        String response = given()
                .when()
                .get(EndPoints.GET_ALL_BRAND)
                .then().log().all()
                .extract().asString();

        String jsonString = response.substring(response.indexOf("{"), response.lastIndexOf("}") + 1);
        JsonPath jsonPath = new JsonPath(jsonString);

        List<Map<String, Object>> brandsBefore = jsonPath.getList("products");

        given()
                .when()
                .put(EndPoints.GET_ALL_BRAND)
                .then().extract().asString();

        String AdfterResponse = given()
                .when()
                .get(EndPoints.GET_ALL_BRAND)
                .then().log().all()
                .extract().asString();

        String jsonStringNew = response.substring(AdfterResponse.indexOf("{"), response.lastIndexOf("}") + 1);
        JsonPath jsonPathNew = new JsonPath(jsonStringNew);
        List<Map<String, Object>> brandsAfter = jsonPathNew.getList("products");

// Validate full product list remains unchanged
        assertEquals(
                brandsAfter,
                brandsBefore,
                "Brand data was modified after invalid POST request"
        );
    }
}
