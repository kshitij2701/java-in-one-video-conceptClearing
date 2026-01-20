package com.ok.javainonevideo.multithreading_new.thread_methods;

public class MyThread extends Thread {

//    @Override
//    public void run() {
//
//        for(int i = 1; i <= 10; i++) {
//            try {
//                Thread.sleep(1000);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//            System.out.println(i);
//        }
//
//    }

    public MyThread(String tname) {
        super(tname);
    }

    @Override
    public void run() {
        for(int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName() + " - Priority: " + Thread.currentThread().getPriority() + " - count: " + i);

            try {
                Thread.sleep(100);
            } catch (Exception e) {

            }
        }
    }

    public static void main(String[] args) throws InterruptedException {

//        MyThread t1 = new MyThread();
//        t1.start();
//
//        t1.join();
//        System.out.println("Be at same page");

        MyThread l = new MyThread("Low Priority Thread");
        MyThread m = new MyThread("Medium Priority Thread");
        MyThread h = new MyThread("High Priority Thread");
        l.setPriority(Thread.MIN_PRIORITY);
        m.setPriority(Thread.NORM_PRIORITY);
        h.setPriority(Thread.MAX_PRIORITY);
        l.start();
        m.start();
        h.start();

    }

}

// start, run, sleep, join, setPriority, interrupt, yield


