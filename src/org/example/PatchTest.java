package org.example;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PatchTest extends BaseTest {

    @Test
    void patchTest() {

        String body = """
                {
                    "status":"Student"
                }
                """;

        given()
                .contentType(ContentType.JSON)
                .body(body)

                .when()
                .patch("/patch")

                .then()
                .statusCode(200)
                .body("json.status", equalTo("Student"));
    }
}