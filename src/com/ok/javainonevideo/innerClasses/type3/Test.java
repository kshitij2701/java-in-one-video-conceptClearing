package com.ok.javainonevideo.innerClasses.type3;

// type 3 -> Anonymous inner class    single time use ke liye perfect hai
public class Test {
    public static void main(String[] args) {
        ShoppingCart shopcart = new ShoppingCart(200);

//        CreditCard creditCard = new CreditCard("54321");
//        shopcart.processPayment(creditCard);


        // demonstration of Anonymous inner class
        shopcart.processPayment( new Payment() {
            @Override
            public void pay(double amount) {
                System.out.println("Paid " + amount + " via Debit card");
            }
        });
    }
}
