# P1 · Technologie und Infrastruktur

[Dokumentationsübersicht](README.md) · [Technologieentscheid (#2)](https://github.com/noahburren/M324_Biketouren/issues/2)

## Technologieentscheid

**Vorgabe für die Umsetzung** · Java 21 mit Spring Boot, Maven und PostgreSQL 17. GitHub Actions baut und testet beide Services getrennt. GitHub Container Registry (GHCR) speichert die Release-Images. Für die gemeinsame Abnahme startet das Team beide Services mit Docker Compose auf einem Demo-Rechner.

| Bereich | Wahl | Begründung |
|---|---|---|
| Web-APIs | Java 21, Spring Boot | Baut auf dem P1-Vorschlag auf. Einheitliches Setup und gleicher Build-Befehl für beide Services. [P1 (#18)](https://github.com/noahburren/M324_Biketouren/pull/18) |
| Build und Tests | Maven, JUnit, Spring Boot Test | `mvn verify` lokal und in CI. Unit-Tests via Surefire, Integrationstests via Failsafe. |
| Datenhaltung | PostgreSQL 17, eigene DB und eigener DB-Benutzer je Service | Pflichtfelder per `NOT NULL`, Rahmennummer per `UNIQUE` absichern. [PostgreSQL Constraints](https://www.postgresql.org/docs/17/ddl-constraints.html) |
| Git und CI | GitHub und GitHub Actions | Pull Requests und Pflichtchecks im bestehenden Repository. Ein Build- und Testjob pro Service. [CI (#15)](https://github.com/noahburren/M324_Biketouren/issues/15) |
| Release | GitHub Container Registry (GHCR) | Zwei versionierte Images pro Release. Die Demo nutzt den geprüften Release-Tag. |
| Betrieb | Docker Compose auf einem vorhandenen Teamrechner | Gemeinsame Abnahme mit der Lehrperson am Demo-Rechner über `localhost`. Kein separater Hosting-Anbieter und keine VM-Kosten. [Deployment (#16)](https://github.com/noahburren/M324_Biketouren/issues/16) |

## Aufbau

```mermaid
flowchart LR
    A[API-Client] --> B[Bike-Service]
    A --> T[Tour-Service]
    B --> D1[(Bike-DB)]
    T --> D2[(Tour-DB)]
    T -->|GET /bikes| B
```

[Service-Setup · P2](../Code/README.md)

## Variantenvergleich

| Kriterium | Java 21 / Spring Boot | C# / ASP.NET Core |
|---|---|---|
| Aufwand | Baut auf dem vorhandenen Java-/Spring-Vorschlag auf | Umstieg auf .NET und neue Build-Konfiguration |
| Build und Tests | Maven, JUnit und Spring Boot Test je Service | `dotnet build` und `dotnet test` je Service |
| CI/CD | GitHub Actions mit Maven | GitHub Actions mit .NET-CLI |
| Betrieb und Sicherheit | Container, PostgreSQL, separate DB-Zugänge, Secrets ausserhalb von Git | Gleicher Betriebsaufbau und gleiche Anforderungen an Zugänge und Secrets |
| Risiko | Erster DB-Integrationstest und Container-Start als Nachweis | Gleiche Nachweise mit geändertem Framework und Build-System |

| Bereich | Wahl | Alternative und Aufwand |
|---|---|---|
| CI | GitHub Actions im bestehenden Repository | GitLab CI mit Migration der GitHub-Arbeitsweise. |
| Datenhaltung | PostgreSQL mit DB-Constraints | MongoDB mit Dokumentvalidierung und Unique-Index. |
| Abnahme | Compose auf dem Demo-Rechner für einen gemeinsamen Termin | Verwaltete Containerplattform bei dauerhaftem externem Zugriff. Kosten und DB-Trennung prüfen. |

## Quellen

- [Spring REST](https://spring.io/guides/gs/rest-service)
- [Docker Compose](https://docs.docker.com/compose/intro/compose-application-model/)
- [GitHub Actions mit Maven](https://docs.github.com/en/actions/tutorials/build-and-test-code/java-with-maven)
- [GitHub Actions mit .NET](https://docs.github.com/en/actions/tutorials/build-and-test-code/net)
