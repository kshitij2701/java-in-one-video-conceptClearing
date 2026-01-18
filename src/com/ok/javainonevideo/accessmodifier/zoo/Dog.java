package com.ok.javainonevideo.accessmodifier.zoo;

public class Dog extends Animal {

    public Dog(String name) {
        super(name, "Bark");
    }

    public void wigTail() {
        System.out.println(getName() + " is wagging its tail.");
    }

    private String getName() {
        return getClass().getSimpleName();
    }

    public void setDogSound(String newSound) {
        // any filter condition if wanted
        changeSound(newSound);  // change sound method is protected so it can be accessed by the classes who extending it and also by classes in same package
    }
}
