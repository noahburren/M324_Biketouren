# Bike-Service

Spring Boot mit Java 21 und Maven. Läuft auf Port `8081`.

## Voraussetzungen

- JDK 21, `JAVA_HOME` muss darauf zeigen

```powershell
$env:JAVA_HOME = "C:\Program Files\Microsoft\jdk-21.0.13.103-hotspot"
```

## Build

```powershell
.\mvnw.cmd verify
```

## Start

Ohne PostgreSQL mit dem Profil `setup`:

```powershell
.\mvnw.cmd spring-boot:run '-Dspring-boot.run.profiles=setup'
```

Mit PostgreSQL das Passwort und bei Bedarf weitere Werte aus [`Code/.env.example`](../.env.example) setzen:

```powershell
$env:BIKE_DB_PASSWORD = "<eigenes Passwort>"
.\mvnw.cmd spring-boot:run
```

Health-Check: `http://localhost:8081/actuator/health`
