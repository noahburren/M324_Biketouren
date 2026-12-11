# Backlog

[Dokumentationsübersicht](README.md) · [GitHub-Issues](https://github.com/noahburren/M324_Biketouren/issues)

Der Backend-MVP umfasst genau drei fachliche User Stories. Weitere Endpunkte, Frontend, Authentifizierung und Benutzerverwaltung liegen ausserhalb des MVP. Die verlinkten GitHub-Issues führen die detaillierten Akzeptanzkriterien und den aktuellen Aufgabenstatus. [Projektziel (#1)](https://github.com/noahburren/M324_Biketouren/issues/1)

## API und Akzeptanzfälle

### US1 · Bike erfassen

Als Administrator möchte ich ein Bike über die Web-API erfassen, damit es für Biketouren zur Verfügung steht. [US1 (#12)](https://github.com/noahburren/M324_Biketouren/issues/12)

- `POST /bikes` nimmt Typ, eindeutige Rahmennummer und positive Radhöhe als JSON entgegen. Der Bike-Service speichert das Bike in der Bike-Datenbank, erzeugt ID und Erstellungsdatum serverseitig und liefert HTTP `201` mit dem gespeicherten Bike als JSON.
- Fehlende Pflichtfelder oder ungültige Radhöhe ergeben HTTP `400`, eine doppelte Rahmennummer HTTP `409`. In beiden Fällen wird kein Bike gespeichert. Die Datenbank sichert Pflichtfelder mit `NOT NULL` und die Eindeutigkeit der Rahmennummer mit `UNIQUE` ab.
- Erfolg und Fehlerfälle werden automatisiert geprüft. Sobald US2 umgesetzt ist, lässt sich das gespeicherte Bike darüber abrufen.

### US2 · Alle Bikes auslesen

Als Administrator möchte ich alle erfassten Bikes über die Web-API abrufen, damit ich den Bestand kenne und Bikes für Touren auswählen kann. Der Tour-Service nutzt dieselbe Schnittstelle zur Validierung. [US2 (#13)](https://github.com/noahburren/M324_Biketouren/issues/13)

- `GET /bikes` liefert HTTP `200` mit einer JSON-Liste. Jeder Eintrag enthält ID, Typ, Rahmennummer, Radhöhe und Erstellungsdatum. Bei leerer Datenbank ist die Antwort HTTP `200` mit `[]`.
- Fehlerantworten sind nachvollziehbar. Automatisierte Tests decken die gefüllte und die leere Liste ab. Bei grossem Datenbestand hält der Testnachweis die Anzahl Bikes und die Antwortzeit fest.

### US3 · Tour erfassen

Als Administrator möchte ich eine Tour über die Web-API mit einem vorhandenen Bike erfassen, damit Tourdaten gespeichert und einem Bike zugeordnet werden können. [US3 (#14)](https://github.com/noahburren/M324_Biketouren/issues/14)

- `POST /tours` nimmt Start, Ziel, Startzeit, Endzeit, Begleiter und Bike-ID als JSON entgegen. Pflichtfelder müssen vorhanden sein, Start und Ziel müssen sich unterscheiden und die Endzeit muss nach der Startzeit liegen.
- Der Tour-Service validiert die Bike-ID per HTTP über `GET /bikes` des Bike-Service. Er speichert gültige Touren in der eigenen Tour-Datenbank und liefert HTTP `201` mit der gespeicherten Tour als JSON.
- Ungültige Eingaben, eine unbekannte Bike-ID oder eine unerreichbare Bike-API ergeben eine nachvollziehbare Fehlerantwort. Die Tour bleibt in diesen Fällen ungespeichert.
- Automatisierte Tests decken Erfolg, ungültige Zeiten und Orte, eine unbekannte Bike-ID und den Ausfall des Bike-Service ab.

**Offene Entscheidungen vor der Umsetzung von US3** · JSON-Feldnamen, Fehlerformat, konkrete HTTP-Fehlerstatuscodes für US3 und Datenquelle der Begleiter. [US3 (#14)](https://github.com/noahburren/M324_Biketouren/issues/14)

## Technische Aufgaben

| Aufgabe | Ziel |
|---|---|
| [Service- und Datenbank-Setup (#11)](https://github.com/noahburren/M324_Biketouren/issues/11) | Zwei eigenständige Maven-Projekte mit getrennten PostgreSQL-Datenbanken lokal betreiben. |
| [Continuous Integration (#15)](https://github.com/noahburren/M324_Biketouren/issues/15) | Beide Services mit separaten Build- und Testjobs in GitHub Actions prüfen. |
| [Continuous Delivery und lokale Abnahme (#16)](https://github.com/noahburren/M324_Biketouren/issues/16) | Geprüfte Release-Images in GHCR bereitstellen und die drei API-Funktionen auf dem Demo-Rechner mit Docker Compose prüfen. |

Die technischen Anforderungen stehen beim [Service-Setup](../Code/README.md).

## Reihenfolge und Abhängigkeiten

| Schritt | Issues | Voraussetzung |
|---|---|---|
| P1 · Umfang und Stack | [Projektziel (#1)](https://github.com/noahburren/M324_Biketouren/issues/1), [Technologieentscheid (#2)](https://github.com/noahburren/M324_Biketouren/issues/2) | [Technologieentscheid dokumentiert](Technologie.md#technologieentscheid) |
| P1 · Organisation | [README (#3)](https://github.com/noahburren/M324_Biketouren/issues/3), [Arbeitsprozess (#4)](https://github.com/noahburren/M324_Biketouren/issues/4), [Zugriffe (#5)](https://github.com/noahburren/M324_Biketouren/issues/5), [Fachgespräch (#6)](https://github.com/noahburren/M324_Biketouren/issues/6) | Parallel zu Umfang und Stack |
| P2 · Setup | [Service- und Datenbank-Setup (#11)](https://github.com/noahburren/M324_Biketouren/issues/11) | Technologieentscheid (#2) |
| P2 · US1 | [Bike erfassen (#12)](https://github.com/noahburren/M324_Biketouren/issues/12) | Setup (#11) |
| P2 · US2 | [Alle Bikes auslesen (#13)](https://github.com/noahburren/M324_Biketouren/issues/13) | US1 (#12) bzw. Bike-Datenmodell |
| P2 · US3 | [Tour erfassen (#14)](https://github.com/noahburren/M324_Biketouren/issues/14) | Setup (#11) und US2 (#13) für die Validierung der Bike-ID |
| P3 · CI | [Continuous Integration (#15)](https://github.com/noahburren/M324_Biketouren/issues/15) | Sobald das Setup (#11) steht, parallel zur API-Entwicklung beginnen |
| CD und lokale Abnahme | [Continuous Delivery und lokale Abnahme (#16)](https://github.com/noahburren/M324_Biketouren/issues/16) | US1–US3 (#12–#14) und CI (#15) |
