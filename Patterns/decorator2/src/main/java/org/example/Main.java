package org.example;

/**
 * Decorator Pattern Example - Text Formatting
 * 
 * Key Components:
 * - Component Interface (TextFormatter): Defines common operations for components and decorators
 * - Concrete Component (PlainText): Core object with basic functionality
 * - Decorator (TextDecorator): Abstract wrapper that holds a Component reference
 * - Concrete Decorators (BoldDecorator, ItalicDecorator, etc.): Add specific functionality
 * 
 * Benefits:
 * - Add formatting dynamically without modifying existing code
 * - Compose formatting at runtime
 * - Follows Open/Closed Principle (open for extension, closed for modification)
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Decorator Pattern Example - Text Formatting ===\n");
        
        String message = "Hello, World!";
        
        // Start with plain text
        TextFormatter formatter = new PlainText();
        System.out.println("Plain text: " + formatter.format(message));
        System.out.println();
        
        // Add bold formatting
        formatter = new BoldDecorator(formatter);
        System.out.println("Bold: " + formatter.format(message));
        System.out.println();
        
        // Add italic formatting
        formatter = new ItalicDecorator(formatter);
        System.out.println("Bold + Italic: " + formatter.format(message));
        System.out.println();
        
        // Add underline formatting
        formatter = new UnderlineDecorator(formatter);
        System.out.println("Bold + Italic + Underline: " + formatter.format(message));
        System.out.println();
        
        // Create a different combination - colored and bold
        System.out.println("=== Another Formatting Combination ===");
        TextFormatter coloredBold = new ColorDecorator(
            new BoldDecorator(
                new PlainText()
            ),
            "red"
        );
        System.out.println("Red + Bold: " + coloredBold.format(message));
        System.out.println();
        
        // Create italic and blue text
        TextFormatter blueItalic = new ColorDecorator(
            new ItalicDecorator(
                new PlainText()
            ),
            "blue"
        );
        System.out.println("Blue + Italic: " + blueItalic.format(message));
        System.out.println();
        
        // Complex combination: colored, bold, italic, and underlined
        TextFormatter complexFormat = new ColorDecorator(
            new UnderlineDecorator(
                new ItalicDecorator(
                    new BoldDecorator(
                        new PlainText()
                    )
                )
            ),
            "green"
        );
        System.out.println("Green + Bold + Italic + Underline: " + complexFormat.format(message));
    }
}

