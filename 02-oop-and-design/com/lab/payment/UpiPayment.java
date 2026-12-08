package com.lab.payment;

public class UpiPayment implements Payment {
    private final String upiId;

    public UpiPayment(String upiId) {
        if (upiId == null || !upiId.contains("@")) {
            throw new IllegalArgumentException("Invalid UPI ID");
        }
        this.upiId = upiId;
    }

    @Override
    public double totalAmount(double amount) {
        return amount;
    }

    @Override
    public void pay(double amount) {
        System.out.printf("Paid Rs. %.2f via UPI (%s) - no extra charge%n", amount, upiId);
    }

    @Override
    public String modeName() {
        return "UPI";
    }
}
