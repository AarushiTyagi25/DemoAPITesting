package com.yash.rest;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UserDeleteTests extends BaseTest {

    @Test
    public void deleteUser() {

        Response response =
                given()
                .when()
                    .delete("/users/1")
                .then()
                    .statusCode(200)
                    .extract()
                    .response();

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertTrue(response.jsonPath().getBoolean("isDeleted"));
        Assert.assertNotNull(response.jsonPath().getString("deletedOn"));
    }
}
