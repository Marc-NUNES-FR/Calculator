# 🧮 Calculator — Android 计算器与单位换算器

> [🇫🇷](README.md) | [🇬🇧](README.en.md) | [🇪🇸](README.es.md) | [🇧🇷](README.pt.md) | [🇩🇪](README.de.md) | 🇨🇳 | [🇸🇪](README.sv.md) | [🇰🇷](README.ko.md) | [🇺🇦](README.uk.md)

[![Build APK](https://github.com/Marc-NUNES-FR/Calculator/actions/workflows/build-apk.yml/badge.svg)](https://github.com/Marc-NUNES-FR/Calculator/actions/workflows/build-apk.yml)
[![GPL 3.0 许可证](https://img.shields.io/badge/License-GPLv3-blue.svg)](https://www.gnu.org/licenses/gpl-3.0.html)
[![Crowdin](https://d2gma3rgtloi6d.cloudfront.net/astro-website/_astro/crowdin-logo-light.CZHTv0JL.svg)](https://fr.crowdin.com/project/marc-calculator)

一款现代化、快速且功能齐全的 Android 应用，使用 **Kotlin** 和 **Jetpack Compose** 开发。

---

## ✨ 功能

### 🧮 计算器
- **经典模式**：`+`、`−`、`×`、`÷`、`%`、`±`、小数点、清除（`AC`）、退格。
- **科学模式**：`sin`、`cos`、`tan`、`π`、`ln`、`log`、`√`、`^`、`EXP`、`x!`、括号。
- **历史记录与复制**：查看过去的计算结果，并可将结果快速复制到剪贴板。

### 🔄 换算器
- **单位**：长度、质量、体积、温度、面积、速度、时间、数字存储（B、KB、MB…）。
- **数制**：DEC / BIN / OCT / HEX 同时换算。
- **日期**：使用区间选择器计算两个日期之间的间隔。
- **BMI**：计算身体质量指数（体重 + 身高），并按类别解读。
- **IP 换算器**：点分十进制、十六进制、二进制（4 字节）、32 位整数、子网掩码。
- **IP 网段（CIDR）**：计算网络地址、广播地址、通配符掩码、首个/末个地址、主机数、类别以及 CIDR 滑块。

### ⚙️ 设置
- **主题**：浅色、深色或跟随系统。
- **个性化**：强调色调色板、自定义选择器以及按键圆角。
- **管理**：快速重置偏好设置。

---

## 📥 下载

在 Android 设备上安装该应用：
1. 前往 GitHub 仓库的 **[Releases](../../releases)** 页面。
2. 下载最新版本的 `.apk` 文件。
3. 在设备上打开该文件以开始安装。

---

## 🛠️ 编译（Build）

### 前置要求
- Android Studio Ladybug（或更高版本）
- JDK 17
- Android SDK（API 24+）

### 命令
```bash
# 克隆仓库
git clone [https://github.com/Marc-NUNES-FR/Calculator.git](https://github.com/Marc-NUNES-FR/Calculator.git)
cd Calculator

# 编译 Debug APK
./gradlew assembleDebug
```
