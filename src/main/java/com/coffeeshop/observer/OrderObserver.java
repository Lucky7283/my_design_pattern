package com.coffeeshop.observer;

/**
 * Observer Pattern: Observer interface for order notifications.
 */
public interface OrderObserver {
    void update(String message);
}
