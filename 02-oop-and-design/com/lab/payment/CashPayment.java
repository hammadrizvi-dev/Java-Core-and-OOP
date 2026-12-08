package com.lab.payment;

public class CashPayment implements Payment {
    @Override
    public double totalAmount(double amount) {
        return amount;
    }

    @Override
    public void pay(double amount) {
        System.out.printf("Received Rs. %.2f in cash at counter%n", amount);
    }

    @Override
    public String modeName() {
        return "Cash";
    }
}
