package com.lab.payment;

public class CardPayment implements Payment {
    private final String cardNo;

    public CardPayment(String cardNo) {
        if (cardNo == null || cardNo.length() < 4) {
            throw new IllegalArgumentException("Card number must have at least 4 digits");
        }
        this.cardNo = cardNo;
    }

    @Override
    public double totalAmount(double amount) {
        return amount + (amount * FEE_PERCENT / 100.0);
    }

    @Override
    public void pay(double amount) {
        double fee = amount * FEE_PERCENT / 100.0;
        String lastFour = cardNo.substring(cardNo.length() - 4);
        System.out.printf("Paid Rs. %.2f by card XXXX-%s (fee Rs. %.2f)%n",
                amount + fee, lastFour, fee);
    }

    @Override
    public String modeName() {
        return "Card";
    }
}
