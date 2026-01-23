package org.example;

import org.example.factories.CarFactory;
import org.example.factories.EuropeCarFactory;
import org.example.factories.NorthAmericaCarFactory;
import org.example.products.cars.Car;
import org.example.products.specifications.CarSpecification;

public class Main {
    public static void main(String[] args) {
        CarFactory northAmericaFactory = new NorthAmericaCarFactory();
        Car northAmericaCar = northAmericaFactory.createCar();
        CarSpecification northAmericaSpecification = northAmericaFactory.createSpecification();

        northAmericaCar.assemble();
        northAmericaSpecification.display();

        CarFactory europeCarFactory = new EuropeCarFactory();
        Car europeCar = europeCarFactory.createCar();
        CarSpecification europeSpecification = europeCarFactory.createSpecification();

        europeCar.assemble();
        europeSpecification.display();
    }
}
