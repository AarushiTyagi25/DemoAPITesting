package com.yash.rest;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UserPutTests extends BaseTest {

    @Test
    public void updateUserUsingPUT() {

        String body =
                "{"
              + "\"lastName\":\"UpdatedTyagi\""
              + "}";

        Response response =
                given()
                    .body(body)
                .when()
                    .put("/users/2")
                .then()
                    .statusCode(200)
                    .extract()
                    .response();

        System.out.println(response.asPrettyString());

        Assert.assertEquals(
                response.jsonPath().getString("lastName"),
                "UpdatedTyagi"
        );

        Assert.assertEquals(
                response.jsonPath().getInt("id"),
                2
        );
    }
}
