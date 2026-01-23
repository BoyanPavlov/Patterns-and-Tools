package org.example;

/**
 * Concrete Decorator
 * Adds underline formatting to the text
 */
public class UnderlineDecorator extends TextDecorator {
    public UnderlineDecorator(TextFormatter textFormatter) {
        super(textFormatter);
    }
    
    @Override
    public String format(String text) {
        return "__" + textFormatter.format(text) + "__";
    }
}

