package se.fk.github.rimfrost.informationsregistrering;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.empty;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.notNullValue;
import static se.fk.github.rimfrost.informationsregistrering.TestData.INFORMATIONSUTBYTESHANDELSE;
import static se.fk.github.rimfrost.informationsregistrering.TestData.INDIVID_ID;
import static se.fk.github.rimfrost.informationsregistrering.TestData.createInkomst;
import static se.fk.github.rimfrost.informationsregistrering.TestData.postInkomstBody;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@QuarkusTest
class InkomstControllerTest
{
   @ParameterizedTest
   @ValueSource(strings =
   {
         "KAPITAL", "NARINGSVERKSAMHET"
   })
   @DisplayName("POST inkomst skapar inkomst av angiven typ med id och version satta av tjänsten")
   void postInkomst_createsInkomstOfGivenTyp(String typ)
   {
      given().contentType(ContentType.JSON).body(postInkomstBody(typ))
            .post("/individ/{individId}/inkomst", INDIVID_ID)
            .then().statusCode(201)
            .body("typ", equalTo(typ))
            .body("id", notNullValue())
            .body("version", equalTo(1))
            .body("belopp", equalTo(1000.0f))
            .body("datum", equalTo("2026-01-15"))
            .body("from", equalTo("2026-01-01"))
            .body("tom", equalTo("2026-12-31"))
            .body("beskrivning", equalTo("ursprunglig"));
   }

   @Test
   @DisplayName("POST inkomst av typ TJANST skapar inkomst med tom lista av periodiseringar")
   void postInkomst_createsInkomstAvTjanstWithEmptyPeriodiseringar()
   {
      given().contentType(ContentType.JSON).body(postInkomstBody("TJANST"))
            .post("/individ/{individId}/inkomst", INDIVID_ID)
            .then().statusCode(201)
            .body("typ", equalTo("TJANST"))
            .body("periodiseringar", empty());
   }

   @Test
   @DisplayName("Skapad inkomst sparas på individen och syns vid GET individ")
   void postInkomst_persistsInkomstOnIndivid()
   {
      var inkomstId = createInkomst("KAPITAL");

      given().get("/individ/{id}", INDIVID_ID)
            .then().statusCode(200)
            .body("fysiskPerson.inkomster.id", hasItem(inkomstId));
   }

   @Test
   @DisplayName("POST inkomst för okänd individ ger 404")
   void postInkomst_returns404WhenIndividNotFound()
   {
      given().contentType(ContentType.JSON).body(postInkomstBody("KAPITAL"))
            .post("/individ/{individId}/inkomst", UUID.randomUUID())
            .then().statusCode(404);
   }

   @Test
   @DisplayName("POST inkomst utan obligatorisk informationsutbyteshandelse ger 400")
   void postInkomst_returns400WhenRequiredFieldMissing()
   {
      var body = """
            {
              "inkomst": { "typ": "KAPITAL", "belopp": 1.0, "datum": "2026-01-15", "from": "2026-01-01" }
            }
            """;

      given().contentType(ContentType.JSON).body(body)
            .post("/individ/{individId}/inkomst", INDIVID_ID)
            .then().statusCode(400);
   }

   @Test
   @DisplayName("POST inkomst med okänd typ (discriminator) ger 400")
   void postInkomst_returns400WhenTypIsUnknown()
   {
      given().contentType(ContentType.JSON).body(postInkomstBody("OKAND"))
            .post("/individ/{individId}/inkomst", INDIVID_ID)
            .then().statusCode(400);
   }

   @Test
   @DisplayName("PATCH inkomst uppdaterar endast medskickade fält")
   void patchInkomst_updatesOnlyProvidedFields()
   {
      var inkomstId = createInkomst("NARINGSVERKSAMHET");
      var body = """
            {
              "inkomst": { "belopp": 2500.0 },
              "informationsutbyteshandelse": %s
            }
            """.formatted(INFORMATIONSUTBYTESHANDELSE);

      given().contentType(ContentType.JSON).body(body)
            .patch("/individ/{individId}/inkomst/{inkomstId}", INDIVID_ID, inkomstId)
            .then().statusCode(200)
            .body("id", equalTo(inkomstId))
            .body("typ", equalTo("NARINGSVERKSAMHET"))
            .body("version", equalTo(2))
            .body("belopp", equalTo(2500.0f))
            .body("datum", equalTo("2026-01-15"))
            .body("from", equalTo("2026-01-01"))
            .body("tom", equalTo("2026-12-31"))
            .body("beskrivning", equalTo("ursprunglig"));
   }

   @Test
   @DisplayName("PATCH inkomst med okänt inkomstId ger 404")
   void patchInkomst_returns404WhenInkomstNotFound()
   {
      var body = """
            {
              "inkomst": { "belopp": 2500.0 },
              "informationsutbyteshandelse": %s
            }
            """.formatted(INFORMATIONSUTBYTESHANDELSE);

      given().contentType(ContentType.JSON).body(body)
            .patch("/individ/{individId}/inkomst/{inkomstId}", INDIVID_ID, UUID.randomUUID())
            .then().statusCode(404);
   }
}
