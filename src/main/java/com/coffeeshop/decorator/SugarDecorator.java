package com.coffeeshop.decorator;

import com.coffeeshop.model.Coffee;

/**
 * Concrete Decorator: Adds sugar to coffee.
 */
public class SugarDecorator extends CoffeeDecorator {
    private static final double SUGAR_COST = 0.20;

    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription() + ", Sugar";
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost() + SUGAR_COST;
    }
}
