# Testnachweis

[Dokumentationsübersicht](README.md) · [Backlog](Backlog.md) · [Bike-Service](../Code/bike-service/README.md)

## Testarten

| Art | Dateien | Läuft mit | Datenbank |
|---|---|---|---|
| Unit-Test | `BikeServiceTest`, `BikeControllerTest` | `mvn test` und `mvn verify` (Maven Surefire) | keine, Abhängigkeiten sind Mocks |
| Integrationstest H2 | `*Tests.java` | `mvn test` und `mvn verify` (Maven Surefire) | In-Memory-H2 im PostgreSQL-Modus (Profil `setup`) |
| Integrationstest PostgreSQL | `*IT.java` | `mvn verify` (Maven Failsafe) | PostgreSQL 17 per [Testcontainers](https://java.testcontainers.org/modules/databases/postgres/) |

Die `*IT`-Tests starten ihre eigene PostgreSQL-17-Datenbank in einem Docker-Container und entfernen sie danach wieder. Läuft Docker nicht, werden sie übersprungen (`Skipped`). Für einen vollständigen Nachweis muss Docker Desktop laufen.

```powershell
cd Code\bike-service
.\mvnw.cmd verify
```

Die Berichte liegen nach dem Lauf unter `target/surefire-reports` und `target/failsafe-reports`.

## US2 · Alle Bikes auslesen · [#13](https://github.com/noahburren/M324_Biketouren/issues/13)

Das Antwortformat ist dasselbe wie bei `POST /bikes` aus US1 ([`BikeResponse`](../Code/bike-service/src/main/java/ch/tbz/bikeservice/bike/BikeResponse.java)). Fehler verwenden das gemeinsame [`ErrorResponse`](../Code/bike-service/src/main/java/ch/tbz/bikeservice/error/ErrorResponse.java).

### Unit-Tests · [#42](https://github.com/noahburren/M324_Biketouren/issues/42)

**`BikeServiceTest`**: Fachlogik ohne Datenbank, das Repository ist ein Mock.

| Testfall | Erwartung | Akzeptanzkriterium |
|---|---|---|
| `findAllFragtNachIdAufsteigendSortiertAb` | Repository wird mit `Sort.by(ASC, "id")` aufgerufen | Stabile, nachvollziehbare Reihenfolge |
| `findAllGibtDieBikesDesRepositoriesUnveraendertZurueck` | Alle Bikes kommen vollständig und in derselben Reihenfolge zurück | Alle Bikes werden geliefert |
| `findAllGibtLeereListeStattNullZurueck` | Leere Liste, nicht `null` | Leere DB ist kein Fehler |
| `datenbankfehlerWirdNichtVerschluckt` | `DataAccessException` wird weitergereicht | Grundlage für die 500-Antwort |

**`BikeControllerTest`** (`@WebMvcTest`): nur Web-Schicht, der Service ist ein Mock. So lässt sich ein Datenbankausfall gezielt simulieren.

| Testfall | Erwartung | Akzeptanzkriterium |
|---|---|---|
| `leereListeGibt200MitLeeremArray` | `200`, Content-Type JSON, Body genau `[]` | Leere DB → leere Liste |
| `bikesWerdenInDerGeliefertenReihenfolgeAlsBikeResponseAusgegeben` | `200`, beide Bikes mit genau den Feldern `id`, `type`, `frameNumber`, `wheelSize`, `createdAt` (STRICT-Vergleich) | Alle Felder im vereinbarten Format |
| `datenbankfehlerGibt500ImEinheitlichenFehlerformat` | `500` mit `status`, `error`, `message`, leeren `fieldErrors` | DB-Fehler → 500 |
| `datenbankfehlerVerraetKeineInternenDetails` | Antwort enthält weder Host, Port noch Exception-Namen | Keine internen Details nach aussen |

### Integrationstests (Controller → Service → Repository → Datenbank)

**`AbstractBikeListTest`** läuft zweimal: als `BikeListTests` gegen H2 und als `BikeListPostgresIT` gegen PostgreSQL 17.

| Testfall | Erwartung | Akzeptanzkriterium |
|---|---|---|
| `leereDatenbankGibt200MitLeeremArray` | `200` mit `[]` | Leere DB → leere Liste |
| `perPostErfasstesBikeErscheintInDerListe` | Bike aus `POST /bikes` (US1) erscheint mit allen Feldern in `GET /bikes` | Zusammenspiel mit US1 |
| `jedesBikeHatGenauDieFelderUndWerteAusDerDatenbank` | Werte exakt wie gespeichert, auch `wheelSize` `27.50` und `createdAt`, keine zusätzlichen Felder | Alle Felder korrekt |
| `alleBikesWerdenAufsteigendNachIdGeliefert` | 3 Bikes, Reihenfolge nach `id`, nicht nach Rahmennummer oder Datum | Sortierung |
| `getAendertDieDatenbankNicht` | Nach zwei `GET` ist weiterhin genau 1 Bike gespeichert | `GET` ist nur lesend |
| `nichtUnterstuetzteMethodeGibt405UndNicht500` | `DELETE /bikes` → `405` | Der 500er-Handler fängt nur Datenbankfehler ab |

### Lasttest · [#43](https://github.com/noahburren/M324_Biketouren/issues/43)

**`BikeListLoadIT`**: 10'000 Bikes werden per Batch-Insert in PostgreSQL 17 geschrieben. Ein erster `GET /bikes` wärmt auf (Klassen laden, Verbindungen öffnen), gemessen wird der zweite Aufruf. Der Test prüft, dass alle 10'000 Bikes geliefert werden und die Antwort unter 3 Sekunden bleibt. Die Grenze ist bewusst grosszügig, damit der Test auch auf langsameren Rechnern stabil bleibt.

| Lauf | Bikes | Antwortzeit | Ergebnis |
|---|---|---|---|
| 1 | 10'000 | 205 ms | bestanden |
| 2 | 10'000 | 261 ms | bestanden |
| 3 | 10'000 | 235 ms | bestanden |

Gemessen am 18.12.2026 in einer Linux-Testumgebung mit Docker (PostgreSQL 17 per Testcontainers), Log-Zeile `Lasttest GET /bikes: 10000 Bikes in … ms`. Die Zeit umfasst Datenbankabfrage, Umwandlung in JSON und die Antwort über MockMvc, aber keine Netzwerkstrecke.

**Einordnung.** Bei 10'000 Bikes ist die Antwort gut 1 MB gross. Für das MVP reicht das. Wächst der Bestand deutlich, wäre Paging (`?page=&size=`) der nächste Schritt.

### Ergebnis `mvn verify`

| Testklasse | Tests | Ergebnis |
|---|---|---|
| `BikeServiceTest` | 4 | bestanden |
| `BikeControllerTest` | 4 | bestanden |
| `BikeListTests` (H2) | 6 | bestanden |
| `BikeListPostgresIT` (PostgreSQL 17) | 6 | bestanden |
| `BikeListLoadIT` (PostgreSQL 17) | 1 | bestanden |
| Bestehende Tests aus US1 (`BikeApiTests`, `BikeApiPostgresIT`, `BikeServiceApplicationTests`) | 29 | weiterhin bestanden |

### Manuelle Prüfung

Service mit PostgreSQL 17 gestartet und mit `curl` geprüft:

1. Leere Datenbank: `GET /bikes` → `200` mit `[]`.
2. Zwei Bikes per `POST /bikes` erfasst: `GET /bikes` → `200` mit beiden Bikes, sortiert nach `id`.
3. Datenbank-Container gestoppt: `GET /bikes` → `500` mit `{"status":500,"error":"Internal Server Error","message":"Interner Serverfehler: Die Daten konnten nicht geladen werden","fieldErrors":[]}`.
