package org.example;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class CardsTest extends BaseTest {


    //Checks if list of returned cards is not empty
    @Test
    void shouldReturnAllCards() {

        Response response =
                given()
                        .log().all()
                        .when()
                        .get("/cards");


        response.then()
                .log().ifValidationFails()
                .statusCode(200)
                .body("cards", not(empty()));
    }


    //Checks if the endpoint returns cards filtered by param name
    @Test
    void shouldFilterCardsByName() {

        Response response =
                given()
                        .log().all()
                        .param("name", "Black Lotus")
                        .when()
                        .get("/cards");


        response.then()
                .log().ifValidationFails()
                .statusCode(200)
                .body("cards.name", hasItem("Black Lotus"));
    }

    //Checks if endpoint returns empty list for a non-existent filter
    @Test
    void shouldReturnEmptyListOfCards() {

        Response response =
                given()
                        .log().all()
                        .param("name", "ABCD")
                        .when()
                        .get("/cards");


        response.then()
                .log().ifValidationFails()
                .statusCode(200)
                .body("cards", empty());
    }

    //Checks if endpoint returns card with specific id
    @Test
    void shouldReturnCardById() {

        Response response =
                given()
                        .log().all()
                        .pathParam("id", "1")
                        .when()
                        .get("/cards/{id}");


        response.then()
                .log().ifValidationFails()
                .statusCode(200)
                .body("card.multiverseid", equalTo("1"));
    }

    //Checks if endpoint returns 404 for non-existent id card
    @Test
    void shouldReturn404ForInvalidCardId() {

        Response response =
                given()
                        .log().all()
                        .pathParam("id", "invalid-id")
                        .when()
                        .get("/cards/{id}");


        response.then()
                .log().ifValidationFails()
                .statusCode(404);
    }

    //Checks if its possible to find a card by a name using a different language
    @Test
    void shouldFindCardByForeignNameSpanish() {

        given()
                .log().all()
                .param("name", "Arcángel Avacyn")
                .param("language", "spanish")
                .when()
                .get("/cards")
                .then()
                .statusCode(200)
                .body("cards", not(empty()))
                .body("cards.name", hasItem(containsString("Archangel Avacyn")));
    }
}