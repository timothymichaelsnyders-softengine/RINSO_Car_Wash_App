package com.example.rinso.model;

public class Booking {
    private int id;
    private String serviceName;
    private String status;
    private String date;
    private int clientID;
    private String clintName;

    public Booking(String serviceName, String status, String date, int clientID) {
        this.serviceName = serviceName;
        this.status = status;
        this.date = date;
        this.clientID = clientID;
    }

    public Booking(int id, String serviceName, String status, String date) {
        this.id = id;
        this.serviceName = serviceName;
        this.status = status;
        this.date = date;
    }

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

    public int getClientID() {
        return clientID;
    }

    public void setClientID(int clientID) {
        this.clientID = clientID;
    }

    public String getClintName() {
        return clintName;
    }

    public void setClintName(String clintName) {
        this.clintName = clintName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
