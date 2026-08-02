package com.coffeeshop;

import com.coffeeshop.observer.Customer;
import com.coffeeshop.observer.OrderObserver;
import com.coffeeshop.singleton.CoffeeShop;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for Observer Pattern.
 */
public class ObserverTest {

    private CoffeeShop coffeeShop;

    @BeforeEach
    void setUp() {
        coffeeShop = CoffeeShop.getInstance();
        coffeeShop.reset();
    }

    @Test
    void testObserverNotification() {
        List<String> messages = new ArrayList<>();
        OrderObserver observer = msg -> messages.add(msg);

        coffeeShop.addObserver(observer);
        coffeeShop.notifyObservers("Test message");

        assertEquals(1, messages.size());
        assertEquals("Test message", messages.get(0));
    }

    @Test
    void testMultipleObservers() {
        List<String> messages1 = new ArrayList<>();
        List<String> messages2 = new ArrayList<>();

        coffeeShop.addObserver(msg -> messages1.add(msg));
        coffeeShop.addObserver(msg -> messages2.add(msg));

        coffeeShop.notifyObservers("Broadcast");

        assertEquals(1, messages1.size());
        assertEquals(1, messages2.size());
    }

    @Test
    void testCustomerObserver() {
        Customer customer = new Customer("TestCustomer");
        coffeeShop.addObserver(customer);
        coffeeShop.notifyObservers("Order ready");
        // Customer prints to console, verified by no exception
        assertEquals("TestCustomer", customer.getName());
    }
}
