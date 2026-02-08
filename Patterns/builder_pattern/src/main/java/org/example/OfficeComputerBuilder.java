package org.example;

// Another ConcreteBuilder - demonstrates pattern flexibility
class OfficeComputerBuilder implements Builder {
    private String cpu;
    private String ram;
    private String storage;

    @Override
    public Builder buildCPU() {
        this.cpu = "Intel Core i5-13400";
        return this;
    }

    @Override
    public Builder buildRAM() {
        this.ram = "16GB DDR4";
        return this;
    }

    @Override
    public Builder buildStorage() {
        this.storage = "512GB SSD";
        return this;
    }

    @Override
    public Computer build() {
        // Validation
        if (cpu == null || ram == null || storage == null) {
            throw new IllegalStateException("Computer is not fully configured. All components must be built.");
        }
        return new Computer(cpu, ram, storage);
    }
}


