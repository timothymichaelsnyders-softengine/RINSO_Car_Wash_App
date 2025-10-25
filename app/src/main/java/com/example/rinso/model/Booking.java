package com.example.rinso.model;

public class Booking {
    private String serviceName;
    private String status;
    private String date;

    public Booking(String serviceName, String status, String date) {
        this.serviceName = serviceName;
        this.status = status;
        this.date = date;
    }

    public String getServiceName() {
        return serviceName;
    }

    public String getStatus() {
        return status;
    }

    public String getDate() {
        return date;
    }
}
