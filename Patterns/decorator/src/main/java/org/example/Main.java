package org.example;

/**
 * Decorator Pattern Example
 * 
 * Key Components:
 * - Component Interface (Coffee): Defines common operations for components and decorators
 * - Concrete Component (SimpleCoffee): Core object with basic functionality
 * - Decorator (CoffeeDecorator): Abstract wrapper that holds a Component reference
 * - Concrete Decorators (MilkDecorator, SugarDecorator, etc.): Add specific functionality
 * 
 * Benefits:
 * - Add behavior dynamically without modifying existing code
 * - Compose objects at runtime
 * - Follows Open/Closed Principle (open for extension, closed for modification)
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Decorator Pattern Example ===\n");
        
        // Start with a simple coffee
        Coffee coffee = new SimpleCoffee();
        System.out.println("Order: " + coffee.getDescription());
        System.out.println("Cost: $" + String.format("%.2f", coffee.getCost()));
        System.out.println();
        
        // Add milk
        coffee = new MilkDecorator(coffee);
        System.out.println("Order: " + coffee.getDescription());
        System.out.println("Cost: $" + String.format("%.2f", coffee.getCost()));
        System.out.println();
        
        // Add sugar
        coffee = new SugarDecorator(coffee);
        System.out.println("Order: " + coffee.getDescription());
        System.out.println("Cost: $" + String.format("%.2f", coffee.getCost()));
        System.out.println();
        
        // Add whipped cream
        coffee = new WhippedCreamDecorator(coffee);
        System.out.println("Order: " + coffee.getDescription());
        System.out.println("Cost: $" + String.format("%.2f", coffee.getCost()));
        System.out.println();
        
        // Create a different combination
        System.out.println("=== Another Order ===");
        Coffee coffee2 = new WhippedCreamDecorator(
            new SugarDecorator(
                new SimpleCoffee()
            )
        );
        System.out.println("Order: " + coffee2.getDescription());
        System.out.println("Cost: $" + String.format("%.2f", coffee2.getCost()));
    }
}