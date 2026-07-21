package service;

import crypto.CryptoUtils;
import exception.CryptoException;
import exception.ValidationException;
import utility.InputValidator;

import javax.swing.*;
import java.io.File;

/**
 * FileEncryptionService - Handles file encryption and decryption operations.
 * Provides a clean service layer between the GUI and crypto utilities.
 */
public class FileEncryptionService {

    private final File outputDirectory;

    public FileEncryptionService(File outputDirectory) {
        this.outputDirectory = outputDirectory;
    }

    /**
     * Encrypts a selected file and saves the encrypted output.
     */
    public File encryptFile(File inputFile, String password, JFrame parent) throws CryptoException, ValidationException {
        // Validate inputs
        InputValidator.validateFileForEncryption(inputFile);
        InputValidator.validatePassword(password);
        InputValidator.validateOutputDirectory(outputDirectory);

        // Generate output filename
        String outputName = inputFile.getName() + ".encrypted";
        File outputFile = new File(outputDirectory, outputName);

        // Check for overwrite
        if (InputValidator.fileExists(outputFile)) {
            int choice = JOptionPane.showConfirmDialog(
                parent,
                "File already exists: " + outputFile.getName() + "\nDo you want to overwrite it?",
                "Confirm Overwrite",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );
            if (choice != JOptionPane.YES_OPTION) {
                return null;
            }
        }

        // Perform encryption
        CryptoUtils.encryptFile(inputFile, outputFile, password);

        return outputFile;
    }

    /**
     * Decrypts an encrypted file and saves the decrypted output.
     */
    public File decryptFile(File inputFile, String password, JFrame parent) throws CryptoException, ValidationException {
        // Validate inputs
        InputValidator.validateFileForDecryption(inputFile);
        InputValidator.validatePassword(password);
        InputValidator.validateOutputDirectory(outputDirectory);

        // Generate output filename (remove .encrypted extension if present)
        String outputName = inputFile.getName();
        if (outputName.endsWith(".encrypted")) {
            outputName = outputName.substring(0, outputName.length() - 10);
        } else {
            outputName = outputName + ".decrypted";
        }

        File outputFile = new File(outputDirectory, outputName);

        // Check for overwrite
        if (InputValidator.fileExists(outputFile)) {
            int choice = JOptionPane.showConfirmDialog(
                parent,
                "File already exists: " + outputFile.getName() + "\nDo you want to overwrite it?",
                "Confirm Overwrite",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );
            if (choice != JOptionPane.YES_OPTION) {
                return null;
            }
        }

        // Perform decryption
        CryptoUtils.decryptFile(inputFile, outputFile, password);

        return outputFile;
    }

    /**
     * Returns the output directory.
     */
    public File getOutputDirectory() {
        return outputDirectory;
    }
}
