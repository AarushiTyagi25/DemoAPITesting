package com.yash.rest;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UserPatchTests extends BaseTest {

    @Test
    public void patchUserName() {

        String body =
                "{"
              + "\"firstName\":\"UpdatedName\""
              + "}";

        Response response =
                given()
                    .body(body)
                .when()
                    .patch("/users/2")
                .then()
                    .statusCode(200)
                    .extract()
                    .response();

        System.out.println(response.asPrettyString());

        Assert.assertEquals(
                response.jsonPath().getString("firstName"),
                "UpdatedName"
        );
    }

    @Test
    public void patchUserAge() {

        String body =
                "{"
              + "\"age\":30"
              + "}";

        Response response =
                given()
                    .body(body)
                .when()
                    .patch("/users/2")
                .then()
                    .statusCode(200)
                    .extract()
                    .response();

        Assert.assertEquals(response.jsonPath().getInt("age"), 30);
    }
}
