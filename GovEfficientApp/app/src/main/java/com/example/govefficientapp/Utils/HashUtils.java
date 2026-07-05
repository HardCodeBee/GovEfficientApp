package com.example.govefficientapp.Utils;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Utility class for computing cryptographic hash digests.
 * <p>
 * Provides methods to compute SHA-256 hashes of input strings
 * with hex-encoded output suitable for storage or verification.
 * @author Boliang Liu
 */
public class HashUtils {

    /**
     * Computes the SHA-256 hash of the given input string.
     * <p>
     * The input is first encoded using UTF-8, then digested using the
     * SHA-256 algorithm, and finally converted to a lowercase hex string.
     *
     * @param input the input string to hash; must not be null
     * @return the SHA-256 hash as a lowercase hexadecimal string
     * @throws RuntimeException if the SHA-256 algorithm is unavailable
     */
    public static String sha256(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashed = md.digest(input.getBytes(StandardCharsets.UTF_8));
            return bytesToHex(hashed);
        } catch (NoSuchAlgorithmException e) {
            // SHA-256 should always be available in standard Java environments
            throw new RuntimeException("SHA-256 algorithm not available", e);
        }
    }

    /**
     * Converts a byte array into its lowercase hexadecimal string representation.
     * <p>
     * Each byte is converted to a two-character hex value.
     *
     * @param bytes the byte array to convert; must not be null
     * @return a string of length bytes.length * 2 containing lowercase hex digits
     */
    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }
}
