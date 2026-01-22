package org.example;

public class Chef {
    private final Food food;

    public Chef(Food food) {
        this.food = food;
    }

    public void prepareFood() {
        food.prepare();
    }
}

