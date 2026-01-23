package org.example;

/// The Builder Pattern consists of several key components that work together to construct complex objects step by step while keeping construction separate from representation.
///
/// Product: The Product is the complex object that the Builder pattern is responsible for constructing.
/// Builder: An interface/abstract class that defines steps for building parts of the product.
/// Concrete Builder: Implements the Builder interface with specific logic to build a variation of the product.
/// Director: Manages the building process and defines the order of construction.
/// Client: Initiates the building process and requests the final product.

// Client
public class Main {
    public static void main(String[] args) {
        // Using Director (recommended for predefined configurations)
        Builder gamingBuilder = new GamingComputerBuilder();
        ComputerDirector director = new ComputerDirector();
        Computer gamingComputer = director.construct(gamingBuilder);
        System.out.println("=== Gaming Computer (via Director) ===");
        System.out.println(gamingComputer);

        // Using fluent API directly (more flexible, no Director needed)
        Computer officeComputer = new OfficeComputerBuilder()
                .buildCPU()
                .buildRAM()
                .buildStorage()
                .build();
        System.out.println("=== Office Computer (via Fluent API) ===");
        System.out.println(officeComputer);

        // Custom build order (showing flexibility)
        Computer customComputer = new GamingComputerBuilder()
                .buildStorage()
                .buildCPU()
                .buildRAM()
                .build();
        System.out.println("=== Custom Computer (different order) ===");
        System.out.println(customComputer);
    }
}