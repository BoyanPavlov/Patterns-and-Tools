package org.example.factories;

import org.example.products.cars.Car;
import org.example.products.cars.Sedan;
import org.example.products.specifications.CarSpecification;
import org.example.products.specifications.NorthAmericaSpecification;

// Concrete Factory for North America Cars
public class NorthAmericaCarFactory implements CarFactory {
    public Car createCar() {
        return new Sedan();
    }

    public CarSpecification createSpecification() {
        return new NorthAmericaSpecification();
    }
}