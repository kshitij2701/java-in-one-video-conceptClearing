package com.ok.javainonevideo.understandingStatic;

public class Test {

    public static void main(String[] args) {
        Student.getCount();
        System.out.println(Student.count);

        System.out.println(Utils.giveMin(23,67));

        School.getInstance();
        System.out.println(School.getName());

        System.out.println(Utils.pi);
    }
}
