package com.lab.payment;

public interface Payment {
    double FEE_PERCENT = 1.5;

    double totalAmount(double amount);

    void pay(double amount);

    String modeName();
}
