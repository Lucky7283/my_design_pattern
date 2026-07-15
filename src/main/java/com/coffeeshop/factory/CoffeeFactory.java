package com.coffeeshop.factory;

import com.coffeeshop.model.Coffee;

/**
 * Factory Method Pattern: Creator interface for coffee production.
 */
public interface CoffeeFactory {
    Coffee createCoffee();
}
