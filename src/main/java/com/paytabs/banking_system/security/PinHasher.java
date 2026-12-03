package com.paytabs.banking_system.security;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
public class PinHasher {
    public static String hash(String value) {

    try {
        MessageDigest digest =
                MessageDigest.getInstance("SHA-256");

        byte[] hashBytes =
                digest.digest(value.getBytes(java.nio.charset.StandardCharsets.UTF_8));

        StringBuilder hexString = new StringBuilder();

        for (byte b : hashBytes) {
            hexString.append(String.format("%02x", b));
        }

        return hexString.toString();

    } catch (NoSuchAlgorithmException e) {
        throw new RuntimeException(e);
    }
}
    
}
