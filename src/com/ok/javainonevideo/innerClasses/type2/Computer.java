package com.ok.javainonevideo.innerClasses.type2;

// Type -> Static nested class
public class Computer {

    private String brand;
    private String model;

    private OperatingSystem os;

    public OperatingSystem getOs() {
        return os;
    }

    // Static nested class
    static class USB {

        private String type;

        public USB(String type) {
            this.type = type;
        }

        public void displayInfo() {
            System.out.println("USB Type: " + type);
        }

    }


    public Computer(String brand, String model, String osNmae) {
        this.brand = brand;
        this.model = model;
        this.os = new OperatingSystem(osNmae);
    }

    class OperatingSystem {

        private String osName;

        public OperatingSystem(String osName) {
            this.osName = osName;
        }

        public void displayInfo() {
            System.out.println("computer model: " + model + " and os: " + osName);
        }
    }


}
