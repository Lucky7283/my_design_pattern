package com.coffeeshop.adapter;

/**
 * Adapter Pattern: Target interface for payment processing.
 */
public interface PaymentService {
    boolean processPayment(double amount);
    String getPaymentMethod();
}
