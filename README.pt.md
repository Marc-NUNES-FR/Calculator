# 🧮 Calculator — Calculadora e Conversor para Android

> [🇫🇷](README.md) | [🇬🇧](README.en.md) | [🇪🇸](README.es.md) | 🇧🇷 | [🇩🇪](README.de.md) | [🇨🇳](README.zh.md) | [🇸🇪](README.sv.md) | [🇰🇷](README.ko.md) | [🇺🇦](README.uk.md)

[![Build APK](https://github.com/Marc-NUNES-FR/Calculator/actions/workflows/build-apk.yml/badge.svg)](https://github.com/Marc-NUNES-FR/Calculator/actions/workflows/build-apk.yml)
[![Licença GPL 3.0](https://img.shields.io/badge/License-GPLv3-blue.svg)](https://www.gnu.org/licenses/gpl-3.0.html)
[![Crowdin](https://d2gma3rgtloi6d.cloudfront.net/astro-website/_astro/crowdin-logo-light.CZHTv0JL.svg)](https://fr.crowdin.com/project/marc-calculator)

Um aplicativo Android moderno, rápido e completo desenvolvido em **Kotlin** e **Jetpack Compose**.

---

## ✨ Funcionalidades

### 🧮 Calculadora
- **Modo clássico**: `+`, `−`, `×`, `÷`, `%`, `±`, vírgula, cancelamento (`AC`), exclusão.
- **Modo científico**: `sin`, `cos`, `tan`, `π`, `ln`, `log`, `√`, `^`, `EXP`, `x!`, parênteses.
- **Histórico e Cópia**: Consulta dos cálculos anteriores e cópia rápida do resultado para a área de transferência.

### 🔄 Conversor
- **Unidades**: Comprimento, Massa, Volume, Temperatura, Área, Velocidade, Tempo, Dados digitais (B, KB, MB…).
- **Sistemas numéricos**: Conversões simultâneas DEC / BIN / OCT / HEX.
- **Data**: Cálculo do intervalo entre duas datas com seletor de período.
- **IMC**: Cálculo do Índice de Massa Corporal (Peso + Altura) com interpretação por categorias.
- **Conversor IP**: Formato decimal com pontos, hexadecimal, binário (4 bytes), inteiro de 32 bits, máscara de rede.
- **Faixas de Rede IP (CIDR)**: Cálculo de rede, broadcast, wildcard, primeira/última faixa, hosts, classe e controle CIDR.

### ⚙️ Configurações
- **Temas**: Claro, Escuro ou Sincronizado com o sistema.
- **Personalização**: Paletas de cores de destaque, seletor personalizado e arredondamento das teclas.
- **Gerenciamento**: Redefinição rápida das preferências.

---

## 📥 Download

Para instalar o aplicativo no seu dispositivo Android:
1. Acesse a seção **[Releases](../../releases)** do repositório GitHub.
2. Baixe o arquivo `.apk` da versão mais recente.
3. Abra o arquivo no seu dispositivo para iniciar a instalação.

---

## 🛠️ Compilação (Build)

### Pré-requisitos
- Android Studio Ladybug (ou posterior)
- JDK 17
- Android SDK (API 24+)

### Comandos
```bash
# Clonar o repositório
git clone [https://github.com/Marc-NUNES-FR/Calculator.git](https://github.com/Marc-NUNES-FR/Calculator.git)
cd Calculator

# Compilar o APK Debug
./gradlew assembleDebug
```
