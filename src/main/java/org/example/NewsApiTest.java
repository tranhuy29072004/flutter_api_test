package org.example;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class NewsApiTest {
    @BeforeAll
    public static void setup(){
        RestAssured.baseURI = "https://www.mmobomb.com/api1";
    }

    @Test
    public void TestAllNews(){
        Response res = RestAssured
                .given()
                .when()
                .get("/latestnews");
        res.then().statusCode(200);
    }
}
