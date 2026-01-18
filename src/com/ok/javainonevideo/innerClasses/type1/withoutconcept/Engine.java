package com.ok.javainonevideo.innerClasses.type1.withoutconcept;

public class Engine {

    private Car car;

    public Engine(Car car) {
        this.car = car;
    }

    public void start() {
        if(!car.isEngineOn()) {
            car.setEngineOn(true);
            System.out.println(car.getModel() + " Engine Started");
        } else {
            System.out.println(car.getModel() + " Engine already started");
        }
    }

    public void stop() {
        if(car.isEngineOn()) {
            car.setEngineOn(false);
            System.out.println(car.getModel() + " Engine Stopped");
        } else {
            System.out.println(car.getModel() + " Engine already Stopped");
        }
    }

}
