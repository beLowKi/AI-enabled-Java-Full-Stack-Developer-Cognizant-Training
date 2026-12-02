package com.cts.customerqueue;

public class Customer {
    private int id;
    private String name;
    private String phoneNumber;
    private int requestNumber;

    public Customer() {
    }

    public Customer(int id, String name, String phoneNumber, int requestNumber) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.requestNumber = requestNumber;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public int getRequestNumber() {
        return requestNumber;
    }

    public void setRequestNumber(int requestNumber) {
        this.requestNumber = requestNumber;
    }
}
