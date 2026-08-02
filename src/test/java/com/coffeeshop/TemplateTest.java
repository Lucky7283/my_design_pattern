package com.coffeeshop;

import com.coffeeshop.template.CappuccinoPreparation;
import com.coffeeshop.template.EspressoPreparation;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for Template Method Pattern.
 */
public class TemplateTest {

    @Test
    void testEspressoPreparation() {
        EspressoPreparation prep = new EspressoPreparation();
        assertEquals("Espresso (Template Method)", prep.getDescription());
        assertEquals(2.50, prep.getCost(), 0.01);
        // prepareCoffee prints to console, verified by no exception
        prep.prepareCoffee();
    }

    @Test
    void testCappuccinoPreparation() {
        CappuccinoPreparation prep = new CappuccinoPreparation();
        assertEquals("Cappuccino (Template Method)", prep.getDescription());
        assertEquals(3.50, prep.getCost(), 0.01);
        prep.prepareCoffee();
    }
}
