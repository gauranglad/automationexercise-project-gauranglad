package com.automationexercise.testsuite;

import com.automationexercise.constants.EndPoints;
import com.automationexercise.testbase.TestBase;
import io.restassured.path.json.JsonPath;
import org.junit.Test;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class PostToAllProductList extends TestBase {

    @Test
    public void validateProductsResponse() {
        String response = given()
                .when()
                .post(EndPoints.GET_ALL_PRODUCT)
                .then().log().all()
                .extract().asString();

        String jsonString = response.substring(response.indexOf("{"), response.lastIndexOf("}") + 1);
        JsonPath jsonPath = new JsonPath(jsonString);

        List<Map<String, Object>> productsBefore =jsonPath.getList("products");
        System.out.println(productsBefore);

        //Status code should be 405 (Method Not Allowed)
        assertEquals(405, jsonPath.getInt("responseCode"));

        //Response body should contain responseCode
        assertNotNull("responseCode is missing", jsonPath.get("responseCode"));

        //Response body should contain message
        assertNotNull("message is missing", jsonPath.get("message"));

        //The message should clearly state that POST method is not supported
        assertEquals("This request method is not supported.", jsonPath.get("message"));
    }
}
