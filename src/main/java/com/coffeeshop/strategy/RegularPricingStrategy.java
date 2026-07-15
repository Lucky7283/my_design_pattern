package com.coffeeshop.strategy;

/**
 * Regular Pricing Strategy: No discount.
 */
public class RegularPricingStrategy implements PricingStrategy {
    @Override
    public double calculatePrice(double basePrice) {
        return basePrice;
    }

    @Override
    public String getDescription() {
        return "Regular Price";
    }
}
