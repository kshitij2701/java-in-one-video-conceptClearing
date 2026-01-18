package com.ok.javainonevideo.abstraction;

public abstract class Animal {

    private String name;
    private int age;

    public abstract void sayHello();

    public void sleep() {
        System.out.println("zzz..");
    }
}
