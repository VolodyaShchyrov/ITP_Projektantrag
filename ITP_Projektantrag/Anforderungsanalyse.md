# Anforderungsanalyse für euer Softwareprojekt: WORDERY

**ITP · Arbeitsauftrag · Vorbereitung des Lastenhefts**  
**Dokumentversion:** 1.0 · **Stand:** 02.10.2026  
**Projekt:** Wordery (Java Desktop Lernspiel / MVC-Architektur)  
**Team:** 
- **Volodymyr SHCHYROV** (Projektmanager / Konzeption & Koordination)
- **Toni GUGIC** (UI/UX-Design & View-Implementierung)
- **Nazar TYMOSHENKO** (Entwickler / Core Logic & Controller/Model)

**Projektauftrag:** `Projektantrag.docx` (Version 1.0, 18.09.2026, Projektnummer: SEW-26/27-01)  
**Fachliche Referenz:** SOPHIST GmbH, *Die kleine RE-Fibel*, 3. Auflage, 2016.

---

## 1 Problem, Ziele und Systemgrenze

### Ausgangssituation und Problem
In der schulischen Informatikausbildung sowie im Fremdsprachenunterricht (insbesondere in den Gegenständen Softwareentwicklung/SEW und Englisch) müssen Schülerinnen und Schüler kontinuierlich eine Vielzahl theoretischer Fachbegriffe, Entwurfsmuster, Programmierkonzepte und Vokabeln verinnerlichen. Traditionelle Lernmethoden, die auf statischen Karteikarten oder unübersichtlichen Tabellendokumenten basieren, wirken häufig monoton und führen rasch zu Motivationsverlust. Lernenden fehlt unmittelbares, spielerisches Feedback, ein motivierender Leistungsvergleich und eine dynamische Zeitherausforderung (Gamification). 

Darüber hinaus sind bestehende Lernprogramme oft überladen, setzen zwingend eine dauerhafte Internetverbindung oder eine aufwändige Benutzerregistrierung voraus und erlauben keine einfache, lokale Anpassung der Begriffskataloge an den aktuellen Unterrichtsstoff. Für den externen Projektpartner Duolingo besteht zudem das Interesse, engagierte Lernende über eine leichtgewichtige Desktop-Lernapplikation auf weiterführende Sprachkurse aufmerksam zu machen und eine nahtlose Brücke zu schaffen.

### Erwarteter Nutzen
- **Für Lernende (Schüler/Studierende):** Erhöhte Lernmotivation durch Gamification (Quiz, Highscores, Timer, Lebenssystem), sofortiges Feedback bei Fehlern und spürbare Lernerfolge ohne zeitraubenden Registrierungszwang.
- **Für Lehrpersonen / Fachtrainer:** Einfache didaktische Erweiterbarkeit durch Einbinden eigener Vokabel- und Begriffskataloge (z. B. SEW-Fachbegriffe zu Vererbung, Polymorphie, Entwurfsmustern) im offenen JSON-/CSV-Format.
- **Für den Auftraggeber Duolingo:** Gezielte Weiterleitung interessierter Lernender auf das kostenlose oder erweiterte Sprachlernangebot zur Steigerung der Markenpräsenz und Nutzerakquise.

### Projektziele

| Ziel-ID | Ziel | Erfolgskriterium |
| :--- | :--- | :--- |
| **Z-01** | Spielerisches Fach- und Vokabellernen ermöglichen | Lernende können in mindestens zwei verschiedenen Modi (Quiz und Spiel) Begriffssammlungen aus den Bereichen Englisch und Softwareentwicklung durchspielen und erhalten sofortiges Feedback sowie eine Punkte- und Fehlerübersicht. |
| **Z-02** | Hohe Motivation und Usability sicherstellen | Mindestens 80 % der Probanden in einem Usability-Test bewerten die Bedienbarkeit mit mindestens 7 von 10 Punkten und absolvieren eine Quizrunde ohne externe Hilfe in unter 2 Minuten. |
| **Z-03** | Flexible Wörterbuchverwaltung und Erweiterbarkeit | Fachbegriffe können über standardisierte Datenformate (JSON/CSV) fehlerfrei geladen, syntaktisch geprüft und im Verwaltungsbereich nach Themengebiet ausgewählt werden. |

### Im Projektumfang (Leistungen des Systems)
- Grafische Benutzeroberfläche in Java (MVC-Muster).
- Quiz-Modus mit Multiple-Choice-Fragen, Countdown-Timer je Frage und sofortiger Lösungsanzeige.
- Lebenssystem (3 Leben) und dynamisches Punktesystem mit Zeitbonus.
- Spiel-Modus (Wortsuche / Buchstabensalat zur Begriffszusammensetzung).
- Verwaltungsbereich zur Auswahl und zum Laden von Begriffskatalogen aus lokalen JSON-/CSV-Dateien (mit Standardkatalogen für Englisch und Softwareentwicklung/OOP).
- Ergebnisbildschirm mit Punkteauswertung, Fehleranalyse und Duolingo-Partner-Empfehlung.
- Lokale Speicherung von Highscores.

### Außerhalb des Projektumfangs (Bewusste Abgrenzung)
- Keine mobile App (reine Desktop-Anwendung für Windows, macOS und Linux).
- Kein Online-Multiplayer oder Netzwerk-Matchmaking.
- Kein Benutzer-Account-/Registrierungszwang (keine zentrale Benutzerdatenbank).
- Keine Cloud-Synchronisation von Spielständen.
- Keine direkte Zahlungs- oder Abonnementabwicklung in der App (nur Weiterleitung per Link).

### Umfeld und Schnittstellen
- **Externe Personen:** Lernende / Schüler (interagieren direkt mit der Software), Lehrkräfte (erstellen und prüfen Vokabeldateien).
- **Externe Systeme:** Lokales Dateisystem (Einlesen von Wörterbuchdateien im JSON-/CSV-Format), Standard-Webbrowser des Betriebssystems (Aufruf der Partner-Website von Duolingo).
- **Schnittstellen:** Dateisystem-Schnittstelle (JSON-/CSV-Parser) sowie Java-Desktop-API (`Desktop.getDesktop().browse(uri)`).

### Verfeinerungsbeispiel
- **Projektziel Z-01:** Spielerisches Fach- und Vokabellernen ermöglichen
- **Use Case UC-01:** Vokabelquiz durchführen
- **Anforderung A-04:** Antwortprüfung und visuelles Feedback
- **Unterscheidung:**
  - *Fachlicher Bedarf:* Die lernende Person benötigt unmittelbar nach Klick auf eine Antwortmöglichkeit eine unmissverständliche visuelle Rückmeldung über Richtig- oder Falschheit, um ihr Wissen sofort zu überprüfen und Fehlkonzepte zu korrigieren.
  - *Technische Umsetzung:* Der `GameController` fängt das `ActionEvent` des gewählten Buttons ab, vergleicht den Antwortindex mit dem `Word`-Objekt im `Model`, färbt den Button in der `View` für 1,5 Sekunden grün (`#16A34A`) bzw. rot (`#DC2626`) ein und berechnet den neuen Punktestand.

---

## 2 Stakeholder

| Rolle und ID | Interessen und Wissen | Einfluss und Einbindung |
| :--- | :--- | :--- |
| **S-01 Lernende / Schüler**<br>*(Systemakteur)* | **Interessen:** Schneller, unkomplizierter Spieleinstieg ohne Account, motivierendes Gamification-Feedback (Timer, Highscores, Leben), verständliche Fragen.<br>**Wissen:** Grundlegendes Computer- und Gaming-Verständnis, schulisches Vorwissen in Englisch und Informatik. | **Einfluss:** Hoch bezüglich Spieldesign, Usability und Akzeptanz.<br>**Einbindung:** Teilnahme an Usability-Tests, Beobachtung bei Spieldurchläufen und Feedback-Interviews. Ist Hauptakteur im System. |
| **S-02 Lehrpersonen / Dozenten**<br>*(Stakeholder)* | **Interessen:** Korrekte fachliche Vermittlung (SEW-Konzepte wie OOP, Design Pattern; Englisch), einfache Bereitstellung von Vokabeldateien für den Unterricht, transparente Lernergebnisse.<br>**Wissen:** Expertenwissen im Fachbereich (OOP, Softwarearchitektur, Englisch), didaktische Methodik. | **Einfluss:** Mittel bis hoch bezüglich Datenstruktur und inhaltlicher Qualität.<br>**Einbindung:** Bereitstellung von Vokabel- und Begriffslisten, Review der Begriffsdefinitionen und Testdatensätze. |
| **S-03 Projektpartner / Duolingo**<br>*(Stakeholder)* | **Interessen:** Hohe Nutzeraktivität, Anreiz zur Weiterleitung auf Duolingo (Ziel: Klickrate von mind. 50 % bei Spielern mit > 15 Punkten), Einhaltung des Zeitplans und Budgets.<br>**Wissen:** Fachwissen im Bereich Sprachdidaktik, Markenführung und Gamification-Marketing. | **Einfluss:** Hoch bei Abnahme der Projektziele und Platzierung des Partner-Verweises.<br>**Einbindung:** Regelmäßige Meilenstein-Reviews und Freigabe des Lastenhefts. |

> [!NOTE]
> Stakeholder sind nicht automatisch Akteure im Use-Case-Diagramm. Die lernende Person (S-01) interagiert unmittelbar mit der Software Wordery und ist daher Akteur. Lehrpersonen (S-02) und Duolingo (S-03) geben Rahmenbedingungen vor, bedienen während des Quizablaufs jedoch keine eigene Systemfunktion.

---

## 3 Anforderungskatalog

Der Katalog umfasst 15 Anforderungen: 10 funktionale Anforderungen (A-01 bis A-10), 3 messbare Qualitätsanforderungen (A-11 bis A-13) und 2 Randbedingungen (A-14 und A-15). Alle Anforderungen nutzen die Satzschablone der SOPHIST RE-Fibel.

### A-01 Begriffskatalog und Fachgebiet auswählen
**Aussage:** Das System muss der lernenden Person vor Beginn einer Spielrunde die Auswahl eines Fachgebiets (mindestens "Englisch" und "Softwareentwicklung") sowie eines zugehörigen Begriffskatalogs ermöglichen.

| Angabe | Eintrag |
| :--- | :--- |
| **Art** | Funktional |
| **Quelle und Ziel** | Projektauftrag C; Z-01, Z-03 |
| **Priorität und Begründung** | **Muss** – Ohne Themenauswahl ist kein zielgerichtetes Lernen möglich. |
| **Prüfkriterium** | Nach Klick auf "Verwaltung" oder vor dem Quizstart werden mindestens die Kategorien "Softwareentwicklung" und "Englisch" zur Auswahl angeboten. Die getroffene Auswahl wird im Model aktiv gesetzt. |
| **Stand** | Abgestimmt · Version 1.0 · 02.10.2026 |
| **Beziehungen** | UC-01, UC-02; M-01 |

### A-02 Begriffskatalog aus lokaler Datei laden
**Aussage:** Das System muss bei Auswahl eines Katalogs die hinterlegten Wortpaare (Begriff, Übersetzung/Erklärung, Fachgebiet) aus einer lokalen JSON- oder CSV-Datei einlesen, syntaktisch prüfen und im Wörterbuch-Model instanziieren.

| Angabe | Eintrag |
| :--- | :--- |
| **Art** | Funktional |
| **Quelle und Ziel** | Projektplan Phase 2; Z-03 |
| **Priorität und Begründung** | **Muss** – Grundlage der dynamischen Datenversorgung ohne Festcodierung im Quelltext. |
| **Prüfkriterium** | Eine Datei `software_engineering.json` mit 10 Begriffen wird eingelesen. Das Dictionary-Objekt enthält nach dem Ladevorgang genau 10 Word-Objekte ohne Datenverlust. |
| **Stand** | Abgestimmt · Version 1.0 · 02.10.2026 |
| **Beziehungen** | UC-02; AD-02 |

### A-03 Quiz-Frage präsentieren und Antwort erfassen
**Aussage:** Das System muss im Modus "Quiz" eine Fragekarte mit einem Begriff und vier Antwortmöglichkeiten (1 korrekte Antwort, 3 zufällige Distraktoren aus demselben Katalog) anzeigen und die Auswahl der lernenden Person per Klick erfassen.

| Angabe | Eintrag |
| :--- | :--- |
| **Art** | Funktional |
| **Quelle und Ziel** | Projektauftrag C; Z-01 |
| **Priorität und Begründung** | **Muss** – Kernfunktion des Quiz-Modus. |
| **Prüfkriterium** | Im Testkatalog mit Begriff W-01 wird die zugehörige Definition als eine von 4 Optionen zufällig platziert. Ein Klick auf eine Option löst die Validierung aus. |
| **Stand** | Abgestimmt · Version 1.0 · 02.10.2026 |
| **Beziehungen** | UC-01; AD-01; M-02 |

### A-04 Antwortprüfung und visuelles Feedback
**Aussage:** Das System muss nach Auswahl einer Antwortmöglichkeit die Richtigkeit unmittelbar prüfen, den gewählten Button visuell einfärben (grün bei Erfolg, rot bei Fehler) und bei einer Falschantwort die korrekte Lösung für 1,5 Sekunden hervorheben.

| Angabe | Eintrag |
| :--- | :--- |
| **Art** | Funktional |
| **Quelle und Ziel** | Projektplan Phase 3; Z-01 |
| **Priorität und Begründung** | **Muss** – Unmittelbare Rückmeldung ist didaktisch essenziell für den Lernerfolg. |
| **Prüfkriterium** | Wahl der korrekten Antwort färbt den Button grün (`#16A34A`). Wahl einer falschen Option färbt diese rot (`#DC2626`) und die korrekte Option zeitgleich grün. |
| **Stand** | Abgestimmt · Version 1.0 · 02.10.2026 |
| **Beziehungen** | UC-01; AD-01; M-02 |

### A-05 Countdown-Timer je Frage steuern
**Aussage:** Das System sollte für jede Quizfrage einen visuellen Countdown-Timer von 15 Sekunden starten und bei Zeitablauf die Frage automatisch als falsch werten sowie die nächste Aktion einleiten.

| Angabe | Eintrag |
| :--- | :--- |
| **Art** | Funktional |
| **Quelle und Ziel** | Änderungswunsch Ä-01; Z-01 |
| **Priorität und Begründung** | **Sollte** – Erhöht die Spieldynamik; Quiz ist auch ohne Timer spielbar. |
| **Prüfkriterium** | Wird 15 Sekunden keine Eingabe getätigt, ertönt ein Signal, die Frage gilt als ungelöst, 1 Leben wird abgezogen und die richtige Antwort wird angezeigt. |
| **Stand** | Abgestimmt · Version 1.1 · 02.10.2026 |
| **Beziehungen** | UC-01; AD-01; M-02 |

### A-06 Lebens- und Punktesystem verwalten
**Aussage:** Das System muss der lernenden Person zu Beginn einer Quizrunde 3 Lebenspunkte zuweisen, bei jeder falschen Antwort 1 Leben abziehen und für jede richtige Antwort 10 Basispunkte plus einen Zeitbonus gutschreiben.

| Angabe | Eintrag |
| :--- | :--- |
| **Art** | Funktional |
| **Quelle und Ziel** | Projektplan Phase 3; Z-01 |
| **Priorität und Begründung** | **Muss** – Zentraler Gamification-Mechanismus zur Leistungsbewertung. |
| **Prüfkriterium** | Start mit 3 Leben und 0 Punkten. Nach korrekter Antwort in Sekunde 3: +10 Punkte und +7 Zeitbonus = 17 Punkte, 3 Leben. Nach falscher Antwort: 2 Leben verbleibend. |
| **Stand** | Abgestimmt · Version 1.0 · 02.10.2026 |
| **Beziehungen** | UC-01; AD-01; M-02 |

### A-07 Spiel-Modus Wortsuche anbieten
**Aussage:** Das System sollte im Modus "Spiel" eine interaktive Wortsuche bzw. einen Buchstabensalat bereitstellen, bei dem die lernende Person gesuchte Begriffe aus einer Buchstabematrix auswählen muss.

| Angabe | Eintrag |
| :--- | :--- |
| **Art** | Funktional |
| **Quelle und Ziel** | Projektauftrag C; Z-01 |
| **Priorität und Begründung** | **Sollte** – Zweiter Spielmodus zur Abwechslung, für Release 1.0 nachrangig. |
| **Prüfkriterium** | Aufruf des Menüs "Spiel" öffnet ein 8x8 Buchstabenraster. Das Anklicken zusammenhängender Buchstaben zur Bildung des Zielworts wird mit Punkten belohnt. |
| **Stand** | Entwurf · Version 1.0 · 02.10.2026 |
| **Beziehungen** | UC-03; M-01 |

### A-08 Spielrunde auswerten und abschließen
**Aussage:** Das System muss bei Erreichen von 0 Leben oder nach Beantwortung aller Fragen einer Runde einen Ergebnisbildschirm mit erreichter Gesamtpunktzahl, Trefferquote und einer Liste der falsch beantworteten Begriffe mit Erklärung anzeigen.

| Angabe | Eintrag |
| :--- | :--- |
| **Art** | Funktional |
| **Quelle und Ziel** | Projektplan Phase 1 & 2; Z-01 |
| **Priorität und Begründung** | **Muss** – Schließt die Lernschleife didaktisch ab. |
| **Prüfkriterium** | Nach Runde mit 8 richtigen und 2 falschen Antworten zeigt der Bildschirm: "85 Punkte, 80 % Genauigkeit" sowie die beiden falschen Begriffe samt Auflösung. |
| **Stand** | Abgestimmt · Version 1.0 · 02.10.2026 |
| **Beziehungen** | UC-01; AD-01; M-03 |

### A-09 Highscore lokal speichern und anzeigen
**Aussage:** Das System sollte die jeweils fünf besten Spielergebnisse je Kategorie mit Datum und erreichter Punktzahl in einer lokalen Datei persistieren und über das Hauptmenü anzeigbar machen.

| Angabe | Eintrag |
| :--- | :--- |
| **Art** | Funktional |
| **Quelle und Ziel** | Projektplan Phase 3; Z-01 |
| **Priorität und Begründung** | **Sollte** – Motiviert zu wiederholtem Spielen, aber kein Kernkriterium für Release 1.0. |
| **Prüfkriterium** | Erreichte 85 Punkte werden in die lokale Highscore-Liste eingetragen und bleiben nach Neustart der Anwendung in der Bestenliste sichtbar. |
| **Stand** | Entwurf · Version 1.0 · 02.10.2026 |
| **Beziehungen** | UC-01; M-01 |

### A-10 Partner-Weiterleitung zu Duolingo bereitstellen
**Aussage:** Das System muss auf dem Ergebnisbildschirm bei Erreichen von mindestens 15 Punkten einen sichtbaren Empfehlungs-Button ("Weiterlernen mit Duolingo") anzeigen, der bei Klick die offizielle Duolingo-Startseite im Standard-Webbrowser öffnet.

| Angabe | Eintrag |
| :--- | :--- |
| **Art** | Funktional |
| **Quelle und Ziel** | Projektauftrag C; Z-01 |
| **Priorität und Begründung** | **Muss** – Kernforderung des Projektpartners Duolingo. |
| **Prüfkriterium** | Bei 15 oder mehr Punkten erscheint der Duolingo-Banner. Klick auf den Button ruft `Desktop.getDesktop().browse()` mit der Ziel-URL auf. |
| **Stand** | Abgestimmt · Version 1.0 · 02.10.2026 |
| **Beziehungen** | UC-04; M-03 |

### A-11 Schnelle Reaktionszeit der Benutzeroberfläche
**Aussage:** Das System muss auf Benutzerinteraktionen (z. B. Button-Klicks, Menüwechsel, Antwortauswahl) unter Standardbedingungen innerhalb von maximal 200 Millisekunden visuell reagieren.

| Angabe | Eintrag |
| :--- | :--- |
| **Art** | Qualität – Performance |
| **Quelle und Ziel** | Qualitätsziel; Z-02 |
| **Priorität und Begründung** | **Muss** – Garantiert ein flüssiges, frustfreies Spielerlebnis. |
| **Prüfkriterium** | Messung über Event-Dispatch-Thread-Zeitstempel: Bei 50 Klicks auf Buttons beträgt die Zeitspanne vom Event bis zum UI-Repaint im Mittel < 80 ms, maximal < 200 ms. |
| **Stand** | Abgestimmt · Version 1.0 · 02.10.2026 |
| **Beziehungen** | Alle Use Cases; M-01 bis M-03 |

### A-12 Fehlertoleranz beim Datenimport
**Aussage:** Das System muss fehlerhafte oder unvollständige Einträge in einer Wörterbuchdatei beim Laden abfangen, eine verständliche Fehlermeldung mit Fehlerursache ausgeben und den bisherigen intakten Katalog beibehalten, ohne abzustürzen.

| Angabe | Eintrag |
| :--- | :--- |
| **Art** | Qualität – Robustheit |
| **Quelle und Ziel** | Qualitätsziel; Z-03 |
| **Priorität und Begründung** | **Muss** – Verhindert Abstürze durch Benutzerfehler bei Dateibearbeitung. |
| **Prüfkriterium** | Import einer manipulierten JSON-Datei mit Syntaxfehler: Dialog meldet "Dateifehler: Ungültiges JSON-Format". Der vorherige Standardkatalog bleibt spielbereit. |
| **Stand** | Abgestimmt · Version 1.0 · 02.10.2026 |
| **Beziehungen** | UC-02; AD-02 |

### A-13 Selbsterklärende Bedienung für Erstnutzer
**Aussage:** Das System sollte es mindestens 8 von 10 Testpersonen ohne vorherige Einweisung ermöglichen, innerhalb von maximal 60 Sekunden nach Anwendungsstart selbstständig ein Quiz zu starten und abzuschließen.

| Angabe | Eintrag |
| :--- | :--- |
| **Art** | Qualität – Usability |
| **Quelle und Ziel** | Projektauftrag C; Z-02 |
| **Priorität und Begründung** | **Sollte** – Sicherstellung hoher Gebrauchstauglichkeit. |
| **Prüfkriterium** | Usability-Test mit 10 Schülern: Zeitnahme vom Öffnen des Hauptmenüs bis zur Beantwortung der ersten 3 Fragen. Kriterium: Mind. 8 Personen schaffen dies in < 60 s. |
| **Stand** | Abgestimmt · Version 1.0 · 02.10.2026 |
| **Beziehungen** | UC-01; M-01, M-02 |

### A-14 Java-Desktop-Ausführung und MVC-Architektur
**Aussage:** Das System muss in Java (ab Version 17) unter strikter Einhaltung der MVC-Architektur (Model, View, Controller) implementiert sein und als eigenständige Desktop-Anwendung ohne Drittanbieter-Cloudserver lauffähig sein.

| Angabe | Eintrag |
| :--- | :--- |
| **Art** | Randbedingung – Technologie & Architektur |
| **Quelle und Ziel** | Projektplan Abschnitt 1; Z-01 |
| **Priorität und Begründung** | **Muss** – Verbindliche technische Vorgabe des ITP-Auftrags. |
| **Prüfkriterium** | Code-Review bestätigt: Model enthält keine GUI-Imports (`java.awt.*`, `javax.swing.*`); View enthält keine Geschäftslogik; Steuerung erfolgt ausschließlich über Controller. |
| **Stand** | Abgestimmt · Version 1.0 · 02.10.2026 |
| **Beziehungen** | Alle Use Cases |

### A-15 Bereitstellung lauffähiger Test- und Beispieldaten
**Aussage:** Das Projektteam muss dem System eine ausführbare JAR-Datei, eine Startanleitung sowie mindestens zwei vollständig gepflegte Begriffskataloge für Softwareentwicklung (OOP) und Englisch beilegen.

| Angabe | Eintrag |
| :--- | :--- |
| **Art** | Randbedingung – Lieferbestandteile |
| **Quelle und Ziel** | Projektauftrag C; Z-03 |
| **Priorität und Begründung** | **Muss** – Notwendig für die schulische Abnahme und Bewertung. |
| **Prüfkriterium** | Testperson führt die JAR-Datei nach Anleitung aus; beide Beispieldateien (`sew_oop.json`, `english_voc.json`) sind sofort verfügbar und fehlerfrei spielbar. |
| **Stand** | Abgestimmt · Version 1.0 · 02.10.2026 |
| **Beziehungen** | Alle Use Cases |

### Beispieldaten für die Prüfkriterien

| ID | Fachgebiet / Datei | Begriff (Frage) | Korrekte Definition / Übersetzung |
| :--- | :--- | :--- | :--- |
| **W-01** | Softwareentwicklung (OOP) | Kapselung (Encapsulation) | Verbergen interner Zustände und Zugriff nur über definierte Schnittstellen |
| **W-02** | Softwareentwicklung (OOP) | Polymorphie | Fähigkeit von Objekten, unter demselben Methodennamen unterschiedliche Implementierungen auszuführen |
| **W-03** | Softwareentwicklung (OOP) | Vererbung (Inheritance) | Weitergabe von Eigenschaften und Methoden einer Basisklasse an abgeleitete Klassen |
| **W-04** | Englisch (Fachvokabular) | resilient | widerstandsfähig / belastbar |

---

## 4 Use Cases

### Übersichtsdiagramm

```mermaid
flowchart LR
    Lernende["Lernende Person\n(Akteur)"]
    subgraph Wordery ["Wordery (Desktop-Anwendung)"]
        UC01(["UC-01: Vokabelquiz durchführen"])
        UC02(["UC-02: Begriffskatalog verwalten"])
        UC03(["UC-03: Wortspiel spielen"])
        UC04(["UC-04: Partner-Angebot aufrufen"])
    end
    Browser["«System»\nWebbrowser"]

    Lernende --- UC01
    Lernende --- UC02
    Lernende --- UC03
    Lernende --- UC04
    UC04 --- Browser
```

> **Grafikdatei:** [diagrams/uc_overview.png](file:///Users/tymoshenkonazar/Desktop/tgm/ITP/ITP_Projektantrag/diagrams/uc_overview.png) · Vektordatei: [diagrams/uc_overview.svg](file:///Users/tymoshenkonazar/Desktop/tgm/ITP/ITP_Projektantrag/diagrams/uc_overview.svg)

### UC-01: Vokabelquiz durchführen

| Angabe | Eintrag |
| :--- | :--- |
| **Name und Ziel** | **UC-01: Vokabelquiz durchführen** – Spielerisches Beantworten von Multiple-Choice-Fragen zu Fachbegriffen zur Wissensüberprüfung und Festigung. |
| **Akteure** | Lernende Person (Hauptakteur) |
| **Auslöser** | Klick auf die blaue Kachel "Quiz" im Hauptmenü. |
| **Vorbedingungen** | Die Anwendung ist gestartet; mindestens ein Begriffskatalog (z. B. "Softwareentwicklung") mit mindestens 4 Begriffen ist aktiv geladen. |
| **Hauptablauf** | 1. Lernende Person wählt im Hauptmenü den Modus "Quiz".<br>2. Das System initialisiert eine Quizrunde mit 3 Leben, 0 Punkten und lädt die Fragen des aktiven Katalogs.<br>3. Das System präsentiert die erste Frage mit 4 Antwortmöglichkeiten und startet den 15-Sekunden-Timer.<br>4. Die lernende Person wählt eine Antwortoption per Mausklick.<br>5. Das System stoppt den Timer, prüft die Richtigkeit, färbt den Button für 1,5 Sekunden ein (grün/rot) und addiert Punkte bzw. zieht 1 Leben ab.<br>6. Das System lädt die nächste Fragekarte.<br>7. Die Schritte 3 bis 6 wiederholen sich, bis alle Fragen beantwortet sind oder die Leben auf 0 fallen.<br>8. Das System zeigt den Ergebnisbildschirm mit Endpunktzahl, Fehleranalyse und Duolingo-Hinweis an. |
| **Nachbedingungen** | **Erfolg:** Spielrunde ist abgeschlossen; Punktestand wird angezeigt und ggf. in Highscore-Liste eingetragen.<br>**Abbruch:** Runde wird vorzeitig beendet, bisherige Punkte werden verworfen. |
| **Alternativen** | **Zu Schritt 4 (Abbruch):** Die lernende Person klickt auf "Abbrechen". Nach Bestätigung kehrt das System ohne Wertung ins Hauptmenü zurück.<br>**Zu Schritt 4 (Timeout):** Der 15-Sekunden-Timer läuft ab. Das System wertet die Frage als falsch, zieht 1 Leben ab und markiert die korrekte Lösung. |
| **Fehler und Abbruch** | **Zu Schritt 5 (Game Over):** Die Lebenspunkte sinken auf 0. Das System beendet das Quiz vorzeitig und leitet direkt zu Schritt 8 (Ergebnisbildschirm) weiter. |
| **Anforderungen** | A-01, A-03, A-04, A-05, A-06, A-08, A-10, A-11, A-13, A-14 |

### UC-02: Begriffskatalog verwalten und laden

| Angabe | Eintrag |
| :--- | :--- |
| **Name und Ziel** | **UC-02: Begriffskatalog verwalten und laden** – Auswahl und Laden eines spezifischen Fachgebiets (z. B. SEW-Begriffe oder Englisch) aus lokalen Dateien. |
| **Akteure** | Lernende Person (Hauptakteur) |
| **Auslöser** | Klick auf die rote Kachel "Verwaltung" im Hauptmenü. |
| **Vorbedingungen** | Die Anwendung befindet sich im Hauptmenü; Zugriffsrechte auf das Dateisystem sind vorhanden. |
| **Hauptablauf** | 1. Lernende Person klickt im Hauptmenü auf die Kachel "Verwaltung".<br>2. Das System zeigt die verfügbaren Fachgebiete und eine Schaltfläche "Katalog importieren/wechseln".<br>3. Die lernende Person wählt eine gewünschte Datei (JSON/CSV) aus der Liste oder über den Dateidialog.<br>4. Das System liest die Datei ein, validiert die JSON-Syntax und prüft die Vollständigkeit der Wortpaare.<br>5. Das System übernimmt die Begriffe in das Dictionary-Model und bestätigt die Anzahl erfolgreich geladener Begriffe.<br>6. Die lernende Person kehrt mit dem neu aktiven Begriffskatalog zum Hauptmenü zurück. |
| **Nachbedingungen** | **Erfolg:** Der gewählte Begriffskatalog ist im Speicher aktiv und steht für Quiz und Spiel bereit.<br>**Fehler:** Bei fehlerhafter Datei bleibt der bisherige Katalog aktiv. |
| **Alternativen** | **Zu Schritt 3:** Die lernende Person bricht die Dateiauswahl ab. Das System behält den bisherigen Katalog bei. |
| **Fehler und Abbruch** | **Zu Schritt 4 (Syntax-/Formatfehler):** Die Datei ist beschädigt oder enthält weniger als 4 Einträge. Das System zeigt eine Fehlermeldung, bricht den Import ab und behält den Standardkatalog bei. |
| **Anforderungen** | A-01, A-02, A-12, A-14, A-15 |

### UC-03: Wortspiel spielen

| Angabe | Eintrag |
| :--- | :--- |
| **Name und Ziel** | **UC-03: Wortspiel spielen** – Interaktives Lösen von Begriffen in einem spielerischen Wortsuch-Modus zur Vertiefung des Fachvokabulars. |
| **Akteure** | Lernende Person (Hauptakteur) |
| **Auslöser** | Klick auf die grüne Kachel "Spiel" im Hauptmenü. |
| **Vorbedingungen** | Mindestens ein gültiger Begriffskatalog ist im System geladen. |
| **Hauptablauf** | 1. Lernende Person klickt im Hauptmenü auf die grüne Kachel "Spiel".<br>2. Das System generiert aus dem aktiven Begriffskatalog ein Buchstabenraster (Buchstabensalat).<br>3. Das System zeigt die Definition des gesuchten Fachbegriffs als Hinweis an.<br>4. Die lernende Person klickt die passenden Buchstaben nacheinander an, um das Lösungswort zu formen.<br>5. Das System prüft die Eingabe bei Bestätigung und vergibt Punkte bei korrektem Wort.<br>6. Nach Ablauf der Rundenzeit oder nach 5 gelösten Wörtern zeigt das System die Punkteübersicht. |
| **Nachbedingungen** | **Erfolg:** Die Spielpunkte werden gutgeschrieben.<br>**Abbruch:** Vorzeitige Rückkehr ins Hauptmenü. |
| **Alternativen** | **Zu Schritt 4:** Die lernende Person nimmt fehlerhaft angeklickte Buchstaben per Klick zurück. |
| **Fehler und Abbruch** | **Zu Schritt 5:** Wort falsch gebildet. Das System signalisiert einen Fehler und erlaubt erneute Eingabe, solange Zeit verbleibt. |
| **Anforderungen** | A-01, A-07, A-08, A-11, A-14 |

### UC-04: Partner-Angebot aufrufen (Kurzfall)
**Kurzbeschreibung:** Sobald eine lernende Person eine Quizrunde mit mindestens 15 Punkten erfolgreich beendet hat, präsentiert das System auf dem Ergebnisbildschirm eine Partner-Empfehlung für Duolingo. Klickt die lernende Person auf "Zu Duolingo", delegiert das System den Aufruf an den systemweiten Standard-Webbrowser und öffnet die Duolingo-Startseite.  
- **Vorbedingung:** UC-01 beendet, Punktestand $\ge 15$.  
- **Nachbedingung:** Browser geöffnet mit Duolingo-URL.  
- **Beteiligte Anforderungen:** A-10.

---

## 5 Aktivitätsdiagramme

### AD-01: Quizablauf (gehört zu UC-01)

```mermaid
flowchart TD
    Start((Start)) --> Init["System: Quiz initialisieren & 1. Frage laden"]
    Init --> LoopMerge{ }
    LoopMerge --> ShowQ["System: Frage, 4 Antworten, Timer & Leben anzeigen\nCountdown startet (15s)"]
    ShowQ --> Action["Lernende Person: Antwort wählen oder Zeitablauf"]
    Action --> CheckCorrect{"Antwort korrekt?"}

    CheckCorrect -- "Ja" --> AnsRight["System: Button grün färben,\nPunkte vergeben (+Zeitbonus)"]
    CheckCorrect -- "Nein / Timeout" --> AnsWrong["System: Button rot färben,\n1 Leben abziehen & Lösung zeigen"]

    AnsRight --> MergeAfterAns{ }
    AnsWrong --> MergeAfterAns{ }

    MergeAfterAns --> CheckEnd{"Leben = 0 ODER\nletzte Frage?"}
    CheckEnd -- "Nein (Leben > 0)" --> LoopMerge
    CheckEnd -- "Ja" --> Summary["System: Ergebnisübersicht, Fehlerliste und\nDuolingo-Partner-Empfehlung anzeigen"]
    Summary --> EndNode(((Ende)))
```

> **Grafikdatei:** [diagrams/ad_01_quiz.png](file:///Users/tymoshenkonazar/Desktop/tgm/ITP/ITP_Projektantrag/diagrams/ad_01_quiz.png) · Vektordatei: [diagrams/ad_01_quiz.svg](file:///Users/tymoshenkonazar/Desktop/tgm/ITP/ITP_Projektantrag/diagrams/ad_01_quiz.svg)

**Abgleich mit UC-01:**  
AD-01 bildet Beginn, Initialisierung, die Fragepräsentation und die Entscheidungsausgänge exakt ab. Die Entscheidung `[Antwort korrekt?]` verzweigt zwischen Punktegutschrift (+Zeitbonus) und dem Fehlerpfad `[Falsch / Timeout]`, bei dem 1 Leben abgezogen und die richtige Antwort eingeblendet wird. Die anschließende Bedingung `[Leben = 0 ODER letzte Frage]` leitet unmittelbar zum Spielende und zur Ergebnisdarstellung über, während bei verbleibenden Leben zur nächsten Frage geloopt wird. Ein vorzeitiger Abbruch ist jederzeit möglich und führt ohne Punktevergabe zum Verlassen.

---

### AD-02: Begriffskatalog laden und prüfen (gehört zu UC-02)

```mermaid
flowchart TD
    Start2((Start)) --> OpenAdmin["Lernende Person: Menü 'Verwaltung' wählen"]
    OpenAdmin --> SelectFile["Lernende Person: Fachgebiet / Datei wählen"]
    SelectFile --> Parse["System: JSON-/CSV-Datei parsen & prüfen"]
    Parse --> CheckValid{"Datei gültig &\n>= 4 Einträge?"}

    CheckValid -- "Ja" --> SuccessLoad["System: Wörterbuch im Model laden,\nErfolgsmeldung anzeigen & aktivieren"]
    CheckValid -- "Nein (Format ungültig)" --> ErrorLoad["System: Fehlermeldung ausgeben,\nvorherigen Katalog aktiv lassen"]

    SuccessLoad --> Merge2{ }
    ErrorLoad --> Merge2{ }

    Merge2 --> BackMenu["System: Hauptmenü mit aktiver Auswahl anzeigen"]
    BackMenu --> End2(((Ende)))
```

> **Grafikdatei:** [diagrams/ad_02_katalog.png](file:///Users/tymoshenkonazar/Desktop/tgm/ITP/ITP_Projektantrag/diagrams/ad_02_katalog.png) · Vektordatei: [diagrams/ad_02_katalog.svg](file:///Users/tymoshenkonazar/Desktop/tgm/ITP/ITP_Projektantrag/diagrams/ad_02_katalog.svg)

**Abgleich mit UC-02:**  
AD-02 verdeutlicht den robusten Importmechanismus (Qualitätsanforderung A-12). Nach dem Einlesen der JSON-/CSV-Datei erfolgt die formale Validierung. Verzweigung `[Datei gültig & >= 4 Einträge]` initialisiert das Model und bestätigt den Erfolg. Der Fehlerzweig `[Format ungültig / leer]` fängt Syntaxfehler ab, zeigt eine präzise Fehlermeldung und belässt den bisherigen Katalog im Speicher, sodass das System stabil und spielbereit bleibt.

---

## 6 Mockups

**Dargestellter Use Case:** UC-01 ("Vokabelquiz durchführen") & Modusauswahl aus dem Hauptmenü.

### M-01: Hauptmenü / Modusauswahl
![M-01 Hauptmenü](file:///Users/tymoshenkonazar/Desktop/tgm/ITP/ITP_Projektantrag/UI/UI.png)
- **Zuordnung und Übergänge:** Verknüpfte Anforderungen A-01, A-14. UC-01 Schritt 1. Klick auf die blaue Karte "Quiz" startet UC-01 und öffnet Mockup M-02. Klick auf "Spiel" startet UC-03, Klick auf "Verwaltung" öffnet UC-02.

### M-02: Aktive Quiz-Ansicht mit Fragekarte und Timer
![M-02 Quizansicht](file:///Users/tymoshenkonazar/Desktop/tgm/ITP/ITP_Projektantrag/UI/M_02_quiz.png)
- **Zuordnung und Übergänge:** Verknüpfte Anforderungen A-03, A-04, A-05, A-06. UC-01 Schritte 3–5. Zeigt die Frage, die 4 Optionen, den 15s-Timer sowie die 3 Leben. Auswahl einer Option löst das visuelle Feedback (grün/rot) aus. Nach 10 Fragen oder bei 0 Leben erfolgt der automatische Übergang zu M-03. Klick auf "Abbrechen" führt zurück zu M-01.  
- **Vektordatei:** [UI/M_02_quiz.svg](file:///Users/tymoshenkonazar/Desktop/tgm/ITP/ITP_Projektantrag/UI/M_02_quiz.svg)

### M-03: Ergebnisbildschirm mit Fehleranalyse und Duolingo-Banner
![M-03 Ergebnis](file:///Users/tymoshenkonazar/Desktop/tgm/ITP/ITP_Projektantrag/UI/M_03_result.png)
- **Zuordnung und Übergänge:** Verknüpfte Anforderungen A-08, A-10. UC-01 Schritt 8 und UC-04. Zeigt erreichte Punkte, Trefferquote sowie die detaillierte Fehleranalyse. Bei $\ge 15$ Punkten wird der grüne Duolingo-Banner eingeblendet (Klick öffnet den Browser). "Erneut spielen" startet ein neues Quiz (M-02), "Hauptmenü" kehrt zu M-01 zurück.  
- **Vektordatei:** [UI/M_03_result.svg](file:///Users/tymoshenkonazar/Desktop/tgm/ITP/ITP_Projektantrag/UI/M_03_result.svg)

### Verbindlich oder vorläufig
- **Verbindliche Anforderungen:** Das Vorhandensein der drei Hauptbereiche (Quiz, Spiel, Verwaltung), die Anzeige von 4 Antwortmöglichkeiten je Frage, die Lebensanzeige mit 3 Herzen, der Countdown-Timer, das visuelle Farbfeedback (grün/rot), die Punkteauswertung, die Fehleranalyse sowie der Duolingo-Aktionsbutton sind feste funktionale Anforderungen.
- **Vorläufige Gestaltungsideen:** Die exakten Farbnuancen (`#709EC4` für die Menüleiste, `#38B6FF` für Quiz), die Typografie (Schriftart des Logos), exakte Pixelabstände sowie die Anordnung der Icons (Lesezeichen, Zahnrad) sind Entwurfsvorschläge und können im Zuge der UI-Detailgestaltung optimiert werden.

---

## 7 Änderungen und Vorbereitung des Lastenhefts

### Änderungstabelle

| Angabe | Ä-01 |
| :--- | :--- |
| **Datum und Versionsstand** | 02.10.2026 · Dokument 1.0 $\rightarrow$ 1.1 · A-05 neu aufgenommen |
| **Betroffene IDs** | A-05, A-06; UC-01 Schritte 3 und 5; AD-01; M-02 |
| **Bisheriger Inhalt** | Quizfragen hatten kein Zeitlimit. Lernende konnten unbegrenzt lange überlegen; Punkte wurden rein statisch vergeben. |
| **Neuer Inhalt** | Einführung eines 15-Sekunden-Countdown-Timers pro Frage mit Zeitanzeige. Schnelle Antworten erhalten einen zeitbasierten Punktebonus (verbleibende Sekunden als Zusatzpunkte). Bei Zeitablauf gilt die Frage als falsch. |
| **Anlass** | Feedback aus erstem Usability-Review: Ohne Zeitdruck fehlte dem Quiz die Spieldynamik und Lernende neigten zum Nachschlagen in externen Quellen. |
| **Auswirkungen** | **Aufwand:** ca. 2–3 Stunden Implementierung (Swing-Timer / Thread-Handling im Controller, ProgressBar in der View).<br>**Fachlicher Umfang:** Steigerung des Gamification-Charakters ohne Architekturänderung. |
| **Entscheidung** | **Angenommen.** Wurde einstimmig vom Projektteam beschlossen, da es das Ziel Z-01 ("Spielerisches Lernen") wesentlich stärkt. |
| **Zuständigkeit** | **Entscheidung:** Shchyrov Volodymyr (Projektmanager).<br>**Umsetzung:** Gugic Toni (View-Timer), Tymoshenko Nazar (Timer-Logik im Controller). |

### Lieferumfang und Versionen
- **Erste geplante Lieferung (Release 1.0):**  
  A-01, A-02, A-03, A-04, A-05, A-06, A-08, A-10, A-11, A-12, A-14, A-15. Diese Anforderungen decken den vollständigen MVC-Kern, das Vokabelquiz, den Dateiimport zweier vollständiger Begriffskataloge, die Fehleranalyse sowie die Partner-Weiterleitung ab.
- **Zurückgestellt für spätere Version (Release 1.1+):**  
  A-07 (Spiel-Modus Buchstabensalat/Wortsuche) und A-09 (dauerhafter Highscore-Export). Diese Funktionen sind für den primären Lernerfolg im Quiz nicht zwingend erforderlich und werden zurückgestellt, um die Kernstabilität und Codequalität in Phase 2 und 3 zu sichern.

### Übergabetabelle zum Lastenheft

| Ergebnis dieser Analyse | Verwendung im Lastenheft |
| :--- | :--- |
| **Problem, Z-01 bis Z-03, Systemgrenze Wordery** | Kapitel 1: Ausgangssituation, Zielsetzung und Produktumfang |
| **Stakeholder S-01 bis S-03; Desktop-Nutzungskontext** | Kapitel 2: Zielgruppen und Einsatzbereich |
| **Funktionale Anforderungen A-01 bis A-10; Use Cases UC-01 bis UC-04** | Kapitel 3: Funktionale Anforderungen und Anwendungsfälle |
| **Qualitätsanforderungen A-11 bis A-13; Randbedingungen A-14, A-15** | Kapitel 4: Qualitätsziele, Rahmenbedingungen und Lieferumfang |
| **UML-Diagramme AD-01, AD-02; Mockups M-01 bis M-03** | Kapitel 5: Erläuterungen und referenzierte Anlagen |
| **Messbare Prüfkriterien zu A-01 bis A-15 inkl. Beispieldaten** | Kapitel 6: Grundlage späterer Abnahmebedingungen |
| **Änderungstabelle Ä-01; Release-Umfang 1.0 vs. Zurückgestellt** | Kapitel 7: Dokumentstand, Abstimmungsbedarf und Änderungsnachweis |

---

## Abgabe

Dieses Analysedokument liegt als bearbeitbare Word-Datei ([`Anforderungsanalyse.docx`](file:///Users/tymoshenkonazar/Desktop/tgm/ITP/ITP_Projektantrag/Anforderungsanalyse.docx)) sowie als Markdown-Dokument ([`Anforderungsanalyse.md`](file:///Users/tymoshenkonazar/Desktop/tgm/ITP/ITP_Projektantrag/Anforderungsanalyse.md)) vor. Die Diagramme und Mockups sind als editierbare SVG-Dateien im Verzeichnis [`diagrams/`](file:///Users/tymoshenkonazar/Desktop/tgm/ITP/ITP_Projektantrag/diagrams) und [`UI/`](file:///Users/tymoshenkonazar/Desktop/tgm/ITP/ITP_Projektantrag/UI) hinterlegt.

**Grundlagen:**
- ITP Aufgabenstellung: *Anforderungsanalyse für euer Softwareprojekt* (Vorbereitung des Lastenhefts)
- SOPHIST GmbH: *Die kleine RE-Fibel*, 3. Auflage, 2016
- Projektauftrag `Projektantrag.docx` (Version 1.0, 18.09.2026, Projektnummer: SEW-26/27-01)
