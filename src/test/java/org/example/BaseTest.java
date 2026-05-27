package org.example;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;

public abstract class BaseTest {
    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "https://api.magicthegathering.io/v1";
    }
}
