package com.ok.javainonevideo.oops.encapsulation;

import java.util.concurrent.ThreadLocalRandom;

public class BankAccount {
    private String accNo;
    private double balance;

    public BankAccount() {
        String temp = "";
        for(int i = 1; i <= 10; i++) {
            int random = ThreadLocalRandom.current().nextInt(1, 10 + 1);
            temp += Integer.toString(random);
        }
        this.accNo = temp;
    }
    public String getAccNo() {
        return accNo;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if(amount < 0){
            System.out.println("Invalid Deposit Amount");
        } else {
            balance += amount;
        }
    }

    public void withdrew(double amount) {
        if(amount > 0 && amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Invalid Amount or Insufficient balance in your Acc.");
        }
    }
}
