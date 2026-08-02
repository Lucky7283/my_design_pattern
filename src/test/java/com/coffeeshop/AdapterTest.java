package com.coffeeshop;

import com.coffeeshop.adapter.ExternalPaymentGateway;
import com.coffeeshop.adapter.PaymentAdapter;
import com.coffeeshop.adapter.PaymentService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for Adapter Pattern.
 */
public class AdapterTest {

    @Test
    void testPaymentAdapter() {
        ExternalPaymentGateway externalGateway = new ExternalPaymentGateway();
        PaymentService paymentService = new PaymentAdapter(externalGateway);

        assertTrue(paymentService.processPayment(5.00));
        assertEquals("Adapted: ExternalPaymentGateway", paymentService.getPaymentMethod());
    }

    @Test
    void testPaymentFailure() {
        ExternalPaymentGateway externalGateway = new ExternalPaymentGateway();
        PaymentService paymentService = new PaymentAdapter(externalGateway);

        assertFalse(paymentService.processPayment(0.00));
    }
}
