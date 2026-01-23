package org.example;

/**
 * Decorator (Abstract)
 * Base decorator class that holds a reference to a TextFormatter component
 * and delegates calls to it. Subclasses can add formatting before/after delegation.
 */
public abstract class TextDecorator implements TextFormatter {
    protected TextFormatter textFormatter;
    
    public TextDecorator(TextFormatter textFormatter) {
        this.textFormatter = textFormatter;
    }
    
    @Override
    public String format(String text) {
        return textFormatter.format(text);
    }
}

