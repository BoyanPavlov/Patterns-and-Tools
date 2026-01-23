package org.example;

/**
 * Concrete Component
 * The base text formatter with no formatting (plain text)
 */
public class PlainText implements TextFormatter {
    @Override
    public String format(String text) {
        return text; // Return text as-is
    }
}

