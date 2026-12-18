# Code und technische Prüfungen

[Projektübersicht](../README.md) · [API und Akzeptanzfälle](../Dokumentation/Backlog.md#api-und-akzeptanzfälle)

**Umsetzungsstand** · Bike- und Tour-Service sind initialisiert und lokal startbar. Ports, Datenbankzugänge und die Bike-API-URL sind per Umgebungsvariablen konfigurierbar. [Technologieentscheid](../Dokumentation/Technologie.md#technologieentscheid)

## Setup · P2

Beide Services verwenden Java 21, Spring Boot und Maven. Jeder Service lässt sich unabhängig bauen, testen und deployen. [Service- und Datenbank-Setup (#11)](https://github.com/noahburren/M324_Biketouren/issues/11)

| Baustein | Geplante Konfiguration |
|---|---|
| Bike-Service | `Code/bike-service/`, Host-Port `8081` |
| Tour-Service | `Code/tour-service/`, Host-Port `8082` |
| Datenbanken | PostgreSQL 17 mit je eigener Datenbank, eigenem Datenbankbenutzer und eigenem persistentem Volume. |
| Docker Compose | DB-Zugänge und Bike-API-URL per Umgebungsvariablen konfigurierbar. Der Tour-Service verwendet im Compose-Netz den Servicenamen und den internen Port des Bike-Service für `GET /bikes`. Jeder Service greift ausschliesslich auf seine eigene Datenbank zu. |
| Zugangsdaten | Secrets ausserhalb von Git halten und über die Laufzeitkonfiguration bereitstellen. |

Den lokalen Start je Service beschreiben die READMEs der Services: [Bike-Service](bike-service/README.md) · [Tour-Service](tour-service/README.md).

**KI-Nachweis zu #35.** Ausgangspunkt war das bereits erstellte Spring-Boot-Projekt. Die Vorgabe war ein unabhängiger Start ohne PostgreSQL mit weiterhin aktiver DataSource-Autokonfiguration im regulären Betrieb. Codex hat dafür das Setup-Profil, Port 8081, die Profilwahl im Kontexttest und die Behandlung des Maven-Cache-Verzeichnisses im Windows-Wrapper umgesetzt. Codex hat die Änderungen mit `mvnw.cmd verify`, einem Aufruf des Health-Checks und einem Gegencheck ohne Profil validiert. Die Prüfung und Übernahme durch den Auftraggeber stehen aus.

### Umgebungsvariablen · #39

Ports, Datenbankzugänge und die Bike-API-URL kommen aus Umgebungsvariablen. Die Vorlage mit Platzhaltern liegt in [`Code/.env.example`](.env.example). [Umgebungsvariablen und Service-Kommunikation (#39)](https://github.com/noahburren/M324_Biketouren/issues/39)

```powershell
Copy-Item Code\.env.example Code\.env
```

In der Git Bash oder unter macOS/Linux: `cp Code/.env.example Code/.env`.

`Code/.env` enthält die echten Werte und ist per `.gitignore` ausgeschlossen. Ins Repository kommt nur `.env.example`.

| Variable | Service | Zweck | Standard lokal |
|---|---|---|---|
| `BIKE_SERVICE_PORT` | Bike | HTTP-Port des Bike-Service | `8081` |
| `BIKE_DB_HOST`, `BIKE_DB_PORT`, `BIKE_DB_NAME` | Bike | Adresse der Bike-Datenbank | `localhost`, `5432`, `bike_db` |
| `BIKE_DB_USER`, `BIKE_DB_PASSWORD` | Bike | Eigener DB-Benutzer des Bike-Service | `bike_user`, kein Standard für das Passwort |
| `TOUR_SERVICE_PORT` | Tour | HTTP-Port des Tour-Service | `8082` |
| `TOUR_DB_HOST`, `TOUR_DB_PORT`, `TOUR_DB_NAME` | Tour | Adresse der Tour-Datenbank | `localhost`, `5433`, `tour_db` |
| `TOUR_DB_USER`, `TOUR_DB_PASSWORD` | Tour | Eigener DB-Benutzer des Tour-Service | `tour_user`, kein Standard für das Passwort |
| `BIKE_API_URL` | Tour | Basis-URL der Bike-API für `GET /bikes` | `http://localhost:8081` |

Die Services lesen die Variablen in ihrer `application.properties`: [Bike-Service](bike-service/src/main/resources/application.properties) · [Tour-Service](tour-service/src/main/resources/application.properties). Ohne gesetzte Variable gilt der lokale Standard aus der Tabelle. Passwörter haben bewusst keinen Standardwert, damit kein Secret im Code steht. Ohne gesetztes Passwort kann sich der Service nicht an seiner Datenbank anmelden.

Für einen lokalen Start die Variablen in der Shell setzen, zum Beispiel unter PowerShell:

```powershell
$env:BIKE_DB_PASSWORD = "<eigenes Passwort>"
.\mvnw.cmd spring-boot:run
```

Beide Services haben JPA und den PostgreSQL-Treiber. Ohne PostgreSQL starten sie mit dem Profil `setup`. Im Tour-Service schaltet es die DataSource-Autokonfiguration aus. Im Bike-Service verwendet es seit US1 eine In-Memory-H2 mit demselben Flyway-Schema, damit `POST /bikes` auch ohne Docker funktioniert. Die Tests nutzen dieses Profil, damit `mvn test` keine Datenbank braucht. Die PostgreSQL-Integrationstests des Bike-Service laufen mit Docker in `mvn verify`.

### Service-Kommunikation

Im Tour-Service bindet [`BikeApiProperties`](tour-service/src/main/java/ch/tbz/biketouren/tour/bikeapi/BikeApiProperties.java) den Wert `bike-api.url`. [`BikeApiClientConfig`](tour-service/src/main/java/ch/tbz/biketouren/tour/bikeapi/BikeApiClientConfig.java) stellt damit einen `RestClient` mit dieser Basis-URL bereit. Die Prüfung der Bike-ID über `GET /bikes` (US3) verwendet diesen Client.

- **Lokal ohne Docker:** Der Tour-Service erreicht den Bike-Service über `http://localhost:8081`. Die beiden Datenbanken laufen auf verschiedenen Host-Ports (`5432` und `5433`).
- **In Docker Compose:** Alle Container liegen im selben Compose-Netz. Der Tour-Service spricht den Bike-Service über den Servicenamen an, also `BIKE_API_URL=http://bike-service:8081`. Die Datenbanken heissen im Netz `bike-db` und `tour-db` und lauschen intern beide auf `5432`. Compose überschreibt dafür `BIKE_DB_HOST`, `TOUR_DB_HOST`, die DB-Ports und `BIKE_API_URL`. Die übrigen Werte liest Compose aus `Code/.env`. [Docker und Compose (#38)](https://github.com/noahburren/M324_Biketouren/issues/38)
- Jeder Service bekommt nur die Variablen seiner eigenen Datenbank. Der Tour-Service kennt die Bike-Datenbank nicht und greift nur über die Bike-API auf Bikes zu.

=======
### PostgreSQL-Datenbanken · #37

Jeder Service hat eine eigene PostgreSQL-17-Datenbank mit eigenem Benutzer und eigenem persistentem Volume. [PostgreSQL-Datenbanken einrichten (#37)](https://github.com/noahburren/M324_Biketouren/issues/37)

| Service | Container | Datenbank | Benutzer | Host-Port | Volume |
|---|---|---|---|---|---|
| Bike | `bike-db` | `bike_db` | `bike_user` | `5432` | `bike-db-data` |
| Tour | `tour-db` | `tour_db` | `tour_user` | `5433` | `tour-db-data` |

Die Passwörter stehen in `Code/.env` (aus `.env.example`) und müssen zu den Werten im `docker run`-Befehl passen.

```powershell
docker run -d --name bike-db -e POSTGRES_DB=bike_db -e POSTGRES_USER=bike_user -e POSTGRES_PASSWORD=<Passwort> -v bike-db-data:/var/lib/postgresql/data -p 5432:5432 postgres:17
docker run -d --name tour-db -e POSTGRES_DB=tour_db -e POSTGRES_USER=tour_user -e POSTGRES_PASSWORD=<Passwort> -v tour-db-data:/var/lib/postgresql/data -p 5433:5432 postgres:17
```

**Prüfungen**

- **Persistenz:** Testtabelle in `bike_db` angelegt, Container mit `docker rm -f bike-db` gelöscht und mit demselben Volume neu gestartet. Die Tabelle war danach noch vorhanden (`\dt`).
- **Isolation:** `bike_user` kann sich nicht an `tour-db` anmelden und `tour_user` nicht an `bike-db`. Beide Versuche scheitern mit `role ... does not exist`.
- **Service-Anbindung:** Beide Services starten ohne Profil `setup` und verbinden sich mit ihrer eigenen Datenbank. `/actuator/health` meldet bei beiden `UP` (Bike-Service auf `8081`, Tour-Service auf `8082`).

**KI-Nachweis zu #37.** Ausgangspunkt waren die konfigurierten Services aus #39 und das Issue mit der Vorgabe, zwei getrennte PostgreSQL-17-Datenbanken mit eigenen Benutzern und persistenten Volumes einzurichten. Claude hat mir dafür die `docker run`-Befehle, die Prüfschritte für Persistenz und Isolation und den Entwurf dieses Abschnitts vorgeschlagen. Ich habe alle Befehle selbst ausgeführt und die Ergebnisse mit Screenshots festgehalten. Validiert habe ich sie mit `docker exec ... psql`, den Fehlermeldungen bei falschem Benutzer und den Health-Checks beider Services. Die Passwörter habe ich selbst gewählt, sie stehen nur in der lokalen `.env`.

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

**KI-Nachweis zu #39.** Ausgangspunkt waren die initialisierten Services aus #35 und #36 auf `main`. Die Vorgabe war, Ports, Datenbankzugänge und die Bike-API-URL per Umgebungsvariablen konfigurierbar zu machen, ohne Secrets im Repository. Claude Code hat dafür `.env.example`, die Umgebungsvariablen in beiden `application.properties`, JPA und PostgreSQL samt Profil `setup` im Tour-Service, die Bike-API-Konfiguration mit Tests und die Doku umgesetzt. Claude Code hat die Änderungen mit `mvn verify` in beiden Services, einem Start auf geänderten Ports und einer Verbindung beider Services zu einer PostgreSQL-Testdatenbank validiert. Ich habe alle Dateien einzeln durchgearbeitet und überarbeitet.
