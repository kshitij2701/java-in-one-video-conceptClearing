package com.ok.javainonevideo.understanding_multithreading;

public class SumCalculator implements Runnable{
    @Override
    public void run() {
        // task 1
        long sum = 0;
        for(int i = 1; i <= 1000000000; i++){
            sum += i;
        }
        System.out.println("sum: "+ sum);
    }
}
