package com.gss.ex_03_TestNG_AllureReport;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class APITesting_06 {

    String pincode;

    @Test
    public void tc1_pincode_valid() {
        pincode = "110048";

        RestAssured
                .given()
                .baseUri("http://api.zippopotam.us")
                .basePath("/IN/" + pincode)
                .when()
                .get()
                .then()
                .log().all().statusCode(200);

    }

    @Test
    public void tc2_pincode_invalid() {
        pincode = "@";

        RestAssured
                .given()
                .baseUri("http://api.zippopotam.us")
                .basePath("/IN/" + pincode)
                .when()
                .get()
                .then()
                .log().all().statusCode(200);
    }

    @Test
    public void tc3_pincode_invalid() {
        pincode = "110049";

        RestAssured
                .given()
                .baseUri("http://api.zippopotam.us")
                .basePath("/IN/" + pincode)
                .when()
                .get()
                .then()
                .log().all().statusCode(200);
    }
}
