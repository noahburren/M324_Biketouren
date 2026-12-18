# Bike-Service

Der Bike-Service verwendet Java 21 und PostgreSQL 17. Lokal läuft er standardmässig auf Port `8081`.

## Voraussetzungen

- JDK 21 installiert
- Docker Desktop gestartet

Öffne PowerShell im Verzeichnis `Code\bike-service`. Setze `JAVA_HOME` auf dein JDK 21 und prüfe die Version. Ersetze den Pfad bei Bedarf.

```powershell
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-21'
& "$env:JAVA_HOME\bin\java.exe" -version
```

## Bike-Service mit PostgreSQL starten

1. **Datenbankpasswort und Port setzen.** Falls `Code\.env` fehlt, kopiere die Vorlage und trage dort unter `BIKE_DB_PASSWORD` dein lokales Passwort ein. Bei einem vorhandenen Datenvolume gilt das Passwort, mit dem PostgreSQL ursprünglich initialisiert wurde.

   ```powershell
   Copy-Item ..\.env.example ..\.env
   ```

   Lade Passwort und Port in das aktuelle PowerShell-Fenster. Der Standardport ist `5432`. Wenn ein Container bereits existiert, muss `BIKE_DB_PORT` dem veröffentlichten Host-Port entsprechen. Den Port kannst du mit `docker port bike-db 5432/tcp` prüfen, sobald der Container läuft.

   ```powershell
   $env:BIKE_DB_PORT = '5432'
   $env:BIKE_DB_PASSWORD = $null
   foreach ($line in Get-Content ..\.env) {
       if ($line -match '^(BIKE_DB_PASSWORD|BIKE_DB_PORT)=(.*)$') {
           [Environment]::SetEnvironmentVariable($Matches[1], $Matches[2], 'Process')
       }
   }
   if (-not $env:BIKE_DB_PASSWORD) { throw 'BIKE_DB_PASSWORD fehlt in Code/.env.' }
   ```

2. **PostgreSQL starten.** Wenn der Container `bike-db` bereits existiert, verwende `docker start bike-db`. Andernfalls erstelle ihn mit dem folgenden Befehl. Docker verwendet das vorhandene Volume `bike-db-data` oder legt es beim ersten Start an.

   ```powershell
   $env:POSTGRES_PASSWORD = $env:BIKE_DB_PASSWORD
   docker run -d --name bike-db `
     -e POSTGRES_DB=bike_db `
     -e POSTGRES_USER=bike_user `
     -e POSTGRES_PASSWORD `
     -v bike-db-data:/var/lib/postgresql/data `
     -p "127.0.0.1:${env:BIKE_DB_PORT}:5432" postgres:17
   Remove-Item Env:POSTGRES_PASSWORD
   ```

   Prüfe die Bereitschaft mit `docker exec bike-db pg_isready -h 127.0.0.1 -U bike_user -d bike_db`. Sobald PostgreSQL `accepting connections` meldet, kannst du den Dienst starten.

3. **Bike-Service starten.** Führe im selben PowerShell-Fenster den regulären Startbefehl aus.

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

   Mit installiertem Maven kannst du auch `mvn spring-boot:run` verwenden. Der Dienst verbindet sich lokal mit `bike_db` als `bike_user` auf dem in Schritt 1 gesetzten Port. Weitere Umgebungsvariablen stehen in [`Code/.env.example`](../.env.example).

## Prüfen und beenden

Rufe in einem zweiten PowerShell-Fenster den Health-Check auf. Die Antwort sollte `{"status":"UP"}` enthalten.

```powershell
Invoke-RestMethod http://localhost:8081/actuator/health
```

Beende den Dienst mit `Ctrl+C`. PostgreSQL läuft dabei weiter. Du kannst den Container mit `docker stop bike-db` anhalten und später mit `docker start bike-db` wieder starten.

## Ohne Docker ausprobieren

Verwende das Profil `setup`, wenn du den Service ohne Docker starten und ausprobieren möchtest. Dieses Profil verwendet statt PostgreSQL eine In-Memory-Datenbank (H2 im PostgreSQL-Modus). Flyway legt darin dasselbe Schema an. Erfasste Bikes gehen beim Beenden verloren. Datenbankzugangsdaten und Docker sind dafür nicht nötig.

```powershell
.\mvnw.cmd spring-boot:run '-Dspring-boot.run.profiles=setup'
```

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

## API · US2 Alle Bikes auslesen

`GET /bikes` liefert alle gespeicherten Bikes als JSON-Array, aufsteigend nach `id` sortiert. Jedes Bike hat dasselbe Format wie die Antwort von `POST /bikes`.

```powershell
Invoke-RestMethod http://localhost:8081/bikes
```

Antwort `200`:

```json
[{"id": 1, "type": "Mountainbike", "frameNumber": "WTU123", "wheelSize": 29.00, "createdAt": "2026-12-18T10:17:54.401208Z"},
 {"id": 2, "type": "Rennrad", "frameNumber": "RR-1", "wheelSize": 27.50, "createdAt": "2026-12-18T10:17:54.442047Z"}]
```

| Fall | Status |
|---|---|
| Keine Bikes gespeichert | `200` mit `[]` |
| Bikes vorhanden | `200` mit allen Bikes |
| Datenbank nicht erreichbar | `500` im gleichen Fehlerformat, ohne interne Details (SQL, Host) |

```json
{"status": 500, "error": "Internal Server Error",
 "message": "Interner Serverfehler: Die Daten konnten nicht geladen werden", "fieldErrors": []}
```

## Build und Tests

```powershell
.\mvnw.cmd verify
```

- **Surefire** (`BikeApiTests`, `BikeListTests`, `BikeServiceTest`, `BikeControllerTest`, `BikeServiceApplicationTests`) läuft gegen die In-Memory-Datenbank oder mit Mocks und braucht weder PostgreSQL noch Docker.
- **Failsafe** (`BikeApiPostgresIT`, `BikeListPostgresIT`, Lasttest `BikeListLoadIT`) führt dieselben Testfälle mit Testcontainers gegen PostgreSQL 17 aus. Dafür muss Docker Desktop laufen. Ohne Docker werden diese Tests übersprungen und nicht als Fehler gezählt.

Die Testfälle stehen in [`AbstractBikeApiTest`](src/test/java/ch/tbz/bikeservice/bike/AbstractBikeApiTest.java): Erfolg, jedes fehlende Pflichtfeld, leerer Text, Radhöhe `0`, `-1` und `-0.5`, ungültiges JSON, doppelte Rahmennummer sowie die DB-Constraints direkt per SQL. Nach jedem Fehlerfall prüfen sie, dass nichts gespeichert wurde.

Die Tests für `GET /bikes` und die Ergebnisse des Lasttests mit 10'000 Bikes stehen im [Testnachweis](../../Dokumentation/Testnachweis.md).
