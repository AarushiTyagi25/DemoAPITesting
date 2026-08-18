package com.yash.rest;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class APITest extends BaseTest {

    @Test
    public void simpleGetRequest() {
        given()
        .when()
            .get("/users/1")
        .then()
            .statusCode(200)
            .log().body();
    }
}
