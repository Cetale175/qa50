package org.example;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class DeleteTest extends BaseTest {

    @Test
    void deleteTest() {

        given()
                .queryParam("id", "25")

                .when()
                .delete("/delete")

                .then()
                .statusCode(200)
                .body("args.id", equalTo("25"));
    }
}