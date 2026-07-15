package com.coffeeshop.strategy;

/**
 * Student Pricing Strategy: 15% discount for students.
 */
public class StudentPricingStrategy implements PricingStrategy {
    private static final double DISCOUNT_RATE = 0.15;

    @Override
    public double calculatePrice(double basePrice) {
        return basePrice * (1 - DISCOUNT_RATE);
    }

    @Override
    public String getDescription() {
        return "Student Discount (15%)";
    }
}
