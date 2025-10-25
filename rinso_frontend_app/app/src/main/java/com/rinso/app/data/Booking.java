package com.rinso.app.data;

public class Booking {
    private String car;
    private String service;
    private String addons;
    private String dateTime;
    private String status;

    public Booking(String car, String service, String addons, String dateTime, String status) {
        this.car = car;
        this.service = service;
        this.addons = addons;
        this.dateTime = dateTime;
        this.status = status;
    }

    public String getCar() {
        return car;
    }

    public String getService() {
        return service;
    }

    public String getAddons() {
        return addons;
    }

    public String getDateTime() {
        return dateTime;
    }

    public String getStatus() {
        return status;
    }
}
