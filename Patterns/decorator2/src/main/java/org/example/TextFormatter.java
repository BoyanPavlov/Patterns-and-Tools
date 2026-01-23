package org.example;

/**
 * Component Interface
 * Defines the common operations for both concrete components and decorators
 */
public interface TextFormatter {
    /**
     * Formats and returns the text
     * @return the formatted text
     */
    String format(String text);
}

