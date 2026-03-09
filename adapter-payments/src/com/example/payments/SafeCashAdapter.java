package com.example.payments;

/**
 * Adapter: translates PaymentGateway.charge() into SafeCashClient's
 * two-step flow (createPayment → confirm).
 * Also handles the parameter order difference (amount, user vs customerId, amount).
 */
public class SafeCashAdapter implements PaymentGateway {

    private final SafeCashClient client;

    public SafeCashAdapter(SafeCashClient client) {
        this.client = client;
    }

    @Override
    public String charge(String customerId, int amountCents) {
        // Adapt: reorder params + handle two-step workflow
        SafeCashPayment payment = client.createPayment(amountCents, customerId);
        return payment.confirm();
    }
}
