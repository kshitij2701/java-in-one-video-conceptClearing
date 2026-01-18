package com.ok.javainonevideo.accessmodifier.test;

import com.ok.javainonevideo.accessmodifier.school.Student;
import com.ok.javainonevideo.accessmodifier.zoo.Dog;

public class Test {

    public static void main(String[] args) {

//        Student student = new Student();
//        student.name = "remo";
//        student.age = 22;
//        student.sayHello();

//        School.getInstance();
//        School.getInstance();
//        School.getInstance();
//        School.getInstance();

        Dog dog = new Dog("muku");
        dog.makeSound();
        dog.wigTail();
        dog.setDogSound("Woof");
        dog.makeSound();



    }
}
