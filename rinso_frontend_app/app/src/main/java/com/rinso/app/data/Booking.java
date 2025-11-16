package com.rinso.app.data;

public class Booking {
    private String serviceName;
    private String status;

    public Booking(String serviceName, String status) {
        this.serviceName = serviceName;
        this.status = status;
    }

    public String getServiceName() {
        return serviceName;
    }

    public String getStatus() {
        return status;
    }
}