package org.example;

/**
 * Concrete Decorator
 * Adds color formatting to the text (using ANSI color codes)
 */
public class ColorDecorator extends TextDecorator {
    private final String colorCode;
    
    public ColorDecorator(TextFormatter textFormatter, String color) {
        super(textFormatter);
        this.colorCode = getColorCode(color);
    }
    
    @Override
    public String format(String text) {
        return colorCode + textFormatter.format(text) + "\u001B[0m"; // Reset color
    }
    
    private String getColorCode(String color) {
        switch (color.toLowerCase()) {
            case "red": return "\u001B[31m";
            case "green": return "\u001B[32m";
            case "blue": return "\u001B[34m";
            case "yellow": return "\u001B[33m";
            case "cyan": return "\u001B[36m";
            default: return "\u001B[0m"; // Reset
        }
    }
}

