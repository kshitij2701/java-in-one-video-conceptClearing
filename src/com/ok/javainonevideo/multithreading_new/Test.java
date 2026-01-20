package com.ok.javainonevideo.multithreading_new;

import com.ok.javainonevideo.understanding_multithreading.MyThread;

public class Test {

    public static void main(String[] args) {

        // thread understanding by extending Thread class
//        World world = new World();
//        world.start();

        // thread understanding by implementing Runnable
        How how = new How();
        Thread t1 = new Thread(how);
        t1.start();

        for(int i = 0; i<= 1000; i++){
            System.out.println("Hello ji");
        }

    }
}
