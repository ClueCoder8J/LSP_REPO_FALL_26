package org.howard.edu.lsp.finalexam.question1;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class PaymentProcessor {
    private final Map<String, PaymentStrategy> strategies = new HashMap<>();
    private PaymentStrategy currentStrategy;

    public PaymentProcessor() {
        registerPaymentType("CREDIT", new CreditCardPayment());
        registerPaymentType("PAYPAL", new PayPalPayment());
        registerPaymentType("BANK", new BankTransferPayment());
    }

    public void registerPaymentType(String name, PaymentStrategy strategy) {
        strategies.put(name.toUpperCase(Locale.ROOT), strategy);
    }

    public void setPaymentType(String paymentType) {
        PaymentStrategy strategy = (paymentType == null)
                ? null
                : strategies.get(paymentType.toUpperCase(Locale.ROOT));
        if (strategy == null) {
            throw new IllegalArgumentException("Unsupported payment type");
        }
        this.currentStrategy = strategy;
    }

    public String processPayment(double amount) {
        if (currentStrategy == null) {
            throw new IllegalStateException("No payment type selected");
        }
        return currentStrategy.pay(amount);
    }
}