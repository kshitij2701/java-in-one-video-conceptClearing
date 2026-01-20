package com.ok.javainonevideo.multithreading_new;

public class World extends Thread {

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName());
        for(int i = 0; i <= 1000; i++){
            System.out.println("World");
        }
    }

}
