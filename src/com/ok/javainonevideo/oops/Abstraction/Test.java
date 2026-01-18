package com.ok.javainonevideo.oops.Abstraction;

// Abstraction can be achieved through abstract class or Interfaces below is the demonstration for Abstract class

abstract class Animal{
    String color;
    boolean hasSuperPower;

    public Animal(){  // constructor for setting some values during object initialization
        hasSuperPower = false;
    }
   abstract void sayHello();
   abstract void sayBye();
   public void sleep(){
       System.out.println("zzz... sleeping");
   }
}

class Dog extends Animal{

    @Override
    void sayHello() {
        System.out.println("Hello ji i am Dog");
    }

    @Override
    void sayBye() {
        System.out.println("Bye ji");
    }
}

class Cat extends Animal{

    @Override
    void sayHello() {
        System.out.println("Hello ji i am cat");
    }

    @Override
    void sayBye() {
        System.out.println("Bye ji ..");

    }
}

public class Test {
    public static void main(String[] args) {
        Animal bob = new Dog();
        Animal boby = new Cat();
        bob.sayHello();
        bob.sayBye();
        bob.sleep();
        boby.sayHello();
        boby.sayBye();
        boby.sleep();

    }
}
