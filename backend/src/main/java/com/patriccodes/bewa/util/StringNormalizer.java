package com.patriccodes.bewa.util;

public class StringNormalizer {

    private StringNormalizer() {
        // Private constructor to prevent instantiation
    }

    public static String trimToNull(String input) {
        if (input == null) {
            return null;
        }
        String trimmed = input.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }

}
