# Arbeitsprozesse

[Dokumentationsübersicht](README.md) · [GitHub-Issues](https://github.com/noahburren/M324_Biketouren/issues)

## Kanban

Das Team nutzt das [GitHub Project](https://github.com/users/noahburren/projects/4/views/1) als Kanban-Board. Die Tabelle beschreibt die vorgesehenen Status und Wechsel. Der Abgleich mit den Board-Spalten gehört zu [Arbeitsprozess (#4)](https://github.com/noahburren/M324_Biketouren/issues/4).

| Status | Wann wechseln? |
|---|---|
| Backlog | Idee oder Aufgabe als Issue erfasst |
| Ready | Definition of Ready erfüllt |
| In progress | Jemand übernimmt das Issue und beginnt mit der Arbeit |
| In review | Pull Request verlinkt das Issue und nennt die durchgeführten Prüfungen |
| Done | Definition of Done erfüllt |

Entwicklung, Tests, Review, Dokumentation und Infrastruktur rotieren zwischen den Teammitgliedern. Für Branch-Namen, Pull Requests und die Merge-Methode gilt [D2](Branching-Strategie-und-Semantic-Versioning.md). Commits enthalten je eine zusammengehörige Änderung, eine kurze Beschreibung und bei Bedarf die Issue-Nummer.

## Definition of Ready

- [ ] Ziel, Nutzen und Umfang sind klar.
- [ ] Akzeptanzkriterien sind überprüfbar.
- [ ] Abhängigkeiten, offene Fragen und Risiken stehen im Issue.
- [ ] Die Aufgabe ist klein genug oder aufgeteilt.

## Definition of Done

- [ ] Akzeptanzkriterien erfüllt und Nachweis im Pull Request festgehalten.
- [ ] Relevante Tests sind erfolgreich. Im PR stehen Prüfschritt, erwartetes und beobachtetes Ergebnis sowie der Actions-Link, sobald CI läuft. [Prüfungen](../Code/README.md)
- [ ] Dokumentation aktualisiert und Diff auf Zugangsdaten und sensible Informationen geprüft.
- [ ] Eine andere Person hat den Pull Request geprüft. Review-Punkte sind geklärt.
- [ ] Änderung in `main` übernommen.

## Meetings

Für Beschlüsse genügen Datum, Teilnehmende, Entscheid und Begründung. Offene Aufgaben erhalten ein verlinktes Issue mit Zuständigkeit und Termin.
