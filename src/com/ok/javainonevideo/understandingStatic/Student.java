package com.ok.javainonevideo.understandingStatic;

public class Student {

    private int id;
    private String name;
    private int age;

    public static int count;

    // static blocks are used for static initialization or one time setup task ke liye
    static {
        System.out.println("Hello");
    }

    public Student() {
        count++;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public static void getCount(){
        System.out.println(count + " Students in class");
    }
}
