package com.coffeeshop.singleton;

import com.coffeeshop.model.Coffee;
import com.coffeeshop.observer.OrderObserver;
import com.coffeeshop.observer.OrderSubject;

import java.util.ArrayList;
import java.util.List;

/**
 * Singleton Pattern: Manages the coffee shop orders globally.
 * Ensures only one instance of the coffee shop exists.
 */
public class CoffeeShop implements OrderSubject {
    private static volatile CoffeeShop instance;
    private static final Object lock = new Object();

    private final List<OrderObserver> observers;
    private final List<Coffee> orders;
    private int orderCounter;

    private CoffeeShop() {
        this.observers = new ArrayList<>();
        this.orders = new ArrayList<>();
        this.orderCounter = 0;
    }

    /**
     * Thread-safe singleton instance getter using double-checked locking.
     */
    public static CoffeeShop getInstance() {
        if (instance == null) {
            synchronized (lock) {
                if (instance == null) {
                    instance = new CoffeeShop();
                }
            }
        }
        return instance;
    }

    public int placeOrder(Coffee coffee) {
        orderCounter++;
        orders.add(coffee);
        System.out.println("Order #" + orderCounter + " placed: " + coffee.getDescription());
        return orderCounter;
    }

    public void completeOrder(int orderId) {
        notifyObservers("Order #" + orderId + " is ready!");
    }

    public List<Coffee> getOrders() {
        return new ArrayList<>(orders);
    }

    @Override
    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        for (OrderObserver observer : observers) {
            observer.update(message);
        }
    }

    public void reset() {
        orders.clear();
        orderCounter = 0;
    }
}
