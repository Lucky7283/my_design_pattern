package com.coffeeshop.factory;

import com.coffeeshop.model.Coffee;

/**
 * Concrete Factory: Creates Espresso coffee.
 */
public class EspressoFactory implements CoffeeFactory {
    @Override
    public Coffee createCoffee() {
        return new Espresso();
    }

    private static class Espresso implements Coffee {
        @Override
        public String getDescription() {
            return "Espresso";
        }

        @Override
        public double getCost() {
            return 2.50;
        }
    }
}
