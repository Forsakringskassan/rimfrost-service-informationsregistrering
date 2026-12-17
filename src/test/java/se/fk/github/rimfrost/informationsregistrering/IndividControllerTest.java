package se.fk.github.rimfrost.informationsregistrering;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static se.fk.github.rimfrost.informationsregistrering.TestData.INDIVID_ID;

import io.quarkus.test.junit.QuarkusTest;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@QuarkusTest
class IndividControllerTest
{
   @Test
   @DisplayName("GET individ returnerar individ som laddats från config.yaml")
   void getIndivid_returnsIndividFromConfig()
   {
      given().get("/individ/{id}", INDIVID_ID)
            .then().statusCode(200)
            .body("id", equalTo(INDIVID_ID.toString()))
            .body("fysiskPerson.pnr", equalTo("19900101-1234"))
            .body("fysiskPerson.fornamn", equalTo("Lisa"))
            .body("fysiskPerson.efternamn", equalTo("Tass"))
            .body("fysiskPerson.kon", equalTo("K"));
   }

   @Test
   @DisplayName("GET individ med okänt id ger 404")
   void getIndivid_returns404WhenIndividNotFound()
   {
      given().get("/individ/{id}", UUID.randomUUID())
            .then().statusCode(404);
   }
}
