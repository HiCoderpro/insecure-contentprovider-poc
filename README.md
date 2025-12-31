# 🚨 Insecure ContentProvider - Proof of Concept (Android)

This repository demonstrates a **security vulnerability in an Android ContentProvider**
that allows **unauthorized access to sensitive user data** from a third-party application.

## 📌 Vulnerability Type
- Insecure ContentProvider
- Information Disclosure
- CWE-200

## 🧪 Tested Environment
- Android 13+
- Target SDK: 36
- Attacker App: Custom PoC
- Tools: adb, logcat, dumpsys

## 🎯 Impact
An attacker application can access:
- Username
- Password
- Authentication Token

Without any permission or user interaction.

## 📂 Repository Structure
- `attacker-app/` → Exploit source code
- `screenshots/` → Visual proof
- `REPORT.md` → Full pentest report

## ⚠️ Disclaimer
This project is for **educational and authorized testing purposes only**.
Do not use this code against applications without permission.
