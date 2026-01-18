package com.ok.javainonevideo.test;

public class Car {

    private String brand;
    private String model;
    private int yol;
    private String color;
    private double speed;

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYol() {
        return yol;
    }

    public void setYol(int yol) {
        this.yol = yol;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public void accelerate(double acc_amount) {
        speed += acc_amount;
    }

    public void brake(double decrement) {
        speed -= decrement;
    }
}
