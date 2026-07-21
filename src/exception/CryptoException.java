package exception;

/**
 * Custom exception for cryptographic operations.
 * Thrown when encryption or decryption fails.
 */
public class CryptoException extends Exception {

    public CryptoException(String message) {
        super(message);
    }

    public CryptoException(String message, Throwable cause) {
        super(message, cause);
    }
}
