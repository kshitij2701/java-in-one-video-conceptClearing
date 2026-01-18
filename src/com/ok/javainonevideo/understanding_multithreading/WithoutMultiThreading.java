package com.ok.javainonevideo.understanding_multithreading;

public class WithoutMultiThreading {
    public static void main(String[] args) {

        System.out.println("Without Multithreading concept");
        long startTime = System.currentTimeMillis();

        // task 1
        long sum = 0;
        for(int i = 1; i <= 1000000000; i++){
            sum += i;
        }
        System.out.println("sum: "+ sum);

        // task 2
        int count = 0;
        for(int i = 1; i <= 500000000; i++){
            if(i % 10 == 7){
                count++;
            }
        }
        System.out.println("Count of numbers ending with 7: "+ count);
        System.out.println("Time taken: "+ (System.currentTimeMillis() - startTime)+"ms");
    }
}
