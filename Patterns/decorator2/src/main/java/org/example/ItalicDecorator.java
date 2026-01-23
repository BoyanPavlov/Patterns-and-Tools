package org.example;

/**
 * Concrete Decorator
 * Adds italic formatting to the text
 */
public class ItalicDecorator extends TextDecorator {
    public ItalicDecorator(TextFormatter textFormatter) {
        super(textFormatter);
    }
    
    @Override
    public String format(String text) {
        return "*" + textFormatter.format(text) + "*";
    }
}

