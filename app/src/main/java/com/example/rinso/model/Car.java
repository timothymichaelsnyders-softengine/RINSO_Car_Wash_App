package com.example.rinso.model;

public class Car {
    private String make;
    private String model;
    private String color;
    private String licensePlate;

    public Car(String make, String model, String color, String licensePlate) {
        this.make = make;
        this.model = model;
        this.color = color;
        this.licensePlate = licensePlate;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public String getFullCarName() {
        return make + " " + model;
    }
}
