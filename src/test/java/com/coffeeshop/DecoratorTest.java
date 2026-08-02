package com.coffeeshop;

import com.coffeeshop.decorator.*;
import com.coffeeshop.factory.EspressoFactory;
import com.coffeeshop.model.Coffee;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for Decorator Pattern.
 */
public class DecoratorTest {

    @Test
    void testMilkDecorator() {
        Coffee coffee = new EspressoFactory().createCoffee();
        Coffee decorated = new MilkDecorator(coffee);

        assertTrue(decorated.getDescription().contains("Milk"));
        assertEquals(3.00, decorated.getCost(), 0.01);
    }

    @Test
    void testSugarDecorator() {
        Coffee coffee = new EspressoFactory().createCoffee();
        Coffee decorated = new SugarDecorator(coffee);

        assertTrue(decorated.getDescription().contains("Sugar"));
        assertEquals(2.70, decorated.getCost(), 0.01);
    }

    @Test
    void testMultipleDecorators() {
        Coffee coffee = new EspressoFactory().createCoffee();
        Coffee withMilk = new MilkDecorator(coffee);
        Coffee withMilkAndSugar = new SugarDecorator(withMilk);
        Coffee withAll = new WhippedCreamDecorator(withMilkAndSugar);

        assertTrue(withAll.getDescription().contains("Milk"));
        assertTrue(withAll.getDescription().contains("Sugar"));
        assertTrue(withAll.getDescription().contains("Whipped Cream"));
        assertEquals(3.90, withAll.getCost(), 0.01);
    }
}
