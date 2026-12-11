# Code und technische Prüfungen

[Projektübersicht](../README.md) · [API und Akzeptanzfälle](../Dokumentation/Backlog.md#api-und-akzeptanzfälle)

**Stand** · Setup geplant. [Technologieentscheid](../Dokumentation/Technologie.md#technologieentscheid)

## Setup · P2

| Baustein | Konfiguration | Prüfung |
|---|---|---|
| Bike-Service | `Code/bike-service/`, Host-Port `8081` | Separater Build und Start. Ab US2 liefert `GET /bikes` bei leerer DB `200` und `[]`. |
| Tour-Service | `Code/tour-service/`, Host-Port `8082` | Separater Build und Start. Bike-API-URL für US3 umstellbar. |
| Datenbanken | PostgreSQL 17, je Service eigene DB, eigener DB-Benutzer und persistentes Volume | Je Service nur den zugehörigen DB-Zugang verwenden. |
| Laufzeit | Docker Compose, Ports, DB-Zugänge und Bike-API-URL via Umgebungsvariablen | Im Compose-Netz nutzt Tour den Servicenamen und internen Port der Bike-API. Secrets ausserhalb von Git. |
| Lokaler Build | `mvn verify` im jeweiligen Service-Verzeichnis | Unit-Tests via Surefire, Integrationstests via Failsafe. |

[Setup (#11)](https://github.com/noahburren/M324_Biketouren/issues/11) · [Maven Failsafe](https://maven.apache.org/surefire/maven-failsafe-plugin/)
