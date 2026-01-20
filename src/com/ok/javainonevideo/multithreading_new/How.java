package com.ok.javainonevideo.multithreading_new;

public class How implements Runnable {

    @Override
    public void run() {
        for(int i = 0; i <= 1000; i++){
            System.out.println("How are you ?");
        }
    }
}
