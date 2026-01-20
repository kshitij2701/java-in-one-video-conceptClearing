package com.ok.javainonevideo.innerClasses.type2;

public class Test {

    public static void main(String[] args) {
        Computer computer = new Computer("Apple", "M1", "mac_os");
        computer.getOs().displayInfo();

        // static nested class use
        Computer.USB usb = new Computer.USB("Type c");
        usb.displayInfo();
    }
}
