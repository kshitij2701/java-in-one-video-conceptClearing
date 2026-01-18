package com.ok.javainonevideo.oops.encapsulation;

public class Test {

    public static void main(String[] args) {
        BankAccount shyamAcc = new BankAccount();
        System.out.println(shyamAcc.getAccNo());
        shyamAcc.withdrew(10);
        shyamAcc.deposit(100.46);
        System.out.println(shyamAcc.getBalance());
        shyamAcc.withdrew(20.46);
        shyamAcc.deposit(-1);
        System.out.println(shyamAcc.getBalance());
    }
}
