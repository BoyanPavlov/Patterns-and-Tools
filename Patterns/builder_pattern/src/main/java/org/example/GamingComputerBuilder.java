package org.example;

// ConcreteBuilder
class GamingComputerBuilder implements Builder {
    private String cpu;
    private String ram;
    private String storage;

    @Override
    public Builder buildCPU() {
        this.cpu = "Intel Core i9-13900K";
        return this;
    }

    @Override
    public Builder buildRAM() {
        this.ram = "32GB DDR5";
        return this;
    }

    @Override
    public Builder buildStorage() {
        this.storage = "2TB NVMe SSD";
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
