
package com.src.util;

public class EmployeeValidator {

    public static boolean isValidEmail(String email) {

        if (email == null) {
            return false;
        }

        email = email.trim();

        if (email.isEmpty() || email.contains(" ")) {
            return false;
        }

        int atIndex = email.indexOf('@');
        int lastAtIndex = email.lastIndexOf('@');

        if (atIndex <= 0 || atIndex != lastAtIndex) {
            return false;
        }

        String username = email.substring(0, atIndex);
        String domain = email.substring(atIndex + 1);

        if (username.startsWith(".")
                || username.endsWith(".")
                || username.contains("..")) {

            return false;
        }

        if (domain.startsWith(".")
                || domain.endsWith(".")
                || domain.contains("..")) {

            return false;
        }

        return email.matches(
                "^[A-Za-z0-9_+%-]+(\\.[A-Za-z0-9_+%-]+)*@"
                + "[A-Za-z0-9](?:[A-Za-z0-9-]*[A-Za-z0-9])?"
                + "(?:\\.[A-Za-z0-9](?:[A-Za-z0-9-]*[A-Za-z0-9])?)+$"
        );
    }

    public static String normalizeEmail(String email) {

        if (!isValidEmail(email)) {

            throw new IllegalArgumentException(
                    "Invalid email. Example: dinnesh@example.com");
        }

        return email.trim().toLowerCase();
    }

    public static String normalizePhone(String phone) {

        if (phone == null) {

            throw new IllegalArgumentException(
                    "Phone number cannot be empty");
        }

        String cleaned = phone.trim();

        cleaned = cleaned.replace(" ", "");
        cleaned = cleaned.replace("-", "");
        cleaned = cleaned.replace("(", "");
        cleaned = cleaned.replace(")", "");
        cleaned = cleaned.replace(".", "");

        if (cleaned.startsWith("+1")) {

            cleaned = cleaned.substring(2);

        } else if (cleaned.length() == 11
                && cleaned.startsWith("1")) {

            cleaned = cleaned.substring(1);
        }

        if (cleaned.length() != 10) {

            throw new IllegalArgumentException(
                    "Phone must have 10 US digits");
        }

        for (int i = 0; i < cleaned.length(); i++) {

            if (cleaned.charAt(i) < '0'
                    || cleaned.charAt(i) > '9') {

                throw new IllegalArgumentException(
                        "Phone must contain only digits");
            }
        }

        if (cleaned.charAt(0) < '2'
                || cleaned.charAt(3) < '2') {

            throw new IllegalArgumentException(
                    "Invalid US area code or exchange");
        }

        return cleaned;
    }
}
