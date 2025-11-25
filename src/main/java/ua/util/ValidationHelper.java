package ua.util;

import java.util.regex.Pattern;

class ValidationHelper {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    static boolean isNotEmpty(String str) {
        return str != null && !str.trim().isEmpty();
    }
}