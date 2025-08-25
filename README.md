# Steckbrief der Applikation

Art der Anwendung: Web-Applikation für Terminabstimmungen

Funktionen:
-	Nutzer können Veranstaltungen erstellen und als Entwurf speichern.
-	Veranstaltungen können editiert und anschließend veröffentlicht werden.
-	Teilnehmer können bei einer veröffentlichten Veranstaltung ihre Verfügbarkeiten angeben.
-	Der Initiator einer Veranstaltung kann aus den Optionen einen finalen Termin auswählen.
-	Alle Teilnehmer, die für den finalen Termin zugesagt haben, erhalten eine In-App-Benachrichtigung, dass die Veranstaltung stattfindet.

⸻

## User Story #1

**Als** Teilnehmer einer Veranstaltung

**möchte ich** zusätzlich zu meiner In-App-Benachrichtigung auch eine E-Mail-Benachrichtigung erhalten

**damit ich** wichtige Informationen über neue oder finalisierte Veranstaltungen nicht verpasse, auch wenn ich gerade nicht in der Anwendung eingeloggt bin.

Zusatzanforderung (technische Perspektive)
-	Die Implementierung der E-Mail-Benachrichtigungen soll unter Verwendung eines Outbox-Patterns erfolgen, um Zuverlässigkeit und Ausfallsicherheit zu gewährleisten.
-	Die bestehende Logik für In-App-Benachrichtigungen soll unverändert erhalten bleiben.


## User Story #2
**Als Product Owner** der Beispiel-Applikation

**möchte ich, dass** die Applikation nach längerer Vernachlässigung wieder stabil in den Betrieb geht,

**damit** sie zuverlässig nutzbar ist und wir eine Basis für zukünftige Weiterentwicklungen haben.

Akzeptanzkriterien
- Liste mit technsichen Schulden die or Go-Live behoben werden sollten 
- Liste mit technsichen Schulden die uns mittelfristig am Skalieren hindern

# how to run 

- use jdk 1.8! 
- run `npm install` in the webapp dir 
- start application 
