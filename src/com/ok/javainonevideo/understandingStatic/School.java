package com.ok.javainonevideo.understandingStatic;

// let suppose School class ka object sirf ek ho aur objects create na kar paye koi School ka
public class School {

    private static School instance;

    private  static String name = "null";

    public static void setInstance(School instance) {
        School.instance = instance;
    }

    public static String getName() {
        return name;
    }



    private School(String name) {
        this.name = name;
    }

    public static School getInstance() {
        if(instance == null) {
            instance = new School("#1 DPS");
        }
        return instance;
    }
}
