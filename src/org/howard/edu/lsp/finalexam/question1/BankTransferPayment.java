package org.howard.edu.lsp.finalexam.question1;

public class BankTransferPayment implements PaymentStrategy {
    @Override
    public String pay(double amount) {
        return "Bank Transfer payment: $" + amount;
    }
}