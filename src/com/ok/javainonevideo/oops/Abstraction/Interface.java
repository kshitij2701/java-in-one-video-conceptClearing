package com.ok.javainonevideo.oops.Abstraction;

// interface is nothing but blueprint of class
interface Mobile{
    void makeCall();
}

interface MusicPlayer{
    void playMusic();
}

class Smartphone implements Mobile, MusicPlayer{

    @Override
    public void makeCall() {
        System.out.println("Making call");
    }

    @Override
    public void playMusic() {
        System.out.println("Playing music");
    }
}



public class Interface {
    public static void main(String[] args) {
        Smartphone sm = new Smartphone();
        sm.makeCall();
        sm.playMusic();
    }
}



interface PaymentValidator {
    // abstract method
    boolean validatePayment();
    // static utility method
    static boolean isValidCreditCard(String cardNumber) {
        return cardNumber.length() == 16;
    }
    static boolean isValidAmount(double amount){
        return amount > 0 && amount < 100000;
        }

    }

class PaypalValidator implements PaymentValidator{


    @Override
    public boolean validatePayment() {
        // first use static utility methods
        if (!PaymentValidator.isValidAmount(5000)){
            return false;
        }
        // then do paypal specific validation
        return true;
    }
}