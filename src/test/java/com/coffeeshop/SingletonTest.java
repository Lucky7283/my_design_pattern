package com.coffeeshop;

import com.coffeeshop.singleton.CoffeeShop;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for Singleton Pattern.
 */
public class SingletonTest {

    @BeforeEach
    void setUp() {
        CoffeeShop.getInstance().reset();
    }

    @Test
    void testSingletonInstance() {
        CoffeeShop instance1 = CoffeeShop.getInstance();
        CoffeeShop instance2 = CoffeeShop.getInstance();
        assertSame(instance1, instance2, "Singleton should return the same instance");
    }

    @Test
    void testThreadSafety() throws InterruptedException {
        final CoffeeShop[] instances = new CoffeeShop[2];

        Thread t1 = new Thread(() -> instances[0] = CoffeeShop.getInstance());
        Thread t2 = new Thread(() -> instances[1] = CoffeeShop.getInstance());

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        assertSame(instances[0], instances[1], "Thread-safe singleton should return same instance");
    }
}
