package org.howard.edu.lsp.finalexam.question1;

public class PayPalPayment implements PaymentStrategy {
    @Override
    public String pay(double amount) {
        return "PayPal payment: $" + amount;
    }
}