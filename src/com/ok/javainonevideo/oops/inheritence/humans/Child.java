package com.ok.javainonevideo.oops.inheritence.humans;

public class Child extends Parent {

    public Child(int age, String name) {
        super(age, name);
        System.out.println("child constructor called");
    }

    public void childMethod() {
        System.out.println("Child Methos it is");
        super.parentMethod();
    }
}
