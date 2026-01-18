package com.ok.javainonevideo.understandingFinalKeyword.vehicles;

public class Car extends Vehicle {

    // understanding final keyword on variables
    private final int speedLimit;

    public Car() {
        speedLimit = 80;
    }

    public int getSpeedLimit() {
        return speedLimit;
    }


    @Override
    public void accelerate() {

    }

    @Override
    public void deaccelerate() {

    }


    // use of final keyword on method
    public final void airBags() {
        System.out.println("4 Air Bags");
    }
    
    // Final keyword use
    // on Variable -> aap uski value change nhi kar skte
   //  on Methods -> matlab aap use override nhi kar skte
   //  on class -> matlab aap uss class ko extend hi nhi kar skte
}
