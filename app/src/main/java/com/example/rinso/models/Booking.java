package com.example.rinso.models;

import java.io.Serializable;

public class Booking implements Serializable {
    private String carDetails;
    private String serviceType;
    private String addOns;
    private String dateTime;

    public Booking(String carDetails, String serviceType, String addOns, String dateTime) {
        this.carDetails = carDetails;
        this.serviceType = serviceType;
        this.addOns = addOns;
        this.dateTime = dateTime;
    }

    public String getCarDetails() {
        return carDetails;
    }

    public void setCarDetails(String carDetails) {
        this.carDetails = carDetails;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getAddOns() {
        return addOns;
    }

    public void setAddOns(String addOns) {
        this.addOns = addOns;
    }

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    @Override
    public String toString() {
        return "Car: " + carDetails + "\nService: " + serviceType + "\nAdd-ons: " + addOns + "\nWhen: " + dateTime;
    }
}
