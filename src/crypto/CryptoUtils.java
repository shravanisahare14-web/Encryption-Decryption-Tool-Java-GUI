package crypto;

import exception.CryptoException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.Base64;

/**
 * CryptoUtils - Core cryptographic utility class.
 * Implements AES-256-GCM authenticated encryption with PBKDF2 key derivation.
 * 
 * Security Features:
 * - AES-256-GCM for authenticated encryption
 * - PBKDF2WithHmacSHA256 for password-based key derivation
 * - Random 12-byte IV generated per encryption operation
 * - 65536 iterations for key stretching
 * - Base64 encoding for text-safe output
 */
public class CryptoUtils {

    // AES-GCM parameters
    private static final String ALGORITHM = "AES";
    private static final String TRANSFORMATION = "AES/GCM/NoPadding";
    private static final int GCM_IV_LENGTH = 12;      // 96 bits recommended for GCM
    private static final int GCM_TAG_LENGTH = 128;    // 128-bit authentication tag
    private static final int AES_KEY_SIZE = 256;      // AES-256
    private static final int PBKDF2_ITERATIONS = 65536;
    private static final int SALT_LENGTH = 16;        // 128-bit salt

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    /**
     * Encrypts plaintext text using a password.
     * Returns Base64-encoded string containing: salt + IV + ciphertext + authTag
     */
    public static String encryptText(String plaintext, String password) throws CryptoException {
        try {
            // Generate random salt
            byte[] salt = new byte[SALT_LENGTH];
            SECURE_RANDOM.nextBytes(salt);

            // Derive AES key from password using PBKDF2
            SecretKey key = deriveKey(password, salt);

            // Generate random IV
            byte[] iv = new byte[GCM_IV_LENGTH];
            SECURE_RANDOM.nextBytes(iv);

            // Initialize cipher for encryption
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            GCMParameterSpec gcmSpec = new GCMParameterSpec(GCM_TAG_LENGTH, iv);
            cipher.init(Cipher.ENCRYPT_MODE, key, gcmSpec);

            // Encrypt the plaintext
            byte[] ciphertext = cipher.doFinal(plaintext.getBytes(StandardCharsets.UTF_8));

            // Combine salt + IV + ciphertext
            ByteBuffer buffer = ByteBuffer.allocate(salt.length + iv.length + ciphertext.length);
            buffer.put(salt);
            buffer.put(iv);
            buffer.put(ciphertext);

            // Return Base64-encoded result
            return Base64.getEncoder().encodeToString(buffer.array());

        } catch (Exception e) {
            throw new CryptoException("Encryption failed: " + e.getMessage(), e);
        }
    }

    /**
     * Decrypts a Base64-encoded ciphertext using a password.
     * Extracts salt and IV from the encoded data, derives key, and decrypts.
     */
    public static String decryptText(String encryptedText, String password) throws CryptoException {
        try {
            // Decode Base64
            byte[] decoded = Base64.getDecoder().decode(encryptedText);

            // Extract salt, IV, and ciphertext
            ByteBuffer buffer = ByteBuffer.wrap(decoded);
            byte[] salt = new byte[SALT_LENGTH];
            byte[] iv = new byte[GCM_IV_LENGTH];
            byte[] ciphertext = new byte[decoded.length - SALT_LENGTH - GCM_IV_LENGTH];

            buffer.get(salt);
            buffer.get(iv);
            buffer.get(ciphertext);

            // Derive the same key from password and salt
            SecretKey key = deriveKey(password, salt);

            // Initialize cipher for decryption
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            GCMParameterSpec gcmSpec = new GCMParameterSpec(GCM_TAG_LENGTH, iv);
            cipher.init(Cipher.DECRYPT_MODE, key, gcmSpec);

            // Decrypt
            byte[] plaintext = cipher.doFinal(ciphertext);

            return new String(plaintext, StandardCharsets.UTF_8);

        } catch (javax.crypto.AEADBadTagException e) {
            throw new CryptoException("Decryption failed: Wrong password or corrupted data.", e);
        } catch (Exception e) {
            throw new CryptoException("Decryption failed: " + e.getMessage(), e);
        }
    }

    /**
     * Encrypts a file and writes the encrypted output to another file.
     */
    public static void encryptFile(File inputFile, File outputFile, String password) throws CryptoException {
        try (FileInputStream fis = new FileInputStream(inputFile);
             FileOutputStream fos = new FileOutputStream(outputFile)) {

            // Generate salt
            byte[] salt = new byte[SALT_LENGTH];
            SECURE_RANDOM.nextBytes(salt);

            // Derive key
            SecretKey key = deriveKey(password, salt);

            // Generate IV
            byte[] iv = new byte[GCM_IV_LENGTH];
            SECURE_RANDOM.nextBytes(iv);

            // Write salt and IV to output file first
            fos.write(salt);
            fos.write(iv);

            // Initialize cipher
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            GCMParameterSpec gcmSpec = new GCMParameterSpec(GCM_TAG_LENGTH, iv);
            cipher.init(Cipher.ENCRYPT_MODE, key, gcmSpec);

            // Read and encrypt in chunks
            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                byte[] encrypted = cipher.update(buffer, 0, bytesRead);
                if (encrypted != null) {
                    fos.write(encrypted);
                }
            }

            // Finalize encryption (adds authentication tag)
            byte[] finalBlock = cipher.doFinal();
            if (finalBlock != null) {
                fos.write(finalBlock);
            }

        } catch (Exception e) {
            throw new CryptoException("File encryption failed: " + e.getMessage(), e);
        }
    }

    /**
     * Decrypts an encrypted file and writes the plaintext to another file.
     */
    public static void decryptFile(File inputFile, File outputFile, String password) throws CryptoException {
        try (FileInputStream fis = new FileInputStream(inputFile);
             FileOutputStream fos = new FileOutputStream(outputFile)) {

            // Read salt and IV from the beginning of the file
            byte[] salt = new byte[SALT_LENGTH];
            byte[] iv = new byte[GCM_IV_LENGTH];

            if (fis.read(salt) != SALT_LENGTH || fis.read(iv) != GCM_IV_LENGTH) {
                throw new CryptoException("Invalid encrypted file format: missing salt or IV.");
            }

            // Derive key
            SecretKey key = deriveKey(password, salt);

            // Initialize cipher
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            GCMParameterSpec gcmSpec = new GCMParameterSpec(GCM_TAG_LENGTH, iv);
            cipher.init(Cipher.DECRYPT_MODE, key, gcmSpec);

            // Read and decrypt in chunks
            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                byte[] decrypted = cipher.update(buffer, 0, bytesRead);
                if (decrypted != null) {
                    fos.write(decrypted);
                }
            }

            // Finalize decryption (verifies authentication tag)
            byte[] finalBlock = cipher.doFinal();
            if (finalBlock != null) {
                fos.write(finalBlock);
            }

        } catch (javax.crypto.AEADBadTagException e) {
            throw new CryptoException("Decryption failed: Wrong password or file is corrupted.", e);
        } catch (Exception e) {
            throw new CryptoException("File decryption failed: " + e.getMessage(), e);
        }
    }

    /**
     * Derives an AES key from a password using PBKDF2.
     */
    private static SecretKey deriveKey(String password, byte[] salt) throws Exception {
        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        KeySpec spec = new PBEKeySpec(password.toCharArray(), salt, PBKDF2_ITERATIONS, AES_KEY_SIZE);
        SecretKey tmp = factory.generateSecret(spec);
        return new SecretKeySpec(tmp.getEncoded(), ALGORITHM);
    }

    /**
     * Returns the number of PBKDF2 iterations used.
     */
    public static int getIterations() {
        return PBKDF2_ITERATIONS;
    }
}
