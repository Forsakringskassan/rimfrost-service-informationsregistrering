# rimfrost-service-informationsregistrering

> **Mock-tjänst** — Avsedd endast för test- och demomiljöer.
> Objekt skapade via api anropa lagras enbart i minnet och försvinner vid omstart.

Quarkus-tjänst som tillhandahåller funktionalitet för att skapa och uppdatera individ-relaterad information vid ett informationsutbyte.

## Aktörer

| Aktör | Roll |
|---|---|
| `rimfrost-service-informationsutbyte` | Hanterar förändringar av inkomst, periodiseringar, mm. för ett givet individ id|

## REST API

| Metod | Sökväg | Beskrivning |
|---|---|---|
| `GET` | `/individ/{id}` | Hämta information om angiven individ |
| `POST` | `/individ/{individId}/inkomst` | Skapa en ny inkomst för angiven individ |
| `PATCH` | `/individ/{individId}/inkomst/{inkomstId}` | Uppdatera information om angiven inkomst |
| `POST` | `/individ/{individId}/inkomst/{inkomstId}/periodisering` | Skapa en ny periodisering för angiven inkomst |
| `PATCH` | `/individ/{individId}/inkomst/{inkomstId}/periodisering/{periodiseringId}` | Uppdatera information om angiven periodisering|
| `GET` | `/q/health` | Hälsostatus |

## Konfiguration

| Property | Beskrivning | Default |
|---|---|---|
| `INDIVID_CONFIG_PATH` | Sökväg till yaml config som anger vilka individer som finns tillgängliga i systemet | Inget värde (classpath discovery används) |

## Bygga och köra

```bash
# Kör i utvecklingsläge (med live reload)
./mvnw -s settings.xml quarkus:dev

# Kör tester
./mvnw -s settings.xml test

# Bygg körbar JAR
./mvnw -s settings.xml package -Dquarkus.container-image.build=false
java -jar target/quarkus-app/quarkus-run.jar

# Bygg docker image
./mvnw -s settings.xml package
```