package com.yash.rest;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://dummyjson.com";

        RestAssured.requestSpecification =
                RestAssured.given()
                        .header("Content-Type", "application/json")
                        .header("Accept", "application/json");
    }
}
