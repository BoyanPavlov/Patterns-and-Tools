package org.example;

/**
 * Decorator (Abstract)
 * Base decorator class that holds a reference to a Coffee component
 * and delegates calls to it. Subclasses can add behavior before/after delegation.
 */
public abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;
    
    public CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
    
    @Override
    public String getDescription() {
        return coffee.getDescription();
    }
    
    @Override
    public double getCost() {
        return coffee.getCost();
    }
}


