package se.fk.github.rimfrost.informationsregistrering;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.notNullValue;
import static se.fk.github.rimfrost.informationsregistrering.TestData.INFORMATIONSUTBYTESHANDELSE;
import static se.fk.github.rimfrost.informationsregistrering.TestData.INDIVID_ID;
import static se.fk.github.rimfrost.informationsregistrering.TestData.createInkomst;
import static se.fk.github.rimfrost.informationsregistrering.TestData.createPeriodisering;
import static se.fk.github.rimfrost.informationsregistrering.TestData.postPeriodiseringBody;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@QuarkusTest
class PeriodiseringControllerTest
{
   @Test
   @DisplayName("POST periodisering skapar periodisering med id och version och sparar den på inkomsten")
   void postPeriodisering_createsPeriodiseringOnInkomstAvTjanst()
   {
      var inkomstId = createInkomst("TJANST");

      var periodiseringId = given().contentType(ContentType.JSON).body(postPeriodiseringBody())
            .post("/individ/{individId}/inkomst/{inkomstId}/periodisering", INDIVID_ID, inkomstId)
            .then().statusCode(201)
            .body("id", notNullValue())
            .body("version", equalTo(1))
            .body("from", equalTo("2026-01-01"))
            .body("tom", equalTo("2026-01-31"))
            .body("summaForPeriod", equalTo(100.0f))
            .extract().<String> path("id");

      given().get("/individ/{id}", INDIVID_ID)
            .then().statusCode(200)
            .body("fysiskPerson.inkomster.find { it.id == '%s' }.periodiseringar.id".formatted(inkomstId),
                  hasItem(periodiseringId));
   }

   @Test
   @DisplayName("POST periodisering på inkomst som inte är av typen TJANST ger 400")
   void postPeriodisering_returns400WhenInkomstIsNotTjanst()
   {
      var inkomstId = createInkomst("KAPITAL");

      given().contentType(ContentType.JSON).body(postPeriodiseringBody())
            .post("/individ/{individId}/inkomst/{inkomstId}/periodisering", INDIVID_ID, inkomstId)
            .then().statusCode(400);
   }

   @Test
   @DisplayName("PATCH periodisering uppdaterar endast medskickade fält")
   void patchPeriodisering_updatesOnlyProvidedFields()
   {
      var inkomstId = createInkomst("TJANST");
      var periodiseringId = createPeriodisering(inkomstId);
      var body = """
            {
              "periodisering": { "summaForPeriod": 250.0 },
              "informationsutbyteshandelse": %s
            }
            """.formatted(INFORMATIONSUTBYTESHANDELSE);

      given().contentType(ContentType.JSON).body(body)
            .patch("/individ/{individId}/inkomst/{inkomstId}/periodisering/{periodiseringId}", INDIVID_ID, inkomstId,
                  periodiseringId)
            .then().statusCode(200)
            .body("id", equalTo(periodiseringId))
            .body("version", equalTo(2))
            .body("from", equalTo("2026-01-01"))
            .body("tom", equalTo("2026-01-31"))
            .body("summaForPeriod", equalTo(250.0f));
   }

   @Test
   @DisplayName("PATCH periodisering på inkomst som inte är av typen TJANST ger 400")
   void patchPeriodisering_returns400WhenInkomstIsNotTjanst()
   {
      var inkomstId = createInkomst("KAPITAL");
      var body = """
            {
              "periodisering": { "summaForPeriod": 250.0 },
              "informationsutbyteshandelse": %s
            }
            """.formatted(INFORMATIONSUTBYTESHANDELSE);

      given().contentType(ContentType.JSON).body(body)
            .patch("/individ/{individId}/inkomst/{inkomstId}/periodisering/{periodiseringId}", INDIVID_ID, inkomstId,
                  UUID.randomUUID())
            .then().statusCode(400);
   }

   @Test
   @DisplayName("PATCH periodisering med okänt periodiseringId ger 404")
   void patchPeriodisering_returns404WhenPeriodiseringNotFound()
   {
      var inkomstId = createInkomst("TJANST");
      var body = """
            {
              "periodisering": { "summaForPeriod": 250.0 },
              "informationsutbyteshandelse": %s
            }
            """.formatted(INFORMATIONSUTBYTESHANDELSE);

      given().contentType(ContentType.JSON).body(body)
            .patch("/individ/{individId}/inkomst/{inkomstId}/periodisering/{periodiseringId}", INDIVID_ID, inkomstId,
                  UUID.randomUUID())
            .then().statusCode(404);
   }
}
