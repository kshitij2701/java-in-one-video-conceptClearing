package com.ok.javainonevideo.innerClasses.type1;

public class Test {

    public static void main(String[] args) {

        Car car = new Car("BMW");
        Car.Engine engine = car.new Engine();
        engine.start();
        engine.stop();
        System.out.println(car.getModel());

        Car car1 = new Car("Tata Ev");
        Car.Engine engine1 = car1.new Engine();
        engine1.start();
        engine1.stop();
        System.out.println(car1.getModel());

    }
}
