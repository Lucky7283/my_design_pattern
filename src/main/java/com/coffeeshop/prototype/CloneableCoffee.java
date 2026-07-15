package com.coffeeshop.prototype;

import com.coffeeshop.model.Coffee;

/**
 * Prototype Pattern: Interface for cloning coffee orders.
 */
public interface CloneableCoffee extends Coffee {
    CloneableCoffee clone();
}
