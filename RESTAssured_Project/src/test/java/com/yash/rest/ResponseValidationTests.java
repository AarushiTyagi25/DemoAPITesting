package com.yash.rest;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class ResponseValidationTests extends BaseTest {

    @Test
    public void validateResponseHeaders() {

        Response response =
                given()
                .when()
                    .get("/users/1")
                .then()
                    .statusCode(200)
                    .extract()
                    .response();

        System.out.println("Content-Type: "
                + response.getHeader("Content-Type"));

        Assert.assertNotNull(response.getHeader("Content-Type"));
    }

    @Test
    public void validateResponseTime() {

        Response response =
                given()
                .when()
                    .get("/users/1")
                .then()
                    .statusCode(200)
                    .extract()
                    .response();

        System.out.println("Response Time: "
                + response.getTime() + " ms");

        Assert.assertTrue(response.getTime() < 5000);
    }

    @Test
    public void validateJsonStructure() {

        Response response =
                given()
                .when()
                    .get("/users/1")
                .then()
                    .statusCode(200)
                    .extract()
                    .response();

        Assert.assertTrue(response.jsonPath().getInt("id") > 0);
        Assert.assertFalse(
                response.jsonPath().getString("email").isEmpty()
        );
        Assert.assertFalse(
                response.jsonPath().getString("username").isEmpty()
        );
    }
}
