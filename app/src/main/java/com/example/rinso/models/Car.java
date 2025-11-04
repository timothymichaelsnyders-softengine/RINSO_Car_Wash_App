package com.example.rinso.models;

import java.io.Serializable;

public class Car implements Serializable {
    private String make;
    private String model;
    private String color;
    private String numberPlate;

    public Car(String make, String model, String color, String numberPlate) {
        this.make = make;
        this.model = model;
        this.color = color;
        this.numberPlate = numberPlate;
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

    public String getNumberPlate() {
        return numberPlate;
    }
}