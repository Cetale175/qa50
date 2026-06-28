package org.example;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class GetTest extends BaseTest {

    @Test
    void getTest() {

        given()
                .queryParam("country", "Belarus")
                .queryParam("city", "Minsk")

                .when()
                .get("/get")

                .then()
                .statusCode(200)
                .body("args.country", equalTo("Belarus"))
                .body("args.city", equalTo("Minsk"));
    }
}