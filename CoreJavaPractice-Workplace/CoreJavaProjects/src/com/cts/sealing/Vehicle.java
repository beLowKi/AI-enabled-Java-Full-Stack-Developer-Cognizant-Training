package com.cts.sealing;

public sealed class Vehicle permits Car, Motorcycle {
    private final String name;

    public Vehicle(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String describe() {
        return "Vehicle: " + name;
    }
}
