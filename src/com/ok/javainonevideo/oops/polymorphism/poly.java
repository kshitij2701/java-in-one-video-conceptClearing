package com.ok.javainonevideo.oops.polymorphism;

public class poly {

    static class Calculator {
        // Add two integers
        int add(int a, int b) {
            return a + b;
        }

        // Add three integers
        int add(int a, int b, int c) {
            return a + b + c;
        }
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println(calc.add (2, 3));  // Output: 5
        System.out.println(calc.add(1, 2, 3)) ;  // Output: 6

        Printer printer = new Printer();
        printer.Print(34);
        printer.Print("shyam");
        printer.Print(24.56);
}

}
