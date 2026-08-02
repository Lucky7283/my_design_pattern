package com.coffeeshop;

import com.coffeeshop.facade.CoffeeShopFacade;
import com.coffeeshop.model.Coffee;
import com.coffeeshop.singleton.CoffeeShop;
import com.coffeeshop.strategy.VipPricingStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for Facade Pattern.
 */
public class FacadeTest {

    private CoffeeShopFacade facade;

    @BeforeEach
    void setUp() {
        CoffeeShop.getInstance().reset();
        facade = new CoffeeShopFacade();
    }

    @Test
    void testCreateCoffee() {
        Coffee espresso = facade.createCoffee("espresso");
        assertEquals("Espresso", espresso.getDescription());

        Coffee cappuccino = facade.createCoffee("cappuccino");
        assertEquals("Cappuccino", cappuccino.getDescription());

        Coffee latte = facade.createCoffee("latte");
        assertEquals("Latte", latte.getDescription());
    }

    @Test
    void testUnknownCoffeeType() {
        assertThrows(IllegalArgumentException.class, () -> facade.createCoffee("unknown"));
    }

    @Test
    void testAddExtras() {
        Coffee coffee = facade.createCoffee("espresso");
        Coffee withExtras = facade.addExtras(coffee, true, true);

        assertTrue(withExtras.getDescription().contains("Milk"));
        assertTrue(withExtras.getDescription().contains("Sugar"));
    }

    @Test
    void testPaymentProcessing() {
        assertTrue(facade.processPayment(10.00));
        assertFalse(facade.processPayment(0.00));
    }
}
