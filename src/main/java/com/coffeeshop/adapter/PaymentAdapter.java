package com.coffeeshop.adapter;

/**
 * Adapter: Adapts ExternalPaymentGateway to PaymentService interface.
 */
public class PaymentAdapter implements PaymentService {
    private final ExternalPaymentGateway externalGateway;

    public PaymentAdapter(ExternalPaymentGateway externalGateway) {
        this.externalGateway = externalGateway;
    }

    @Override
    public boolean processPayment(double amount) {
        // Convert dollars to cents for the external gateway
        double amountInCents = amount * 100;
        return externalGateway.makePayment(amountInCents);
    }

    @Override
    public String getPaymentMethod() {
        return "Adapted: " + externalGateway.getGatewayName();
    }
}
