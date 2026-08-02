package com.coffeeshop;

import com.coffeeshop.strategy.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for Strategy Pattern.
 */
public class StrategyTest {

    private static final double BASE_PRICE = 10.00;

    @Test
    void testRegularPricing() {
        PricingStrategy strategy = new RegularPricingStrategy();
        assertEquals(10.00, strategy.calculatePrice(BASE_PRICE), 0.01);
        assertEquals("Regular Price", strategy.getDescription());
    }

    @Test
    void testLoyaltyPricing() {
        PricingStrategy strategy = new LoyaltyPricingStrategy();
        assertEquals(9.00, strategy.calculatePrice(BASE_PRICE), 0.01);
        assertEquals("Loyalty Discount (10%)", strategy.getDescription());
    }

    @Test
    void testVipPricing() {
        PricingStrategy strategy = new VipPricingStrategy();
        assertEquals(8.00, strategy.calculatePrice(BASE_PRICE), 0.01);
        assertEquals("VIP Discount (20%)", strategy.getDescription());
    }

    @Test
    void testStudentPricing() {
        PricingStrategy strategy = new StudentPricingStrategy();
        assertEquals(8.50, strategy.calculatePrice(BASE_PRICE), 0.01);
        assertEquals("Student Discount (15%)", strategy.getDescription());
    }
}
