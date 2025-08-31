package com.gss;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class RestAssuredHelloworld {
    public static void main(String[] args) {
        //https://restful-booker.herokuapp.com/ping

        RestAssured.given()
                    .baseUri("https://restful-booker.herokuapp.com")
                    .basePath("/ping")
                .when()
                    .log().all().get()
                .then()
                .log().all().statusCode(201);

    }
}
