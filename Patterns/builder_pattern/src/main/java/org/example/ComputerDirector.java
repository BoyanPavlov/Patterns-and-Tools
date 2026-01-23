package org.example;

// Director - Defines the order of construction steps
// Note: Director is optional - clients can build directly using the fluent API
class ComputerDirector {
    public Computer construct(Builder builder) {
        return builder
                .buildCPU()
                .buildRAM()
                .buildStorage()
                .build();
    }
}