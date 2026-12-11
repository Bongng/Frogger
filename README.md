# Frogger (Java Swing)

Ein einfaches, klassisches Arcade-Spiel nach dem Vorbild von *Frogger*, umgesetzt in Java mit `javax.swing` und `java.awt`.

## Spielprinzip & Features

* **Ziel:** Steuere den Frosch vom unteren Bildschirmrand sicher über das Meer (auf treibenden Baumstämmen) und über die vielbefahrene Straße bis ganz nach oben. Erreichst du das Ziel am oberen Rand, spawnst du automatisch wieder unten für die nächste Runde.
* **Gefahren:**
  * **Meer:** Fällst du ins Wasser, ohne auf einem Baumstamm zu landen, ertrinkst du.
  * **Straße:** Wirst du von einem Auto erfasst, wirst du überfahren.
  * **Respawn & Grabsteine:** Bei jedem Tod erscheint an der Unglücksstelle ein Grabstein (`rip.png`) und der Frosch wird an den Startpunkt zurückgesetzt.
* **Treibende Baumstämme:** Steht der Frosch auf einem Baumstamm, bewegt er sich automatisch mit dessen Geschwindigkeit mit.

## Steuerung

Du kannst den Frosch wahlweise mit den **Pfeiltasten** oder mit **WASD** steuern:

* **Hoch:** `W` oder `↑`
* **Runter:** `S` oder `↓`
* **Links:** `A` oder `←`
* **Rechts:** `D` oder `→`

## Projektstruktur

* `Main.java` – Einstiegspunkt des Programms, startet das Spielfenster.
* `Window.java` – Erstellt das Vollbild-`JFrame` und bindet das Spielfeld ein.
* `GamePanel.java` – Enthält die Haupt-Spielschleife (Game-Loop), Zeichnungslogik sowie die Kollisions- und Wasserabfragen.
* `Frosch.java` – Logik für Bewegung, Rotation, Bildschirmbegrenzung und Respawn des Spielers.
* `Baum.java` – Treibende Baumstämme im Wasser inklusive Bewegung und Wrap-Around am Bildschirmrand.
* `Car.java` – Fahrende Autos auf der Straße (inkl. rotem Rechteck als Fallback, falls kein Bild vorhanden ist).
* `Map.java` – Zeichnet den Hintergrund (Grasflächen, Meer und Straße).
* `Rip.java` – Zeichnet die Grabsteine an den Stellen, an denen der Frosch gestorben ist.

## Voraussetzungen & Starten

1. Stelle sicher, dass das **Java Development Kit (JDK)** installiert ist (z. B. Java 17 oder neuer).
2. Lege die benötigten Bilddateien (`frog.png`, `baum.png`, `rip.png` und optional `car.png`) in das Hauptverzeichnis des Projekts.
3. Kompiliere und starte das Spiel über das Terminal oder deine IDE (z. B. IntelliJ IDEA / Eclipse):

```bash
javac *.java
java Main
```