package org.howard.edu.lsp.finalexam.question1;

public class CreditCardPayment implements PaymentStrategy {
    @Override
    public String pay(double amount) {
        return "Credit Card payment: $" + amount;
    }
}