# KI-Nachweis

## Zeitlogging und GitHub

**KI-Tool:** Codex

**Zweck der Nutzung:** Zurück zu GitHub wechseln, das Zeitlogging im README verlinken und diesen Nachweis schreiben.

**Eigener Startplan ohne KI (mit Commit-Hash):** Das Zeitlogging war schon ausgefüllt. Wir wollten es im README verlinken. Stand vor der Linkänderung: `8c51236`.

**Promptauszug oder Kurzfassung:** Wieder auf GitHub pushen und das Zeitlogging richtig verlinken.

**Höchste genutzte Hilfestufe:** Codex hat den Push und die Änderung im README direkt gemacht.

**Wichtigste KI-Antwort:** Die Excel-Datei kann direkt über ihren Ordnerpfad verlinkt werden.

**Übernommene Vorschläge:** Den Link unter «Gemeinsames Zeitlogging» eingefügt.

**Angepasste oder verworfene Vorschläge:** Den ersten KI-Nachweis haben wir gekürzt.

**Validierung:** Codex hat den Push auf GitHub bestätigt und geprüft, ob die verlinkte Datei im Repo liegt.

**Eigene Entscheidung / Eigenleistung:** Wir haben das Zeitlogging selbst geführt und entschieden, wohin gepusht wird und wo der Link steht. Die Repo-Übersicht, die Arbeitsprozesse, die Technologievorlage und die Lernjournal-Links waren schon da. Wie viel KI bei diesen älteren Sachen geholfen hat, wissen wir aus dem Verlauf nicht genau.

## T3 – Continuous Integration

### KI-Nachweis

- **Auftrag.** Den gemeinsamen [T3-Theoriebeitrag](../Theorie/T3_Continous-integration.md) zu Continuous Integration erarbeiten. Dieser Nachweis verwendet das Diagramm in Abschnitt 5 als Beispiel.
- **KI-Tool und Zweck.** Der ursprüngliche Nachweis (`84816b5`) nennt KI-Hilfe für Gliederung, Recherche und Diagramme. Die Tools der Einzelbeiträge sind dort nicht benannt. Codex hat den Nachweis formuliert und das Beispiel in Abschnitt 5 nachträglich geprüft.
- **Eigener Startplan ohne KI.** Die T3-Fragen im Team aufteilen, je Person zwei Themen bearbeiten und die Beiträge zusammenführen. `f20e620` ist der erste sichtbare T3-Commit. Ein früherer eigener Versuch ohne KI ist im Verlauf nicht belegt.
- **Höchste belegte Hilfestufe.** 4 · Review für die nachträgliche Prüfung des Beispiels. Für die ursprünglichen Einzelbeiträge ist die Hilfestufe offen.

### KI-Nutzung

- **Kurzfassung.** KI-Hilfe für Gliederung und Darstellung der T3-Themen. Der genaue ursprüngliche Prompt ist nicht dokumentiert.
- **Übernommen.** Die Themen wurden nach den T3-Fragen gegliedert. Abschnitt 5 zeigt als Mermaid-Diagramm, wie Issue, Branch, Commits und Merge zusammenhängen.
- **Angepasst.** Der spätere T3-Überarbeitungsbranch (`0ca1c0a`) behielt das Diagramm bei und ersetzte darin «Merge Request» durch «Pull Request». Er ergänzte GitHub-Quellen für den Projektbezug. Der Diff zeigt die Änderung. Wie der ursprüngliche Wortlaut entstand, ist offen.

### Validierung

- **Prüfung.** Abschnitt 5 der [damals geprüften T3-Fassung](../Theorie/T3_Continous-integration.md#5-verknüpfung-von-commits-und-branches-mit-user-stories) mit `0ca1c0a` und dem [D2-Beispiel zu US1](Branching-Strategie-und-Semantic-Versioning.md#beispiel-mit-us1) verglichen. Die Wirkung von `Closes #12` in der PR-Beschreibung anhand der [GitHub-Dokumentation](https://docs.github.com/en/issues/tracking-your-work-with-issues/using-issues/linking-a-pull-request-to-an-issue#linking-a-pull-request-to-an-issue-using-a-keyword) geprüft.
- **Resultat.** Die damals verglichenen Fassungen unterschieden sich in der Plattformterminologie. Die spätere Branch-Fassung passte in Abschnitt 5 zur GitHub-Arbeitsweise in D2. Auf GitHub wird das Issue beim Merge des verknüpften PR in den Standardbranch geschlossen.
- **Korrektur nach der Prüfung.** Im Nachweis die beiden T3-Fassungen klar benannt und die Bedingung für `Closes #12` ergänzt.

### Eigenleistung

- **Entscheid im Team.** Das Team teilte die Themen auf und wählte die Inhalte der Einzelbeiträge.
- **Für das Fachgespräch.** An Abschnitt 5 erklären, wozu die Issue-ID im Branch-Namen dient und was `Closes #12` im Pull Request bewirkt.

### Reflexion

- **Nutzen der KI-Hilfe.** Das Diagramm stellt die Verbindung vom Issue bis zum Merge in wenigen Schritten dar.
- **Grenze der Darstellung.** Das Diagramm zeigt den Zusammenhang. Die Bedingungen für das automatische Schliessen eines Issues ergeben sich aus den Regeln der Plattform.
- **Eigener Rückblick.** Nach der Übung festhalten, was beim Erklären des Unterschieds zwischen Issue-Referenz und automatischem Schliessen neu war.

### Selbstprüfung ohne KI

- **Veränderter Fall.** Ein Pull Request enthält `Closes #14`, zielt aber auf einen temporären Branch. Ohne Chat erklären, was mit Issue #14 passiert und was sich bei einem PR in den Standardbranch ändert.
- **Eigene Auswertung.** Festhalten, was selbstständig erklärt werden konnte und bei welchem Schritt eine Quelle nötig war.
- **Nächste Übung.** In einem vorhandenen Pull Request prüfen, wo das zugehörige Issue und der Zielbranch sichtbar sind.

## P1 · Technologie und Backlog

- **Tools und Zweck.** ChatGPT / Codex für den Variantenvergleich und den Backlog. Grundlage waren die vorhandene Technologievorlage, die P1-Issues und die drei vorgegebenen User Stories.
- **Aus dem Vorschlag übernommen.** Gleiche Sprache für beide Services, getrennte PostgreSQL-Datenbanken, Prüfung der Bike-ID per API, Builds und Tests pro Service.
- **Prüfung und Teamentscheid.** Der Vorschlag und die referenzierten Issues sind in [PR #18](https://github.com/noahburren/M324_Biketouren/pull/18) dokumentiert. Die technischen Quellen und die noch offenen Prüfungen stehen im [Technologievergleich](Technologie.md). Die Auswahl war zu diesem Zeitpunkt noch nicht dokumentiert. [Entscheid (#2)](https://github.com/noahburren/M324_Biketouren/issues/2)

## Projektdoku aufräumen

- **Tool und Startplan.** Codex. Vorgabe war, überholte Platzhalter und Wiederholungen abzubauen, die Stichpunkte des Moduls zu erhalten und den Theorieordner beizubehalten.
- **Vorschläge und Umsetzung.** P1 aus dem vorhandenen Branch `technologien` in die Navigation übernehmen, Aufgaben mit Akzeptanzkriterien im Backlog verlinken und Git-Regeln einmal bei D2 erklären. Einen fertigen Technologieentscheid oder bestandene CI-Prüfungen aus dem Plan abzuleiten wurde verworfen.
- **Geprüft.** Vorschlag und Backlog aus `2cb10ef` mit PR #18 und den GitHub-Issues abgeglichen. Markdown-Verweise und Diff lokal geprüft. Zu diesem Zeitpunkt waren Technologieentscheid und Kanban-Link im Team noch zu klären.

## Technologieentscheid

- **Tool und Zweck.** Codex hat offene Technologiewahlen und die Werkzeugwahl für das Review konkretisiert.
- **Ausgangsplan und Vorgabe.** Im Stand `eae6456` waren Java 21, Spring Boot, Maven, zwei getrennte PostgreSQL-Datenbanken und Docker Compose vorgesehen. Issue #15 gab GitHub Actions vor. Der Auftrag war, offene Punkte lokal zu ergänzen und die Änderungen vor einem Commit zu prüfen.
- **KI-Ausgabe und Anpassung.** Surefire/Failsafe, PostgreSQL 17 in CI, zwei getrennte Jobs und separate GHCR-Images ergänzt. Auf Wunsch die Linux-VM im Entwurf durch Docker Compose auf dem Demo-Rechner ersetzt, den Technologieentscheid ausformuliert und den vorgezogenen CI/CD-Prüfplan auf Wunsch entfernt.
- **Validierung.** Den Plan mit den Akzeptanzkriterien aus #2, #11, #15 und #16 sowie mit der verlinkten GitHub-, Maven- und Docker-Dokumentation abgeglichen. Service-Builds, CI und Deployment sind noch umzusetzen und praktisch zu prüfen. [Technologie und Quellen](Technologie.md) · [Service-Setup](../Code/README.md)
- **Eigener Entscheid.** Der Auftraggeber wählte Docker Compose für die gemeinsame Abnahme und erklärte den dokumentierten Technologieentscheid zur Vorgabe für die Umsetzung.

## Projektdokumentation · MVP, Architektur und Abnahme

- **Tool, Zweck und Ausgangsplan.** Codex hat die bestehende Dokumentation sprachlich und strukturell überarbeitet. Der Auftrag gab die Issues #11–#16, die drei Backend-User-Stories, den bestehenden Technologieentscheid und das GitHub Project als Grundlage vor. Ausgangsstand war Commit `a325a22`.
- **KI-Ausgabe und Anpassungen im Entwurf.** Codex hat die Akzeptanzkriterien aus den Issues in den Backlog übertragen, die Reihenfolge für CI und CD ergänzt, den geplanten vom vorhandenen Stand abgegrenzt und veraltete Projektbeispiele in der Theorie auf den MVP bezogen.
- **Validierung durch Codex.** Die Angaben wurden mit den GitHub-Issues und den Dateien im Branch abgeglichen. Der lokale Check umfasste den Markdown-Diff, interne Links und Überschriftenanker sowie die Zuordnung der Issue-Links. Der Zugriff auf das GitHub Project liess sich dabei nicht prüfen. Service-Builds, Tests, CI/CD und die lokale Abnahme wurden in dieser Überarbeitung nicht ausgeführt.
- **Vorgaben und ausstehender Teamentscheid.** Der Auftraggeber hat den Projektumfang, den Technologiestack und die lokale Abnahme vorgegeben. Das Team prüft den Entwurf, den Zugriff auf das Kanban-Board und dessen Statusspalten. Die offenen API-Details legt das Team vor der Umsetzung von US3 fest.

## US2 · Alle Bikes auslesen (#13, #41–#43)

- **Tool und Zweck.** Claude Code hat `GET /bikes` und den Testnachweis erstellt.
- **Validierung.** `mvn verify` mit Docker: 50 Tests bestanden, davon 21 neue für US2. Den Lasttest mit 10'000 Bikes dreimal ausgeführt (205, 261 und 235 ms). Manuell mit `curl` gegen PostgreSQL 17 geprüft: leere Liste, Liste nach zwei `POST`, `500` bei gestoppter Datenbank. Details im [Testnachweis](Testnachweis.md).
- **Eigener Entscheid.** Ich habe entschieden, mit US2 zu warten, bis US1 gemergt ist, und dann auf dessen Klassen aufzubauen statt eigene zu verwenden. Den Code habe ich vor dem Push selbst geprüft. Die Tests hab ich überarbeitet und am ende von Ki testen lassen auf.
