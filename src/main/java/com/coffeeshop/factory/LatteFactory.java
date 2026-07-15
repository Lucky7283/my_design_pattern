package com.coffeeshop.factory;

import com.coffeeshop.model.Coffee;

/**
 * Concrete Factory: Creates Latte coffee.
 */
public class LatteFactory implements CoffeeFactory {
    @Override
    public Coffee createCoffee() {
        return new Latte();
    }

    private static class Latte implements Coffee {
        @Override
        public String getDescription() {
            return "Latte";
        }

        @Override
        public double getCost() {
            return 3.00;
        }
    }
}
