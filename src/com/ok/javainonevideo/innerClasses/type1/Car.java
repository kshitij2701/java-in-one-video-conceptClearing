package com.ok.javainonevideo.innerClasses.type1;

// Type -> Member inner class, here in this Engine class is acting like a member class of this Car class.
public class Car {

    private String model;
    private boolean isEngineOn;

    public String getModel() {
        return model;
    }

    public Car(String model) {
        this.model = model;
        isEngineOn = false;
    }

    class Engine {

        void start() {
            if(!isEngineOn) {
                isEngineOn = true;
                System.out.println(model + " Engine Started");
            } else {
                System.out.println(model + " Engine already started");
            }
        }

        void stop() {
            if(isEngineOn) {
                isEngineOn = false;
                System.out.println(model + " Engine Stopped");
            } else {
                System.out.println(model + " Engine already Stopped");
            }
        }
    }

}
