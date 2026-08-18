package com.yash.rest;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UserSearchTests extends BaseTest {

    @Test
    public void searchUsers() {

        Response response =
                given()
                    .queryParam("q", "John")
                .when()
                    .get("/users/search")
                .then()
                    .statusCode(200)
                    .extract()
                    .response();

        System.out.println(response.asPrettyString());

        Assert.assertNotNull(response.jsonPath().get("users"));
        Assert.assertTrue(response.jsonPath().getInt("total") >= 0);
    }

    @Test
    public void filterUsers() {

        Response response =
                given()
                    .queryParam("key", "hair.color")
                    .queryParam("value", "Brown")
                .when()
                    .get("/users/filter")
                .then()
                    .statusCode(200)
                    .extract()
                    .response();

        System.out.println(response.asPrettyString());

        Assert.assertNotNull(response.jsonPath().get("users"));
    }
}
