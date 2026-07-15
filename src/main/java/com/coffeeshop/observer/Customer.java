package com.coffeeshop.observer;

/**
 * Concrete Observer: Customer receives order notifications.
 */
public class Customer implements OrderObserver {
    private final String name;

    public Customer(String name) {
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println("[Customer " + name + "] Notification: " + message);
    }

    public String getName() {
        return name;
    }
}
