package com.coffeeshop;

import com.coffeeshop.factory.*;
import com.coffeeshop.model.Coffee;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for Factory Method Pattern.
 */
public class FactoryTest {

    @Test
    void testEspressoFactory() {
        CoffeeFactory factory = new EspressoFactory();
        Coffee coffee = factory.createCoffee();
        assertEquals("Espresso", coffee.getDescription());
        assertEquals(2.50, coffee.getCost());
    }

    @Test
    void testCappuccinoFactory() {
        CoffeeFactory factory = new CappuccinoFactory();
        Coffee coffee = factory.createCoffee();
        assertEquals("Cappuccino", coffee.getDescription());
        assertEquals(3.50, coffee.getCost());
    }

    @Test
    void testLatteFactory() {
        CoffeeFactory factory = new LatteFactory();
        Coffee coffee = factory.createCoffee();
        assertEquals("Latte", coffee.getDescription());
        assertEquals(3.00, coffee.getCost());
    }
}
