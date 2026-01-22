package org.example;

public class Burger implements Food {
    @Override
    public void prepare() {
        System.out.println("Preparing burger");
    }
}
