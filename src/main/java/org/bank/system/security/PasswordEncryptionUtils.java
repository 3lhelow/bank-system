package org.bank.system.security;

public class PasswordEncryptionUtils {

    private static final int ENCRYPTION_KEY = 2;
    private static final String PREFIX = "ENC:";

    public PasswordEncryptionUtils() {
    }

    public static String encryption(String password) {
        if (password == null || password.isBlank()) return password;

        if (password.startsWith(PREFIX)) {
            return password;
        }

        StringBuilder result = new StringBuilder(PREFIX);

        for (int i = 0; i < password.length(); i++) {
            char encryptedChar = (char) (password.charAt(i) + ENCRYPTION_KEY);
            result.append(encryptedChar);
        }

        return result.toString();
    }

    public static String decrypt(String passwordEncrypted) {
        if (passwordEncrypted == null || !passwordEncrypted.startsWith(PREFIX)) {
            return passwordEncrypted;
        }

        String cleanEncrypted = passwordEncrypted.substring(PREFIX.length());
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < cleanEncrypted.length(); i++) {
            char decryptedChar = (char) (cleanEncrypted.charAt(i) - ENCRYPTION_KEY);
            result.append(decryptedChar);
        }

        return result.toString();
    }

}
