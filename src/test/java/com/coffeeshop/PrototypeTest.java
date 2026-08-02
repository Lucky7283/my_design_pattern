package com.coffeeshop;

import com.coffeeshop.prototype.CloneableCoffee;
import com.coffeeshop.prototype.CoffeeOrder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for Prototype Pattern.
 */
public class PrototypeTest {

    @Test
    void testClone() {
        CoffeeOrder original = new CoffeeOrder("Espresso", 2.50, "Alice");
        CloneableCoffee cloned = original.clone();

        assertEquals(original.getDescription(), cloned.getDescription());
        assertEquals(original.getCost(), cloned.getCost(), 0.01);
        assertNotSame(original, cloned);
    }

    @Test
    void testCloneIndependence() {
        CoffeeOrder original = new CoffeeOrder("Espresso", 2.50, "Alice");
        CoffeeOrder cloned = (CoffeeOrder) original.clone();

        cloned.setCustomerName("Bob");
        assertEquals("Alice", original.getCustomerName());
        assertEquals("Bob", cloned.getCustomerName());
    }
}
