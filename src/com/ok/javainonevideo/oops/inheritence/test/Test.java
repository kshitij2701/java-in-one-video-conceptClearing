package com.ok.javainonevideo.oops.inheritence.test;

import com.ok.javainonevideo.oops.inheritence.humans.Child;
import com.ok.javainonevideo.oops.inheritence.humans.Parent;

public class Test {
    public static void main(String[] args) {
        Child child = new Child(10, "Rohan");
        System.out.println(child.hasSuperPower());
//        child.setName("Rohan");
//        child.setAge(10);
        System.out.println(child.getName());
        System.out.println(child.getAge());
        child.childMethod();

        Parent parent = new Parent(30, "GhanShyam");
        System.out.println(child.hasSuperPower());
//        parent.setName("Ghanshyam");
//        parent.setAge(30);
        System.out.println(parent.getName());
        System.out.println(parent.getAge());
    }
}
