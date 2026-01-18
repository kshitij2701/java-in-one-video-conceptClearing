package com.ok.javainonevideo.accessmodifier.zoo;

public class Test {

    public static void main(String[] args) {

        Dog dog = new Dog("muku");
        dog.makeSound();
        dog.wigTail();
        dog.changeSound("Woof");
        dog.makeSound();
    }
}
