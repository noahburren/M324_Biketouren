# Bike-Service

Spring Boot service mit Java 21. Der Service läuft standardmässig auf Port `8081`.

Diese Anleitung beschreibt den lokalen Start unter Windows mit PowerShell. Du kannst den Service entweder ohne Datenbank starten oder mit PostgreSQL testen.

## Voraussetzungen

- JDK 21 installiert; `JAVA_HOME` zeigt auf dieses JDK.
- Für den PostgreSQL-Weg: Docker Desktop installiert und gestartet.

Öffne PowerShell im Projektverzeichnis `M324_Biketouren\Code\bike-service`. Wenn du im Repository-Hauptverzeichnis stehst, wechsle mit:

```powershell
cd .\M324_Biketouren\Code\bike-service
```

Prüfe Java:

```powershell
java -version
```

Die Ausgabe muss Version 21 anzeigen. Falls `JAVA_HOME` noch nicht gesetzt ist, setze es für dieses PowerShell-Fenster auf den Installationspfad deines JDKs, zum Beispiel:

```powershell
$env:JAVA_HOME = "C:\Pfad\zu\deinem\jdk-21"
```

## Option A: Ohne PostgreSQL starten

Verwende das Profil `setup`, wenn du den Service ohne Docker starten und ausprobieren möchtest. Dieses Profil verwendet statt PostgreSQL eine In-Memory-Datenbank (H2 im PostgreSQL-Modus). Flyway legt darin dasselbe Schema an. Erfasste Bikes gehen beim Beenden verloren. Datenbankzugangsdaten und Docker sind dafür nicht nötig.

```powershell
.\mvnw.cmd spring-boot:run '-Dspring-boot.run.profiles=setup'
```

Mit PostgreSQL das Passwort und bei Bedarf weitere Werte aus [`Code/.env.example`](../.env.example) setzen:

```powershell
$env:BIKE_DB_PASSWORD = "<eigenes Passwort>"
.\mvnw.cmd spring-boot:run
```

Health-Check: `http://localhost:8081/actuator/health`

## Option B: Mit PostgreSQL starten

### 1. Passwort für die lokale Datenbank festlegen

Wähle ein Passwort für den lokalen Entwicklungsgebrauch. Verwende dasselbe Passwort beim Erstellen der Datenbank und beim Starten des Services:

```powershell
$env:BIKE_DB_PASSWORD = "mein-lokales-passwort"
```

Die übrigen Verbindungswerte haben lokale Standardwerte: Datenbank `bike_db`, Benutzer `bike_user`, Host `localhost` und Port `5432`. Die Einstellungen sind in [`application.properties`](src/main/resources/application.properties) definiert. Eine Übersicht der Variablen gibt es in [`Code/.env.example`](../.env.example). Beim direkten Start mit Maven wird eine `.env`-Datei nicht automatisch geladen; setze benötigte Variablen deshalb in PowerShell.

### 2. PostgreSQL starten

Stelle sicher, dass Docker Desktop läuft. Erstelle dann den PostgreSQL-17-Container mit dem Passwort aus Schritt 1:

```powershell
docker run -d --name bike-db `
  -e POSTGRES_DB=bike_db `
  -e POSTGRES_USER=bike_user `
  -e "POSTGRES_PASSWORD=$env:BIKE_DB_PASSWORD" `
  -v bike-db-data:/var/lib/postgresql/data `
  -p 5432:5432 postgres:17
```

Wenn der Container bereits existiert, starte ihn stattdessen:

```powershell
docker start bike-db
```

Bei einem bestehenden Container muss `BIKE_DB_PASSWORD` auf das Passwort gesetzt sein, mit dem die Datenbank ursprünglich initialisiert wurde. Ein später geänderter Umgebungswert ändert das Passwort in einer bereits initialisierten Datenbank nicht.

### 3. Bike-Service mit Datenbankverbindung starten

Führe den Startbefehl im selben PowerShell-Fenster aus, in dem du `BIKE_DB_PASSWORD` gesetzt hast. Verwende hier **nicht** das `setup`-Profil:

```powershell
.\mvnw.cmd spring-boot:run
```

## Prüfen und beenden

Rufe nach dem Start den Health-Check auf:

```text
http://localhost:8081/actuator/health
```

Bei erfolgreichem Start sollte die Antwort `{"status":"UP"}` enthalten. Beende den Service im Terminal mit `Ctrl+C`. Der PostgreSQL-Container bleibt dabei aktiv; bei späteren Starts kannst du ihn mit `docker start bike-db` wieder starten.

## API · US1 Bike erfassen

`POST /bikes` erfasst ein Bike. ID und Erstellungsdatum erzeugt der Server, Werte dafür im Request werden ignoriert. Leerzeichen am Anfang und Ende von `type` und `frameNumber` werden entfernt.

| Feld | Typ | Regel |
|---|---|---|
| `type` | Text | Pflicht, nicht leer, höchstens 100 Zeichen |
| `frameNumber` | Text | Pflicht, nicht leer, höchstens 100 Zeichen, eindeutig |
| `wheelSize` | Zahl (Zoll) | Pflicht, grösser als 0, höchstens 3 Vor- und 2 Nachkommastellen |

```powershell
Invoke-RestMethod -Method Post -Uri http://localhost:8081/bikes -ContentType 'application/json' `
  -Body '{"type": "Mountainbike", "frameNumber": "WTU123", "wheelSize": 29}'
```

Antwort `201`:

```json
{"id": 1, "type": "Mountainbike", "frameNumber": "WTU123", "wheelSize": 29, "createdAt": "2026-12-18T08:30:00.123456Z"}
```

| Fall | Status |
|---|---|
| Gültiges Bike | `201` mit dem gespeicherten Bike |
| Fehlendes oder leeres Pflichtfeld, Radhöhe ≤ 0, kein gültiges JSON | `400` |
| Rahmennummer existiert bereits | `409` |

Fehler haben immer dasselbe Format. `fieldErrors` nennt Feld und Grund:

```json
{"status": 400, "error": "Bad Request", "message": "Validierung fehlgeschlagen",
 "fieldErrors": [{"field": "wheelSize", "reason": "muss grösser als 0 sein"}]}
```

Das Schema steht als Flyway-Migration in [`V1__create_bike.sql`](src/main/resources/db/migration/V1__create_bike.sql). Die Datenbank sichert die Pflichtfelder mit `NOT NULL`, die Rahmennummer mit `UNIQUE` und die Radhöhe mit `CHECK (wheel_size > 0)` ab.

## Build und Tests

```powershell
.\mvnw.cmd verify
```

- **Surefire** (`BikeApiTests`, `BikeServiceApplicationTests`) läuft gegen die In-Memory-Datenbank und braucht weder PostgreSQL noch Docker.
- **Failsafe** (`BikeApiPostgresIT`) führt dieselben Testfälle mit Testcontainers gegen PostgreSQL 17 aus. Dafür muss Docker Desktop laufen. Ohne Docker wird dieser Test übersprungen und nicht als Fehler gezählt.

Die Testfälle stehen in [`AbstractBikeApiTest`](src/test/java/ch/tbz/bikeservice/bike/AbstractBikeApiTest.java): Erfolg, jedes fehlende Pflichtfeld, leerer Text, Radhöhe `0`, `-1` und `-0.5`, ungültiges JSON, doppelte Rahmennummer sowie die DB-Constraints direkt per SQL. Nach jedem Fehlerfall prüfen sie, dass nichts gespeichert wurde.
