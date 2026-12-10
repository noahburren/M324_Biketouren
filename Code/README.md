# Code und technische Prüfungen

[Projektübersicht](../README.md) · [API und Akzeptanzfälle](../Dokumentation/Backlog.md#api-und-akzeptanzfälle)

Service-Projekte und Workflows sind geplant. Die Tabellen zeigen die Prüfschritte und erwarteten Ergebnisse für die Umsetzung.

## Setup · P2

| Baustein | Vorgesehen | Prüfung |
|---|---|---|
| Bike-Service | `Code/bike-service/`, eigener API-Port, eigene PostgreSQL-DB und eigener DB-Benutzer | Service einzeln bauen, testen und starten. `GET /bikes` auf einer leeren DB liefert `200` und `[]`, sobald US2 umgesetzt ist. |
| Tour-Service | `Code/tour-service/`, eigener API-Port, eigene PostgreSQL-DB und eigener DB-Benutzer | Service separat bauen, testen und starten. Die Basis-URL der Bike-API ist konfigurierbar und wird bei US3 für die Bike-Prüfung verwendet. |
| Konfiguration | API-Ports, DB-Verbindungen und Zugangsdaten je Service | Startanleitung mit Voraussetzungen und Beispielwerten ergänzen. Zugangsdaten lokal oder über Secrets bereitstellen. |

Bei Freigabe des Java-/Maven-Vorschlags dient `mvn verify` im jeweiligen Service-Verzeichnis als lokaler und automatisierter Prüfschritt. Integrationstests müssen dafür im Maven-Lifecycle eingebunden sein. [Setup (#11)](https://github.com/noahburren/M324_Biketouren/issues/11) · [Maven Build Lifecycle](https://maven.apache.org/guides/introduction/introduction-to-the-lifecycle.html)

## Pull Request · P3

| Prüfebene | Beispiele | Nachweis im PR |
|---|---|---|
| Unit-Test | Radhöhe `0`, Start = Ziel, Endzeit genau zur Startzeit | Name des fehlgeschlagenen oder bestandenen Tests |
| Integrationstest | Doppelte Rahmennummer mit Test-DB, leere Bike-Liste, Bike-API unerreichbar und keine Tour gespeichert | Testlauf mit Service und reproduzierbarem Testdatenstand |
| CI | Build und Tests in zwei getrennten Jobs, je einer für Bike und Tour | Link zum Actions-Lauf mit beiden Checks |

**Geplante Probe für den Merge-Schutz**

Voraussetzung ist, dass die beiden Checks in GitHub für `main` erforderlich sind.

1. Im Test-PR für Radhöhe `0` vorübergehend `201` statt `400` erwarten. Der Bike-Check muss fehlschlagen und der Merge gesperrt sein.
2. Erwartung auf `400` zurücksetzen und erneut pushen. Den erfolgreichen Lauf und die Freigabe der erforderlichen Checks dokumentieren.
3. Beide Actions-Läufe im PR verlinken. Die absichtlich falsche Erwartung bleibt im Test-PR-Verlauf.

Für den Einstieg sollen beide Jobs bei jedem Pull Request auf `main` starten. So liefern auch reine Doku-PRs beide erforderlichen Checks. [CI (#15)](https://github.com/noahburren/M324_Biketouren/issues/15) · [GitHub · Übersprungene Workflows](https://docs.github.com/en/actions/how-tos/manage-workflow-runs/skip-workflow-runs)

## Deployment · Smoke-Test

| Schritt | Erwartetes Ergebnis |
|---|---|
| 1 · `POST /bikes` mit neuer Test-Rahmennummer | `201`. Bike-ID aus der Antwort übernehmen. |
| 2 · `GET /bikes` | `200`. Die zurückgegebene Liste enthält die Bike-ID aus Schritt 1. |
| 3 · `POST /tours` mit dieser Bike-ID und gültigen Tourdaten | `201`. Antwort enthält die gespeicherte Tour. |

Für den Nachweis Umgebung, Release-Tag oder Commit, HTTP-Status pro Schritt und den Link zum Deployment-Lauf festhalten. Bei Fehlern zuerst die Logs des betroffenen Service prüfen, bei Schritt 3 zusätzlich die konfigurierte Bike-API-URL und deren Erreichbarkeit. [Deployment (#16)](https://github.com/noahburren/M324_Biketouren/issues/16)
