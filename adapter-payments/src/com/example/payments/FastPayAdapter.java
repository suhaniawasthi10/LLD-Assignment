package com.example.payments;

/**
 * Adapter: translates PaymentGateway.charge() into FastPayClient.payNow().
 */
public class FastPayAdapter implements PaymentGateway {

    private final FastPayClient client;

    public FastPayAdapter(FastPayClient client) {
        this.client = client;
    }

    @Override
    public String charge(String customerId, int amountCents) {
        // Delegate to the incompatible SDK method
        return client.payNow(customerId, amountCents);
    }
}
