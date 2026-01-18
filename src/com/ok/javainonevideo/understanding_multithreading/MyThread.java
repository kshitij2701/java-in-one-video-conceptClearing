package com.ok.javainonevideo.understanding_multithreading;

public class MyThread extends Thread {
    public Counter counter;

    public MyThread(Counter counter){
        this.counter = counter;
    }

    @Override
    public void run() {
        for(int i = 0; i < 1000; i++){
            counter.increment();
        }
    }

    public static void main(String[] args) {
        Counter ctr = new Counter();
        MyThread t1 = new MyThread(ctr);
        MyThread t2 = new MyThread(ctr);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println(ctr.getCount());

    }
}

class Counter {
    private int count  = 0;

    public synchronized void increment(){
        count++;
    }
    public int getCount(){
        return count;
    }
}
