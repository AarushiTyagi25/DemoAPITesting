package com.yash.rest;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class PaginationTests extends BaseTest {

    @DataProvider(name = "paginationData")
    public Object[][] paginationData() {
        return new Object[][] {
                {5, 0},
                {5, 5},
                {10, 10}
        };
    }

    @Test(dataProvider = "paginationData")
    public void verifyPagination(int limit, int skip) {

        Response response =
                given()
                    .queryParam("limit", limit)
                    .queryParam("skip", skip)
                .when()
                    .get("/users")
                .then()
                    .statusCode(200)
                    .extract()
                    .response();

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.jsonPath().getInt("limit"), limit);
        Assert.assertEquals(response.jsonPath().getInt("skip"), skip);
        Assert.assertTrue(response.jsonPath().getList("users").size() > 0);
        Assert.assertTrue(response.jsonPath().getInt("total") > 0);
    }
}
