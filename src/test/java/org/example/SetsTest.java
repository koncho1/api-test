package org.example;

import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class SetsTest extends BaseTest {

    //Checks if endpoint returns sets
    @Test
    void shouldReturnAllSets() {
        given()
                .when()
                .get("/sets")
                .then()
                .statusCode(200)
                .body("sets", not(empty()));
    }

    //Checks if endpoint returns set by a specific code
    @Test
    void shouldReturnSetByCode() {
        given()
                .pathParam("code", "KTK")
                .when()
                .get("/sets/{code}")
                .then()
                .statusCode(200)
                .body("set.code", equalTo("KTK"));
    }

    //Checks if the endpoint returns 404 for a non-existent set code
    @Test
    void shouldReturn404ForInvalidSet() {
        given()
                .pathParam("code", "XYZ123")
                .when()
                .get("/sets/{code}")
                .then()
                .statusCode(404);
    }

    //Checks if endpoint returns a booster pack of cards
    //As of 26.05 the endpoint returns http400
    @Test
    void shouldReturnBoosterForSet() {

        given()
                .pathParam("id", "KTK")
                .when()
                .get("/sets/{id}/booster")
                .then()
                .statusCode(200)
                .body("cards", not(empty()));
    }
}