package com.automationexercise.testbase;

import io.restassured.RestAssured;
import org.junit.BeforeClass;

public class TestBase {

    @BeforeClass
    public static void setUp() {
        RestAssured.baseURI="https://automationexercise.com/api";
    }
}