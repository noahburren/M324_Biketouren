# P1 · Technologie und Infrastruktur

[Dokumentationsübersicht](README.md) · [Entscheid im Team (#2)](https://github.com/noahburren/M324_Biketouren/issues/2)

Der [P1-Vorschlag (#18)](https://github.com/noahburren/M324_Biketouren/pull/18) sieht Java 21 mit Spring Boot, Maven, JUnit und Spring Boot Test vor. Beide Services sollen dieselbe Sprache verwenden. Die Wahl steht zur Teamfreigabe aus.

## Aufbau

```mermaid
flowchart LR
    A[API-Client] --> B[Bike-Service]
    A --> T[Tour-Service]
    B --> D1[(Bike-DB)]
    T --> D2[(Tour-DB)]
    T -->|GET /bikes| B
```

- Je Service ein Projekt, eine PostgreSQL-Datenbank und ein eigener DB-Benutzer. Lokal ist Docker Compose vorgesehen.
- Die Bike-Datenbank soll die Rahmennummer mit `UNIQUE` absichern.
- GitHub dient bereits als Git-Plattform. GitHub Actions soll jeden Service getrennt bauen und testen. GitLab CI wäre eine Alternative mit Plattformwechsel.
- Für das Hosting ist ein Betrieb mit Containern und PostgreSQL vorgesehen. Anbieter, Kosten und Zugriff für die Lehrperson sind offen. [Deployment (#16)](https://github.com/noahburren/M324_Biketouren/issues/16)

## Variantenvergleich

| Kriterium | Java 21 / Spring Boot | C# / ASP.NET Core |
|---|---|---|
| Teamwissen und Aufwand | Erfahrung mit Java, Spring und Maven prüfen | Erfahrung mit C#, ASP.NET Core und .NET-CLI prüfen |
| Build und Tests | Maven, JUnit und Spring Boot Test je Service | `dotnet build` und `dotnet test` je Service |
| CI/CD | GitHub Actions mit Maven | GitHub Actions mit .NET-CLI |
| Betrieb und Sicherheit | Container, PostgreSQL, separate DB-Zugänge, Secrets ausserhalb von Git | Gleicher Betriebsaufbau und gleiche Anforderungen an Zugänge und Secrets |
| Risiko | Aufwand für den ersten DB-Integrationstest und Container-Start prüfen | Gleiche Probe mit dem .NET-Stack, damit das Team den Aufwand vergleichen kann |

PostgreSQL passt zum Vorschlag, weil die Pflichtfelder und die eindeutige Rahmennummer in der Datenbank abgesichert werden können. MongoDB war als Alternative vorgesehen. [PostgreSQL Constraints](https://www.postgresql.org/docs/17/ddl-constraints.html)

## Entscheid vorbereiten

| Gegenstand | Prüfschritt | Festhalten |
|---|---|---|
| Stack | Mit beiden Kandidaten dieselbe kleine Probe ausführen: API starten, einen Datensatz speichern und einen DB-Integrationstest laufen lassen. | Benötigte Zeit, Hürden beim Setup und Resultat von Build und Test |
| Infrastruktur | Zwei Services getrennt starten. Pro Service DB und Benutzer prüfen und die Bike-API-URL im Tour-Service ändern können. | Konfiguration, DB-Trennung und Ergebnis des Starts. [Setup (#11)](https://github.com/noahburren/M324_Biketouren/issues/11) |
| Hosting | Kosten, zwei getrennte Deployments, DB-Trennung, Zugriff der Lehrperson und Verwaltung der Secrets prüfen. | Anbieter, Kosten und offene Risiken. [Deployment (#16)](https://github.com/noahburren/M324_Biketouren/issues/16) |
| Entscheid | Resultate im Team vergleichen. | Gewählte Variante, verworfene Alternative und Begründung in [#2](https://github.com/noahburren/M324_Biketouren/issues/2) |

## Quellen

- [Spring REST](https://spring.io/guides/gs/rest-service)
- [Docker Compose](https://docs.docker.com/compose/intro/compose-application-model/)
- [GitHub Actions mit Maven](https://docs.github.com/en/actions/tutorials/build-and-test-code/java-with-maven)
- [GitHub Actions mit .NET](https://docs.github.com/en/actions/tutorials/build-and-test-code/net)
