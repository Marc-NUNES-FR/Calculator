# 🧮 Calculator — Калькулятор і Конвертер для Android

> [🇫🇷](README.md) | [🇬🇧](README.en.md) | [🇪🇸](README.es.md) | [🇧🇷](README.pt.md) | [🇩🇪](README.de.md) | [🇨🇳](README.zh.md) | [🇸🇪](README.sv.md) | [🇰🇷](README.ko.md) | 🇺🇦

[![Build APK](https://github.com/Marc-NUNES-FR/Calculator/actions/workflows/build-apk.yml/badge.svg)](https://github.com/Marc-NUNES-FR/Calculator/actions/workflows/build-apk.yml)
[![Ліцензія GPL 3.0](https://img.shields.io/badge/License-GPLv3-blue.svg)](https://www.gnu.org/licenses/gpl-3.0.html)
[![Crowdin](https://d2gma3rgtloi6d.cloudfront.net/astro-website/_astro/crowdin-logo-light.CZHTv0JL.svg)](https://fr.crowdin.com/project/marc-calculator)

Сучасний, швидкий і повнофункціональний застосунок для Android, розроблений на **Kotlin** та **Jetpack Compose**.

---

## ✨ Функції

### 🧮 Калькулятор
- **Класичний режим**: `+`, `−`, `×`, `÷`, `%`, `±`, кома, скасування (`AC`), видалення.
- **Науковий режим**: `sin`, `cos`, `tan`, `π`, `ln`, `log`, `√`, `^`, `EXP`, `x!`, дужки.
- **Історія та Копіювання**: Перегляд попередніх обчислень і швидке копіювання результату в буфер обміну.

### 🔄 Конвертер
- **Одиниці**: Довжина, Маса, Об'єм, Температура, Площа, Швидкість, Час, Цифрові дані (B, KB, MB…).
- **Системи числення**: Одночасні конвертації DEC / BIN / OCT / HEX.
- **Дата**: Обчислення різниці між двома датами з вибором інтервалу.
- **ІМТ**: Обчислення індексу маси тіла (Вага + Зріст) з інтерпретацією за категоріями.
- **IP-конвертер**: Крапкова десяткова форма, шістнадцяткова, двійкова (4 байти), 32-бітне ціле число, маска мережі.
- **Діапазони IP-мереж (CIDR)**: Обчислення мережі, broadcast, wildcard, першої/останньої адреси, хостів, класу та повзунка CIDR.

### ⚙️ Налаштування
- **Теми**: Світла, Темна або Синхронізована з системою.
- **Персоналізація**: Палітри акцентних кольорів, власний вибір кольору та заокруглення клавіш.
- **Керування**: Швидке скидання налаштувань.

---

## 📥 Завантаження

Щоб встановити застосунок на ваш Android-пристрій:
1. Перейдіть до розділу **[Releases](../../releases)** репозиторію GitHub.
2. Завантажте файл `.apk` останньої версії.
3. Відкрийте файл на пристрої, щоб почати встановлення.

---

## 🛠️ Компіляція (Build)

### Передумови
- Android Studio Ladybug (або новіша)
- JDK 17
- Android SDK (API 24+)

### Команди
```bash
# Клонувати репозиторій
git clone [https://github.com/Marc-NUNES-FR/Calculator.git](https://github.com/Marc-NUNES-FR/Calculator.git)
cd Calculator

# Зібрати Debug-APK
./gradlew assembleDebug
```
