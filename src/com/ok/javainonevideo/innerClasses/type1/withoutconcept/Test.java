package com.ok.javainonevideo.innerClasses.type1.withoutconcept;

public class Test {

    public static void main(String[] args) {

        Car car = new Car("BMW");
        Engine engine = new Engine(car);
        engine.start();
        engine.stop();

    }
}
