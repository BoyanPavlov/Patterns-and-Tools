package org.example.factories;

import org.example.products.cars.Car;
import org.example.products.specifications.CarSpecification;

public interface CarFactory{
    Car createCar();
    CarSpecification createSpecification();
}