package org.example;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PutTest extends BaseTest {

    @Test
    void putTest() {

        String body = """
                {
                    "email":"user@test.com"
                }
                """;

        given()
                .contentType(ContentType.JSON)
                .body(body)

                .when()
                .put("/put")

                .then()
                .statusCode(200)
                .body("json.email", equalTo("user@test.com"));
    }
}