# M324_Biketouren

Biketouren ist ein Backend-Projekt im Modul M324. Im MVP lassen sich Bikes erfassen und auslesen sowie Touren erfassen. Frontend, Authentifizierung und Benutzerverwaltung liegen ausserhalb des MVP. [Backlog und Akzeptanzkriterien](Dokumentation/Backlog.md)

## Team

- Noah
- Zakria
- Luca
- Yannik
- Amir

## Projektstatus

- **Architektur** · Zwei unabhängig buildbare, testbare und deploybare Services mit je eigener Datenbank unter PostgreSQL 17. Beide nutzen Java 21, Spring Boot und Maven. [Technologieentscheid](Dokumentation/Technologie.md#technologieentscheid)
- **Umsetzungsstand** · Der Branch enthält bisher die Dokumentation. Service-Setup, API und CI/CD sind geplant. [Service-Setup und technische Prüfungen](Code/README.md)
- **CI und Abnahme** · GitHub Actions soll beide Services getrennt prüfen. Für die lokale Abnahme auf dem Demo-Rechner sind versionierte Release-Images aus der GitHub Container Registry (GHCR) und Docker Compose vorgesehen. [CI (#15)](https://github.com/noahburren/M324_Biketouren/issues/15) · [CD und lokale Abnahme (#16)](https://github.com/noahburren/M324_Biketouren/issues/16)

## Einstieg

- [Service-Setup](Code/README.md)
- [Projektdokumentation](Dokumentation/README.md)
- [Theorie](Theorie/README.md)
- [Arbeitsprozesse und Rotation](Dokumentation/Arbeitsprozesse.md)
- [GitHub-Issues](https://github.com/noahburren/M324_Biketouren/issues)
- [GitHub Project · Kanban-Board](https://github.com/users/noahburren/projects/4/views/1)

## Gemeinsames Zeitlogging

- [Zeitlogging](https://tbzedu-my.sharepoint.com/:x:/g/personal/yannik_scherer_edu_tbz_ch/cQpz8pxu4mkhR59iu-mvACaXEgUC3KDHiE_V1ljtHO-4cGE1CA)

## Externe individuelle Lernjournale

- [Lernjournal - Luca](https://github.com/Brandleee/M324_Lernjournal)
- [Lernjournal - Noah](https://github.com/noahburren/M324_Lernjournal)
- [Lernjournal - Yannik](https://gitlab.com/yannik.rer/lernjournal)
