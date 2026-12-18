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

## Build und Tests

Für die Tests brauchst du keine laufende Datenbank.

```powershell
.\mvnw.cmd verify
```
