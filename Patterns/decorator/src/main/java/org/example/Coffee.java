package org.example;

/**
 * Component Interface
 * Defines the common operations for both concrete components and decorators
 */
public interface Coffee {
    /**
     * @return the description of the coffee
     */
    String getDescription();
    
    /**
     * @return the cost of the coffee
     */
    double getCost();
}


