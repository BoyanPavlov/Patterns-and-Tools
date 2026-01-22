package org.example;

public class Pizza implements Food {
    @Override
    public void prepare() {
        System.out.println("Preparing pizza");
    }
}
