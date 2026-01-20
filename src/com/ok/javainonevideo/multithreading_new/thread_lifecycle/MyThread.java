package com.ok.javainonevideo.multithreading_new.thread_lifecycle;

public class MyThread extends Thread {

    @Override
    public void run() {
        System.out.println("t1 thread running");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) throws InterruptedException {

        // main method ke andar jo bhi kaam ho rha hai vo by main thread ho rha hai
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getState());

        MyThread t1 = new MyThread();  // t thread new state
        System.out.println(t1.getName());
        System.out.println(t1.getState());
        t1.start(); // t1 thread runnable state
        System.out.println(t1.getState());

        Thread.currentThread().sleep(100);
        System.out.println(t1.getState());

        t1.join();  // main thread wait for t1 to finish then going to next line of sout
        System.out.println("both at same page now");
    }
}
