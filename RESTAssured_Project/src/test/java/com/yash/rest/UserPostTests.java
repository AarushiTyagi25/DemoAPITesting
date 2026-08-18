package com.yash.rest;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UserPostTests extends BaseTest {

    @Test
    public void createUser() {

        String requestBody =
                "{"
              + "\"firstName\":\"Aarushi\","
              + "\"lastName\":\"Tyagi\","
              + "\"age\":22"
              + "}";

        Response response =
                given()
                    .body(requestBody)
                .when()
                    .post("/users/add")
                .then()
                    .statusCode(201)
                    .extract()
                    .response();

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.jsonPath().getString("firstName"), "Aarushi");
        Assert.assertEquals(response.jsonPath().getString("lastName"), "Tyagi");
        Assert.assertNotNull(response.jsonPath().get("id"));
    }

    @Test
    public void createAnotherUser() {

        String requestBody =
                "{"
              + "\"firstName\":\"Rahul\","
              + "\"lastName\":\"Sharma\","
              + "\"age\":25"
              + "}";

        Response response =
                given()
                    .body(requestBody)
                .when()
                    .post("/users/add")
                .then()
                    .statusCode(201)
                    .extract()
                    .response();

        Assert.assertEquals(response.jsonPath().getString("firstName"), "Rahul");
        Assert.assertEquals(response.jsonPath().getString("lastName"), "Sharma");
    }
}
