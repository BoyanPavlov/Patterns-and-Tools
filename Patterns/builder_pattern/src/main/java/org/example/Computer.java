package org.example;

// Product - Immutable class
class Computer {
    private final String cpu;
    private final String ram;
    private final String storage;

    // Private constructor - only Builder can create instances
    Computer(String cpu, String ram, String storage) {
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
    }

    public String getCPU() {
        return cpu;
    }

    public String getRAM() {
        return ram;
    }

    public String getStorage() {
        return storage;
    }

    @Override
    public String toString() {
        return "Computer Configuration:\n" +
                "CPU: " + cpu + "\n" +
                "RAM: " + ram + "\n" +
                "Storage: " + storage + "\n";
    }
}
