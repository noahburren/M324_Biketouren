
# D2 – Branching-Strategie und Semantic Versioning

## 1. Branching-Strategie

### 1.1 Wahl der Strategie

Für unser Biketouren-Projekt verwenden wir eine vereinfachte
Variante von GitHub Flow. Dabei gibt es einen zentralen
Hauptbranch (`main`) und temporäre Branches für einzelne
Aufgaben.

Wir haben diese Strategie gewählt, da sie einfach verständlich
ist und sich gut für die Zusammenarbeit in unserem fünfköpfigen
Team eignet. Mehrere Teammitglieder können gleichzeitig an
verschiedenen Aufgaben arbeiten, ohne sich gegenseitig zu
behindern.

Auf einen zusätzlichen `develop`-Branch verzichten wir vorerst,
da dieser für die aktuelle Grösse unseres Projekts nicht
notwendig ist.

### 1.2 Branch-Typen

| Branch | Verwendungszweck | Lebensdauer |
|---|---|---|
| `main` | Stabiler gemeinsamer Projektstand | Dauerhaft |
| `feature/*` | Entwicklung neuer Funktionen | Temporär |
| `fix/*` | Behebung von Fehlern | Temporär |
| `docs/*` | Änderungen an der Dokumentation | Temporär |
| `chore/*` | Technische und organisatorische Änderungen, beispielsweise CI-Konfiguration | Temporär |

Alle temporären Branches werden grundsätzlich aus dem
aktuellen `main`-Branch erstellt und nach erfolgreichem
Merge gelöscht.

### 1.3 Naming Conventions

Branch-Namen werden auf Englisch, kleingeschrieben und
mit Bindestrichen zwischen den Wörtern erstellt.

Wenn eine Aufgabe mit einem GitHub Issue verknüpft ist,
wird dessen Nummer im Branch-Namen angegeben.

Aufbau:

`<typ>/<issue-id>-<beschreibung>`

Beispiele:

| Branch-Name | Beschreibung |
|---|---|
| `feature/12-tour-list` | Übersicht der Biketouren |
| `feature/15-distance-filter` | Filterung nach Distanz |
| `fix/21-invalid-distance` | Fehler bei der Distanz beheben |
| `docs/8-branching-strategy` | Branching-Strategie dokumentieren |
| `chore/24-ci-pipeline` | CI-Pipeline einrichten |

Falls kein Issue vorhanden ist, kann die Issue-Nummer
weggelassen werden.

### 1.4 Erlaubte Merge-Wege

| Von | Nach | Erlaubt |
|---|---|---|
| `feature/*` | `main` | Ja, über Pull Request |
| `fix/*` | `main` | Ja, über Pull Request |
| `docs/*` | `main` | Ja, über Pull Request |
| `chore/*` | `main` | Ja, über Pull Request |
| `main` | Temporärer Branch | Ja, zur Aktualisierung |
| Temporärer Branch | Anderer temporärer Branch | Grundsätzlich nein |

Direkte Änderungen auf `main` sollen vermieden werden.
Änderungen werden über Pull Requests integriert.

Vor dem Merge soll mindestens ein anderes Teammitglied
die Änderungen überprüfen. Als Merge-Methode verwenden
wir grundsätzlich Squash Merge, damit die Historie auf
`main` übersichtlich bleibt.

Sobald die CI-Pipeline eingerichtet ist, müssen zusätzlich
alle erforderlichen automatisierten Prüfungen erfolgreich sein.

### 1.5 Visuelle Darstellung

```mermaid
gitGraph
    commit id: "Projektstart"
    branch feature/12-tour-list
    checkout feature/12-tour-list
    commit id: "Tourenübersicht"
    commit id: "Anpassungen"
    checkout main
    merge feature/12-tour-list tag: "v0.1.0"
    branch fix/21-invalid-distance
    checkout fix/21-invalid-distance
    commit id: "Fehlerkorrektur"
    checkout main
    merge fix/21-invalid-distance tag: "v0.1.1"
    branch feature/15-distance-filter
    checkout feature/15-distance-filter
    commit id: "Distanzfilter"
    checkout main
    merge feature/15-distance-filter tag: "v0.2.0"
```

Die Darstellung zeigt, wie neue Funktionen und Fehlerkorrekturen
in separaten Branches entwickelt und anschliessend in `main`
integriert werden. Die dargestellten Versionen sind Beispiele.

### 1.6 Praktischer Arbeitsablauf

Am Beispiel der Entwicklung eines Distanzfilters:

1. Ein GitHub Issue für den Distanzfilter wird erstellt.
2. Die Aufgabe wird im Projektboard auf In Progress gesetzt.
3. Der Branch `feature/15-distance-filter` wird aus `main` erstellt.
4. Die Funktion wird entwickelt und getestet.
5. Die Änderungen werden committed und gepusht.
6. Ein Pull Request auf `main` wird erstellt.
7. Ein anderes Teammitglied führt ein Code-Review durch.
8. Sobald vorhanden, werden die automatisierten CI-Prüfungen ausgeführt.
9. Nach erfolgreicher Überprüfung wird der Branch gemergt.
10. Der temporäre Branch wird gelöscht.
11. Die Aufgabe wird auf Done gesetzt.

## 2. Semantic Versioning

### 2.1 Grundlagen

Für die Versionierung unseres Projekts verwenden wir
Semantic Versioning (SemVer). Dadurch lässt sich anhand
einer Versionsnummer erkennen, welche Art von Änderungen
an der Anwendung vorgenommen wurde.

Eine Versionsnummer besteht aus drei Teilen:

`MAJOR.MINOR.PATCH`

| Bestandteil | Bedeutung | Beispiel |
|---|---|---|
| MAJOR | Nicht abwärtskompatible Änderungen | 1.2.0 → 2.0.0 |
| MINOR | Neue, abwärtskompatible Funktionen | 1.2.0 → 1.3.0 |
| PATCH | Abwärtskompatible Fehlerkorrekturen | 1.2.0 → 1.2.1 |

Wird die MAJOR-Version erhöht, werden MINOR und PATCH
auf 0 zurückgesetzt. Wird die MINOR-Version erhöht,
wird PATCH auf 0 zurückgesetzt.

### 2.2 Versionierung während der Entwicklung

Da sich unser Projekt noch in der Entwicklungsphase
befindet, beginnen wir mit der Version `0.1.0`.

Versionen unter `1.0.0` zeigen, dass sich die Anwendung
noch in der initialen Entwicklung befindet und sich
Schnittstellen verändern können.

Wir verwenden während dieser Phase folgende Regeln:

- Neue Funktionen erhöhen die MINOR-Version.
- Fehlerkorrekturen erhöhen die PATCH-Version.
- Reine Dokumentationsänderungen benötigen keine neue Version.
- Die Version `1.0.0` wird für den ersten stabilen Release verwendet.

Ab Version `1.0.0` erhöhen nicht abwärtskompatible Änderungen
an der öffentlichen Schnittstelle die MAJOR-Version.

### 2.3 Zusammenhang mit der Branching-Strategie

Neue Versionen werden ausschliesslich auf dem `main`-Branch
erstellt. Dadurch stellen wir sicher, dass nur integrierte
und überprüfte Änderungen veröffentlicht werden.

Nicht jeder Merge benötigt automatisch eine neue Version.
Mehrere Änderungen können in einem gemeinsamen Release
zusammengefasst werden.

Für die Kennzeichnung einer Version verwenden wir Git-Tags
mit dem Präfix `v`, beispielsweise `v0.1.0`.

| Änderung | Branch-Typ | Auswirkung auf die Version |
|---|---|---|
| Neue Funktion | `feature/*` | MINOR |
| Fehlerkorrektur | `fix/*` | PATCH |
| Dokumentation | `docs/*` | Normalerweise keine |
| Technische Änderung | `chore/*` | Abhängig von der Auswirkung |
| Nicht abwärtskompatible Änderung ab 1.0.0 | Je nach Aufgabe | MAJOR |

Die Version wird anhand der tatsächlichen Änderungen
bestimmt und nicht ausschliesslich anhand des Branch-Typs.

### 2.4 Praktische Anwendungsbeispiele

| Version | Änderung |
|---|---|
| `v0.1.0` | Erste grundlegende Projektversion |
| `v0.2.0` | Übersicht der Biketouren hinzugefügt |
| `v0.2.1` | Fehler bei der Anzeige einer Tour behoben |
| `v0.3.0` | Distanzfilter hinzugefügt |
| `v0.3.1` | Fehler bei der Filterung behoben |
| `v1.0.0` | Erster stabiler Release |
| `v1.1.0` | Favoritenfunktion hinzugefügt |
| `v2.0.0` | Nicht abwärtskompatible Änderung der API |

Diese Versionen dienen als Beispiele für die spätere
Entwicklung unseres Projekts.

### 2.5 Erstellung einer Version

Eine Version kann über einen Git-Tag erstellt werden.

```bash
git switch main
git pull
git tag -a v0.1.0 -m "Initial project release"
git push origin v0.1.0
```

Zusätzlich können GitHub Releases verwendet werden, um
die Änderungen einer Version zu dokumentieren.

## 3. Weiterentwicklung der Strategie

Die Branching- und Versionierungsstrategie wird während
des Projekts regelmässig überprüft und bei neuen
Anforderungen angepasst.

| Phase | Geplante Erweiterung |
|---|---|
| Woche 3 | Branch-Typen, Naming Conventions und Versionierung definieren |
| Continuous Integration | Automatisierte Builds und Tests bei Pull Requests |
| Continuous Delivery | Automatisierte Erstellung und Bereitstellung von Releases |
| Projektabschluss | Überprüfung und Finalisierung der Strategie |

Änderungen an der Strategie werden im Team besprochen
und in dieser Dokumentation festgehalten.

## 4. Quellen

- [GitHub Flow](https://docs.github.com/en/get-started/using-github/github-flow)
- [Semantic Versioning 2.0.0](https://semver.org/)
- [GitHub – About protected branches](https://docs.github.com/en/repositories/configuring-branches-and-merges-in-your-repository/managing-protected-branches/about-protected-branches)
- [GitHub – About releases](https://docs.github.com/en/repositories/releasing-projects-on-github/about-releases)
- [Git – Tagging](https://git-scm.com/book/en/v2/Git-Basics-Tagging)
 