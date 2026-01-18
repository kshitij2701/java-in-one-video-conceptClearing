package com.ok.javainonevideo.understanding_multithreading;

public class Test {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
            System.out.println("Hello ji work kiya kya");
        } catch(ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        } finally {
            System.out.println("Execution finished.");
        }


    }
}
