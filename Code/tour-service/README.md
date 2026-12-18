# Tour-Service

Spring Boot service mit Java 21. Der Service läuft standardmässig auf Port `8082`.

Diese Anleitung beschreibt den lokalen Start unter Windows mit PowerShell. Du kannst den Service entweder ohne Datenbank starten oder mit PostgreSQL testen.

## Voraussetzungen

- JDK 21 installiert; `JAVA_HOME` zeigt auf dieses JDK.
- Für den PostgreSQL-Weg: Docker Desktop installiert und gestartet.

Öffne PowerShell im Projektverzeichnis `M324_Biketouren\Code\tour-service`. Wenn du im Repository-Hauptverzeichnis stehst, wechsle mit:

```powershell
cd .\M324_Biketouren\Code\tour-service
```

Prüfe Java:

```powershell
java -version
```

Die Ausgabe muss Version 21 anzeigen. Falls `JAVA_HOME` noch nicht gesetzt ist, setze es für dieses PowerShell-Fenster auf den Installationspfad deines JDKs, zum Beispiel:

Ohne PostgreSQL mit dem Profil `setup`:

```powershell
.\mvnw.cmd spring-boot:run '-Dspring-boot.run.profiles=setup'

```powershell
$env:JAVA_HOME = "C:\Pfad\zu\deinem\jdk-21"
```

## Option A: Ohne PostgreSQL starten

Verwende das Profil `setup`, wenn du den Service nur starten und den Health-Check testen möchtest. Dieses Profil deaktiviert die DataSource-Konfiguration; Datenbankzugangsdaten und Docker sind dafür nicht nötig.

```powershell
.\mvnw.cmd spring-boot:run '-Dspring-boot.run.profiles=setup'
```

## Option B: Mit PostgreSQL starten

### 1. Passwort für die lokale Datenbank festlegen

Wähle ein Passwort für den lokalen Entwicklungsgebrauch:

```powershell
$env:TOUR_DB_PASSWORD = "mein-lokales-passwort"
```

Der Tour-Service verwendet standardmässig Datenbank `tour_db`, Benutzer `tour_user`, Host `localhost` und Port `5433`. Diese Werte und weitere Einstellungen sind in [`application.properties`](src/main/resources/application.properties) definiert. Eine Übersicht der Variablen gibt es in [`Code/.env.example`](../.env.example). Beim direkten Start mit Maven wird eine `.env`-Datei nicht automatisch geladen; setze benötigte Variablen deshalb in PowerShell.

### 2. PostgreSQL starten

Stelle sicher, dass Docker Desktop läuft. Erstelle dann den PostgreSQL-17-Container mit dem Passwort aus Schritt 1:

```powershell
docker run -d --name tour-db `
  -e POSTGRES_DB=tour_db `
  -e POSTGRES_USER=tour_user `
  -e "POSTGRES_PASSWORD=$env:TOUR_DB_PASSWORD" `
  -v tour-db-data:/var/lib/postgresql/data `
  -p 5433:5432 postgres:17
```

Wenn der Container bereits existiert, starte ihn stattdessen:

```powershell
docker start tour-db
```

Bei einem bestehenden Container muss `TOUR_DB_PASSWORD` auf das Passwort gesetzt sein, mit dem die Datenbank ursprünglich initialisiert wurde. Ein später geänderter Umgebungswert ändert das Passwort in einer bereits initialisierten Datenbank nicht.

### 3. Tour-Service mit Datenbankverbindung starten

Führe den Startbefehl im selben PowerShell-Fenster aus, in dem du `TOUR_DB_PASSWORD` gesetzt hast. Verwende hier **nicht** das `setup`-Profil:

```powershell
.\mvnw.cmd spring-boot:run
```

Wenn du die Bike-Service-Integration verwendest, muss der Bike-Service ebenfalls laufen. Lokal verwendet der Tour-Service standardmässig `http://localhost:8081` als Bike-API-Adresse (`BIKE_API_URL`).

## Prüfen und beenden

Rufe nach dem Start den Health-Check auf:

```text
http://localhost:8082/actuator/health
```

Bei erfolgreichem Start sollte die Antwort `{"status":"UP"}` enthalten. Beende den Service im Terminal mit `Ctrl+C`. Der PostgreSQL-Container bleibt dabei aktiv; bei späteren Starts kannst du ihn mit `docker start tour-db` wieder starten.

## Build und Tests

Die Tests benötigen keine laufende Datenbank:

```powershell
.\mvnw.cmd verify
>>>>>>> origin/main
```

Mit PostgreSQL das Passwort und bei Bedarf weitere Werte aus [`Code/.env.example`](../.env.example) setzen:

```powershell
$env:TOUR_DB_PASSWORD = "<eigenes Passwort>"
.\mvnw.cmd spring-boot:run
```

Health-Check: `http://localhost:8082/actuator/health`
