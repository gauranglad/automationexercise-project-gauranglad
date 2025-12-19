package com.automationexercise.testsuite;

import com.automationexercise.constants.EndPoints;
import com.automationexercise.testbase.TestBase;
import io.restassured.path.json.JsonPath;
import org.junit.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.*;

public class GetAllBrandList extends TestBase {

    @Test
    public void validateBrandsResponse() {
        String response = given()
                .when()
                .get(EndPoints.GET_ALL_BRAND)
                .then().log().all()
                .extract().asString();

        String jsonString = response.substring(response.indexOf("{"), response.lastIndexOf("}") + 1);
        JsonPath jsonPath = new JsonPath(jsonString);

        // Validate response code
        assertEquals(200, jsonPath.getInt("responseCode"));

        // Validate brands array exists and is not empty
        List<Object> brands = jsonPath.getList("brands");
        assertNotNull("Brands array should not be null", brands);
        assertTrue("Brands array should not be empty", !brands.isEmpty());

        // Validate each brand has required fields
        for (int i = 0; i < brands.size(); i++) {
            assertNotNull("Brand id should not be null", jsonPath.get("brands[" + i + "].id"));
            assertNotNull("Brand name should not be null", jsonPath.get("brands[" + i + "].brand"));
        }

        // Product Object Validations (for each brand)
        for (int i = 0; i < brands.size(); i++) {
            assertTrue("Brand id should be number", jsonPath.get("brands[" + i + "].id") instanceof Number);
            assertTrue("Brands should be string", jsonPath.get("brands[" + i + "].brand") instanceof String);
        }
        System.out.println("Total brands found: " + brands.size());

        //No duplicate brand IDs
        List<Integer> brandsIds = jsonPath.getList("brands.id");
        Set<Integer> uniqueBrandsIds = new HashSet<>(brandsIds);

        assertEquals(
                "Duplicate brand IDs found!",
                brandsIds.size(),
                uniqueBrandsIds.size()
        );
    }
}
