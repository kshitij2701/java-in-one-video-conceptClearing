package com.ok.javainonevideo.innerClasses.type3;

public class CreditCard implements Payment {

    private String card_no;

    public CreditCard(String cardNo) {
        this.card_no = cardNo;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via Credit card");
    }
}
