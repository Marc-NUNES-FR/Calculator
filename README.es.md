# 🧮 Calculator — Calculadora y Convertidor para Android

> [🇫🇷](README.md) | [🇬🇧](README.en.md) | 🇪🇸 | [🇧🇷](README.pt.md) | [🇩🇪](README.de.md) | [🇨🇳](README.zh.md) | [🇸🇪](README.sv.md) | [🇰🇷](README.ko.md) | [🇺🇦](README.uk.md)

[![Build APK](https://github.com/Marc-NUNES-FR/Calculator/actions/workflows/build-apk.yml/badge.svg)](https://github.com/Marc-NUNES-FR/Calculator/actions/workflows/build-apk.yml)
[![Licencia GPL 3.0](https://img.shields.io/badge/License-GPLv3-blue.svg)](https://www.gnu.org/licenses/gpl-3.0.html)
[![Crowdin](https://d2gma3rgtloi6d.cloudfront.net/astro-website/_astro/crowdin-logo-light.CZHTv0JL.svg)](https://fr.crowdin.com/project/marc-calculator)

Una aplicación Android moderna, rápida y completa desarrollada en **Kotlin** y **Jetpack Compose**.

---

## ✨ Funcionalidades

### 🧮 Calculadora
- **Modo clásico**: `+`, `−`, `×`, `÷`, `%`, `±`, coma, cancelación (`AC`), borrado.
- **Modo científico**: `sin`, `cos`, `tan`, `π`, `ln`, `log`, `√`, `^`, `EXP`, `x!`, paréntesis.
- **Historial y Copia**: Consulta de los cálculos anteriores y copia rápida del resultado al portapapeles.

### 🔄 Convertidor
- **Unidades**: Longitud, Masa, Volumen, Temperatura, Área, Velocidad, Tiempo, Datos informáticos (B, KB, MB…).
- **Sistemas numéricos**: Conversiones simultáneas DEC / BIN / OCT / HEX.
- **Fecha**: Cálculo del intervalo entre dos fechas con selector de rango.
- **IMC**: Cálculo del Índice de Masa Corporal (Peso + Altura) con interpretación por categorías.
- **Conversor IP**: Formato decimal con puntos, hexadecimal, binario (4 bytes), entero de 32 bits, máscara de red.
- **Rangos de red IP (CIDR)**: Cálculo de red, broadcast, wildcard, primera/última dirección, hosts, clase y deslizador CIDR.

### ⚙️ Ajustes
- **Temas**: Claro, Oscuro o Sincronizado con el sistema.
- **Personalización**: Paletas de colores de acento, selector personalizado y redondeo de las teclas.
- **Gestión**: Restablecimiento rápido de las preferencias.

---

## 📥 Descarga

Para instalar la aplicación en tu dispositivo Android:
1. Ve a la sección **[Releases](../../releases)** del repositorio de GitHub.
2. Descarga el archivo `.apk` de la última versión.
3. Abre el archivo en tu dispositivo para iniciar la instalación.

---

## 🛠️ Compilación (Build)

### Requisitos previos
- Android Studio Ladybug (o posterior)
- JDK 17
- Android SDK (API 24+)

### Comandos
```bash
# Clonar el repositorio
git clone [https://github.com/Marc-NUNES-FR/Calculator.git](https://github.com/Marc-NUNES-FR/Calculator.git)
cd Calculator

# Compilar el APK Debug
./gradlew assembleDebug
```
