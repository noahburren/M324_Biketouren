# CALMS und The Three Ways

> Zurück zur [Theorieübersicht](README.md)

## 1. CALMS

**Culture.** Entwicklung und Betrieb verfolgen gemeinsame Ziele und übernehmen gemeinsam Verantwortung. Eine respektvolle Kommunikation hilft dem Team, Fehler offen zu besprechen und ihre Ursachen zu finden. TechNova förderte diese Zusammenarbeit mit Workshops und Teambuilding.

**Automation.** Automatisierung verkürzt Abläufe, indem sie wiederkehrende manuelle Schritte übernimmt. Automatisierte Tests führen dieselben Prüfungen bei jeder Änderung aus und schaffen so Vertrauen in das Ergebnis. Bei TechNova kam dafür eine CI/CD-Pipeline zum Einsatz.

**Lean.** Das Team prüft, welche Arbeitsschritte zum Kundennutzen beitragen, und baut unnötige Wartezeiten schrittweise ab. TechNova nutzte Kanban-Boards, um wartende Aufgaben sichtbar zu machen und den Arbeitsfluss zu verbessern.

**Measurement.** Prozess-, Betriebs- und Geschäftskennzahlen geben dem Team eine Grundlage, um die Wirkung seiner Änderungen zu beurteilen. Bei TechNova zeigen Lead Time, Deployment Frequency und MTTR, wie lange Änderungen bis zur Auslieferung brauchen, wie häufig Deployments stattfinden und wie schnell sich der Betrieb nach einer Störung erholt.

**Sharing.** Geteiltes Wissen hilft dem Team, aus den Erfahrungen einzelner Mitglieder zu lernen. Die offene Zusammenarbeit aus Culture unterstützt diesen Austausch. TechNova teilte Erfahrungen in einem Wiki, in internen Lernformaten und in Erfahrungsberichten.

## 2. The Three Ways

**First Way – Systems Thinking.** Das Team betrachtet den gesamten Arbeitsfluss von der Entwicklung bis zum Betrieb und sucht nach Engpässen. Eine schnellere Einzeltätigkeit verkürzt die Auslieferung erst, wenn die Arbeit auch danach weiterfliesst. TechNova baute Silos ab und nutzte CI/CD, um diesen Ablauf zu verbessern.

**Second Way – Feedback Loops.** Schnelle Rückmeldungen helfen dem Team, Fehler früh zu erkennen und zu beheben. TechNova erhielt durch wöchentliche Releases schneller Rückmeldungen von Kunden und konnte diese in die weitere Entwicklung aufnehmen.

**Third Way – Continual Learning and Experimentation.** Das Team probiert Verbesserungen aus, lernt aus Fehlern und gibt seine Erfahrungen weiter. Bei TechNova unterstützten Workshops, interne Lernformate und Erfahrungsberichte diesen Austausch.

## 3. Vergleich

| Idee | CALMS | Three Ways | TechNova | Einschätzung |
| --- | --- | --- | --- | --- |
| Zusammenarbeit | C, S | First Way | Workshops | weniger Silos |
| Arbeitsfluss | A, L | First Way | CI/CD, Kanban | weniger Wartezeit |
| Feedback | M | Second Way | Kundenfeedback | schneller reagieren |
| Lernen | S, C | Third Way | Wiki, Workshops | Wissen nicht nur bei einzelnen Personen |

### Unterschiede

CALMS beschreibt fünf Bereiche, in denen ein Team seine DevOps-Arbeit weiterentwickeln kann. Die Three Ways zeigen, wie das Team den Arbeitsfluss verbessert, Rückmeldungen nutzt und kontinuierlich lernt.

### Gemeinsamkeiten

Beide Modelle fördern die Zusammenarbeit zwischen Entwicklung und Betrieb sowie die schrittweise Verbesserung der Abläufe. Das Team kann dadurch schneller ausliefern und die Qualität seiner Änderungen verbessern.

## Missverständnisse rund um DevOps

DevOps verbindet Automatisierung mit Zusammenarbeit und Kommunikation. Werkzeuge wie Docker oder Jenkins unterstützen technische Abläufe. Gemeinsame Ziele und Verantwortung betreffen die ganze Organisation, einschliesslich Testing, Security und Management. Die Teammitglieder bringen dabei unterschiedliche Fähigkeiten ein und teilen die Verantwortung für das Ergebnis.

DevOps setzt auf langfristige, schrittweise Verbesserungen bestehender Prozesse. Davon können auch kleine Unternehmen profitieren. Agile Methoden und DevOps ergänzen sich, indem sie kurze Entwicklungszyklen mit der Auslieferung und dem Betrieb verbinden. Neben den Kosten zählen auch die Qualität, die Geschwindigkeit und die Kundenzufriedenheit.

## Knowledge Check

### 1. Warum ist die kulturelle Veränderung wichtig?

Gemeinsame Ziele helfen Entwicklung und Betrieb, ihre Arbeit aufeinander abzustimmen und Verantwortung zu teilen. Wenn beide Seiten offen über Fehler sprechen, können sie organisatorische Ursachen erkennen und gemeinsam beheben. Automatisierung unterstützt die daraus entstehenden Verbesserungen.

### 2. Welche Rolle haben Führungskräfte?

Führungskräfte stellen Zeit und Ressourcen für Zusammenarbeit und Weiterbildung bereit. Sie schaffen Vertrauen, indem sie Fehler als Gelegenheit behandeln, gemeinsam aus dem Ablauf zu lernen.

### 3. Warum schrittweise einführen?

Eine schrittweise Einführung begrenzt das Risiko und gibt Mitarbeitenden Zeit, sich an Änderungen zu gewöhnen. Das Team kann seine bestehenden Prozesse weiterverwenden und zunächst einzelne Tests, Deployments oder Reviews verbessern.

### 4. Vorteile für kleinere Unternehmen

Kleinere Unternehmen können durch weniger manuelle Routinearbeit ihre vorhandenen Ressourcen gezielter einsetzen. Kürzere Release-Zyklen helfen ihnen, schneller auf Kundenwünsche zu reagieren.

### 5. Zusammenhang zwischen Agile und DevOps

Agile Methoden strukturieren die Entwicklung in kurzen Iterationen und erlauben flexible Planung. DevOps verbindet diese Iterationen mit der Auslieferung und dem Betrieb. Rückmeldungen aus dem Betrieb können so in die nächste Iteration einfliessen.

### 6. Langfristige Vorteile

Kürzere Release-Zyklen helfen dem Team, Fehler schneller zu beheben und Kundenwünsche früher umzusetzen. Bessere Softwarequalität und ein stabilerer Betrieb können langfristig die Kundenzufriedenheit und die Wettbewerbsfähigkeit erhöhen.

### 7. DevOps in hierarchischen Unternehmen

Hierarchische Unternehmen können Silos schrittweise abbauen, indem sie cross-funktionale Teams mit gemeinsamen Zielen bilden. Wenn diese Teams mehr Entscheidungen selbst treffen können, verkürzen sich die Entscheidungswege und die Teams übernehmen mehr Verantwortung für ihre Ergebnisse.

## 4. Bewertung der Transformation

### CI/CD-Pipeline

Vor der Transformation erforderte ein Release bei TechNova viele manuelle Schritte. Die CI/CD-Pipeline verringerte diesen Aufwand und reduzierte Fehlerquellen. Die Release-Frequenz stieg laut Fallstudie von halbjährlich auf wöchentlich. Bei CALMS zeigt das Automation und Lean. Bei den Three Ways verbessert die Pipeline den Fluss bis zum Release, während die häufigeren Releases schnelleres Kundenfeedback ermöglichen.

### Abbau von Silos

Die getrennten Teams bei TechNova tauschten sich wenig aus und gaben sich bei Problemen gegenseitig die Schuld. Workshops und Teambuilding halfen ihnen, mehr Verantwortung für den gemeinsamen Ablauf zu übernehmen. Das zeigt Culture und Sharing sowie den First Way. Für die Bewertung der Transformation ist dieser Schritt besonders wichtig, weil die Teams den Ablauf der CI/CD-Pipeline gemeinsam verbessern müssen.

## 5. Transfer auf das Biketouren-Projekt

### Aktueller Stand

Das Team nutzt ein GitHub-Repository und erfasst Aufgaben als Issues. Der geplante Ablauf für das Kanban-Board steht in den [Arbeitsprozessen](../Dokumentation/Arbeitsprozesse.md).

### Was verbessern?

`main` soll vor direkten Pushes geschützt werden. Änderungen zu einem Issue erfolgen auf einem eigenen Branch und gelangen über einen Pull Request nach `main`. Im gegenseitigen Review bespricht das Team die Änderung und hält relevante Erkenntnisse in der Dokumentation fest. Das fördert Culture und Sharing. Die Rückmeldung vor dem Merge setzt den Second Way um.

### Messung

Das Team kann erfassen, wie lange Reviews dauern, wie viele Pull Requests geprüft werden und welche Fehler dabei vor dem Merge auffallen. So sieht es, wie schnell Rückmeldungen eintreffen und welche Fehler ein Review frühzeitig aufdeckt.

## 6. KI-Nachweis

- ChatGPT half bei der Strukturierung der Untertitel.
- Die spätere sprachliche Überarbeitung ist im [KI-Nachweis](../Dokumentation/KI-Nachweis.md

## Quellen

- [CALMS](https://ch-tbz-it.gitlab.io/Stud/m324/Kultur/CALMS/)
- [The Three Ways](https://ch-tbz-it.gitlab.io/Stud/m324/Kultur/TheThreeWays/)
- [Fallstudie TechNova Solutions](https://ch-tbz-it.gitlab.io/Stud/m324/Projekt/T1_Theorie_DevOps_Kultur/#fallstudie-die-devops-transformation-von-technova-solutions)
- [Missverständnis rund um Devops](https://ch-tbz-it.gitlab.io/Stud/m324/Kultur/Missverstaendnisse%20rund%20um%20DevOps/)
