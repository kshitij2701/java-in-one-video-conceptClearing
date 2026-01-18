package com.ok.javainonevideo.oops;

public class Test {
    public static void main(String[] args) {
        Car myCar = new Car("White");
        Car otherCar = new Car("Black");
        myCar.setSpeed(-6);
        otherCar.setSpeed(120);
        myCar.getColor();
        myCar.getSpeed();

        myCar.drive();

        Dog d = new Dog();
        d.eat();
        d.bark();
    }
}
