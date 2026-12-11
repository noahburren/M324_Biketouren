# Code und technische Prüfungen

[Projektübersicht](../README.md) · [API und Akzeptanzfälle](../Dokumentation/Backlog.md#api-und-akzeptanzfälle)

**Umsetzungsstand** · Der Bike-Service ist initialisiert und lokal startbar. [Technologieentscheid](../Dokumentation/Technologie.md#technologieentscheid)

## Setup · P2

Beide Services verwenden Java 21, Spring Boot und Maven. Jeder Service lässt sich unabhängig bauen, testen und deployen. [Service- und Datenbank-Setup (#11)](https://github.com/noahburren/M324_Biketouren/issues/11)

| Baustein | Geplante Konfiguration |
|---|---|
| Bike-Service | `Code/bike-service/`, Host-Port `8081` |
| Tour-Service | `Code/tour-service/`, Host-Port `8082` |
| Datenbanken | PostgreSQL 17 mit je eigener Datenbank, eigenem Datenbankbenutzer und eigenem persistentem Volume. |
| Docker Compose | DB-Zugänge und Bike-API-URL per Umgebungsvariablen konfigurierbar. Der Tour-Service verwendet im Compose-Netz den Servicenamen und den internen Port des Bike-Service für `GET /bikes`. Jeder Service greift ausschliesslich auf seine eigene Datenbank zu. |
| Zugangsdaten | Secrets ausserhalb von Git halten und über die Laufzeitkonfiguration bereitstellen. |

Mit dem Setup sind die benötigten Einstellungen und die Schritte für den unabhängigen lokalen Start je Service zu dokumentieren.

### Bike-Service lokal starten

Mit JDK 21 in `Code/bike-service/` zuerst den Build samt Kontexttest ausführen und dann den Service starten. [Bike-Service initialisieren (#35)](https://github.com/noahburren/M324_Biketouren/issues/35)

```powershell
.\mvnw.cmd verify
.\mvnw.cmd spring-boot:run '-Dspring-boot.run.profiles=setup'
```

In einer Unix-Shell wird `./mvnw` verwendet. Der vorhandene Actuator-Health-Check unter `http://localhost:8081/actuator/health` meldet nach dem Start `UP`.

Das Profil `setup` schliesst die DataSource-Autokonfiguration für den lokalen Start ohne PostgreSQL aus. Der vorhandene Kontexttest aktiviert dasselbe Profil. Für den regulären Betrieb `setup` weglassen und die PostgreSQL-Verbindung konfigurieren.

**KI-Nachweis zu #35.** Ausgangspunkt war das bereits erstellte Spring-Boot-Projekt. Die Vorgabe war ein unabhängiger Start ohne PostgreSQL mit weiterhin aktiver DataSource-Autokonfiguration im regulären Betrieb. Codex hat dafür das Setup-Profil, Port 8081, die Profilwahl im Kontexttest und die Behandlung des Maven-Cache-Verzeichnisses im Windows-Wrapper umgesetzt. Codex hat die Änderungen mit `mvnw.cmd verify`, einem Aufruf des Health-Checks und einem Gegencheck ohne Profil validiert. Die Prüfung und Übernahme durch den Auftraggeber stehen aus.

## Build und Tests · CI

- Je Service `mvn verify` im eigenen Verzeichnis ausführen. Die Tests verwenden JUnit und Spring Boot Test. Maven Surefire führt die Unit-Tests aus, Maven Failsafe die Integrationstests. [Maven Failsafe](https://maven.apache.org/surefire/maven-failsafe-plugin/)
- Für GitHub Actions sind je Service ein eigener Buildjob und ein eigener Testjob mit Java 21 vorgesehen. Auch in CI prüft `mvn verify` beide Services unabhängig. Datenbankabhängige Tests müssen mit PostgreSQL 17 reproduzierbar sein.
- Die Prüfungen erscheinen im Pull Request, die Logs sind je Service nachvollziehbar und fehlgeschlagene Tests verhindern die Freigabe. [Continuous Integration (#15)](https://github.com/noahburren/M324_Biketouren/issues/15)

## Release und lokale Abnahme · CD

Pro geprüftem Release ist je ein versioniertes Image für den Bike-Service und den Tour-Service in der GitHub Container Registry (GHCR) vorgesehen. Auf dem Demo-Rechner startet Docker Compose beide Services mit geprüften Release-Tags und getrennten Datenbanken. Die Services bleiben separat deploybar. Start, Deployment und Fehleranalyse sind mit der Umsetzung zu dokumentieren. [Continuous Delivery und lokale Abnahme (#16)](https://github.com/noahburren/M324_Biketouren/issues/16)

Für den lokalen Smoke-Test sind diese Schritte vorgesehen:

1. Über `POST /bikes` auf `localhost:8081` ein Bike erfassen. Erwartet wird HTTP `201` mit dem gespeicherten Bike und seiner ID.
2. Über `GET /bikes` auf `localhost:8081` alle Bikes abrufen. Erwartet wird HTTP `200` mit einer Liste, die das erfasste Bike enthält.
3. Über `POST /tours` auf `localhost:8082` eine Tour mit dieser Bike-ID erfassen. Erwartet wird HTTP `201` mit der gespeicherten Tour.
