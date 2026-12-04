
# T3 – Continuous Integration

[Theorieübersicht](README.md) · [KI-Nachweis zu T3](../Dokumentation/KI-Nachweis.md#t3--continuous-integration)

Die Teambeiträge kommen unter die jeweilige Überschrift. Quellen und den Bezug zu P3 oder P3b direkt beim jeweiligen Thema ergänzen.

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

Für unser Biketouren-Projekt bietet sich GitHub Actions an, da wir GitHub bereits für unsere Versionsverwaltung und Zusammenarbeit verwenden.

Die Pipeline soll bei Pull Requests automatisch gestartet werden und überprüfen, ob die Anwendung erfolgreich gebaut werden kann und die automatisierten Tests bestehen.

Ein möglicher Unit-Test wäre die Überprüfung eines Distanzfilters für Biketouren. Wird beispielsweise eine maximale Distanz von 20 km angegeben, muss eine Tour mit genau 20 km weiterhin angezeigt werden.

Für den Nachweis in P3 könnten wir absichtlich einen Fehler in dieser Filterlogik einbauen und überprüfen, ob die Pipeline diesen erkennt. Nach der Korrektur sollte der Test wieder erfolgreich sein. Dadurch können wir zeigen, dass unsere CI-Pipeline Fehler automatisch erkennt.

### Quellen

- [Martin Fowler – Continuous Integration](https://martinfowler.com/articles/continuousIntegration.html)
- [DORA – Continuous Integration](https://dora.dev/capabilities/continuous-integration/)
- [GitHub Docs – Understanding GitHub Actions](https://docs.github.com/en/actions/about-github-actions/understanding-github-actions)
- [GitHub Docs – About protected branches](https://docs.github.com/en/repositories/configuring-branches-and-merges-in-your-repository/managing-protected-branches/about-protected-branches)

## 2. Was sind die Vor- und Nachteile von CI?

Continuous Integration bringt verschiedene Vorteile für die Softwareentwicklung und die Zusammenarbeit im Team. Gleichzeitig entsteht ein zusätzlicher Aufwand für die Einrichtung und Wartung der automatisierten Prozesse.

### Vorteile

| Vorteil | Erklärung |
|---|---|
| Frühe Fehlererkennung | Fehler werden durch automatisierte Tests bereits während der Entwicklung erkannt. |
| Weniger Merge-Konflikte | Durch die regelmässige Integration entstehen weniger grosse Unterschiede zwischen den Branches. |
| Schnelle Rückmeldung | Entwickler erfahren zeitnah, ob ihre Änderungen funktionieren. |
| Höhere Codequalität | Automatisierte Prüfungen helfen dabei, Fehler und Qualitätsprobleme zu reduzieren. |
| Zeitersparnis | Wiederkehrende Prüfungen müssen nicht jedes Mal manuell durchgeführt werden. |
| Bessere Zusammenarbeit | Alle Teammitglieder können den aktuellen Zustand der Anwendung und der Pipeline einsehen. |

### Nachteile

| Nachteil | Erklärung |
|---|---|
| Initialer Aufwand | Die Pipeline und die automatisierten Tests müssen zuerst eingerichtet werden. |
| Wartungsaufwand | Bei Änderungen am Projekt muss möglicherweise auch die Pipeline angepasst werden. |
| Abhängigkeit von Tests | Fehler, die nicht durch Tests abgedeckt werden, können unentdeckt bleiben. |
| Wartezeiten | Umfangreiche Builds und Tests können die Entwicklung verlangsamen. |
| Unzuverlässige Tests | Tests können aufgrund von Umgebungsproblemen fehlschlagen, obwohl der Code korrekt ist. |
| Ressourcenverbrauch | Die regelmässige Ausführung von Pipelines benötigt Rechenleistung und kann Kosten verursachen. |

### Beurteilung

Der grösste Vorteil von CI besteht darin, dass Probleme frühzeitig erkannt werden und dadurch später weniger Aufwand für die Fehlerbehebung entsteht. Besonders bei Projekten mit mehreren Entwicklern ist dies hilfreich.

Eine erfolgreiche Pipeline bedeutet jedoch nicht automatisch, dass die Anwendung vollständig fehlerfrei ist. Die Aussagekraft hängt davon ab, welche Prüfungen durchgeführt werden und wie gut die Anwendung durch Tests abgedeckt ist.

Der zusätzliche Aufwand für die Einrichtung und Wartung lohnt sich insbesondere bei Projekten, an denen regelmässig mehrere Personen arbeiten.

### Bezug zu P3

Da wir unser Biketouren-Projekt im Team entwickeln, können mehrere Personen gleichzeitig Änderungen am Code vornehmen. Durch Continuous Integration können wir überprüfen, ob diese Änderungen weiterhin mit dem bestehenden Code funktionieren.

Für unser Projekt ist es sinnvoll, zunächst eine einfache Pipeline mit einem automatisierten Build und Unit-Tests einzurichten. Diese kann später durch weitere Prüfungen erweitert werden.

Dabei sollten wir darauf achten, dass die Pipeline zuverlässig funktioniert und nicht unnötig lange dauert. Schlägt eine Pipeline fehl, sollte die Ursache untersucht und behoben werden, bevor die betroffenen Änderungen in den Hauptbranch übernommen werden.

### Quellen

- [Martin Fowler – Benefits of Continuous Integration](https://martinfowler.com/articles/continuousIntegration.html#BenefitsOfContinuousIntegration)
- [DORA – Continuous Integration](https://dora.dev/capabilities/continuous-integration/)
- [DORA – Test Automation](https://dora.dev/capabilities/test-automation/)


## 3. Was ist Continuous Testing, und wie wird es umgesetzt?
- Wie unterscheidet sich Continuous Testing von traditionellen Testmethoden?
 - Traditional Testing: it typically follows a waterfall methodology, where testing is a distinct phase that occurs after development is complete.
 - Continuous Testing: automated tests are executed throughout the Software Development Lifecycle (SDLC) within the CI/CD pipeline, giving immediate feedback on every code change.
- Welche Rolle spielt Continuous Testing im Entwicklungszyklus?
 - It helps find errors early, and stops broken code from merging or publishing.
 - Since the tests are automated, releases are much faster and more frequent.
- Welche Arten von Tests werden dabei typischerweise automatisiert, und wie wird ihre Effektivität sichergestellt?
 - Unit-Tests, Integrations-Tests, API-Tests, E2E-Tests, Smoke-Tests sowie Regression-, Security- und Performance-Tests.
 - Parallelisierung: Alle Tests laufen gleichzeitig in isolierten Umgebungen, sodass die gesamte Suite nur so lange dauert wie der längste Einzeltest.
 - In Isolation: Parallelisierung funktioniert nur, wenn Tests unabhängig voneinander laufen und jeder Test eigene, frische Testdaten nutzt (z. B. per API erstellt und danach bereinigt).
 - Umgang mit „Flaky Tests“ & Wartung: Instabile Tests werden automatisch wiederholt (begrenzte Retries), erfasst und bei wiederholten Fehlern aus den Pflichtprüfungen entfernt, bis die Ursache behoben ist; zudem werden Testskripte laufend an Code-Änderungen angepasst.
Quellen:
- https://digital.ai/catalyst-blog/continuous-testing-vs-traditional-testing/
- https://www.qawolf.com/blog/continuous-testing
- https://www.geeksforgeeks.org/software-testing/continuous-testing-in-software-testing/

## 4. Was ist eine Branching-Strategie, und welches sind die bekanntesten Ansätze?
- Nehmen Sie spziell den trunk based Ansatz in den Vergleich auf.
    - Sie definieren klare Team-Regeln, wie Code von der lokalen Entwicklung bis in die Produktion gelangt, (avoid merge-conflicts)  dass stets eine stabile, auslieferbare Code-Version existiert
- Warum sind Branching-Strategien für die Versionskontrolle wichtig?
 - Long living Branches (z.B. GitFlow): Trennen Entwicklung, Releases und Hotfixes strikt voneinander; das sorgt für formale Kontrolle bei geplanten Releases, führt aber oft zu grossen, komplexen Merges und langsamerem Feedback.
 - Short living Branches / Trunk-Based: Fördern kleine, tägliche Code-Änderungen, schnelle Code-Reviews und kontinuierliche Integration (CI/CD), erfordern dafür aber starke Testautomatisierung und Feature Flags für unfertige Funktionen
- Wie beeinflussen unterschiedliche Strategien die Code-Organisation und den Arbeitsfluss in Teams?
- Welche Branching-Strategien werden häufig verwendet, und worin unterscheiden sie sich?
 - Trunk-Based Development (TBD): Alle Entwickler integrieren kleine Änderungen mindestens täglich direkt in einen einzigen Haupt-Branch (trunk oder main) oder über extrem kurzlebige Branches (wenige Stunden); unfertige Features werden per Feature Flags verborgen gehalten – ideal für High-Speed-CI/CD und mehrfache tägliche Deployments.
 - GitHub Flow: Nutzt einen dauerhaften main-Branch (immer deploybar) sowie kurzlebige Feature-Branches, die per Pull Request geprüft und direkt in main gemergt werden – ideal für Web-Apps und kontinuierliche Bereitstellung ohne mehrere Parallelversionen.
 - GitFlow: Verwendet mehrere dauerhafte und temporäre Branches (main, develop, feature/*, release/*, hotfix/*) – geeignet für Produkte mit festen Release-Zyklen und mehreren gleichzeitig gepflegten Versionen, aber zu schwerfällig für kontinuierliches Deployment.
 - GitLab Flow: Erweitert GitHub Flow um zusätzliche Environment-Branches (z. B. staging, production) oder Release-Branches, um Code schrittweise über verschiedene Test- und Live-Umgebungen freizugeben.
Quellen:
- https://umerbinikhlaq.com/blog/git-branching-strategies-explained#the-three-main-strategies
- https://www.gitkraken.com/learn/git/best-practices/git-branch-strategy
- https://www.atlassian.com/continuous-delivery/continuous-integration/trunk-based-development


## 5. Verknüpfung von Commits und Branches mit User Stories

Durch die Verknüpfung von Codeänderungen mit User Stories wird nachvollziehbar, welche Änderungen zu welcher Anforderung gehören. Dies verbessert die Zusammenarbeit, Transparenz und Fehlersuche.

Die Verknüpfung erfolgt beispielsweise über die Issue-ID:

- Branch: `12-login-endpoint`
- Commit: `feat: implement login #12`
- Merge Request: `Closes #12`

GitLab unterstützt diese Verknüpfungen automatisch. Mit `Closes #12` kann das Issue nach dem Merge in den Standardbranch geschlossen werden.

```mermaid
flowchart LR
    A[Issue] --> B[Branch]
    B --> C[Commits]
    C --> D[Merge Request]
    D --> E[CI und Merge]
```

**Bezug zu P3:** Wir könnten Issue-IDs und Conventional Commits verwenden, um Änderungen eindeutig zuzuordnen.

### Quellen

- [GitLab – Branches](https://docs.gitlab.com/user/project/repository/branches/)
- [GitLab – Merge Requests](https://docs.gitlab.com/user/project/merge_requests/creating_merge_requests/)
- [Conventional Commits](https://www.conventionalcommits.org/en/v1.0.0/)

## 6. Merge-Strategien

Merge-Strategien bestimmen, wie Änderungen aus verschiedenen Branches integriert werden und wie die Commit-Historie dabei verändert wird.

| Strategie | Funktionsweise | Vorteil | Nachteil | Verwendung |
|---|---|---|---|---|
| Merge Commit | Erstellt einen zusätzlichen Merge Commit | Vollständige Historie | Unübersichtlicher | Nachvollziehbare Entwicklung |
| Fast-Forward | Verschiebt den Branch-Zeiger | Keine zusätzlichen Commits | Nur ohne divergierende Historie möglich | Kurze Branches |
| Squash Merge | Fasst mehrere Commits zusammen | Übersichtliche Historie | Einzelne Commits fehlen in Main | Abgeschlossene Features |
| Rebase | Setzt Commits auf einen neuen Ausgangspunkt | Lineare Historie möglich | Neue Commit-IDs | Aktualisierung von Feature-Branches |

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

**Bezug zu P3:** Squash Merge wäre sinnvoll, um jede User Story durch einen Commit abzubilden. Vor dem Merge sollte die CI-Pipeline erfolgreich abgeschlossen sein.

### Quellen

- [Git – Merge](https://git-scm.com/docs/git-merge)
- [Git – Rebase](https://git-scm.com/docs/git-rebase)
- [GitLab – Merge Methods](https://docs.gitlab.com/user/project/merge_requests/methods/)


# 7. Semantic Versioning & Mono- vs. Multirepo

### Was ist das?
Eine Regel, wie man Versionsnummern vergibt. Format:

```
MAJOR.MINOR.PATCH   →   z. B. 2.4.1
```

### Die Regeln

| Teil | Wann erhöhen? | Beispiel |
|---|---|---|
| **MAJOR** | Etwas ist **nicht mehr kompatibel** (Breaking Change) | 1.7.3 → **2**.0.0 |
| **MINOR** | **Neue Funktion**, alles Alte funktioniert weiter | 1.7.3 → 1.**8**.0 |
| **PATCH** | **Bugfix**, sonst nichts | 1.7.3 → 1.7.**4** |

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

---


## 8. Welchen Unterschied haben Mono- und Multirepo-Ansätze im Kontext von Microservices?

### Organisation des Codes
- **Monorepo:** Alle Services liegen in einem einzigen Repository, mit gemeinsamer Ordnerstruktur, Versionierung und Build-Konfiguration.
- **Multirepo:** Jeder Service hat sein eigenes Repository mit eigener Versionierung, eigener Pipeline und eigenem Release-Zyklus.

### Vor- und Nachteile

| | Monorepo | Multirepo |
|---|---|---|
| **Vorteile** | Atomare Änderungen über mehrere Services in einem Commit, einfaches Teilen von Code, einheitliche Tools und Standards, alles an einem Ort auffindbar | Klare Grenzen zwischen Services, unabhängige Deployments und Releases, kleinere und schnellere Builds, feingranulare Zugriffsrechte |
| **Nachteile** | Wird gross und langsam (Clone, Build, CI), braucht spezielle Tools (z. B. Nx, Bazel, Turborepo), Gefahr enger Kopplung zwischen Services, Zugriffsrechte schwer zu trennen | Änderungen über mehrere Services sind aufwändig (mehrere PRs), gemeinsamer Code muss als Library versioniert werden, Tools und Standards laufen leicht auseinander, Abhängigkeiten sind schwer zu überblicken |

### Skalierbarkeit, Zusammenarbeit und Abhängigkeiten
- **Skalierbarkeit:** Ein Monorepo braucht ab einer gewissen Grösse Tooling für selektive Builds. Ein Multirepo skaliert technisch einfacher, der Koordinationsaufwand wächst aber mit der Anzahl Repos.
- **Zusammenarbeit:** Ein Monorepo fördert Transparenz und teamübergreifende Änderungen. Ein Multirepo gibt den Teams mehr Autonomie und klare Ownership, passend zum Microservice-Gedanken.
- **Abhängigkeiten:** Im Monorepo arbeiten alle Services immer mit der aktuellen Version (keine Versionskonflikte, aber Breaking Changes betreffen sofort alle). Im Multirepo werden Abhängigkeiten explizit versioniert, was entkoppelt, aber zu veralteten Versionen und „Dependency Hell“ führen kann.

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

