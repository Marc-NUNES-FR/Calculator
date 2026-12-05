# 🧮 Calculator — Calculator & Converter for Android

> [🇫🇷](README.md) | 🇬🇧 | [🇪🇸](README.es.md) | [🇧🇷](README.pt.md) | [🇩🇪](README.de.md) | [🇨🇳](README.zh.md) | [🇸🇪](README.sv.md) | [🇰🇷](README.ko.md) | [🇺🇦](README.uk.md)

[![Build APK](https://github.com/Marc-NUNES-FR/Calculator/actions/workflows/build-apk.yml/badge.svg)](https://github.com/Marc-NUNES-FR/Calculator/actions/workflows/build-apk.yml)
[![GPL 3.0 License](https://img.shields.io/badge/License-GPLv3-blue.svg)](https://www.gnu.org/licenses/gpl-3.0.html)
[![Crowdin](https://d2gma3rgtloi6d.cloudfront.net/astro-website/_astro/crowdin-logo-light.CZHTv0JL.svg)](https://fr.crowdin.com/project/marc-calculator)

A modern, fast, and full-featured Android app built with **Kotlin** and **Jetpack Compose**.

---

## ✨ Features

### 🧮 Calculator
- **Classic mode**: `+`, `−`, `×`, `÷`, `%`, `±`, decimal point, clear (`AC`), delete.
- **Scientific mode**: `sin`, `cos`, `tan`, `π`, `ln`, `log`, `√`, `^`, `EXP`, `x!`, parentheses.
- **History & Copy**: Review past calculations and quickly copy the result to the clipboard.

### 🔄 Converter
- **Units**: Length, Mass, Volume, Temperature, Area, Speed, Time, Digital data (B, KB, MB…).
- **Number systems**: Simultaneous DEC / BIN / OCT / HEX conversions.
- **Date**: Calculate the difference between two dates with an interval picker.
- **BMI**: Calculate Body Mass Index (Weight + Height) with category-based interpretation.
- **IP Converter**: Dotted decimal, hexadecimal, binary (4 bytes), 32-bit integer, subnet mask.
- **IP Network Ranges (CIDR)**: Network, broadcast, wildcard, first/last address, hosts, class, and CIDR slider.

### ⚙️ Settings
- **Themes**: Light, Dark, or Synced with the system.
- **Customization**: Accent color palettes, custom picker, and key corner rounding.
- **Management**: Quick reset of preferences.

---

## 📥 Download

To install the app on your Android device:
1. Go to the **[Releases](../../releases)** section of the GitHub repository.
2. Download the `.apk` file of the latest version.
3. Open the file on your device to start the installation.

---

## 🛠️ Build

### Prerequisites
- Android Studio Ladybug (or later)
- JDK 17
- Android SDK (API 24+)

### Commands
```bash
# Clone the repository
git clone [https://github.com/Marc-NUNES-FR/Calculator.git](https://github.com/Marc-NUNES-FR/Calculator.git)
cd Calculator

# Build the Debug APK
./gradlew assembleDebug
```
