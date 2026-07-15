package com.coffeeshop.adapter;

/**
 * External payment service (third-party) that needs to be adapted.
 */
public class ExternalPaymentGateway {
    public boolean makePayment(double amountInCents) {
        System.out.println("External Gateway: Processing payment of " + amountInCents + " cents");
        return amountInCents > 0;
    }

    public String getGatewayName() {
        return "ExternalPaymentGateway";
    }
}
