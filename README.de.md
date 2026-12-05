# 🧮 Calculator — Taschenrechner & Konverter für Android

> [🇫🇷](README.md) | [🇬🇧](README.en.md) | [🇪🇸](README.es.md) | [🇧🇷](README.pt.md) | 🇩🇪 | [🇨🇳](README.zh.md) | [🇸🇪](README.sv.md) | [🇰🇷](README.ko.md) | [🇺🇦](README.uk.md)

[![Build APK](https://github.com/Marc-NUNES-FR/Calculator/actions/workflows/build-apk.yml/badge.svg)](https://github.com/Marc-NUNES-FR/Calculator/actions/workflows/build-apk.yml)
[![GPL-3.0-Lizenz](https://img.shields.io/badge/License-GPLv3-blue.svg)](https://www.gnu.org/licenses/gpl-3.0.html)
[![Crowdin](https://d2gma3rgtloi6d.cloudfront.net/astro-website/_astro/crowdin-logo-light.CZHTv0JL.svg)](https://fr.crowdin.com/project/marc-calculator)

Eine moderne, schnelle und umfassende Android-App, entwickelt mit **Kotlin** und **Jetpack Compose**.

---

## ✨ Funktionen

### 🧮 Taschenrechner
- **Klassischer Modus**: `+`, `−`, `×`, `÷`, `%`, `±`, Komma, Löschen (`AC`), Rücktaste.
- **Wissenschaftlicher Modus**: `sin`, `cos`, `tan`, `π`, `ln`, `log`, `√`, `^`, `EXP`, `x!`, Klammern.
- **Verlauf & Kopieren**: Einsicht in frühere Berechnungen und schnelles Kopieren des Ergebnisses in die Zwischenablage.

### 🔄 Konverter
- **Einheiten**: Länge, Masse, Volumen, Temperatur, Fläche, Geschwindigkeit, Zeit, Digitale Daten (B, KB, MB…).
- **Zahlensysteme**: Gleichzeitige Umrechnungen DEC / BIN / OCT / HEX.
- **Datum**: Berechnung des Abstands zwischen zwei Daten mit Intervall-Auswahl.
- **BMI**: Berechnung des Body-Mass-Index (Gewicht + Größe) mit Interpretation nach Kategorien.
- **IP-Konverter**: Punktierte Dezimalschreibweise, hexadezimal, binär (4 Bytes), 32-Bit-Ganzzahl, Subnetzmaske.
- **IP-Netzwerkbereiche (CIDR)**: Berechnung von Netzwerk, Broadcast, Wildcard, erste/letzte Adresse, Hosts, Klasse und CIDR-Regler.

### ⚙️ Einstellungen
- **Themes**: Hell, Dunkel oder mit dem System synchronisiert.
- **Anpassung**: Akzentfarb-Paletten, eigene Farbauswahl und abgerundete Tasten.
- **Verwaltung**: Schnelles Zurücksetzen der Einstellungen.

---

## 📥 Download

Um die App auf deinem Android-Gerät zu installieren:
1. Gehe zum Abschnitt **[Releases](../../releases)** des GitHub-Repositories.
2. Lade die `.apk`-Datei der neuesten Version herunter.
3. Öffne die Datei auf deinem Gerät, um die Installation zu starten.

---

## 🛠️ Kompilierung (Build)

### Voraussetzungen
- Android Studio Ladybug (oder neuer)
- JDK 17
- Android SDK (API 24+)

### Befehle
```bash
# Repository klonen
git clone [https://github.com/Marc-NUNES-FR/Calculator.git](https://github.com/Marc-NUNES-FR/Calculator.git)
cd Calculator

# Debug-APK bauen
./gradlew assembleDebug
```
