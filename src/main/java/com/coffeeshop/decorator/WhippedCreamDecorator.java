package com.coffeeshop.decorator;

import com.coffeeshop.model.Coffee;

/**
 * Concrete Decorator: Adds whipped cream to coffee.
 */
public class WhippedCreamDecorator extends CoffeeDecorator {
    private static final double CREAM_COST = 0.70;

    public WhippedCreamDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription() + ", Whipped Cream";
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost() + CREAM_COST;
    }
}
