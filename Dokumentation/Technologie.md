# P1 · Technologie und Infrastruktur

[Dokumentationsübersicht](README.md) · [Technologieentscheid (#2)](https://github.com/noahburren/M324_Biketouren/issues/2)

## Technologieentscheid

**Vorgabe für die Umsetzung** · Java 21 mit Spring Boot, Maven und PostgreSQL 17. Bike-Service und Tour-Service sind unabhängig buildbar, testbar und deploybar.

| Bereich | Wahl | Begründung |
|---|---|---|
| Web-APIs | Java 21, Spring Boot | Baut auf dem P1-Vorschlag auf. Einheitliches Setup und gleicher Build-Befehl für beide Services. [P1 (#18)](https://github.com/noahburren/M324_Biketouren/pull/18) |
| Build und Tests | Maven, JUnit, Spring Boot Test | `mvn verify` lokal und in CI. Unit-Tests via Surefire, Integrationstests via Failsafe. |
| Datenhaltung | PostgreSQL 17, je Service eine eigene Datenbank, ein eigener Datenbankbenutzer und ein eigenes persistentes Volume | Pflichtfelder per `NOT NULL`, Rahmennummer per `UNIQUE` absichern. [PostgreSQL Constraints](https://www.postgresql.org/docs/17/ddl-constraints.html) |
| Git und CI | GitHub und GitHub Actions | Pull Requests und Pflichtchecks im bestehenden Repository. Je Service ein eigener Buildjob und ein eigener Testjob. [CI (#15)](https://github.com/noahburren/M324_Biketouren/issues/15) |
| Release | GitHub Container Registry (GHCR) | Zwei versionierte Images pro Release. Docker Compose nutzt für die Abnahme die geprüften Release-Tags. |
| Betrieb | Docker Compose auf einem vorhandenen Teamrechner | Gemeinsame lokale Abnahme mit der Lehrperson am Demo-Rechner über `localhost`. Externes Hosting und kostenpflichtige VMs sind nicht vorgesehen. [CD und lokale Abnahme (#16)](https://github.com/noahburren/M324_Biketouren/issues/16) |

## Aufbau

```mermaid
flowchart LR
    A["API-Client auf dem Demo-Rechner"] -->|"localhost:8081"| B["Bike-Service"]
    A -->|"localhost:8082"| T["Tour-Service"]
    B --> D1[("Bike-Datenbank")]
    T --> D2[("Tour-Datenbank")]
    T -->|"HTTP GET /bikes"| B
```

Der Tour-Service prüft die Bike-ID über die Bike-API im Compose-Netz. Jeder Service greift ausschliesslich auf seine eigene Datenbank zu. [Service-Setup · P2](../Code/README.md)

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
