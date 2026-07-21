# 🔐 Encryption Decryption Tool Using Java GUI

<div align="center">

<img src="https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white"/>
<img src="https://img.shields.io/badge/Swing-GUI-2E8B57?style=for-the-badge"/>
<img src="https://img.shields.io/badge/AES--256-GCM-0052CC?style=for-the-badge"/>
<img src="https://img.shields.io/badge/PBKDF2-HMAC--SHA256-8A2BE2?style=for-the-badge"/>
<img src="https://img.shields.io/badge/Security-Cryptography-red?style=for-the-badge"/>

### 🛡️ Enterprise-Grade Encryption Tool Built with Java Swing

*A modern desktop application for securely encrypting and decrypting text & files using AES-256-GCM authenticated encryption.*

</div>

---

# ✨ Overview

**Encryption Decryption Tool** is a desktop application developed using **Java Swing** that enables users to securely encrypt and decrypt both text and files using modern cryptographic standards.

The application follows industry-recommended security practices by implementing:

- 🔐 AES-256-GCM Authenticated Encryption
- 🔑 PBKDF2 Password-Based Key Derivation
- 🎲 Secure Random Salt Generation
- ⚡ Random Initialization Vector (IV)
- 🛡️ Authentication Tag Verification
- 📁 Secure File Encryption & Decryption
- 🎨 Clean Dark-Themed GUI

---

# 🚀 Features

### 🔒 Secure Text Encryption
- Encrypt plain text instantly
- AES-256-GCM encryption
- Base64 encoded encrypted output

### 🔓 Secure Text Decryption
- Restore encrypted text
- Authentication verification
- Wrong password detection

### 📁 File Encryption
- Encrypt any file
- Secure output generation
- Password protected

### 📂 File Decryption
- Restore encrypted files
- Integrity verification
- Supports all file types

### 📋 Clipboard Support
- Copy encrypted/decrypted text
- One-click copy button

### 💾 Save Output
- Save encrypted text
- Save decrypted text

### 👁 Password Visibility Toggle
- Show / Hide password
- Better user experience

### ⚠ Input Validation
- Empty input detection
- Password validation
- Secure exception handling

---


# 🏗 Architecture

```
                 User Input
                      │
                      ▼
          ┌─────────────────────┐
          │ Input Validation    │
          └─────────────────────┘
                      │
                      ▼
        Password → PBKDF2 Key Derivation
                      │
                      ▼
         Secure Random Salt + Random IV
                      │
                      ▼
          AES-256-GCM Encryption Engine
                      │
        ┌─────────────┴─────────────┐
        ▼                           ▼
 Text Encryption              File Encryption
        ▼                           ▼
 Base64 Output              Encrypted File
```

---

# ⚙ Tech Stack

| Technology | Purpose |
|------------|----------|
| ☕ Java 17+ | Programming Language |
| 🖼 Java Swing | Desktop GUI |
| 🔐 AES-256-GCM | Authenticated Encryption |
| 🔑 PBKDF2WithHmacSHA256 | Key Derivation |
| 🎲 SecureRandom | Salt & IV Generation |
| 📄 Base64 | Cipher Encoding |
| 💻 VS Code / IntelliJ | Development |

---

# 🔐 Security Features

✅ AES-256-GCM Authenticated Encryption

✅ PBKDF2WithHmacSHA256

✅ 65,536 Iterations

✅ Random Salt Generation

✅ Random IV (12 Bytes)

✅ 128-bit Authentication Tag

✅ SecureRandom Implementation

✅ Password-Based Encryption

✅ No Hardcoded Keys

✅ No Password Storage

✅ UTF-8 Encoding Support

---

# 📂 Project Structure

```
Encryption-Decryption-Tool-Java-GUI
│
├── src
│   ├── crypto
│   │     CryptoUtils.java
│   │
│   ├── exception
│   │     CryptoException.java
│   │     ValidationException.java
│   │
│   ├── gui
│   │     EncryptionFrame.java
│   │
│   ├── main
│   │     Main.java
│   │
│   ├── service
│   │     FileEncryptionService.java
│   │
│   └── utility
│         InputValidator.java
│
├── encrypted_files
├── decrypted_files
├── sample_files
├── outputs
├── screenshots
├── README.md
└── .gitignore
```

---

# ⚡ Getting Started

## Clone Repository

```bash
git clone https://github.com/shravanisahare14-web/Encryption-Decryption-Tool-Java-GUI.git
```

---

## Compile

```bash
javac -d out src/exception/*.java src/crypto/*.java src/utility/*.java src/service/*.java src/gui/*.java src/main/*.java
```

---

## Run

```bash
java -cp out main.Main
```

---

# 🎯 Usage

## 🔒 Encrypt Text

```
Enter Text
        ↓
Enter Password
        ↓
Encrypt
        ↓
Copy Output
```

---

## 🔓 Decrypt Text

```
Paste Ciphertext
         ↓
Enter Password
         ↓
Decrypt
         ↓
Original Text
```

---

## 📁 Encrypt File

```
Choose File
      ↓
Password
      ↓
Encrypt
      ↓
Encrypted File
```

---

## 📂 Decrypt File

```
Choose Encrypted File
          ↓
Password
          ↓
Decrypt
          ↓
Original File
```

---

# 🧪 Test Cases

| Test | Expected Result |
|------|----------------|
| Encrypt Text | ✅ Cipher Generated |
| Decrypt Text | ✅ Original Text |
| Wrong Password | ✅ Authentication Error |
| Empty Input | ✅ Validation Error |
| Empty Password | ✅ Validation Error |
| Unicode Text | ✅ Works Correctly |
| Large Text | ✅ Encrypt Successfully |
| File Encryption | ✅ Encrypted File Created |
| File Decryption | ✅ File Restored |

---

# 📚 Java Concepts Used

- Object-Oriented Programming
- Encapsulation
- Exception Handling
- Swing GUI
- Layout Managers
- Event Handling
- File I/O
- Java Cryptography Architecture
- Base64 Encoding
- SecureRandom
- UTF-8 Character Encoding

---

# 💡 Why AES-GCM?

✔ Confidentiality

✔ Integrity

✔ Authentication

✔ Tamper Detection

✔ Industry Standard

✔ Used in Modern Secure Applications

---

# 🌍 Industry Applications

🏦 Banking Systems

📱 Secure Messaging Apps

☁ Cloud Storage

🔐 Password Managers

🏥 Healthcare Systems

🏢 Enterprise Security

📂 Secure File Sharing

🛡 Cybersecurity Solutions

---

# 🚀 Future Enhancements

- Password Strength Meter
- Drag & Drop File Support
- Light/Dark Theme
- JavaFX UI
- Multiple Encryption Algorithms
- Activity History
- Export Logs
- Executable JAR
- JUnit Test Suite



# 📊 Project Highlights

| Category | Details |
|----------|---------|
| Language | Java |
| GUI | Java Swing |
| Encryption | AES-256-GCM |
| Key Derivation | PBKDF2 |
| Encoding | Base64 |
| Security | Authenticated Encryption |
| File Support | Yes |
| Clipboard Support | Yes |
| Password Protection | Yes |

---

# 👩‍💻 Author

### **Shravani Sahare**

**B.Tech - Electronics & Communication Engineering**

Passionate about **Java Development**, **Cybersecurity**, **AI**, **Embedded Systems**, and building industry-oriented software projects.

---

<div align="center">

### ⭐ If you found this project useful, consider giving it a Star!

**Made with ❤️ using Java & Modern Cryptography**

</div>
