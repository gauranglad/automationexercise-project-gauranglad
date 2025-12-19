package com.automationexercise.testsuite;

import com.automationexercise.constants.EndPoints;
import com.automationexercise.testbase.TestBase;
import io.restassured.path.json.JsonPath;
import org.junit.Test;
import java.util.*;
import static io.restassured.RestAssured.given;
import static org.junit.Assert.*;

public class GetAllProductList extends TestBase {

    @Test
    public void validateProductsResponse() {
        String response = given()
                .when()
                .get(EndPoints.GET_ALL_PRODUCT)
                .then().log().all()
                .extract().asString();

        String jsonString = response.substring(response.indexOf("{"), response.lastIndexOf("}") + 1);
        JsonPath jsonPath = new JsonPath(jsonString);

        // Validate response code
        assertEquals(200, jsonPath.getInt("responseCode"));

        // Validate products array exists and is not empty
        List<Object> products = jsonPath.getList("products");
        assertNotNull("Products array should not be null", products);
        assertTrue("Products array should not be empty", !products.isEmpty());

        // Validate each product has required fields
        for (int i = 0; i < products.size(); i++) {
            assertNotNull("Product id should not be null", jsonPath.get("products[" + i + "].id"));
            assertNotNull("Product name should not be null", jsonPath.get("products[" + i + "].name"));
            assertNotNull("Product price should not be null", jsonPath.get("products[" + i + "].price"));
            assertNotNull("Product brand should not be null", jsonPath.get("products[" + i + "].brand"));
            assertNotNull("Product category should not be null", jsonPath.get("products[" + i + "].category"));
        }

        // Product Object Validations (for each product)
        for (int i = 0; i < products.size(); i++) {
            assertTrue("Product id should be number", jsonPath.get("products[" + i + "].id") instanceof Number);
            assertTrue("Product name should be string", jsonPath.get("products[" + i + "].name") instanceof String);
            assertTrue("Product price  should be string", jsonPath.get("products[" + i + "].price") instanceof String);
            assertTrue("Product brand should be string", jsonPath.get("products[" + i + "].brand") instanceof String);
            assertTrue("Product category should be map ", jsonPath.get("products[" + i + "].category") instanceof Map<?,?>);
        }
        System.out.println("Total products found: " + products.size());

        //No duplicate product IDs
        List<Integer> productIds = jsonPath.getList("products.id");
        Set<Integer> uniqueProductIds = new HashSet<>(productIds);

        assertEquals(
                "Duplicate product IDs found!",
                productIds.size(),
                uniqueProductIds.size()
        );
    }
}
