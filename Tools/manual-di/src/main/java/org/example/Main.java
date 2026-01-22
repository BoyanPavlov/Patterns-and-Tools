package org.example;

public class Main {
     static void main(String[] args) {
        Chef pizzaChef = new Chef(new Pizza());
        Chef burgerChef = new Chef(new Burger());
        
        pizzaChef.prepareFood();
        burgerChef.prepareFood();
    }
}
