package org.example;

/**
 * Concrete Decorator
 * Adds whipped cream to the coffee
 */
public class WhippedCreamDecorator extends CoffeeDecorator {
    public WhippedCreamDecorator(Coffee coffee) {
        super(coffee);
    }
    
    @Override
    public String getDescription() {
        return coffee.getDescription() + ", Whipped Cream";
    }
    
    @Override
    public double getCost() {
        return coffee.getCost() + 0.7; // Add $0.70 for whipped cream
    }
}


