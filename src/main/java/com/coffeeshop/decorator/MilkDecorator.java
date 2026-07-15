package com.coffeeshop.decorator;

import com.coffeeshop.model.Coffee;

/**
 * Concrete Decorator: Adds milk to coffee.
 */
public class MilkDecorator extends CoffeeDecorator {
    private static final double MILK_COST = 0.50;

    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription() + ", Milk";
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost() + MILK_COST;
    }
}
