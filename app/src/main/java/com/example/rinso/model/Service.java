package com.example.rinso.model;

public class Service {
    private int _id;
    private String name;
    private String description;
    private double loyalty_points = 0.00;
    private double price = 0.00;

    public Service(int id, String name, double price, double loyalty_points, String description) {
        _id = id;
        this.name = name;
        this.description = description;
        this.loyalty_points = loyalty_points;
        this.price = price;
    }

    public Service(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getLoyalty_points() {
        return loyalty_points;
    }

    public void setLoyalty_points(double loyalty_points) {
        this.loyalty_points = loyalty_points;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getId() {
        return _id;
    }

    public void setId(int id) {
        this._id = id;
    }
}
