package com.yash.rest;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UserGetTests extends BaseTest {

    @Test(priority = 1)
    public void getAllUsers() {
        Response response =
                given()
                .when()
                    .get("/users")
                .then()
                    .statusCode(200)
                    .extract()
                    .response();

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertNotNull(response.jsonPath().get("users"));
        Assert.assertTrue(response.jsonPath().getList("users").size() > 0);
    }

    @Test(priority = 2)
    public void getSingleUser() {
        Response response =
                given()
                .when()
                    .get("/users/1")
                .then()
                    .statusCode(200)
                    .extract()
                    .response();

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.jsonPath().getInt("id"), 1);
        Assert.assertNotNull(response.jsonPath().getString("firstName"));
        Assert.assertNotNull(response.jsonPath().getString("lastName"));
        Assert.assertNotNull(response.jsonPath().getString("email"));
    }

    @Test(priority = 3)
    public void getUserNotFound() {
        Response response =
                given()
                .when()
                    .get("/users/99999")
                .then()
                    .statusCode(404)
                    .extract()
                    .response();

        System.out.println(response.asPrettyString());
        Assert.assertEquals(response.statusCode(), 404);
    }

    @Test(priority = 4)
    public void verifyUserFields() {
        Response response =
                given()
                .when()
                    .get("/users/2")
                .then()
                    .statusCode(200)
                    .extract()
                    .response();

        Assert.assertNotNull(response.jsonPath().get("id"));
        Assert.assertNotNull(response.jsonPath().get("firstName"));
        Assert.assertNotNull(response.jsonPath().get("lastName"));
        Assert.assertNotNull(response.jsonPath().get("email"));
        Assert.assertNotNull(response.jsonPath().get("username"));
    }
}
