package com.coffeeshop.strategy;

/**
 * VIP Pricing Strategy: 20% discount for VIP customers.
 */
public class VipPricingStrategy implements PricingStrategy {
    private static final double DISCOUNT_RATE = 0.20;

    @Override
    public double calculatePrice(double basePrice) {
        return basePrice * (1 - DISCOUNT_RATE);
    }

    @Override
    public String getDescription() {
        return "VIP Discount (20%)";
    }
}
