package com.coffeeshop.strategy;

/**
 * Strategy Pattern: Interface for pricing strategies.
 */
public interface PricingStrategy {
    double calculatePrice(double basePrice);
    String getDescription();
}
