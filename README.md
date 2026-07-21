# Encryption Decryption Tool Using Java GUI

A secure desktop application built in Java with Swing GUI that encrypts and decrypts text and files using AES-256-GCM authenticated encryption with PBKDF2 password-based key derivation.

## Problem Statement

Data privacy and secure sharing are critical requirements in modern software systems. This tool demonstrates applied cryptography, secure key derivation, authenticated encryption, file handling, and user-friendly GUI development using Java.

## Industry Relevance

This project demonstrates concepts used in:
- Secure messaging applications (Signal, WhatsApp)
- Banking software and financial systems
- Password managers (LastPass, Bitwarden)
- Cloud storage encryption (Dropbox, Google Drive)
- File protection systems and DRM
- Healthcare data protection (HIPAA compliance)
- Enterprise application security
- Secure data transmission over networks
- Cybersecurity tools and incident response

## Tech Stack

- **Language**: Java 8+
- **GUI Framework**: Java Swing
- **Encryption**: AES-256-GCM (Authenticated Encryption)
- **Key Derivation**: PBKDF2WithHmacSHA256 (65,536 iterations)
- **Encoding**: Base64
- **IDE**: VS Code, IntelliJ IDEA, or Eclipse

## Security Features

- **AES-256-GCM**: Industry-standard authenticated encryption
- **PBKDF2**: Password-Based Key Derivation Function 2 with 65,536 iterations
- **Random IV**: Unique 12-byte initialization vector per encryption
- **Salt**: Unique 16-byte salt per encryption for key derivation
- **Authentication Tag**: 128-bit GCM authentication tag prevents tampering
- **No Hardcoded Keys**: All keys derived from user passwords
- **No Password Storage**: Passwords are never stored or logged

## Architecture

```
Input Module:
  - Plaintext / Ciphertext input
  - Password input with show/hide toggle
  - File selection via JFileChooser
  - Input validation

Processing Module:
  - Input validation (InputValidator)
  - Key derivation (PBKDF2)
  - IV generation (SecureRandom)
  - AES-GCM encryption/decryption (CryptoUtils)
  - File I/O operations (FileEncryptionService)

Output Module:
  - Encrypted/decrypted text display
  - Encrypted/decrypted file output
  - Copy to clipboard
  - Save to file
  - Status messages
```

## Folder Structure

```
Encryption-Decryption-Tool-Java-GUI/
|
|-- src/
|   |-- gui/
|   |   |-- EncryptionFrame.java      # Main GUI window
|   |-- crypto/
|   |   |-- CryptoUtils.java          # AES-GCM encryption engine
|   |-- service/
|   |   |-- FileEncryptionService.java # File operations service
|   |-- utility/
|   |   |-- InputValidator.java        # Input validation
|   |-- exception/
|   |   |-- CryptoException.java       # Crypto error handling
|   |   |-- ValidationException.java  # Validation error handling
|   |-- main/
|   |   |-- Main.java                 # Application entry point
|
|-- sample_files/                     # Sample files for testing
|-- encrypted_files/                  # Encrypted file output
|-- decrypted_files/                # Decrypted file output
|-- outputs/                          # Text output files
|-- screenshots/                      # Project screenshots
|-- docs/                             # Documentation
|-- README.md                         # This file
|-- .gitignore                        # Git ignore rules
```

## How to Run

### Option A: Command Line (VS Code Terminal)

1. Open VS Code terminal (Ctrl + `)
2. Navigate to the project folder:
   ```
   cd Encryption-Decryption-Tool-Java-GUI
   ```
3. Compile all Java files:
   ```
   javac -d out src/exception/*.java src/crypto/*.java src/utility/*.java src/service/*.java src/gui/*.java src/main/*.java
   ```
4. Run the application:
   ```
   java -cp out main.Main
   ```

### Option B: Using run.bat (Windows)

Create a `run.bat` file in the project root:
```batch
@echo off
echo Compiling Java files...
javac -d out src/exception/*.java src/crypto/*.java src/utility/*.java src/service/*.java src/gui/*.java src/main/*.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b
)
echo Running application...
java -cp out main.Main
pause
```

Double-click `run.bat` to run.

### Option C: IntelliJ IDEA

1. Open IntelliJ IDEA
2. File -> New -> Project from Existing Sources
3. Select the project folder
4. Mark `src` as Sources Root
5. Run `main.Main`

### Option D: Eclipse

1. Open Eclipse
2. File -> Import -> Existing Projects into Workspace
3. Select the project folder
4. Run `main.Main`

## Usage Guide

### Text Encryption
1. Enter plaintext in the Input area
2. Enter a password (minimum 4 characters)
3. Click "Encrypt Text"
4. Copy the Base64 ciphertext from the Output area

### Text Decryption
1. Paste the ciphertext in the Input area
2. Enter the same password used for encryption
3. Click "Decrypt Text"
4. The original plaintext appears in the Output area

### File Encryption
1. Click "Select File" and choose a file
2. Enter a password
3. Click "Encrypt File"
4. The encrypted file is saved to `encrypted_files/`

### File Decryption
1. Click "Select File" and choose an encrypted file
2. Enter the same password used for encryption
3. Click "Decrypt File"
4. The decrypted file is saved to `decrypted_files/`

## Sample Test Cases

| Test Case | Input | Password | Expected Result |
|-----------|-------|----------|-----------------|
| Encrypt text | "Hello World" | "mypassword" | Base64 ciphertext |
| Decrypt text | Ciphertext | "mypassword" | "Hello World" |
| Wrong password | Ciphertext | "wrongpass" | Error: Wrong password |
| Empty text | "" | "password" | Validation error |
| Empty password | "Hello" | "" | Validation error |
| Unicode text | "Hello " | "pass123" | Encrypts/decrypts correctly |
| Long text | 50,000 chars | "longpass" | Encrypts successfully |
| File encryption | sample.txt | "filepass" | Encrypted file created |
| File decryption | sample.txt.encrypted | "filepass" | Original file restored |

## Security Notes

- **Never use weak passwords** - Use strong, unique passwords
- **Never lose your password** - There is no password recovery
- **Do not commit real encrypted files** - Use sample files only for GitHub
- **This is for educational use** - For production, consider additional hardening
- **GCM mode prevents tampering** - Modified ciphertext will fail decryption

## Java Concepts Demonstrated

- Classes and Objects
- Encapsulation and Modularity
- Exception Handling (custom exceptions)
- File I/O (FileInputStream, FileOutputStream)
- Swing GUI (JFrame, JPanel, JTextArea, JButton, JFileChooser)
- Event Handling (ActionListener, MouseListener)
- Layout Managers (BorderLayout, GridLayout, FlowLayout)
- Java Cryptography Architecture (JCA)
- Base64 Encoding
- Character Encoding (UTF-8)

## Interview Questions

**Q: Explain your project.**
A: I built a Java Swing desktop application that encrypts and decrypts text and files using AES-256-GCM authenticated encryption. It uses PBKDF2 for secure password-based key derivation with 65,536 iterations, generates a random IV for each operation, and outputs Base64-encoded ciphertext. The GUI features a modern dark theme with input/output panels, password field with show/hide toggle, file selection, copy/save functionality, and comprehensive error handling.

**Q: Why AES-GCM over AES-CBC?**
A: AES-GCM provides both confidentiality and authenticity. It includes an authentication tag that detects tampering. AES-CBC only provides confidentiality and is vulnerable to padding oracle attacks without additional MAC.

**Q: Why PBKDF2?**
A: PBKDF2 (Password-Based Key Derivation Function 2) stretches a user password into a cryptographically strong key using a salt and many iterations. This makes brute-force attacks computationally expensive.

**Q: Why a random IV per encryption?**
A: Using the same IV with the same key produces identical ciphertext, which leaks information. A random IV ensures each encryption is unique even with the same plaintext and password.

## Future Improvements

- Add password strength indicator
- Support for multiple encryption algorithms
- Drag-and-drop file selection
- Recent activity log (without storing passwords)
- Theme selector (light/dark)
- JavaFX version with modern UI
- Packaged executable JAR with launch4j
- JUnit test suite

## Author

Student Project - Encryption Decryption Tool Using Java GUI
Built for educational and defensive cybersecurity purposes.

## License

This project is for educational use only. Do not use for malicious purposes.
