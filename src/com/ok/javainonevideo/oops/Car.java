package com.ok.javainonevideo.oops;

public class Car {
    private int speed;
    private String color;

    public Car(String color){
        this.color  = color;
    }

    public void setSpeed(int speed){
        if (speed < 0){
            System.out.println("speed can't be negitive");
        } else {
            this.speed = speed;
        }
    }

    public void getColor(){
        System.out.println(color);
    }

    public void getSpeed(){
        System.out.println(speed);
    }

    void drive() {
        System.out.println("driving");
    }
}


class Animal {
    void eat() {
        System. out.println("This animal eats food.");
    }
}
class Dog extends Animal {
    void bark() {
        System.out.println("Dog barks. ");
    }
}
