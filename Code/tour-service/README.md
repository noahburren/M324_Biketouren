# Tour-Service

Der Tour-Service verwendet Java 21 und PostgreSQL 17. Lokal läuft er standardmässig auf Port `8082`.

## Voraussetzungen

- JDK 21 installiert
- Docker Desktop gestartet

Öffne PowerShell im Verzeichnis `Code\tour-service`. Setze `JAVA_HOME` auf dein JDK 21 und prüfe die Version. Ersetze den Pfad bei Bedarf.

```powershell
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-21'
& "$env:JAVA_HOME\bin\java.exe" -version
```

## Tour-Service mit PostgreSQL starten

1. **Datenbankpasswort setzen.** Falls `Code\.env` fehlt, kopiere die Vorlage und trage dort unter `TOUR_DB_PASSWORD` dein lokales Passwort ein.

   ```powershell
   Copy-Item ..\.env.example ..\.env
   ```

   Lade das Passwort in das aktuelle PowerShell-Fenster. Bei einem vorhandenen Datenvolume gilt das Passwort, mit dem PostgreSQL ursprünglich initialisiert wurde.

   ```powershell
   $passwordLine = Get-Content ..\.env | Where-Object { $_ -match '^TOUR_DB_PASSWORD=' } | Select-Object -First 1
   if (-not $passwordLine) { throw 'TOUR_DB_PASSWORD fehlt in Code/.env.' }
   $env:TOUR_DB_PASSWORD = $passwordLine.Substring('TOUR_DB_PASSWORD='.Length)
   if (-not $env:TOUR_DB_PASSWORD) { throw 'TOUR_DB_PASSWORD ist leer.' }
   ```

2. **PostgreSQL starten.** Wenn der Container `tour-db` bereits existiert, verwende `docker start tour-db`. Andernfalls erstelle ihn mit dem folgenden Befehl. Docker verwendet das vorhandene Volume `tour-db-data` oder legt es beim ersten Start an.

   ```powershell
   $env:POSTGRES_PASSWORD = $env:TOUR_DB_PASSWORD
   docker run -d --name tour-db `
     -e POSTGRES_DB=tour_db `
     -e POSTGRES_USER=tour_user `
     -e POSTGRES_PASSWORD `
     -v tour-db-data:/var/lib/postgresql/data `
     -p 127.0.0.1:5433:5432 postgres:17
   Remove-Item Env:POSTGRES_PASSWORD
   ```

   Prüfe die Bereitschaft mit `docker exec tour-db pg_isready -h 127.0.0.1 -U tour_user -d tour_db`. Sobald PostgreSQL `accepting connections` meldet, kannst du den Dienst starten.

3. **Tour-Service starten.** Führe im selben PowerShell-Fenster den regulären Startbefehl aus.

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

   Mit installiertem Maven kannst du auch `mvn spring-boot:run` verwenden. Der Dienst verbindet sich standardmässig mit `localhost:5433/tour_db` als `tour_user`. Weitere Umgebungsvariablen stehen in [`Code/.env.example`](../.env.example). Setze bei Bedarf abweichende Werte im selben Fenster. Für Aufrufe an die Bike-API verwendet der Tour-Service standardmässig `http://localhost:8081`.

## Prüfen und beenden

Rufe in einem zweiten PowerShell-Fenster den Health-Check auf. Die Antwort sollte `{"status":"UP"}` enthalten.

```powershell
Invoke-RestMethod http://localhost:8082/actuator/health
```

Beende den Dienst mit `Ctrl+C`. PostgreSQL läuft dabei weiter. Du kannst den Container mit `docker stop tour-db` anhalten und später mit `docker start tour-db` wieder starten.

## Build und Tests

Für die Tests brauchst du keine laufende Datenbank.

```powershell
.\mvnw.cmd verify
```
