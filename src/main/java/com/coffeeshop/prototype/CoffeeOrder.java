package com.coffeeshop.prototype;

import com.coffeeshop.model.Coffee;

/**
 * Concrete Prototype: Represents a coffee order that can be cloned.
 */
public class CoffeeOrder implements CloneableCoffee {
    private String description;
    private double cost;
    private String customerName;

    public CoffeeOrder(String description, double cost, String customerName) {
        this.description = description;
        this.cost = cost;
        this.customerName = customerName;
    }

    public CoffeeOrder(Coffee coffee, String customerName) {
        this.description = coffee.getDescription();
        this.cost = coffee.getCost();
        this.customerName = customerName;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public double getCost() {
        return cost;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    @Override
    public CloneableCoffee clone() {
        try {
            return (CloneableCoffee) super.clone();
        } catch (CloneNotSupportedException e) {
            return new CoffeeOrder(this.description, this.cost, this.customerName);
        }
    }

    @Override
    public String toString() {
        return "CoffeeOrder{description='" + description + "', cost=$" + cost + ", customer='" + customerName + "'}";
    }
}
