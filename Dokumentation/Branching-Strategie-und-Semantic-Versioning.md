# D2 · Branching-Strategie und Semantic Versioning

[Dokumentationsübersicht](README.md) · [D2 im Repository (#22)](https://github.com/noahburren/M324_Biketouren/pull/22)

## Branches und Merge

Wir verwenden einen vereinfachten GitHub Flow. `main` ist der gemeinsame stabile Stand. Kurzlebige Branches erlauben parallele Arbeit mit wenig Abstimmungsaufwand und ohne zusätzlichen `develop`-Branch.

| Branch | Zweck | Beispiel |
|---|---|---|
| `main` | Stabiler Projektstand | `main` |
| `feature/*` | Neue Funktion | `feature/12-create-bike` |
| `fix/*` | Fehlerkorrektur | `fix/12-duplicate-frame-number` |
| `docs/*` | Dokumentation | `docs/update-local-setup` |
| `chore/*` | Technische oder organisatorische Änderung | `chore/15-ci-pipeline` |

- Branch-Namen sind englisch und kleingeschrieben. Wörter werden mit Bindestrichen getrennt. Muster `<typ>/<issue-id>-<beschreibung>`, die Issue-ID ist optional.
- Temporäre Branches aus aktuellem `main` erstellen. Zum Aktualisieren darf `main` in den eigenen Branch integriert werden. Merges zwischen temporären Branches vermeiden.
- Änderungen an `main` über einen Pull Request einreichen. Ein anderes Teammitglied prüft den PR. Sobald CI eingerichtet ist, müssen die erforderlichen Checks erfolgreich sein.
- In der Regel per Squash Merge integrieren, damit eine zusammengehörige Änderung als ein Commit auf `main` erscheint. Danach den temporären Branch löschen.

```mermaid
flowchart LR
    M["Aktueller main"] --> B["feature/12-create-bike"]
    B --> C["Änderung und Tests"]
    C --> P["Pull Request auf main"]
    P --> R["Review und erforderliche CI-Checks"]
    R --> S["Squash Merge in main"]
    S --> D["Branch löschen"]
```

### Beispiel mit US1

1. [Issue #12](https://github.com/noahburren/M324_Biketouren/issues/12) auf `In progress` setzen und `feature/12-create-bike` aus aktuellem `main` erstellen.
2. Änderung und Tests committen, Branch pushen und im Pull Request mit `Closes #12` auf das Issue verweisen.
3. Review und erforderliche Checks abschliessen, per Squash Merge integrieren, Branch löschen und das Issue auf `Done` setzen.

## Versionierung

| Teil | Wann erhöhen? | Beispiel |
|---|---|---|
| `MAJOR` | Ab `1.0.0` bei inkompatibler Änderung der öffentlichen Schnittstelle | `1.2.0` → `2.0.0` |
| `MINOR` | Abwärtskompatible neue Funktion. In der Startphase für neue Funktionen. | `0.1.0` → `0.2.0` |
| `PATCH` | Abwärtskompatible Fehlerkorrektur | `0.2.0` → `0.2.1` |

- Start bei `0.1.0`. Bis zum ersten stabilen Release `1.0.0` können sich Schnittstellen ändern.
- Bei **MAJOR** gehen MINOR und PATCH auf null, bei **MINOR** geht PATCH auf null.
- Reine Doku-Änderungen brauchen keinen neuen Release. Bei technischen Änderungen zählt die Auswirkung auf die Anwendung. Mehrere PRs können in einem Release zusammenkommen.
- Releases markieren den geprüften Stand auf `main` mit einem Git-Tag. GitHub Releases können die Änderungen zum Tag zusammenfassen. Zu jedem Release sind zwei versionierte Images in GHCR vorgesehen. Docker Compose verwendet für die lokale Abnahme die geprüften Release-Tags.

Beispiel für den ersten Release, sobald der Stand geprüft ist.

```bash
git switch main
git pull --ff-only
git tag -a v0.1.0 -m "Initial project release"
git push origin v0.1.0
```

## Nächste Schritte

- [CI (#15)](https://github.com/noahburren/M324_Biketouren/issues/15) automatisiert Builds und Tests für beide Services bei Pull Requests.
- [CD und lokale Abnahme (#16)](https://github.com/noahburren/M324_Biketouren/issues/16) liefert die Release-Images für die Abnahme auf dem Demo-Rechner.
- Zum Projektabschluss prüft das Team die Strategie und hält Änderungsbedarf hier fest.

## Quellen

- [GitHub Flow](https://docs.github.com/en/get-started/using-github/github-flow)
- [GitHub · Merge-Methoden](https://docs.github.com/en/pull-requests/reference/pull-request-merges)
- [GitHub · Branch-Schutz](https://docs.github.com/en/repositories/configuring-branches-and-merges-in-your-repository/managing-protected-branches/about-protected-branches)
- [Semantic Versioning 2.0.0](https://semver.org/)
- [Git · Tagging](https://git-scm.com/book/en/v2/Git-Basics-Tagging)
- [GitHub · Releases](https://docs.github.com/en/repositories/releasing-projects-on-github/about-releases)
