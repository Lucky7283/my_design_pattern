package com.coffeeshop.strategy;

/**
 * Loyalty Pricing Strategy: 10% discount for loyal customers.
 */
public class LoyaltyPricingStrategy implements PricingStrategy {
    private static final double DISCOUNT_RATE = 0.10;

    @Override
    public double calculatePrice(double basePrice) {
        return basePrice * (1 - DISCOUNT_RATE);
    }

    @Override
    public String getDescription() {
        return "Loyalty Discount (10%)";
    }
}
