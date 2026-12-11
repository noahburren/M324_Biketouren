# Backlog

[Dokumentationsübersicht](README.md) · [GitHub-Issues](https://github.com/noahburren/M324_Biketouren/issues)

Zwei Web-APIs für Bikes und Biketouren. Administratoren erfassen Bikes und Touren. Ein Frontend liegt ausserhalb des vorgesehenen Umfangs. [Projektziel (#1)](https://github.com/noahburren/M324_Biketouren/issues/1)

## API und Akzeptanzfälle

| Story | Schnittstelle | Erfolg | Fehler- und Grenzfälle |
|---|---|---|---|
| [US1 · Bike erfassen (#12)](https://github.com/noahburren/M324_Biketouren/issues/12) | `POST /bikes` mit Typ, Rahmennummer und Radhöhe | `201` mit dem gespeicherten Bike inklusive serverseitig erzeugter ID und Erstellungsdatum | Pflichtfeld fehlt oder Radhöhe ≤ 0 → `400`. Doppelte Rahmennummer → `409`. |
| [US2 · Bikes auslesen (#13)](https://github.com/noahburren/M324_Biketouren/issues/13) | `GET /bikes` | `200` mit JSON-Liste inklusive ID, Typ, Rahmennummer, Radhöhe und Erstellungsdatum | Leere DB → `200` mit `[]`. Bei grossem Datenbestand Anzahl Bikes und Antwortzeit für den Testnachweis festhalten. Fehlerantwort prüfen. |
| [US3 · Tour erfassen (#14)](https://github.com/noahburren/M324_Biketouren/issues/14) | `POST /tours` mit Start, Ziel, Startzeit, Endzeit, Begleiter und Bike-ID | `201` mit der gespeicherten Tour als JSON. Bike-ID über `GET /bikes` prüfen, Tour in eigener DB speichern. | Pflichtfeld fehlt, Start = Ziel, Endzeit ≤ Startzeit, unbekannte Bike-ID oder Bike-API unerreichbar → Fehlerantwort. In allen Fällen bleibt die Tour ungespeichert. |

Bei der Umsetzung sind die JSON-Feldnamen, das Fehlerformat, die konkreten Statuscodes für US3 und die Datenquelle der Begleiter festzulegen. Die vollständigen Akzeptanzkriterien und den Aufgabenstatus führt das jeweilige Issue.

## Reihenfolge und Abhängigkeiten

| Schritt | Issues | Voraussetzung |
|---|---|---|
| P1 · Umfang und Stack | [Projektziel (#1)](https://github.com/noahburren/M324_Biketouren/issues/1), [Technologieentscheid (#2)](https://github.com/noahburren/M324_Biketouren/issues/2) | Entscheidung im Team |
| P1 · Organisation | [README (#3)](https://github.com/noahburren/M324_Biketouren/issues/3), [Arbeitsprozess (#4)](https://github.com/noahburren/M324_Biketouren/issues/4), [Zugriffe (#5)](https://github.com/noahburren/M324_Biketouren/issues/5), [Fachgespräch (#6)](https://github.com/noahburren/M324_Biketouren/issues/6) | Parallel zu Umfang und Stack |
| P2 · Setup | [Service-Projekte und Datenbanken (#11)](https://github.com/noahburren/M324_Biketouren/issues/11) | Technologieentscheid |
| P2 · API | US1 → US2 → US3 | Bike-Service und Datenmodell für US1/US2, Tour-Service und laufende Bike-API für den gemeinsamen Test von US3 |
| P3 · CI | [Build und Tests (#15)](https://github.com/noahburren/M324_Biketouren/issues/15) | Parallel zur API-Umsetzung ab Service-Grundstruktur |
| CD · Deployment | [Bereitstellung und Smoke-Test (#16)](https://github.com/noahburren/M324_Biketouren/issues/16) | US1–3, funktionierende CI und geklärtes Hosting |
