package com.ok.javainonevideo.oops.polymorphism;

public class Printer {
    // compile time polymorphism
    void Print(String s){
        System.out.println("string is "+ s);
    }
    void Print(int a){
        System.out.println("integer is "+ a);
    }
    void Print(double b){
        System.out.println("decimal value is "+ b);
    }
}



