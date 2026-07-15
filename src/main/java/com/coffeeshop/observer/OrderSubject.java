package com.coffeeshop.observer;

/**
 * Observer Pattern: Subject interface for managing observers.
 */
public interface OrderSubject {
    void addObserver(OrderObserver observer);
    void removeObserver(OrderObserver observer);
    void notifyObservers(String message);
}
