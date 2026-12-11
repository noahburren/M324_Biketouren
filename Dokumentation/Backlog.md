# Backlog

[Dokumentationsübersicht](README.md) · [GitHub-Issues](https://github.com/noahburren/M324_Biketouren/issues)

Der Backend-MVP umfasst die drei vom Kunden vorgegebenen User Stories: Bike erfassen, alle Bikes auslesen und Tour erfassen. Weitere Endpunkte (z. B. Bearbeiten oder Löschen), Frontend, Authentifizierung und Benutzerverwaltung gehören nicht zum MVP. Die verlinkten GitHub-Issues enthalten die vollständigen Akzeptanzkriterien, die Sub-Issues und den aktuellen Status. [Projektziel (#1)](https://github.com/noahburren/M324_Biketouren/issues/1)

## Architektur in Kürze

| Service | Verantwortung | Datenbank |
|---|---|---|
| Bike-Service | US1, US2 | eigene PostgreSQL-DB |
| Tour-Service | US3 | eigene PostgreSQL-DB |

Der Tour-Service liest Bikes ausschliesslich über `GET /bikes` des Bike-Service und nie direkt aus der Bike-Datenbank (Kundenvorgabe).

## User Stories

### US1 · Bike erfassen · [#12](https://github.com/noahburren/M324_Biketouren/issues/12)

> Als Administrator möchte ich ein Bike mit Typ, Rahmennummer und Radhöhe über die Web-API erfassen, damit es zentral verwaltet wird und für Touren zur Verfügung steht.

**Endpoint:** `POST /bikes`

| Fall | Antwort |
|---|---|
| Gültiges Bike | `201` mit dem gespeicherten Bike (ID und Erstellungsdatum serverseitig erzeugt) |
| Fehlendes Pflichtfeld oder Radhöhe ≤ 0 | `400` |
| Rahmennummer existiert bereits | `409` |

- Fehlermeldungen nennen das betroffene Feld und den Grund. Im Fehlerfall wird nichts gespeichert.
- Die Datenbank sichert Pflichtfelder mit `NOT NULL` und die Rahmennummer mit `UNIQUE` ab.

**Sub-Issues:** US1.1 Datenmodell und DB-Schema · US1.2 Endpoint mit Validierung · US1.3 Fehlerbehandlung und Fehlerformat · US1.4 Tests

### US2 · Alle Bikes auslesen · [#13](https://github.com/noahburren/M324_Biketouren/issues/13)

> Als Administrator möchte ich alle erfassten Bikes über die Web-API abrufen, damit ich eine Übersicht über den Bestand habe.

**Endpoint:** `GET /bikes`

| Fall | Antwort |
|---|---|
| Bikes vorhanden | `200` mit JSON-Liste (ID, Typ, Rahmennummer, Radhöhe, Erstellungsdatum) |
| Keine Bikes vorhanden | `200` mit `[]` |
| Technischer Fehler | Fehlerantwort im einheitlichen Fehlerformat |

- Der Tour-Service nutzt diesen Endpoint zur Validierung der Bike-ID.
- Bei grossem Datenbestand werden Anzahl Bikes und Antwortzeit im Testnachweis festgehalten.

**Sub-Issues:** US2.1 Endpoint · US2.2 Tests · US2.3 Lasttest grosser Datenbestand

### US3 · Tour erfassen · [#14](https://github.com/noahburren/M324_Biketouren/issues/14)

> Als Administrator möchte ich eine Tour mit Start, Ziel, Zeiten, Begleiter und Bike über die Web-API erfassen, damit Tourdaten gespeichert und einem vorhandenen Bike zugeordnet werden.

**Endpoint:** `POST /tours`

| Fall | Antwort |
|---|---|
| Gültige Tour mit vorhandenem Bike | `201` mit der gespeicherten Tour |
| Fehlendes Pflichtfeld, Start = Ziel oder Ende vor Start | Fehlerantwort (Statuscode gemäss US3.1) |
| Unbekannte Bike-ID | Fehlerantwort (Statuscode gemäss US3.1) |
| Bike-Service nicht erreichbar | Fehlerantwort (Statuscode gemäss US3.1) |

- In keinem Fehlerfall wird eine Tour gespeichert.
- Tests decken alle Fälle ab, der Bike-Service wird dabei gemockt.

**Offen vor der Umsetzung (US3.1):** JSON-Feldnamen, HTTP-Statuscodes für die Fehlerfälle und Quelle der Begleiter.

**Sub-Issues:** US3.1 Offene Entscheidungen · US3.2 Datenmodell und DB-Schema · US3.3 Bike-Client · US3.4 Endpoint mit Validierung · US3.5 Tests

## Technische Aufgaben

| Aufgabe | Ziel |
|---|---|
| [Service- und Datenbank-Setup (#11)](https://github.com/noahburren/M324_Biketouren/issues/11) | Zwei eigenständige Maven-Projekte mit getrennten PostgreSQL-Datenbanken lokal betreiben. |
| [Continuous Integration (#15)](https://github.com/noahburren/M324_Biketouren/issues/15) | Beide Services mit separaten Build- und Testjobs in GitHub Actions prüfen. |
| [Continuous Delivery und lokale Abnahme (#16)](https://github.com/noahburren/M324_Biketouren/issues/16) | Geprüfte Release-Images in GHCR bereitstellen und die drei API-Funktionen auf dem Demo-Rechner mit Docker Compose abnehmen. |

Die technischen Anforderungen stehen beim [Service-Setup](../Code/README.md).

## Reihenfolge und Abhängigkeiten

| Phase | Issues | Voraussetzung |
|---|---|---|
| P1 · Umfang und Stack | [Projektziel (#1)](https://github.com/noahburren/M324_Biketouren/issues/1), [Technologieentscheid (#2)](https://github.com/noahburren/M324_Biketouren/issues/2) | – |
| P1 · Organisation | [README (#3)](https://github.com/noahburren/M324_Biketouren/issues/3), [Arbeitsprozess (#4)](https://github.com/noahburren/M324_Biketouren/issues/4), [Zugriffe (#5)](https://github.com/noahburren/M324_Biketouren/issues/5), [Fachgespräch (#6)](https://github.com/noahburren/M324_Biketouren/issues/6) | parallel zu Umfang und Stack |
| P2 · Setup | [#11](https://github.com/noahburren/M324_Biketouren/issues/11) | [Technologieentscheid (#2)](Technologie.md#technologieentscheid) |
| P2 · US1 | [#12](https://github.com/noahburren/M324_Biketouren/issues/12) | Setup (#11) |
| P2 · US2 | [#13](https://github.com/noahburren/M324_Biketouren/issues/13) | Bike-Datenmodell aus US1 (#12) |
| P2 · US3 | [#14](https://github.com/noahburren/M324_Biketouren/issues/14) | Setup (#11) und US2 (#13) für die Bike-Validierung |
| P3 · CI | [#15](https://github.com/noahburren/M324_Biketouren/issues/15) | Setup (#11), danach parallel zur API-Entwicklung |
| P4 · CD und Abnahme | [#16](https://github.com/noahburren/M324_Biketouren/issues/16) | US1–US3 (#12–#14) und CI (#15) |