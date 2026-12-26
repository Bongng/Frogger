# Frogger

Ein einfaches Frogger-Spiel, entwickelt in Java mit `java.awt` und Swing.

## Features
- Steuerung des Froschs mit **WASD** oder den **Pfeiltasten**
- Bewegliche Hindernisse (Autos auf der Straße) und Plattformen (Baumstämme auf dem Fluss)
- Kollisionserkennung und Mitbewegung auf Baumstämmen
- Todes-Animation (RIP-Marker) an der Stelle, an der der Frosch stirbt
- Automatischer Reset an den Startpunkt nach Erreichen des oberen Rands

## Projektstruktur
```text
Frogger/
├── resources/
│   └── images/
│       ├── baum.png
│       ├── car.png
│       ├── frog.png
│       └── rip.png
└── src/
    ├── Main.java
    ├── core/
    │   ├── GamePanel.java
    │   └── Window.java
    ├── entities/
    │   ├── Baum.java
    │   ├── Car.java
    │   ├── Frog.java
    │   └── Rip.java
    └── world/
        └── Map.java
```

## Ausführen
1. Repository klonen oder herunterladen
2. Projekt in einer Java-IDE (z. B. IntelliJ IDEA) öffnen
3. Sicherstellen, dass die Bilddateien unter `resources/images/` liegen
4. `src/Main.java` ausführen