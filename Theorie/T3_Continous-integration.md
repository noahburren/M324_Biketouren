# T3 – Continuous Integration

[Theorieübersicht](README.md) · [KI-Nachweis zu T3](../Dokumentation/KI-Nachweis.md#t3--continuous-integration)

## 1. Was ist Continuous Integration und wie wird es umgesetzt?

Continuous Integration (CI) ist eine Methode der Softwareentwicklung, bei der Entwickler ihre Codeänderungen regelmässig in einen gemeinsamen Hauptbranch, beispielsweise `main`, integrieren. Das Ziel ist es, Fehler und Konflikte möglichst früh zu erkennen, anstatt diese erst am Ende der Entwicklung beheben zu müssen.

Martin Fowler empfiehlt, Änderungen mindestens einmal täglich zu integrieren. DORA betont zusätzlich, dass Fehler im Hauptbranch möglichst schnell behoben werden sollen. Beide Ansätze zeigen, dass häufige Integration und schnelle Rückmeldungen wichtige Bestandteile von CI sind.

### Technische Umsetzung

Continuous Integration wird mithilfe automatisierter Pipelines umgesetzt. Eine solche Pipeline kann beispielsweise durch einen Push oder einen Pull Request ausgelöst werden.

Bei GitHub Actions wird die Pipeline in einer YAML-Datei innerhalb des Repositories definiert. Ein Runner führt anschliessend die festgelegten Arbeitsschritte aus. Dazu gehören beispielsweise:

- Installation der benötigten Abhängigkeiten
- Kompilierung und Build der Anwendung
- Ausführung automatisierter Tests
- Überprüfung der Codequalität
- Bereitstellung der Ergebnisse und Logs

Schlägt eine Prüfung fehl, erhält das Team eine direkte Rückmeldung und kann den Fehler beheben. Durch entsprechende Branch-Regeln kann zusätzlich verhindert werden, dass fehlerhafter Code in den Hauptbranch gelangt.

### Ablauf einer CI-Pipeline

```mermaid
flowchart LR
    A[Codeänderung] --> B[Pull Request]
    B --> C[Automatisierter Build und Tests]
    C -->|Fehlgeschlagen| D[Fehler beheben]
    D --> B
    C -->|Erfolgreich| E[Code-Review]
    E --> F[Merge in main]
    F --> G[Gemeinsamen Stand prüfen]
```

### Bezug zu P3

Für Biketouren ist GitHub Actions vorgesehen. Bei Pull Requests sollen Build- und Testjobs für beide Services unabhängig laufen. [CI (#15)](https://github.com/noahburren/M324_Biketouren/issues/15)

Ein möglicher Unit-Test für US3 prüft, dass die Endzeit nach der Startzeit liegt. Sind beide Zeiten gleich, muss die Validierung die Eingabe ablehnen. Für den CI-Nachweis könnte das Team prüfen, ob ein Fehler in dieser Regel den Test fehlschlagen lässt und ob er nach der Korrektur wieder besteht. [US3 (#14)](https://github.com/noahburren/M324_Biketouren/issues/14)

### Quellen

- [Martin Fowler – Continuous Integration](https://martinfowler.com/articles/continuousIntegration.html)
- [DORA – Continuous Integration](https://dora.dev/capabilities/continuous-integration/)
- [GitHub Docs – Understanding GitHub Actions](https://docs.github.com/en/actions/about-github-actions/understanding-github-actions)
- [GitHub Docs – About protected branches](https://docs.github.com/en/repositories/configuring-branches-and-merges-in-your-repository/managing-protected-branches/about-protected-branches)

## 2. Was sind die Vor- und Nachteile von CI?

Continuous Integration bringt verschiedene Vorteile für die Softwareentwicklung und die Zusammenarbeit im Team. Gleichzeitig entsteht ein zusätzlicher Aufwand für die Einrichtung und Wartung der automatisierten Prozesse.

### Vorteile

| Vorteil                 | Erklärung                                                                                       |
| ----------------------- | ----------------------------------------------------------------------------------------------- |
| Frühe Fehlererkennung   | Fehler werden durch automatisierte Tests bereits während der Entwicklung erkannt.               |
| Weniger Merge-Konflikte | Durch die regelmässige Integration entstehen weniger grosse Unterschiede zwischen den Branches. |
| Schnelle Rückmeldung    | Entwickler erfahren zeitnah, ob ihre Änderungen funktionieren.                                  |
| Höhere Codequalität     | Automatisierte Prüfungen helfen dabei, Fehler und Qualitätsprobleme zu reduzieren.              |
| Zeitersparnis           | Wiederkehrende Prüfungen müssen nicht jedes Mal manuell durchgeführt werden.                    |
| Bessere Zusammenarbeit  | Alle Teammitglieder können den aktuellen Zustand der Anwendung und der Pipeline einsehen.       |

### Nachteile

| Nachteil               | Erklärung                                                                                      |
| ---------------------- | ---------------------------------------------------------------------------------------------- |
| Initialer Aufwand      | Die Pipeline und die automatisierten Tests müssen zuerst eingerichtet werden.                  |
| Wartungsaufwand        | Bei Änderungen am Projekt muss möglicherweise auch die Pipeline angepasst werden.              |
| Abhängigkeit von Tests | Fehler, die nicht durch Tests abgedeckt werden, können unentdeckt bleiben.                     |
| Wartezeiten            | Umfangreiche Builds und Tests können die Entwicklung verlangsamen.                             |
| Unzuverlässige Tests   | Tests können aufgrund von Umgebungsproblemen fehlschlagen, obwohl der Code korrekt ist.        |
| Ressourcenverbrauch    | Die regelmässige Ausführung von Pipelines benötigt Rechenleistung und kann Kosten verursachen. |

### Beurteilung

Der grösste Vorteil von CI besteht darin, dass Probleme frühzeitig erkannt werden und dadurch später weniger Aufwand für die Fehlerbehebung entsteht. Besonders bei Projekten mit mehreren Entwicklern ist dies hilfreich.

Eine erfolgreiche Pipeline bedeutet jedoch nicht automatisch, dass die Anwendung vollständig fehlerfrei ist. Die Aussagekraft hängt davon ab, welche Prüfungen durchgeführt werden und wie gut die Anwendung durch Tests abgedeckt ist.

Der zusätzliche Aufwand für die Einrichtung und Wartung lohnt sich insbesondere bei Projekten, an denen regelmässig mehrere Personen arbeiten.

### Bezug zu P3

Da wir unser Biketouren-Projekt im Team entwickeln, können mehrere Personen gleichzeitig Änderungen am Code vornehmen. Durch Continuous Integration können wir überprüfen, ob diese Änderungen weiterhin mit dem bestehenden Code funktionieren.

Die Pipeline kann parallel zur API-Entwicklung eingerichtet werden, sobald das Service-Setup steht. Vorgesehen sind automatisierte Builds, Unit-Tests und Integrationstests je Service. [Reihenfolge und Abhängigkeiten](../Dokumentation/Backlog.md#reihenfolge-und-abhängigkeiten)

Dabei sollten wir darauf achten, dass die Pipeline zuverlässig funktioniert und nicht unnötig lange dauert. Schlägt eine Pipeline fehl, sollte die Ursache untersucht und behoben werden, bevor die betroffenen Änderungen in den Hauptbranch übernommen werden.

### Quellen

- [Martin Fowler – Benefits of Continuous Integration](https://martinfowler.com/articles/continuousIntegration.html#BenefitsOfContinuousIntegration)
- [DORA – Continuous Integration](https://dora.dev/capabilities/continuous-integration/)
- [DORA – Test Automation](https://dora.dev/capabilities/test-automation/)

## 3. Was ist Continuous Testing, und wie wird es umgesetzt?

**Wie unterscheidet sich Continuous Testing von traditionellen Testmethoden?**

- Traditionelles Testen folgt typischerweise dem Wasserfallmodell: Das Testen ist eine eigene Phase, die nach Abschluss der Entwicklung stattfindet.
- Continuous Testing: Automatisierte Tests laufen während des gesamten Software-Entwicklungszyklus (SDLC) innerhalb der CI/CD-Pipeline und liefern bei jeder Codeänderung sofort Rückmeldung.

**Welche Rolle spielt Continuous Testing im Entwicklungszyklus?**

- Es hilft, Fehler früh zu finden, und verhindert, dass fehlerhafter Code zusammengeführt oder veröffentlicht wird.
- Da die Tests automatisiert sind, sind Releases deutlich schneller und häufiger möglich.

**Welche Arten von Tests werden dabei typischerweise automatisiert, und wie wird ihre Effektivität sichergestellt?**

- Unit-Tests, Integrationstests, API-Tests, E2E-Tests, Smoke-Tests sowie Regressions-, Security- und Performance-Tests.
- Parallelisierung: Alle Tests laufen gleichzeitig in isolierten Umgebungen, sodass die gesamte Suite nur so lange dauert wie der längste Einzeltest.
- Isolation: Parallelisierung funktioniert nur, wenn Tests unabhängig voneinander laufen und jeder Test eigene, frische Testdaten nutzt (z. B. per API erstellt und danach bereinigt).
- Umgang mit „Flaky Tests“ und Wartung: Instabile Tests werden automatisch wiederholt (begrenzte Retries), erfasst und bei wiederholten Fehlern aus den Pflichtprüfungen entfernt, bis die Ursache behoben ist. Zudem werden Testskripte laufend an Code-Änderungen angepasst.

### Quellen

- [digital.ai – Continuous Testing vs. Traditional Testing](https://digital.ai/catalyst-blog/continuous-testing-vs-traditional-testing/)
- [QA Wolf – Continuous Testing](https://www.qawolf.com/blog/continuous-testing)
- [GeeksforGeeks – Continuous Testing in Software Testing](https://www.geeksforgeeks.org/software-testing/continuous-testing-in-software-testing/)

## 4. Was ist eine Branching-Strategie, und welches sind die bekanntesten Ansätze?

- Der Trunk-Based-Ansatz ist im Vergleich besonders zu berücksichtigen.
  - Das Team definiert klare Regeln, wie Code von der lokalen Entwicklung bis in die Produktion gelangt (Vermeidung von Merge-Konflikten), sodass stets eine stabile, auslieferbare Code-Version existiert.

**Warum sind Branching-Strategien für die Versionskontrolle wichtig?**

- Long living Branches (z.B. GitFlow): Trennen Entwicklung, Releases und Hotfixes strikt voneinander; das sorgt für formale Kontrolle bei geplanten Releases, führt aber oft zu grossen, komplexen Merges und langsamerem Feedback.
- Short living Branches / Trunk-Based: Fördern kleine, tägliche Code-Änderungen, schnelle Code-Reviews und kontinuierliche Integration (CI/CD), erfordern dafür aber starke Testautomatisierung und Feature Flags für unfertige Funktionen
  **Wie beeinflussen unterschiedliche Strategien die Code-Organisation und den Arbeitsfluss in Teams?**
- Long-living Branches wie GitFlow organisieren den Code nach Release-Stand und trennen Entwicklung, Release und Hotfix. Das Team arbeitet dann oft in grossen, seltenen Merges. Trunk-based Development hält alle Änderungen auf einem gemeinsamen Branch. Das fördert kleine, häufige Integrationen, verlangt aber enge Abstimmung und Feature Flags. GitHub Flow liegt dazwischen: kurzlebige Feature-Branches werden per Pull Request geprüft und in `main` gemergt.

Für unser Biketouren-Projekt haben wir uns gemeinsam für eine vereinfachte Variante von GitHub Flow entschieden. Begründung und Regeln stehen in [D2 – Branching-Strategie und Semantic Versioning](../Dokumentation/Branching-Strategie-und-Semantic-Versioning.md#branches-und-merge).

**Welche Branching-Strategien werden häufig verwendet, und worin unterscheiden sie sich?**

| Strategie | Beschreibung | Branching-Ablauf |
|---|---|---|
| Trunk-Based Development (TBD) | Alle Entwickler integrieren kleine Änderungen mindestens täglich direkt in einen einzigen Haupt-Branch (trunk oder main) oder über extrem kurzlebige Branches (wenige Stunden); unfertige Features werden per Feature Flags verborgen gehalten – ideal für High-Speed-CI/CD und mehrfache tägliche Deployments. | `main` ← kurzer Branch (wenige Stunden) oder direkt → Deploy. Unfertige Features hinter einem Feature Flag. |
| GitHub Flow | Nutzt einen dauerhaften main-Branch (immer deploybar) sowie kurzlebige Feature-Branches, die per Pull Request geprüft und direkt in main gemergt werden – ideal für Web-Apps und kontinuierliche Bereitstellung ohne mehrere Parallelversionen. | `main` → `feature/x` → Pull Request + Review → Merge in `main` → Deploy |
| GitFlow | Verwendet mehrere dauerhafte und temporäre Branches (main, develop, feature/_, release/_, hotfix/\*) – geeignet für Produkte mit festen Release-Zyklen und mehreren gleichzeitig gepflegten Versionen, aber zu schwerfällig für kontinuierliches Deployment. | `develop` → `feature/x` → `develop` → `release/1.0` → `main` (Tag `v1.0`); Hotfix: `main` → `hotfix/x` → `main` und `develop` |
| GitLab Flow | Erweitert GitHub Flow um zusätzliche Environment-Branches (z. B. staging, production) oder Release-Branches, um Code schrittweise über verschiedene Test- und Live-Umgebungen freizugeben. | `main` → `feature/x` → Merge in `main` → `staging` → `production` |

### Quellen

- [Umer Binikhlaq – Git Branching Strategies Explained](https://umerbinikhlaq.com/blog/git-branching-strategies-explained#the-three-main-strategies)
- [GitKraken – Git Branch Strategy](https://www.gitkraken.com/learn/git/best-practices/git-branch-strategy)
- [Atlassian – Trunk-based Development](https://www.atlassian.com/continuous-delivery/continuous-integration/trunk-based-development)

## 5. Verknüpfung von Commits und Branches mit User Stories

Durch die Verknüpfung von Codeänderungen mit User Stories wird nachvollziehbar, welche Änderungen zu welcher Anforderung gehören. Dies verbessert die Zusammenarbeit, Transparenz und Fehlersuche.

Die Verknüpfung erfolgt beispielsweise über die Issue-ID:

- Branch: `feature/12-create-bike`
- Commit: `feat: add bike creation #12`
- Pull Request: `Closes #12`

```mermaid
flowchart LR
    A[Issue] --> B[Branch]
    B --> C[Commits]
    C --> D[Pull Request]
    D --> E[CI und Merge]
```

**Bezug zu P3.** Das Beispiel zu US1 zeigt, wie Branch, Commit und Pull Request auf dasselbe Issue verweisen. [D2-Beispiel](../Dokumentation/Branching-Strategie-und-Semantic-Versioning.md#beispiel-mit-us1)

### Quellen

- [GitHub – About branches](https://docs.github.com/en/pull-requests/collaborating-with-pull-requests/proposing-changes-to-your-work-with-pull-requests/about-branches)
- [GitHub – Creating a pull request](https://docs.github.com/en/pull-requests/collaborating-with-pull-requests/proposing-changes-to-your-work-with-pull-requests/creating-a-pull-request)
- [GitHub – Linking a pull request to an issue](https://docs.github.com/en/issues/tracking-your-work-with-issues/using-issues/linking-a-pull-request-to-an-issue)
- [Conventional Commits](https://www.conventionalcommits.org/en/v1.0.0/)

## 6. Merge-Strategien

Merge-Strategien bestimmen, wie Änderungen aus verschiedenen Branches integriert werden und wie die Commit-Historie dabei verändert wird.

| Strategie    | Funktionsweise                              | Vorteil                    | Nachteil                                | Verwendung                          |
| ------------ | ------------------------------------------- | -------------------------- | --------------------------------------- | ----------------------------------- |
| Merge Commit | Erstellt einen zusätzlichen Merge Commit    | Vollständige Historie      | Unübersichtlicher                       | Nachvollziehbare Entwicklung        |
| Fast-Forward | Verschiebt den Branch-Zeiger                | Keine zusätzlichen Commits | Nur ohne divergierende Historie möglich | Kurze Branches                      |
| Squash Merge | Fasst mehrere Commits zusammen              | Übersichtliche Historie    | Einzelne Commits fehlen in Main         | Abgeschlossene Features             |
| Rebase       | Setzt Commits auf einen neuen Ausgangspunkt | Lineare Historie möglich   | Neue Commit-IDs                         | Aktualisierung von Feature-Branches |

```mermaid
gitGraph
    commit id: "A"
    branch feature
    checkout feature
    commit id: "B"
    commit id: "C"
    checkout main
    commit id: "D"
    merge feature id: "Merge"
```

Das Diagramm zeigt einen Merge Commit, bei dem beide Entwicklungsverläufe erhalten bleiben.

Rebase ist keine direkte Merge-Operation, sondern dient häufig zur Vorbereitung eines Fast-Forward Merges.

**Bezug zu P3.** Das Projekt verwendet in der Regel Squash Merge. Sobald CI eingerichtet ist, müssen die erforderlichen Checks vor dem Merge erfolgreich sein. [D2](../Dokumentation/Branching-Strategie-und-Semantic-Versioning.md#branches-und-merge)

### Quellen

- [Git – Merge](https://git-scm.com/docs/git-merge)
- [Git – Rebase](https://git-scm.com/docs/git-rebase)
- [GitHub – About pull request merges](https://docs.github.com/en/pull-requests/collaborating-with-pull-requests/incorporating-changes-from-a-pull-request/about-pull-request-merges)

## 7. Semantic Versioning & Mono- vs. Multirepo

### Was ist das?

Eine Regel, wie man Versionsnummern vergibt. Format:

```
MAJOR.MINOR.PATCH   →   z. B. 2.4.1
```

### Die Regeln

| Teil      | Wann erhöhen?                                         | Beispiel          |
| --------- | ----------------------------------------------------- | ----------------- |
| **MAJOR** | Etwas ist **nicht mehr kompatibel** (Breaking Change) | 1.7.3 → **2**.0.0 |
| **MINOR** | **Neue Funktion**, alles Alte funktioniert weiter     | 1.7.3 → 1.**8**.0 |
| **PATCH** | **Bugfix**, sonst nichts                              | 1.7.3 → 1.7.**4** |

Weitere Regeln:

- Erhöht man eine Stelle, werden die Stellen rechts davon auf 0 gesetzt.
- `0.x.x` bedeutet „noch in Entwicklung, kann sich jederzeit ändern“.
- `1.0.0` ist die erste stabile Version.
- Vorabversionen bekommen einen Zusatz: `2.0.0-beta.1`

### Wie hilft das?

- Man sieht **sofort**, ob ein Update gefahrlos ist (Patch/Minor) oder Arbeit macht (Major).
- Paketmanager können Updates **automatisch** einspielen, z. B. erlaubt `^1.4.0` alles bis unter 2.0.0.
- Changelogs und Versionsnummern lassen sich automatisch erzeugen.

### Warum ist das wichtig?

- Die Versionsnummer ist ein **Versprechen** an die Nutzer: „Dieses Update macht nichts kaputt“ oder „Achtung, hier ändert sich etwas“.
- Teams müssen weniger absprechen, weil die Nummer die Änderung schon beschreibt.
- Das funktioniert nur, wenn sich alle an die Regeln halten.

**Frage 7 – Semantic Versioning (SemVer)**
- Preston-Werner, T.: *Semantic Versioning 2.0.0*. https://semver.org/spec/v2.0.0.html
- npm Docs: *semver – The semantic versioner for npm*. https://docs.npmjs.com/cli/v6/using-npm/semver
- npm: *node-semver* (GitHub-Repository). https://github.com/npm/node-semver
- *Conventional Commits 1.0.0*. https://www.conventionalcommits.org/en/v1.0.0/

---

## 8. Welchen Unterschied haben Mono- und Multirepo-Ansätze im Kontext von Microservices?

### Organisation des Codes

- **Monorepo:** Alle Services liegen in einem einzigen Repository, mit gemeinsamer Ordnerstruktur, Versionierung und Build-Konfiguration.
- **Multirepo:** Jeder Service hat sein eigenes Repository mit eigener Versionierung, eigener Pipeline und eigenem Release-Zyklus.

### Vor- und Nachteile

|               | Monorepo                                                                                                                                                                   | Multirepo                                                                                                                                                                                                     |
| ------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **Vorteile**  | Atomare Änderungen über mehrere Services in einem Commit, einfaches Teilen von Code, einheitliche Tools und Standards, alles an einem Ort auffindbar                       | Klare Grenzen zwischen Services, unabhängige Deployments und Releases, kleinere und schnellere Builds, feingranulare Zugriffsrechte                                                                           |
| **Nachteile** | Wird gross und langsam (Clone, Build, CI), braucht spezielle Tools (z. B. Nx, Bazel, Turborepo), Gefahr enger Kopplung zwischen Services, Zugriffsrechte schwer zu trennen | Änderungen über mehrere Services sind aufwändig (mehrere PRs), gemeinsamer Code muss als Library versioniert werden, Tools und Standards laufen leicht auseinander, Abhängigkeiten sind schwer zu überblicken |

### Skalierbarkeit, Zusammenarbeit und Abhängigkeiten

- **Skalierbarkeit:** Ein Monorepo braucht ab einer gewissen Grösse Tooling für selektive Builds. Ein Multirepo skaliert technisch einfacher, der Koordinationsaufwand wächst aber mit der Anzahl Repos.
- **Zusammenarbeit:** Ein Monorepo fördert Transparenz und teamübergreifende Änderungen. Ein Multirepo gibt den Teams mehr Autonomie und klare Ownership, passend zum Microservice-Gedanken.
- **Abhängigkeiten:** Im Monorepo arbeiten alle Services immer mit der aktuellen Version (keine Versionskonflikte, aber Breaking Changes betreffen sofort alle). Im Multirepo werden Abhängigkeiten explizit versioniert, was entkoppelt, aber zu veralteten Versionen und „Dependency Hell“ führen kann.

### Quellen

**Frage 8 – Mono- vs. Multirepo**
- GitHub Well-Architected: *Exploring repository architecture strategy*. https://wellarchitected.github.com/library/architecture/recommendations/scaling-git-repositories/repository-architecture-strategy
- Sourcegraph (2026): *Monorepo vs polyrepo: pros, cons & how to choose*. https://sourcegraph.com/blog/monorepo-vs-polyrepo
- CircleCI: *Monorepo development practices*. https://circleci.com/blog/monorepo-dev-practices/
- InfoWorld: *The case against monorepos*. https://www.infoworld.com/article/3638860/the-case-against-monorepos.html
- DZone: *Should You Switch to a Monorepo? Developer's Guide*. https://dzone.com/articles/should-you-switch-to-a-monorepo-developers-guide

## 9. Was ist ein Artifact-Repository, und welche Aufgaben erfüllt es?

### Rolle in Softwareentwicklung und Bereitstellung

Ein Artifact-Repository ist ein zentraler Speicher für versionierte Build-Ergebnisse, also Binärdateien und Pakete statt Quellcode. Die Pipeline baut ein Artefakt einmal und legt es dort ab. Von dort wird genau dieses Artefakt in alle Umgebungen deployt (Test, Staging, Produktion). Beispiele sind JFrog Artifactory, Sonatype Nexus, die GitLab Package Registry und Docker Hub.

### Typische Artefakte

- Docker- bzw. Container-Images
- Java-Pakete (JAR/WAR, Maven/Gradle)
- npm-, PyPI- und NuGet-Pakete
- Kompilierte Binaries, Firmware-Images, ZIP/TAR-Archive
- Helm-Charts und Konfigurationspakete

### Bedeutung für CI/CD-Pipelines

- **Reproduzierbarkeit:** Getestet und deployt wird dasselbe Artefakt („build once, deploy many“), es wird nicht für jede Umgebung neu gebaut.
- **Versionierung und Rollback:** Ältere Versionen bleiben verfügbar und lassen sich schnell wieder deployen.
- **Nachvollziehbarkeit:** Jedes Artefakt ist mit Commit, Build und Metadaten verknüpft.
- **Geschwindigkeit und Stabilität:** Externe Abhängigkeiten werden gecacht (Proxy), sodass Builds schneller laufen und nicht ausfallen, wenn ein öffentliches Repository nicht erreichbar ist.
- **Sicherheit:** Zugriffskontrolle sowie Scans auf Schwachstellen und Lizenzen sind zentral möglich.

### Quellen

**Frage 9 – Artifact-Repository**
- JetBrains TeamCity CI/CD Guide: *Artifact repository*. https://www.jetbrains.com/teamcity/ci-cd-guide/concepts/artifact-repository/
- IBM z DevOps Acceleration Program: *Artifact repository*. https://ibm.github.io/z-devops-acceleration-program/docs/artifact-repository
- Harness: *What Is an Artifact Repository?* https://www.harness.io/blog/what-is-artifact-repository
- DZone: *Build Binaries Only Once for Continuous Deployment*. https://dzone.com/articles/build-binaries-only-once-for-continuous-deployment
- GitLab Docs: *Packages and Registries*. https://docs.gitlab.com/user/packages/