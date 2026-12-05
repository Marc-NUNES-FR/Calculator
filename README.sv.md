# 🧮 Calculator — Kalkylator & Konverterare för Android

> [🇫🇷](README.md) | [🇬🇧](README.en.md) | [🇪🇸](README.es.md) | [🇧🇷](README.pt.md) | [🇩🇪](README.de.md) | [🇨🇳](README.zh.md) | 🇸🇪 | [🇰🇷](README.ko.md) | [🇺🇦](README.uk.md)

[![Build APK](https://github.com/Marc-NUNES-FR/Calculator/actions/workflows/build-apk.yml/badge.svg)](https://github.com/Marc-NUNES-FR/Calculator/actions/workflows/build-apk.yml)
[![GPL 3.0-licens](https://img.shields.io/badge/License-GPLv3-blue.svg)](https://www.gnu.org/licenses/gpl-3.0.html)
[![Crowdin](https://d2gma3rgtloi6d.cloudfront.net/astro-website/_astro/crowdin-logo-light.CZHTv0JL.svg)](https://fr.crowdin.com/project/marc-calculator)

En modern, snabb och komplett Android-app utvecklad i **Kotlin** och **Jetpack Compose**.

---

## ✨ Funktioner

### 🧮 Kalkylator
- **Klassiskt läge**: `+`, `−`, `×`, `÷`, `%`, `±`, decimalkomma, rensning (`AC`), radering.
- **Vetenskapligt läge**: `sin`, `cos`, `tan`, `π`, `ln`, `log`, `√`, `^`, `EXP`, `x!`, parenteser.
- **Historik & Kopiera**: Granska tidigare beräkningar och kopiera snabbt resultatet till urklipp.

### 🔄 Konverterare
- **Enheter**: Längd, Massa, Volym, Temperatur, Area, Hastighet, Tid, Digital data (B, KB, MB…).
- **Talsystem**: Samtidiga konverteringar DEC / BIN / OCT / HEX.
- **Datum**: Beräkna skillnaden mellan två datum med intervallväljare.
- **BMI**: Beräkning av kroppsmassindex (Vikt + Längd) med tolkning per kategori.
- **IP-konverterare**: Punkterad decimalform, hexadecimalt, binärt (4 bytes), 32-bitars heltal, nätmask.
- **IP-nätverksintervall (CIDR)**: Beräkning av nätverk, broadcast, wildcard, första/sista adress, värdar, klass och CIDR-reglage.

### ⚙️ Inställningar
- **Teman**: Ljust, Mörkt eller Synkroniserat med systemet.
- **Anpassning**: Paletter för accentfärger, egen färgväljare och rundade tangenter.
- **Hantering**: Snabb återställning av inställningarna.

---

## 📥 Nedladdning

För att installera appen på din Android-enhet:
1. Gå till avsnittet **[Releases](../../releases)** i GitHub-arkivet.
2. Ladda ner `.apk`-filen för den senaste versionen.
3. Öppna filen på din enhet för att starta installationen.

---

## 🛠️ Kompilering (Build)

### Förutsättningar
- Android Studio Ladybug (eller senare)
- JDK 17
- Android SDK (API 24+)

### Kommandon
```bash
# Klona arkivet
git clone [https://github.com/Marc-NUNES-FR/Calculator.git](https://github.com/Marc-NUNES-FR/Calculator.git)
cd Calculator

# Bygg Debug-APK:n
./gradlew assembleDebug
```
