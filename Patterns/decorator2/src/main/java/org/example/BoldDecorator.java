package org.example;

/**
 * Concrete Decorator
 * Adds bold formatting to the text
 */
public class BoldDecorator extends TextDecorator {
    public BoldDecorator(TextFormatter textFormatter) {
        super(textFormatter);
    }
    
    @Override
    public String format(String text) {
        return "**" + textFormatter.format(text) + "**";
    }
}

