package org.example;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PostTest extends BaseTest {

    @Test
    void postTest() {

        String body = """
                {
                    "product":"Phone",
                    "price":1200
                }
                """;

        given()
                .contentType(ContentType.JSON)
                .body(body)

                .when()
                .post("/post")

                .then()
                .statusCode(200)
                .body("json.product", equalTo("Phone"))
                .body("json.price", equalTo(1200));
    }
}