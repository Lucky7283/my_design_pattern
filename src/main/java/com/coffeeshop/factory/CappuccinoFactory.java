package com.coffeeshop.factory;

import com.coffeeshop.model.Coffee;

/**
 * Concrete Factory: Creates Cappuccino coffee.
 */
public class CappuccinoFactory implements CoffeeFactory {
    @Override
    public Coffee createCoffee() {
        return new Cappuccino();
    }

    private static class Cappuccino implements Coffee {
        @Override
        public String getDescription() {
            return "Cappuccino";
        }

        @Override
        public double getCost() {
            return 3.50;
        }
    }
}
