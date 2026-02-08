package org.example;

/**
 * Concrete Component
 * The base coffee object with basic functionality
 */
public class SimpleCoffee implements Coffee {
    @Override
    public String getDescription() {
        return "Simple Coffee";
    }
    
    @Override
    public double getCost() {
        return 2.0; // Base price
    }
}


