package com.example.rinso.model;

public class User {
    private String fullName;
    private String phone;
    // Add other user-related fields as needed, e.g., loyalty points

    public User(String fullName, String phone) {
        this.fullName = fullName;
        this.phone = phone;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
