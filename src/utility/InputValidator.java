package utility;

import exception.ValidationException;
import java.io.File;

/**
 * InputValidator - Validates user inputs before processing.
 * Ensures data integrity and prevents runtime errors.
 */
public class InputValidator {

    private static final int MAX_TEXT_LENGTH = 100000;  // 100KB limit for text
    private static final int MIN_PASSWORD_LENGTH = 4;
    private static final int MAX_PASSWORD_LENGTH = 256;
    private static final long MAX_FILE_SIZE = 100 * 1024 * 1024;  // 100MB

    /**
     * Validates plaintext input for encryption.
     */
    public static void validatePlaintext(String text) throws ValidationException {
        if (text == null || text.trim().isEmpty()) {
            throw new ValidationException("Plaintext cannot be empty. Please enter some text to encrypt.");
        }
        if (text.length() > MAX_TEXT_LENGTH) {
            throw new ValidationException("Text is too long. Maximum allowed length is " + MAX_TEXT_LENGTH + " characters.");
        }
    }

    /**
     * Validates ciphertext input for decryption.
     */
    public static void validateCiphertext(String text) throws ValidationException {
        if (text == null || text.trim().isEmpty()) {
            throw new ValidationException("Ciphertext cannot be empty. Please enter encrypted text to decrypt.");
        }
        if (text.length() > MAX_TEXT_LENGTH) {
            throw new ValidationException("Ciphertext is too long. Maximum allowed length is " + MAX_TEXT_LENGTH + " characters.");
        }
    }

    /**
     * Validates password input.
     */
    public static void validatePassword(String password) throws ValidationException {
        if (password == null || password.isEmpty()) {
            throw new ValidationException("Password cannot be empty. Please enter a password.");
        }
        if (password.length() < MIN_PASSWORD_LENGTH) {
            throw new ValidationException("Password must be at least " + MIN_PASSWORD_LENGTH + " characters long.");
        }
        if (password.length() > MAX_PASSWORD_LENGTH) {
            throw new ValidationException("Password is too long. Maximum allowed length is " + MAX_PASSWORD_LENGTH + " characters.");
        }
    }

    /**
     * Validates file selection for encryption.
     */
    public static void validateFileForEncryption(File file) throws ValidationException {
        if (file == null) {
            throw new ValidationException("No file selected. Please choose a file to encrypt.");
        }
        if (!file.exists()) {
            throw new ValidationException("Selected file does not exist: " + file.getAbsolutePath());
        }
        if (!file.isFile()) {
            throw new ValidationException("Selected path is not a file: " + file.getAbsolutePath());
        }
        if (file.length() > MAX_FILE_SIZE) {
            throw new ValidationException("File is too large. Maximum allowed size is 100MB.");
        }
        if (file.length() == 0) {
            throw new ValidationException("Selected file is empty.");
        }
    }

    /**
     * Validates file selection for decryption.
     */
    public static void validateFileForDecryption(File file) throws ValidationException {
        if (file == null) {
            throw new ValidationException("No file selected. Please choose an encrypted file to decrypt.");
        }
        if (!file.exists()) {
            throw new ValidationException("Selected file does not exist: " + file.getAbsolutePath());
        }
        if (!file.isFile()) {
            throw new ValidationException("Selected path is not a file: " + file.getAbsolutePath());
        }
        if (file.length() < 28) {  // Minimum: 16 salt + 12 IV
            throw new ValidationException("File is too small to be a valid encrypted file.");
        }
    }

    /**
     * Validates output directory for file operations.
     */
    public static void validateOutputDirectory(File dir) throws ValidationException {
        if (dir == null) {
            throw new ValidationException("Output directory is not set.");
        }
        if (!dir.exists()) {
            boolean created = dir.mkdirs();
            if (!created) {
                throw new ValidationException("Failed to create output directory: " + dir.getAbsolutePath());
            }
        }
        if (!dir.isDirectory()) {
            throw new ValidationException("Output path is not a directory: " + dir.getAbsolutePath());
        }
    }

    /**
     * Checks if a file already exists and warns about overwrite.
     */
    public static boolean fileExists(File file) {
        return file != null && file.exists();
    }
}
