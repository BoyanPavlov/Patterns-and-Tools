package org.example;

// Builder interface with fluent API (method chaining)
interface Builder {
    Builder buildCPU();
    Builder buildRAM();
    Builder buildStorage();
    Computer build();
}