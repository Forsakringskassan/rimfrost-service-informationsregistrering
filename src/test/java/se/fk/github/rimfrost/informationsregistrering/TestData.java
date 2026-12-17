package se.fk.github.rimfrost.informationsregistrering;

import static io.restassured.RestAssured.given;

import io.restassured.http.ContentType;
import java.util.UUID;

final class TestData
{
   static final UUID INDIVID_ID = UUID.fromString("bb127760-5aa8-4f64-9414-e05bc4cce2b8");

   static final String INFORMATIONSUTBYTESHANDELSE = """
         {
           "id": "046b6c7f-0b8a-43b9-b35d-6489e6daee91",
           "handelsedatum": "2026-01-23T04:56:07.000+00:00",
           "handelsestatus": "046b6c7f-0b8a-43b9-b35d-6489e6daee91",
           "mottagare": "046b6c7f-0b8a-43b9-b35d-6489e6daee91",
           "externreferensId": "046b6c7f-0b8a-43b9-b35d-6489e6daee91",
           "uppgiftslamnandeTypId": "046b6c7f-0b8a-43b9-b35d-6489e6daee91",
           "kanaltypId": "046b6c7f-0b8a-43b9-b35d-6489e6daee91",
           "orsak": "test"
         }
         """;

   private TestData()
   {
   }

   static String postInkomstBody(String typ)
   {
      return """
            {
              "inkomst": {
                "typ": "%s",
                "belopp": 1000.0,
                "datum": "2026-01-15",
                "from": "2026-01-01",
                "tom": "2026-12-31",
                "beskrivning": "ursprunglig"
              },
              "informationsutbyteshandelse": %s
            }
            """.formatted(typ, INFORMATIONSUTBYTESHANDELSE);
   }

   static String postPeriodiseringBody()
   {
      return """
            {
              "periodisering": { "from": "2026-01-01", "tom": "2026-01-31", "summaForPeriod": 100.0 },
              "informationsutbyteshandelse": %s
            }
            """.formatted(INFORMATIONSUTBYTESHANDELSE);
   }

   static String createInkomst(String typ)
   {
      return given().contentType(ContentType.JSON).body(postInkomstBody(typ))
            .post("/individ/{individId}/inkomst", INDIVID_ID)
            .then().statusCode(201)
            .extract().path("id");
   }

   static String createPeriodisering(String inkomstId)
   {
      return given().contentType(ContentType.JSON).body(postPeriodiseringBody())
            .post("/individ/{individId}/inkomst/{inkomstId}/periodisering", INDIVID_ID, inkomstId)
            .then().statusCode(201)
            .extract().path("id");
   }
}
