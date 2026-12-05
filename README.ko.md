# 🧮 Calculator — Android 계산기 & 변환기

> [🇫🇷](README.md) | [🇬🇧](README.en.md) | [🇪🇸](README.es.md) | [🇧🇷](README.pt.md) | [🇩🇪](README.de.md) | [🇨🇳](README.zh.md) | [🇸🇪](README.sv.md) | 🇰🇷 | [🇺🇦](README.uk.md)

[![Build APK](https://github.com/Marc-NUNES-FR/Calculator/actions/workflows/build-apk.yml/badge.svg)](https://github.com/Marc-NUNES-FR/Calculator/actions/workflows/build-apk.yml)
[![GPL 3.0 라이선스](https://img.shields.io/badge/License-GPLv3-blue.svg)](https://www.gnu.org/licenses/gpl-3.0.html)
[![Crowdin](https://d2gma3rgtloi6d.cloudfront.net/astro-website/_astro/crowdin-logo-light.CZHTv0JL.svg)](https://fr.crowdin.com/project/marc-calculator)

**Kotlin**과 **Jetpack Compose**로 개발된 현대적이고 빠르며 완성도 높은 Android 앱입니다.

---

## ✨ 기능

### 🧮 계산기
- **일반 모드**: `+`, `−`, `×`, `÷`, `%`, `±`, 소수점, 초기화(`AC`), 지우기.
- **공학용 모드**: `sin`, `cos`, `tan`, `π`, `ln`, `log`, `√`, `^`, `EXP`, `x!`, 괄호.
- **기록 & 복사**: 이전 계산 내역을 확인하고 결과를 클립보드에 빠르게 복사.

### 🔄 변환기
- **단위**: 길이, 질량, 부피, 온도, 면적, 속도, 시간, 디지털 데이터 (B, KB, MB…).
- **진법**: DEC / BIN / OCT / HEX 동시 변환.
- **날짜**: 구간 선택기로 두 날짜 사이의 간격 계산.
- **BMI**: 체질량지수 계산 (체중 + 신장) 및 카테고리별 해석.
- **IP 변환기**: 점 표기 십진수, 16진수, 2진수(4바이트), 32비트 정수, 서브넷 마스크.
- **IP 네트워크 범위 (CIDR)**: 네트워크, 브로드캐스트, 와일드카드, 첫/마지막 주소, 호스트 수, 클래스 및 CIDR 슬라이더 계산.

### ⚙️ 설정
- **테마**: 라이트, 다크 또는 시스템 동기화.
- **커스터마이징**: 강조 색상 팔레트, 사용자 지정 선택기, 키 모서리 둥글기.
- **관리**: 설정 빠른 초기화.

---

## 📥 다운로드

Android 기기에 앱을 설치하려면:
1. GitHub 저장소의 **[Releases](../../releases)** 페이지로 이동합니다.
2. 최신 버전의 `.apk` 파일을 다운로드합니다.
3. 기기에서 파일을 열어 설치를 시작합니다.

---

## 🛠️ 컴파일 (빌드)

### 사전 요구 사항
- Android Studio Ladybug (이상)
- JDK 17
- Android SDK (API 24+)

### 명령어
```bash
# 저장소 클론
git clone [https://github.com/Marc-NUNES-FR/Calculator.git](https://github.com/Marc-NUNES-FR/Calculator.git)
cd Calculator

# Debug APK 빌드
./gradlew assembleDebug
```
