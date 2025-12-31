# 🔐 Android Pentest Report – Insecure ContentProvider

## 1. Executive Summary
A vulnerability was identified in the Android application
`com.seulab.vulnlab` where a ContentProvider exposes sensitive data
to any third-party application without proper access control.

This flaw allows unauthorized applications to read user credentials
and authentication tokens.

---

## 2. Application Details
| Item | Value |
|----|----|
| Package Name | com.seulab.vulnlab |
| Component | ContentProvider |
| Authority | com.seulab.vulnlab.provider |
| Provider Class | InsecureProvider |

---

## 3. Vulnerability Description

The ContentProvider is declared as **exported** and does not enforce
any `readPermission`, `writePermission`, or runtime validation of the
calling application.

On Android 11+, once package visibility is granted via `<queries>`,
the provider becomes fully accessible.

---

## 4. Proof of Concept (PoC)

### 4.1 Attacker App Behavior
A malicious application queries the provider using:

```java
Uri uri = Uri.parse("content://com.seulab.vulnlab.provider/users");
Cursor cursor = getContentResolver().query(uri, null, null, null, null);
