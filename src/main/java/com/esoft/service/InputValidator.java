package com.esoft.service;

import java.time.LocalDate;

public class InputValidator {
    public static boolean isNotBlank(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public static boolean isValidNic(String nic) {
        if (nic == null) return false;
        String value = nic.trim().toUpperCase();
        return value.matches("[0-9]{9}[VX]") || value.matches("[0-9]{12}");
    }

    public static boolean isValidPhone(String phone) {
        if (phone == null) return false;
        String value = phone.trim();
        return value.matches("0[0-9]{9}") || value.matches("\\+94[0-9]{9}");
    }

    public static boolean isValidEmail(String email) {
        if (email == null) return false;
        return email.trim().matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
    }

    public static boolean isPositiveInteger(String value) {
        if (value == null || value.trim().isEmpty()) return false;
        String text = value.trim();
        if (text.length() > 9) return false;
        for (int i = 0; i < text.length(); i++) {
            if (!Character.isDigit(text.charAt(i))) return false;
        }
        return toInteger(text) > 0;
    }

    public static boolean isNonNegativeInteger(String value) {
        if (value == null || value.trim().isEmpty()) return false;
        String text = value.trim();
        if (text.length() > 9) return false;
        for (int i = 0; i < text.length(); i++) {
            if (!Character.isDigit(text.charAt(i))) return false;
        }
        return true;
    }

    public static int toInteger(String value) {
        String text = value.trim();
        int result = 0;
        for (int i = 0; i < text.length(); i++) {
            result = result * 10 + (text.charAt(i) - '0');
        }
        return result;
    }

    public static boolean isPositiveAmount(String value) {
        if (value == null || value.trim().isEmpty()) return false;
        String text = value.trim();
        if (text.length() > 12) return false;
        int dotCount = 0;
        int digitsAfterDot = 0;
        int digitCount = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch == '.') {
                dotCount++;
                if (dotCount > 1 || i == 0 || i == text.length() - 1) return false;
            } else if (Character.isDigit(ch)) {
                digitCount++;
                if (dotCount == 1) digitsAfterDot++;
            } else {
                return false;
            }
        }
        if (digitCount == 0 || digitsAfterDot > 2) return false;
        return toAmount(text) > 0.0;
    }

    public static double toAmount(String value) {
        String text = value.trim();
        double whole = 0.0;
        double decimal = 0.0;
        boolean afterDot = false;
        double place = 0.1;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch == '.') {
                afterDot = true;
            } else if (afterDot) {
                decimal = decimal + (ch - '0') * place;
                place = place / 10.0;
            } else {
                whole = whole * 10.0 + (ch - '0');
            }
        }
        return whole + decimal;
    }

    public static boolean isFutureDate(String date) {
        if (date == null) return false;
        String value = date.trim();
        if (value.length() != 10 || value.charAt(4) != '-' || value.charAt(7) != '-') {
            return false;
        }
        for (int i = 0; i < value.length(); i++) {
            if (i != 4 && i != 7 && !Character.isDigit(value.charAt(i))) return false;
        }

        int year = digitsToInt(value, 0, 4);
        int month = digitsToInt(value, 5, 7);
        int day = digitsToInt(value, 8, 10);
        if (year < 1 || month < 1 || month > 12 || day < 1) return false;

        int[] daysInMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (isLeapYear(year)) daysInMonth[1] = 29;
        if (day > daysInMonth[month - 1]) return false;

        String today = LocalDate.now().toString();
        return value.compareTo(today) > 0;
    }

    private static int digitsToInt(String value, int start, int end) {
        int result = 0;
        for (int i = start; i < end; i++) {
            result = result * 10 + (value.charAt(i) - '0');
        }
        return result;
    }

    private static boolean isLeapYear(int year) {
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }
}
