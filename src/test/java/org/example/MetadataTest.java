package org.example;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import java.util.List;

import static io.restassured.RestAssured.*;
import static org.junit.jupiter.api.Assertions.*;

public class MetadataTest extends BaseTest {

    //Checks if endpoint returns types mentioned in documentation
    @Test
    void shouldReturnTypes() {

        Response response =
                given()
                        .log().all()
                        .when()
                        .get("/types");


        List<String> actualTypes = response.jsonPath().getList("types");

        List<String> expectedTypes = List.of(
                "Artifact",
                "Conspiracy",
                "Creature",
                "Enchantment",
                "Instant",
                "Land",
                "Phenomenon",
                "Plane",
                "Planeswalker",
                "Scheme",
                "Sorcery",
                "Tribal",
                "Vanguard"
        );


        assertEquals(200, response.getStatusCode());
        assertTrue(actualTypes.containsAll(expectedTypes), "Brakuje wymaganych typów!");
    }

    //Checks if endpoint returns subtypes mentioned in documentation
    @Test
    void shouldReturnAllSubtypes() {

        Response response =
                given()
                        .log().all()
                        .when()
                        .get("/subtypes");

        List<String> actualSubtypes = response.jsonPath().getList("subtypes");

        List<String> expectedSubtypes = List.of(
                "Advisor",
                "Ajani",
                "Alara",
                "Ally",
                "Angel",
                "Antelope",
                "Ape",
                "Arcane"
        );

        assertEquals(200, response.getStatusCode());
        assertNotNull(actualSubtypes);


        assertTrue(actualSubtypes.containsAll(expectedSubtypes));
    }

    //Checks if endpoint returns supertypes mentioned in documentation
    @Test
    void shouldReturnSupertypes() {

        Response response =
                given()
                        .log().all()
                        .when()
                        .get("/supertypes");

        List<String> supertypes = response.jsonPath().getList("supertypes");


        assertEquals(200, response.getStatusCode());
        assertTrue(supertypes.containsAll(List.of(
                "Basic",
                "Legendary",
                "Snow",
                "World"
        )));
    }

    //Checks if endpoint returns formats mentioned in documentation
    @Test
    void shouldReturnAllFormats() {

        Response response =
                given()
                        .log().all()
                        .when()
                        .get("/formats");

        List<String> formats = response.jsonPath().getList("formats");

        List<String> expectedFormats = List.of(
                "Standard",
                "Modern",
                "Commander",
                "Legacy",
                "Vintage",
                "Pauper",
                "Oathbreaker"
        );


        assertEquals(200, response.getStatusCode());
        assertTrue(formats.containsAll(expectedFormats));
    }
}